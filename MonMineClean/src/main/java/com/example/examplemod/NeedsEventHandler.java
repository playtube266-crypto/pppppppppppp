package com.example.examplemod;

import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerWakeUpEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import java.util.List;

public class NeedsEventHandler {

    @SubscribeEvent
    public void onAttachCapabilities(AttachCapabilitiesEvent<Entity> event) {
        if (event.getObject() instanceof EntityPlayer) {
            event.addCapability(new ResourceLocation(ExampleMod.MODID, "needs"), new NeedsProvider());
        }
    }

    @SubscribeEvent
    public void onPlayerClone(PlayerEvent.Clone event) {
        PlayerNeeds oldNeeds = event.getOriginal().getCapability(NeedsProvider.NEEDS_CAP, null);
        PlayerNeeds newNeeds = event.getEntityPlayer().getCapability(NeedsProvider.NEEDS_CAP, null);
        if (oldNeeds != null && newNeeds != null) {
            if (event.isWasDeath()) {
                // После смерти сбрасываем все шкалы в норму
                newNeeds.setPoutine(100f);
                newNeeds.setMapleSyrup(100f);
                newNeeds.setAnxiety(0f);
                newNeeds.setFatigue(0f);
            } else {
                newNeeds.setPoutine(oldNeeds.getPoutine());
                newNeeds.setMapleSyrup(oldNeeds.getMapleSyrup());
                newNeeds.setAnxiety(oldNeeds.getAnxiety());
                newNeeds.setFatigue(oldNeeds.getFatigue());
            }
        }
    }

    @SubscribeEvent
    public void onPlayerWakeUp(PlayerWakeUpEvent event) {
        if (!event.getEntityPlayer().world.isRemote) {
            PlayerNeeds needs = event.getEntityPlayer().getCapability(NeedsProvider.NEEDS_CAP, null);
            if (needs != null) {
                // Сон в кровати полностью снимает усталость и тревожность
                needs.setFatigue(0f);
                needs.setAnxiety(0f);
                sync(event.getEntityPlayer(), needs);
            }
        }
    }

    @SubscribeEvent
    public void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.player.world.isRemote) return;
        EntityPlayer player = event.player;
        if (player.isCreative() || player.isSpectator()) return;

        // Замораживаем обычный голод Minecraft
        player.getFoodStats().setFoodLevel(20);

        PlayerNeeds needs = player.getCapability(NeedsProvider.NEEDS_CAP, null);
        if (needs == null) return;

        // Каждую секунду (20 тиков) обновляем показатели
        if (player.ticksExisted % 20 == 0) {
            needs.addPoutine(-0.10f);
            needs.addMapleSyrup(-0.14f);

            // Усталость растёт быстрее при беге
            float fatigueGain = player.isSprinting() ? 0.25f : 0.12f;
            needs.addFatigue(fatigueGain);

            // Расчёт тревожности (темнота, мобы, голод)
            float anxietyChange = -0.10f; // На свету и в безопасности медленно спадает
            BlockPos pos = new BlockPos(player.posX, player.posY, player.posZ);
            if (player.world.getLight(pos) < 7) {
                anxietyChange += 0.35f; // В темноте тревожность растёт
            }
            AxisAlignedBB box = player.getEntityBoundingBox().grow(10.0D);
            List<EntityMob> mobs = player.world.getEntitiesWithinAABB(EntityMob.class, box);
            if (!mobs.isEmpty()) {
                anxietyChange += 0.45f; // Рядом враждебные мобы
            }
            if (needs.getPoutine() < 20f || needs.getMapleSyrup() < 20f) {
                anxietyChange += 0.30f; // Низкий уровень путина или сиропа
            }
            needs.addAnxiety(anxietyChange);

            // Последствия максимальной тревожности: остановка сердца на 100%
            if (needs.getAnxiety() >= 100.0f) {
                player.attackEntityFrom(ExampleMod.HEART_ATTACK, 1000.0F);
                return;
            }

            // Последствия высокой усталости
            if (needs.getFatigue() >= 80.0f) {
                player.addPotionEffect(new PotionEffect(MobEffects.MINING_FATIGUE, 40, 0, true, false));
                player.addPotionEffect(new PotionEffect(MobEffects.SLOWNESS, 40, 0, true, false));
            }
            if (needs.getFatigue() >= 100.0f && player.ticksExisted % 100 == 0) {
                // Обморок на 2.5 секунды каждые 5 секунд
                player.addPotionEffect(new PotionEffect(MobEffects.BLINDNESS, 50, 0, true, false));
                player.addPotionEffect(new PotionEffect(MobEffects.SLOWNESS, 50, 4, true, false));
            }

            // Урон от нулевого Путина или Сиропа каждые 3 секунды
            if ((needs.getPoutine() <= 0f || needs.getMapleSyrup() <= 0f) && player.ticksExisted % 60 == 0) {
                player.attackEntityFrom(DamageSource.STARVE, 1.0F);
            }

            sync(player, needs);
        }
    }

    public static void sync(EntityPlayer player, PlayerNeeds needs) {
        if (player instanceof EntityPlayerMP) {
            ExampleMod.NETWORK.sendTo(new PacketSyncNeeds(needs), (EntityPlayerMP) player);
        }
    }
}
