package com.example.examplemod;

import net.minecraft.util.DamageSource;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;

@Mod(modid = ExampleMod.MODID, name = ExampleMod.NAME, version = ExampleMod.VERSION)
public class ExampleMod {
    public static final String MODID = "monbazoumod";
    public static final String NAME = "Mon Bazou Survival Mod";
    public static final String VERSION = "1.0";

    public static SimpleNetworkWrapper NETWORK;
    public static final DamageSource HEART_ATTACK = new DamageSource("heart_attack").setDamageBypassesArmor().setDamageIsAbsolute();
    public static final net.minecraft.creativetab.CreativeTabs MON_BAZOU_TAB = new net.minecraft.creativetab.CreativeTabs("monbazou_tab") {
        @Override
        public net.minecraft.item.ItemStack getTabIconItem() {
            return new net.minecraft.item.ItemStack(ModContent.MAPLE_SYRUP);
        }
    };

    @EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        // Регистрируем хранилище 4 шкал игрока
        CapabilityManager.INSTANCE.register(PlayerNeeds.class, new NeedsStorage(), PlayerNeeds::new);

        // Настраиваем сеть для обновления полосок на экране
        NETWORK = NetworkRegistry.INSTANCE.newSimpleChannel(MODID);
        NETWORK.registerMessage(PacketSyncNeeds.Handler.class, PacketSyncNeeds.class, 0, Side.CLIENT);

        // Подключаем обработчики событий и интерфейс
        MinecraftForge.EVENT_BUS.register(new NeedsEventHandler());
        if (event.getSide() == Side.CLIENT) {
            MinecraftForge.EVENT_BUS.register(new HudOverlayHandler());
        }
    }

    @EventHandler
    public void init(FMLInitializationEvent event) {
        ModContent.registerSmelting();
        ModRecipesAndDrops.init();
        net.minecraftforge.fml.common.registry.GameRegistry.registerWorldGenerator(new MapleWorldGen(), 0);
    }
}
