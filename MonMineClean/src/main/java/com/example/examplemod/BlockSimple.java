package com.example.examplemod;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import java.util.Random;

public class BlockSimple extends Block {
    private final boolean isLeaves;

    public BlockSimple(String name, Material mat, SoundType sound, float hardness, boolean isLeaves) {
        super(mat);
        this.isLeaves = isLeaves;
        this.setRegistryName(name);
        this.setUnlocalizedName(name);
        this.setSoundType(sound);
        this.setHardness(hardness);
        this.setCreativeTab(CreativeTabs.BUILDING_BLOCKS);
    }

    @Override
    public boolean isOpaqueCube(IBlockState state) {
        return !isLeaves;
    }

    @Override
    public Item getItemDropped(IBlockState state, Random rand, int fortune) {
        if (isLeaves) {
            return ModContent.MAPLE_SAPLING;
        }
        return super.getItemDropped(state, rand, fortune);
    }

    @Override
    public int quantityDropped(Random random) {
        if (isLeaves) {
            return random.nextInt(5) == 0 ? 1 : 0; // Шанс 20% на выпадение саженца
        }
        return 1;
    }
}
