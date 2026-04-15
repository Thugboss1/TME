// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.bookAPI.fancy;

import java.util.Iterator;
import net.minecraft.item.Item;
import com.zeitheron.hammercore.utils.InterItemStack;
import net.minecraft.item.ItemStack;
import java.util.HashMap;

public class ManualItemHelper
{
    private static HashMap<int[], Object[]> keyCache;
    
    public static Object[] getCraftingRecipeKey(final ItemStack stack) {
        if (InterItemStack.isStackNull(stack)) {
            return null;
        }
        final int[] key = { Item.func_150891_b(stack.func_77973_b()), stack.func_77960_j() };
        if (ManualItemHelper.keyCache.containsKey(key)) {
            ManualItemHelper.keyCache.get(key);
        }
        for (final ManualCategory rcl : ManualCategories.manualCategories.values()) {
            for (final ManualEntry ri : rcl.entries.values()) {
                if (ri.getPagesRaw() == null) {
                    continue;
                }
                for (int a = 0; a < ri.getPagesRaw().length; ++a) {
                    final ManualPage page = ri.getPagesRaw()[a];
                    page.getRecipe();
                    boolean anyEqual = !InterItemStack.isStackNull(page.recipeOutput) && page.recipeOutput.func_77969_a(stack);
                    if (!anyEqual) {
                        for (int i = 0; i < page.allOutputs.size(); ++i) {
                            if (!InterItemStack.isStackNull(page.allOutputs.get(i)) && page.allOutputs.get(i).func_77969_a(stack)) {
                                anyEqual = true;
                                break;
                            }
                        }
                    }
                    if (anyEqual) {
                        final Object[] c = { ri.key, a };
                        ManualItemHelper.keyCache.put(key, c);
                        return c;
                    }
                }
            }
        }
        ManualItemHelper.keyCache.put(key, null);
        return null;
    }
    
    static {
        ManualItemHelper.keyCache = new HashMap<int[], Object[]>();
    }
}
