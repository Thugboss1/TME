// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.item;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import io.github.phantamanta44.libnine.LibNine;

public class L9ItemSubs extends L9Item
{
    private final int variantCount;
    
    public L9ItemSubs(final String name, final int variantCount) {
        super(name);
        this.func_77627_a(true);
        this.variantCount = variantCount;
    }
    
    @Override
    protected void initModel() {
        for (int i = 0; i < this.variantCount; ++i) {
            LibNine.PROXY.getRegistrar().queueItemModelReg(this, i, this.getModelName(i));
        }
    }
    
    protected String getModelName(final int variant) {
        return this.getInternalName();
    }
    
    public int getVariantCount() {
        return this.variantCount;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < this.variantCount; ++i) {
                items.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    public int func_77647_b(final int damage) {
        return damage;
    }
    
    public String func_77667_c(final ItemStack stack) {
        return super.func_77667_c(stack) + stack.func_77960_j();
    }
}
