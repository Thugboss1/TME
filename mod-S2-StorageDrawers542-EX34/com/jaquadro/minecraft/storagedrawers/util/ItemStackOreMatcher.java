// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.util;

import com.jaquadro.minecraft.storagedrawers.StorageDrawers;
import java.util.ArrayList;
import net.minecraftforge.oredict.OreDictionary;
import java.util.Iterator;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import java.util.List;

public class ItemStackOreMatcher extends ItemStackMatcher
{
    private List<ItemStack> oreDictMatches;
    
    public ItemStackOreMatcher(@Nonnull final ItemStack stack) {
        super(stack);
        this.refreshOreDictMatches();
    }
    
    @Override
    public boolean matches(@Nonnull final ItemStack stack) {
        if (!this.stack.func_77969_a(stack)) {
            if (this.oreDictMatches == null) {
                return false;
            }
            if (this.stack.func_77973_b() == stack.func_77973_b()) {
                return false;
            }
            boolean oreMatch = false;
            for (final ItemStack oreDictMatch : this.oreDictMatches) {
                if (stack.func_77969_a(oreDictMatch)) {
                    oreMatch = true;
                    break;
                }
            }
            if (!oreMatch) {
                return false;
            }
        }
        return ItemStack.func_77970_a(this.stack, stack);
    }
    
    public void refreshOreDictMatches() {
        if (this.stack.func_190926_b()) {
            this.oreDictMatches = null;
            return;
        }
        final int[] oreIDs = OreDictionary.getOreIDs(this.stack);
        if (oreIDs.length == 0) {
            this.oreDictMatches = null;
        }
        else {
            this.oreDictMatches = new ArrayList<ItemStack>();
            for (final int id : oreIDs) {
                final String oreName = OreDictionary.getOreName(id);
                if (StorageDrawers.oreDictRegistry.isEntryValid(oreName)) {
                    final List<ItemStack> list = (List<ItemStack>)OreDictionary.getOres(oreName);
                    for (final ItemStack aList : list) {
                        if (aList.func_77952_i() == 32767) {
                            continue;
                        }
                        this.oreDictMatches.add(aList);
                    }
                }
            }
            if (this.oreDictMatches.size() == 0) {
                this.oreDictMatches = null;
            }
        }
    }
    
    public static boolean areItemsEqual(@Nonnull final ItemStack stack1, @Nonnull final ItemStack stack2) {
        return areItemsEqual(stack1, stack2, true);
    }
    
    public static boolean areItemsEqual(@Nonnull final ItemStack stack1, @Nonnull final ItemStack stack2, final boolean oreDictStrictMode) {
        if (!stack1.func_190926_b() && !stack2.func_190926_b() && !stack1.func_77969_a(stack2)) {
            if (stack1.func_77952_i() == 32767 || stack2.func_77952_i() == 32767) {
                return false;
            }
            if (stack1.func_77973_b() == stack2.func_77973_b()) {
                return false;
            }
            final int[] ids1 = OreDictionary.getOreIDs(stack1);
            final int[] ids2 = OreDictionary.getOreIDs(stack2);
            if (ids1.length == 0 || ids2.length == 0) {
                return false;
            }
            boolean oreMatch = false;
            for (final int id1 : ids1) {
                for (final int id2 : ids2) {
                    if (id1 == id2) {
                        final String name = OreDictionary.getOreName(id1);
                        if (!oreDictStrictMode || StorageDrawers.oreDictRegistry.isEntryValid(name)) {
                            oreMatch = true;
                            break;
                        }
                    }
                }
                if (oreMatch) {
                    break;
                }
            }
            if (!oreMatch) {
                return false;
            }
        }
        return ItemStack.func_77970_a(stack1, stack2);
    }
}
