// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.config;

import com.jaquadro.minecraft.chameleon.util.ItemResourceLocation;
import javax.annotation.Nonnull;
import java.util.Iterator;
import net.minecraft.block.Block;
import net.minecraftforge.fml.common.Loader;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import com.jaquadro.minecraft.storagedrawers.StorageDrawers;
import java.util.ArrayList;
import java.util.List;

public class CompTierRegistry
{
    private List<Record> records;
    private List<String> pendingRules;
    private boolean initialized;
    
    public CompTierRegistry() {
        this.records = new ArrayList<Record>();
        this.pendingRules = new ArrayList<String>();
    }
    
    public void initialize() {
        this.initialized = true;
        if (StorageDrawers.config.cache.registerExtraCompRules) {
            this.register(new ItemStack(Blocks.field_150435_aG), new ItemStack(Items.field_151119_aD), 4);
            this.register(new ItemStack(Blocks.field_150433_aE), new ItemStack(Items.field_151126_ay), 4);
            this.register(new ItemStack(Blocks.field_150426_aN), new ItemStack(Items.field_151114_aO), 4);
            this.register(new ItemStack(Blocks.field_150336_V), new ItemStack(Items.field_151118_aC), 4);
            this.register(new ItemStack(Blocks.field_150385_bj), new ItemStack(Items.field_151130_bT), 4);
            this.register(new ItemStack(Blocks.field_189878_dg), new ItemStack(Items.field_151075_bm), 9);
            this.register(new ItemStack(Blocks.field_150371_ca), new ItemStack(Items.field_151128_bU), 4);
            this.register(new ItemStack(Blocks.field_150440_ba), new ItemStack(Items.field_151127_ba), 9);
            if (!Loader.isModLoaded("ExtraUtilities")) {
                this.register(new ItemStack(Blocks.field_150322_A), new ItemStack((Block)Blocks.field_150354_m), 4);
                this.register(new ItemStack(Blocks.field_180395_cM), new ItemStack((Block)Blocks.field_150354_m, 1, 1), 4);
            }
        }
        if (StorageDrawers.config.cache.compRules != null) {
            for (final String rule : StorageDrawers.config.cache.compRules) {
                this.register(rule);
            }
        }
        for (final String rule2 : this.pendingRules) {
            this.register(rule2);
        }
        this.pendingRules = null;
    }
    
    public boolean register(@Nonnull final ItemStack upper, @Nonnull final ItemStack lower, final int convRate) {
        if (upper.func_190926_b() || lower.func_190926_b()) {
            return false;
        }
        this.unregisterUpperTarget(upper);
        this.unregisterLowerTarget(lower);
        final Record r = new Record(upper.func_77946_l(), lower.func_77946_l(), convRate);
        r.upper.func_190920_e(1);
        r.lower.func_190920_e(1);
        this.records.add(r);
        return true;
    }
    
    public boolean register(final String rule) {
        if (!this.initialized) {
            this.pendingRules.add(rule);
            return true;
        }
        final String[] parts = rule.split("\\s*,\\s*");
        if (parts.length != 3) {
            return false;
        }
        final ItemResourceLocation upperResource = new ItemResourceLocation(parts[0]);
        ItemStack upperItem = upperResource.getItemStack();
        final ItemResourceLocation lowerResource = new ItemResourceLocation(parts[1]);
        ItemStack lowerItem = lowerResource.getItemStack();
        if (upperItem.func_190926_b() || lowerItem.func_190926_b()) {
            return false;
        }
        if (upperItem.func_77960_j() == 32767) {
            upperItem = new ItemStack(upperItem.func_77973_b(), 1, 0);
        }
        if (lowerItem.func_77960_j() == 32767) {
            lowerItem = new ItemStack(lowerItem.func_77973_b(), 1, 0);
        }
        try {
            final int conv = Integer.parseInt(parts[2]);
            return this.register(upperItem, lowerItem, conv);
        }
        catch (final NumberFormatException e) {
            return false;
        }
    }
    
    public boolean unregisterUpperTarget(@Nonnull final ItemStack stack) {
        for (final Record r : this.records) {
            if (ItemStack.func_77989_b(stack, r.upper)) {
                this.records.remove(r);
                return true;
            }
        }
        return false;
    }
    
    public boolean unregisterLowerTarget(@Nonnull final ItemStack stack) {
        for (final Record r : this.records) {
            if (ItemStack.func_77989_b(stack, r.lower)) {
                this.records.remove(r);
                return true;
            }
        }
        return false;
    }
    
    public Record findHigherTier(@Nonnull final ItemStack stack) {
        if (stack.func_190926_b()) {
            return null;
        }
        for (final Record r : this.records) {
            if (stack.func_77969_a(r.lower) && ItemStack.func_77970_a(stack, r.lower)) {
                return r;
            }
        }
        return null;
    }
    
    public Record findLowerTier(@Nonnull final ItemStack stack) {
        if (stack.func_190926_b()) {
            return null;
        }
        for (final Record r : this.records) {
            if (stack.func_77969_a(r.upper) && ItemStack.func_77970_a(stack, r.upper)) {
                return r;
            }
        }
        return null;
    }
    
    public class Record
    {
        @Nonnull
        public final ItemStack upper;
        @Nonnull
        public final ItemStack lower;
        public final int convRate;
        
        public Record(@Nonnull final ItemStack upper, final ItemStack lower, final int convRate) {
            this.upper = upper;
            this.lower = lower;
            this.convRate = convRate;
        }
    }
}
