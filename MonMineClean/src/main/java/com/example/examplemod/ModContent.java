package com.example.examplemod;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemSeeds;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;

@Mod.EventBusSubscriber(modid = ExampleMod.MODID)
public class ModContent {
    // Блоки
    public static final Block MAPLE_LOG = new BlockSimple("maple_log", Material.WOOD, SoundType.WOOD, 2.0F, false);
    public static final Block MAPLE_PLANKS = new BlockSimple("maple_planks", Material.WOOD, SoundType.WOOD, 2.0F, false);
    public static final Block MAPLE_LEAVES = new BlockSimple("maple_leaves", Material.LEAVES, SoundType.PLANT, 0.2F, true);
    public static final Block SPILE = new BlockSpile();
    public static final Block SPECIAL_BUSH = new BlockSpecialBush();

    // Еда и напитки
    public static final Item POUTINE = new ItemMonBazouFood("poutine", ItemMonBazouFood.FoodType.POUTINE);
    public static final Item MAPLE_SYRUP = new ItemMonBazouFood("maple_syrup", ItemMonBazouFood.FoodType.MAPLE_SYRUP);
    public static final Item COFFEE = new ItemMonBazouFood("coffee", ItemMonBazouFood.FoodType.COFFEE);

    // Ингредиенты, саженец и упаковки
    public static final Item MAPLE_SAPLING = new ItemSeeds(MAPLE_LOG, Blocks.GRASS).setRegistryName("maple_sapling").setUnlocalizedName("maple_sapling").setCreativeTab(CreativeTabs.DECORATIONS);
    public static final Item MAPLE_SAP_BUCKET = new ItemSimple("maple_sap_bucket", CreativeTabs.MISC, 1);
    public static final Item FRENCH_FRIES = new ItemSimple("french_fries", CreativeTabs.FOOD, 64);
    public static final Item CHEESE_CURDS = new ItemSimple("cheese_curds", CreativeTabs.FOOD, 64);
    public static final Item GRAVY = new ItemSimple("gravy", CreativeTabs.FOOD, 16);

    // Особенный кустик и упаковки (10 шт и 10x10 = 100 шт)
    public static final Item SPECIAL_SEEDS = new ItemSeeds(SPECIAL_BUSH, Blocks.FARMLAND).setRegistryName("special_seeds").setUnlocalizedName("special_seeds").setCreativeTab(CreativeTabs.MATERIALS);
    public static final Item SPECIAL_LEAVES = new ItemSimple("special_leaves", CreativeTabs.MATERIALS, 64);
    public static final Item SPECIAL_PACK = new ItemSpecialPack("special_pack");
    public static final Item SPECIAL_MEGA_PACK = new ItemSimple("special_mega_pack", CreativeTabs.MISC, 16);

    @SubscribeEvent
    public static void registerBlocks(RegistryEvent.Register<Block> event) {
        event.getRegistry().registerAll(MAPLE_LOG, MAPLE_PLANKS, MAPLE_LEAVES, SPILE, SPECIAL_BUSH);
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        event.getRegistry().registerAll(
                new ItemBlock(MAPLE_LOG).setRegistryName(MAPLE_LOG.getRegistryName()),
                new ItemBlock(MAPLE_PLANKS).setRegistryName(MAPLE_PLANKS.getRegistryName()),
                new ItemBlock(MAPLE_LEAVES).setRegistryName(MAPLE_LEAVES.getRegistryName()),
                new ItemBlock(SPILE).setRegistryName(SPILE.getRegistryName()),
                POUTINE, MAPLE_SYRUP, COFFEE, MAPLE_SAPLING, MAPLE_SAP_BUCKET,
                FRENCH_FRIES, CHEESE_CURDS, GRAVY,
                SPECIAL_SEEDS, SPECIAL_LEAVES, SPECIAL_PACK, SPECIAL_MEGA_PACK
        );
    }

    public static void registerSmelting() {
        // Переплавка ведра кленового сока в банку кленового сиропа
        GameRegistry.addSmelting(MAPLE_SAP_BUCKET, new ItemStack(MAPLE_SYRUP), 0.5F);
    }
}
