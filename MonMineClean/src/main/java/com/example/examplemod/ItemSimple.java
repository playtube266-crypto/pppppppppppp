package com.example.examplemod;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

public class ItemSimple extends Item {
    public ItemSimple(String name, CreativeTabs tab, int maxStack) {
        this.setRegistryName(name);
        this.setUnlocalizedName(name);
        this.setCreativeTab(tab);
        this.setMaxStackSize(maxStack);
    }
}
