// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.api.recipe;

import java.util.ArrayList;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import java.util.function.Predicate;
import net.minecraft.item.ItemStack;
import java.util.List;

public class ProteinReactorEntry implements IReactorEntry
{
    public static List<IReactorEntry> PROTEIN_REACTOR_ENTRIES;
    private ItemStack stack;
    private Predicate<NBTTagCompound> nbtCheck;
    
    public ProteinReactorEntry(final ItemStack stack, @Nullable final Predicate<NBTTagCompound> nbtCheck) {
        this.stack = stack;
        this.nbtCheck = nbtCheck;
    }
    
    public ProteinReactorEntry(final ItemStack stack) {
        this(stack, null);
    }
    
    @Override
    public boolean doesStackMatch(final ItemStack stack) {
        return this.stack.func_77969_a(stack) && (this.nbtCheck == null || !stack.func_77942_o() || this.nbtCheck.test(stack.func_77978_p()));
    }
    
    @Override
    public ItemStack getStack() {
        return this.stack;
    }
    
    @Override
    public Predicate<NBTTagCompound> getNbtCheck() {
        return this.nbtCheck;
    }
    
    static {
        ProteinReactorEntry.PROTEIN_REACTOR_ENTRIES = new ArrayList<IReactorEntry>();
    }
}
