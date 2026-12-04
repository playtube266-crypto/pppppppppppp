package com.example.examplemod;

import net.minecraft.block.BlockCrops;
import net.minecraft.item.Item;

public class BlockSpecialBush extends BlockCrops {
    public BlockSpecialBush() {
        this.setRegistryName("special_bush");
        this.setUnlocalizedName("special_bush");
    }

    @Override
    protected Item getSeed() {
        return ModContent.SPECIAL_SEEDS;
    }

    @Override
    protected Item getCrop() {
        return ModContent.SPECIAL_LEAVES;
    }
}
