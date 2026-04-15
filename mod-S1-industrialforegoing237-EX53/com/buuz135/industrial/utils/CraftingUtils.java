// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils;

import java.util.HashSet;
import net.minecraft.util.NonNullList;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.Loader;
import com.buuz135.industrial.proxy.BlockRegistry;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.item.crafting.IRecipe;
import java.util.Iterator;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import java.util.Map;
import net.minecraft.world.World;
import java.util.HashMap;
import net.minecraft.item.ItemStack;
import java.util.Set;

public class CraftingUtils
{
    public static Set<ItemStack[]> missingRecipes;
    private static HashMap<ItemStack, ItemStack> crushedRecipes;
    private static HashMap<ItemStack, ItemStack> cachedRecipes;
    
    public static ItemStack findOutput(final int size, final ItemStack input, final World world) {
        final ItemStack cachedStack = input.func_77946_l();
        cachedStack.func_190920_e(size * size);
        for (final Map.Entry<ItemStack, ItemStack> entry : CraftingUtils.cachedRecipes.entrySet()) {
            if (entry.getKey().func_77969_a(cachedStack) && entry.getKey().func_190916_E() == cachedStack.func_190916_E()) {
                return entry.getValue().func_77946_l();
            }
        }
        final InventoryCrafting inventoryCrafting = new InventoryCrafting((Container)new Container() {
            public boolean func_75145_c(final EntityPlayer playerIn) {
                return false;
            }
        }, size, size);
        for (int i = 0; i < size * size; ++i) {
            inventoryCrafting.func_70299_a(i, input.func_77946_l());
        }
        final ItemStack output = CraftingManager.func_82787_a(inventoryCrafting, world);
        CraftingUtils.cachedRecipes.put(cachedStack, output.func_77946_l());
        return output.func_77946_l();
    }
    
    public static InventoryCrafting genCraftingInventory(final World world, final ItemStack... inputs) {
        final InventoryCrafting inventoryCrafting = new InventoryCrafting((Container)new Container() {
            public boolean func_75145_c(final EntityPlayer playerIn) {
                return false;
            }
        }, 3, 3);
        for (int i = 0; i < 9; ++i) {
            inventoryCrafting.func_70299_a(i, inputs[i]);
        }
        return inventoryCrafting;
    }
    
    public static IRecipe findRecipe(final World world, final ItemStack... inputs) {
        for (final ItemStack[] missingRecipe : CraftingUtils.missingRecipes) {
            if (doesStackArrayEquals(missingRecipe, inputs)) {
                return null;
            }
        }
        final IRecipe recipe = CraftingManager.func_192413_b(genCraftingInventory(world, inputs), world);
        if (recipe == null) {
            CraftingUtils.missingRecipes.add(inputs);
        }
        return recipe;
    }
    
    public static boolean doesStackArrayEquals(final ItemStack[] original, final ItemStack[] compare) {
        if (original.length != compare.length) {
            return false;
        }
        for (int i = 0; i < original.length; ++i) {
            if (!original[i].func_190926_b() || !compare[i].func_190926_b()) {
                if (!original[i].func_77969_a(compare[i])) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public static ItemStack getCrushOutput(final ItemStack stack) {
        for (final Map.Entry<ItemStack, ItemStack> entry : CraftingUtils.crushedRecipes.entrySet()) {
            if (entry.getKey().func_77969_a(stack)) {
                return entry.getValue();
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public static void generateCrushedRecipes() {
        CraftingUtils.crushedRecipes.put(new ItemStack(Blocks.field_150347_e), new ItemStack(Blocks.field_150351_n));
        CraftingUtils.crushedRecipes.put(new ItemStack(Blocks.field_150351_n), new ItemStack((Block)Blocks.field_150354_m));
        ItemStack latest = new ItemStack((Block)Blocks.field_150354_m);
        if (BlockRegistry.materialStoneWorkFactoryBlock.produceExNihiloDust() && Loader.isModLoaded("exnihilocreatio")) {
            final Block dust = (Block)Block.field_149771_c.func_82594_a((Object)new ResourceLocation("exnihilocreatio:block_dust"));
            CraftingUtils.crushedRecipes.put(new ItemStack((Block)Blocks.field_150354_m), latest = new ItemStack(dust));
        }
        if (BlockRegistry.materialStoneWorkFactoryBlock.produceSilicon()) {
            final NonNullList<ItemStack> items = (NonNullList<ItemStack>)OreDictionary.getOres("itemSilicon");
            if (items.size() > 0) {
                CraftingUtils.crushedRecipes.put(latest, (ItemStack)items.get(0));
            }
        }
    }
    
    static {
        CraftingUtils.missingRecipes = new HashSet<ItemStack[]>();
        CraftingUtils.crushedRecipes = new HashMap<ItemStack, ItemStack>();
        CraftingUtils.cachedRecipes = new HashMap<ItemStack, ItemStack>();
    }
}
