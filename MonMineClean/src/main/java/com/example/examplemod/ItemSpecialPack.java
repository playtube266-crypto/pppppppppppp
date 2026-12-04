package com.example.examplemod;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.world.World;

public class ItemSpecialPack extends Item {

    public ItemSpecialPack(String name) {
        this.setRegistryName(name);
        this.setUnlocalizedName(name);
        this.setCreativeTab(CreativeTabs.MISC);
        this.setMaxStackSize(1);
        this.setMaxDamage(10); // В одной полной упаковке ровно 10 штук
    }

    @Override
    public int getMaxItemUseDuration(ItemStack stack) {
        return 25;
    }

    @Override
    public EnumAction getItemUseAction(ItemStack stack) {
        return EnumAction.BOW;
    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World worldIn, EntityPlayer playerIn, EnumHand handIn) {
        playerIn.setActiveHand(handIn);
        return new ActionResult<>(EnumActionResult.SUCCESS, playerIn.getHeldItem(handIn));
    }

    @Override
    public ItemStack onItemUseFinish(ItemStack stack, World worldIn, EntityLivingBase entityLiving) {
        if (entityLiving instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer) entityLiving;

            // Частицы дыма и звук
            for (int i = 0; i < 8; i++) {
                worldIn.spawnParticle(EnumParticleTypes.SMOKE_NORMAL,
                        player.posX + (worldIn.rand.nextDouble() - 0.5),
                        player.posY + 1.5,
                        player.posZ + (worldIn.rand.nextDouble() - 0.5),
                        0.0D, 0.05D, 0.0D);
            }
            worldIn.playSound(null, player.posX, player.posY, player.posZ,
                    SoundEvents.ITEM_FLINTANDSTEEL_USE, SoundCategory.PLAYERS, 0.7F, 1.0F);

            if (!worldIn.isRemote) {
                PlayerNeeds needs = player.getCapability(NeedsProvider.NEEDS_CAP, null);
                if (needs != null) {
                    needs.addAnxiety(-45.0f); // Сильно снижает тревожность
                    NeedsEventHandler.sync(player, needs);
                }
                stack.damageItem(1, player); // Тратим 1 штуку из 10 в упаковке
            }
        }
        return stack;
    }
}
