package com.example.examplemod;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ItemMonBazouFood extends ItemFood {
    public enum FoodType {
        POUTINE,
        MAPLE_SYRUP,
        COFFEE
    }

    private final FoodType type;

    public ItemMonBazouFood(String name, FoodType type) {
        super(0, 0.0f, false); // Ванильный голод не трогаем
        this.type = type;
        this.setRegistryName(name);
        this.setUnlocalizedName(name);
        this.setCreativeTab(CreativeTabs.FOOD);
        this.setAlwaysEdible(); // Можно есть/пить при полном ванильном голоде

        if (type == FoodType.POUTINE) {
            this.setMaxStackSize(1);
        } else {
            this.setMaxStackSize(16);
        }
    }

    @Override
    public EnumAction getItemUseAction(ItemStack stack) {
        return (type == FoodType.MAPLE_SYRUP || type == FoodType.COFFEE) ? EnumAction.DRINK : EnumAction.EAT;
    }

    @Override
    public ItemStack onItemUseFinish(ItemStack stack, World worldIn, EntityLivingBase entityLiving) {
        if (!worldIn.isRemote && entityLiving instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer) entityLiving;
            PlayerNeeds needs = player.getCapability(NeedsProvider.NEEDS_CAP, null);
            if (needs != null) {
                if (type == FoodType.POUTINE) {
                    needs.addPoutine(50.0f);
                } else if (type == FoodType.MAPLE_SYRUP) {
                    needs.addMapleSyrup(40.0f);
                } else if (type == FoodType.COFFEE) {
                    needs.addFatigue(-30.0f);
                    needs.addAnxiety(10.0f);
                }
                NeedsEventHandler.sync(player, needs);
            }
        }

        super.onItemUseFinish(stack, worldIn, entityLiving);

        if (type == FoodType.POUTINE) {
            return new ItemStack(Items.BOWL); // Возвращаем пустую миску
        }
        return stack;
    }
}
