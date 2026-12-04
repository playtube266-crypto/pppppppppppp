package com.example.examplemod;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;

public class BlockSpile extends Block {
    public BlockSpile() {
        super(Material.IRON);
        this.setRegistryName("spile");
        this.setUnlocalizedName("spile");
        this.setCreativeTab(CreativeTabs.TOOLS);
        this.setHardness(1.5F);
    }

    @Override
    public boolean onBlockActivated(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn,
                                    EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        ItemStack held = playerIn.getHeldItem(hand);
        if (held.getItem() == Items.BUCKET) {
            // Проверяем, прикреплён ли краник к кленовому бревну с любой стороны
            boolean nearMaple = false;
            for (EnumFacing dir : EnumFacing.HORIZONTALS) {
                if (worldIn.getBlockState(pos.offset(dir)).getBlock() == ModContent.MAPLE_LOG) {
                    nearMaple = true;
                    break;
                }
            }

            if (!worldIn.isRemote) {
                if (nearMaple) {
                    held.shrink(1);
                    ItemStack sapBucket = new ItemStack(ModContent.MAPLE_SAP_BUCKET);
                    if (!playerIn.inventory.addItemStackToInventory(sapBucket)) {
                        playerIn.dropItem(sapBucket, false);
                    }
                } else {
                    playerIn.sendMessage(new TextComponentString("Краник нужно повесить вплотную к кленовому бревну!"));
                }
            }
            return true;
        }
        return false;
    }
}
