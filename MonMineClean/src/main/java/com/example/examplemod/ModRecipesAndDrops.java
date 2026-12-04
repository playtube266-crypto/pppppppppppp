package com.example.examplemod;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;

public class ModRecipesAndDrops {

    public static void init() {
        // Выпадение семян особенного кустика из травы
        MinecraftForge.addGrassSeed(new ItemStack(ModContent.SPECIAL_SEEDS), 5);

        // 1. Кленовые доски из бревна (1 -> 4)
        GameRegistry.addShapelessRecipe(new ResourceLocation(ExampleMod.MODID, "maple_planks"), null,
                new ItemStack(ModContent.MAPLE_PLANKS, 4),
                net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(ModContent.MAPLE_LOG)));

        // 2. Краник (Spile) из 3 железных слитков
        GameRegistry.addShapedRecipe(new ResourceLocation(ExampleMod.MODID, "spile"), null,
                new ItemStack(ModContent.SPILE),
                "II ", "  I", "   ", 'I', Items.IRON_INGOT);

        // 3. Ингредиенты для путина:
        // Картофель фри (печёный картофель)
        GameRegistry.addShapelessRecipe(new ResourceLocation(ExampleMod.MODID, "french_fries"), null,
                new ItemStack(ModContent.FRENCH_FRIES, 2),
                net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(Items.BAKED_POTATO)));

        // Сырный творог (ведро молока -> 4 порции)
        GameRegistry.addShapelessRecipe(new ResourceLocation(ExampleMod.MODID, "cheese_curds"), null,
                new ItemStack(ModContent.CHEESE_CURDS, 4),
                net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(Items.MILK_BUCKET)));

        // Подливка (жареная говядина + миска воды/пшеница)
        GameRegistry.addShapelessRecipe(new ResourceLocation(ExampleMod.MODID, "gravy"), null,
                new ItemStack(ModContent.GRAVY, 2),
                net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(Items.COOKED_BEEF)),
                net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(Items.WHEAT)));

        // 4. Готовый ПУТИН (картошка фри + сырный творог + подливка + миска)
        GameRegistry.addShapelessRecipe(new ResourceLocation(ExampleMod.MODID, "poutine"), null,
                new ItemStack(ModContent.POUTINE),
                net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(ModContent.FRENCH_FRIES)),
                net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(ModContent.CHEESE_CURDS)),
                net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(ModContent.GRAVY)),
                net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(Items.BOWL)));

        // 5. Чашка КОФЕ (какао-бобы + сахар + ведро воды)
        GameRegistry.addShapelessRecipe(new ResourceLocation(ExampleMod.MODID, "coffee"), null,
                new ItemStack(ModContent.COFFEE),
                net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(Items.DYE, 1, 3)),
                net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(Items.SUGAR)),
                net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(Items.WATER_BUCKET)));

        // 6. Полная упаковка из «особенного кустика» (3 листа + 3 бумаги -> сразу полная пачка на 10 шт)
        GameRegistry.addShapelessRecipe(new ResourceLocation(ExampleMod.MODID, "special_pack"), null,
                new ItemStack(ModContent.SPECIAL_PACK),
                net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(ModContent.SPECIAL_LEAVES)),
                net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(ModContent.SPECIAL_LEAVES)),
                net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(ModContent.SPECIAL_LEAVES)),
                net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(Items.PAPER)),
                net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(Items.PAPER)));

        // 7. Объединение 10 полных упаковок в 1 ОГРОМНУЮ упаковку (3x3 в верстаке + 1 сверху = 10 штук)
        GameRegistry.addShapelessRecipe(new ResourceLocation(ExampleMod.MODID, "special_mega_pack"), null,
                new ItemStack(ModContent.SPECIAL_MEGA_PACK),
                net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(ModContent.SPECIAL_PACK)),
                net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(ModContent.SPECIAL_PACK)),
                net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(ModContent.SPECIAL_PACK)),
                net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(ModContent.SPECIAL_PACK)),
                net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(ModContent.SPECIAL_PACK)),
                net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(ModContent.SPECIAL_PACK)),
                net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(ModContent.SPECIAL_PACK)),
                net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(ModContent.SPECIAL_PACK)),
                net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(ModContent.SPECIAL_PACK)));

        // 8. Обратная распаковка огромной упаковки -> 9 полных пачек
        GameRegistry.addShapelessRecipe(new ResourceLocation(ExampleMod.MODID, "unpack_mega"), null,
                new ItemStack(ModContent.SPECIAL_PACK, 9),
                net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(ModContent.SPECIAL_MEGA_PACK)));
    }
}
