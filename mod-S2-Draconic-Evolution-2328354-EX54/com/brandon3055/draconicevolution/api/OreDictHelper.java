// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.api;

import javax.annotation.Nonnull;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.fml.common.Loader;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;

public class OreDictHelper
{
    public static boolean areStacksEqual(final Object oreStack, final ItemStack compare) {
        if (oreStack instanceof String) {
            if (!OreDictionary.doesOreNameExist((String)oreStack)) {
                return false;
            }
            final int[] oreIDs;
            final int[] ids = oreIDs = OreDictionary.getOreIDs(compare);
            for (final int id : oreIDs) {
                if (OreDictionary.getOreName(id).equals(oreStack)) {
                    return true;
                }
            }
        }
        else {
            if (oreStack instanceof ItemStack) {
                return OreDictionary.itemMatches(compare, (ItemStack)oreStack, false);
            }
            if (oreStack instanceof Item) {
                return areStacksEqual(new ItemStack((Item)oreStack), compare);
            }
            if (oreStack instanceof Block) {
                return areStacksEqual(new ItemStack((Block)oreStack), compare);
            }
        }
        return false;
    }
    
    @Nonnull
    public static ItemStack findFirstOreMatch(final String oreName) {
        if (!OreDictionary.doesOreNameExist(oreName)) {
            return ItemStack.field_190927_a;
        }
        final List<ItemStack> stacks = (List<ItemStack>)OreDictionary.getOres(oreName);
        if (stacks.size() == 0) {
            return ItemStack.field_190927_a;
        }
        if (stacks.size() == 1) {
            return stacks.get(0);
        }
        if (Loader.isModLoaded("ThermalFoundation")) {
            for (final ItemStack stack : stacks) {
                if (stack.func_77973_b() instanceof ItemBlock) {
                    final ResourceLocation name = (ResourceLocation)Block.field_149771_c.func_177774_c((Object)((ItemBlock)stack.func_77973_b()).func_179223_d());
                    if (name.func_110624_b().equals("ThermalFoundation")) {
                        return stack;
                    }
                    continue;
                }
                else {
                    final ResourceLocation name = (ResourceLocation)Item.field_150901_e.func_177774_c((Object)stack.func_77973_b());
                    if (name != null && name.func_110624_b().equals("ThermalFoundation")) {
                        return stack;
                    }
                    continue;
                }
            }
        }
        return stacks.get(0);
    }
    
    @Nonnull
    public static ItemStack resolveObject(final Object object) {
        if (object instanceof String) {
            return findFirstOreMatch((String)object);
        }
        if (object instanceof ItemStack) {
            return (ItemStack)object;
        }
        if (object instanceof Item) {
            return new ItemStack((Item)object);
        }
        if (object instanceof Block) {
            return new ItemStack((Block)object);
        }
        return ItemStack.field_190927_a;
    }
}
