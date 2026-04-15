// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.lib;

import java.util.HashMap;
import net.minecraft.block.Block;
import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.util.ResourceLocation;
import java.util.Iterator;
import java.util.List;
import com.brandon3055.draconicevolution.DEConfig;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import java.util.Map;

public class OreDoublingRegistry
{
    public static Map<String, ItemStack> oreRecipes;
    public static Map<ItemStack, ItemStack> stackToStackRecipes;
    
    public static void init() {
        for (final String oreName : OreDictionary.getOreNames()) {
            Label_0297: {
                if (oreName.startsWith("ore")) {
                    if (!DEConfig.oreBlacklist.contains(oreName)) {
                        String ingot = oreName.replace("ore", "ingot");
                        if (!OreDictionary.doesOreNameExist(ingot) || OreDictionary.getOres(ingot).isEmpty() || OreDictionary.getOres(oreName).isEmpty()) {
                            ingot = oreName.replace("ore", "gem");
                            if (!OreDictionary.doesOreNameExist(ingot) || OreDictionary.getOres(ingot).isEmpty()) {
                                break Label_0297;
                            }
                            if (OreDictionary.getOres(oreName).isEmpty()) {
                                break Label_0297;
                            }
                        }
                        final List<ItemStack> ingots = (List<ItemStack>)OreDictionary.getOres(ingot);
                        final int oreId = OreDictionary.getOreID(oreName);
                        ItemStack stack = ItemStack.field_190927_a;
                        for (final ItemStack candidate : ingots) {
                            boolean invalid = false;
                            for (final int id : OreDictionary.getOreIDs(candidate)) {
                                if (id == oreId) {
                                    invalid = true;
                                    break;
                                }
                            }
                            if (invalid) {
                                continue;
                            }
                            stack = candidate;
                            final ResourceLocation registryName = candidate.func_77973_b().getRegistryName();
                            if (registryName != null && registryName.func_110624_b().equals(DEConfig.oreDoublingOutputPriority)) {
                                break;
                            }
                        }
                        if (!stack.func_190926_b()) {
                            stack = stack.func_77946_l();
                            stack.func_190920_e(2);
                            registerOreResult(oreName, stack);
                        }
                    }
                }
            }
        }
        registerDEOverrides();
    }
    
    public static void registerOreResult(final String ore, final ItemStack result) {
        OreDoublingRegistry.oreRecipes.put(ore, result);
    }
    
    public static void registerResult(final ItemStack input, final ItemStack result) {
        OreDoublingRegistry.stackToStackRecipes.put(input, result);
    }
    
    public static ItemStack getSmeltingResult(ItemStack stack) {
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (stack.func_190916_E() != 1) {
            stack = stack.func_77946_l();
            stack.func_190920_e(1);
        }
        if (OreDoublingRegistry.stackToStackRecipes.containsKey(stack)) {
            return OreDoublingRegistry.stackToStackRecipes.get(stack);
        }
        final int[] oreIDs;
        final int[] ids = oreIDs = OreDictionary.getOreIDs(stack);
        for (final int id : oreIDs) {
            final String sid = OreDictionary.getOreName(id);
            if (OreDoublingRegistry.oreRecipes.containsKey(sid)) {
                return OreDoublingRegistry.oreRecipes.getOrDefault(sid, ItemStack.field_190927_a);
            }
        }
        return FurnaceRecipes.func_77602_a().func_151395_a(stack);
    }
    
    private static void registerDEOverrides() {
        registerOreResult("sand", new ItemStack(Blocks.field_150359_w, 2));
        registerOreResult("cobblestone", new ItemStack(Blocks.field_150348_b, 2));
        registerOreResult("netherrack", new ItemStack(Items.field_151130_bT, 2));
        registerOreResult("cobblestone", new ItemStack(Blocks.field_150348_b, 2));
        registerResult(new ItemStack(Items.field_151119_aD), new ItemStack(Items.field_151118_aC, 2));
        registerResult(new ItemStack((Block)Blocks.field_150434_aF), new ItemStack(Items.field_151100_aR, 2, 2));
    }
    
    static {
        OreDoublingRegistry.oreRecipes = new HashMap<String, ItemStack>();
        OreDoublingRegistry.stackToStackRecipes = new HashMap<ItemStack, ItemStack>();
    }
}
