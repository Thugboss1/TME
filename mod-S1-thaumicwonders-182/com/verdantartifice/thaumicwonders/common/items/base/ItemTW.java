// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.items.base;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import com.verdantartifice.thaumicwonders.ThaumicWonders;
import net.minecraft.item.Item;

public class ItemTW extends Item implements IVariantItem
{
    protected final String baseName;
    protected String[] variants;
    protected int[] variantsMeta;
    
    public ItemTW(final String name) {
        this(name, new String[0]);
    }
    
    public ItemTW(final String name, final String... variants) {
        this.setRegistryName("thaumicwonders", name);
        this.func_77655_b("thaumicwonders." + this.getRegistryName().func_110623_a());
        this.func_77637_a(ThaumicWonders.CREATIVE_TAB);
        this.baseName = name;
        this.func_77627_a(variants.length > 1);
        this.variants = ((variants.length == 0) ? new String[] { name } : variants);
        this.variantsMeta = new int[this.variants.length];
        for (int index = 0; index < this.variants.length; ++index) {
            this.variantsMeta[index] = index;
        }
    }
    
    public String func_77667_c(final ItemStack stack) {
        if (this.func_77614_k() && stack.func_77960_j() < this.variants.length && this.variants[stack.func_77960_j()] != this.baseName) {
            return String.format(super.func_77658_a() + ".%s", this.variants[stack.func_77960_j()]);
        }
        return super.func_77667_c(stack);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (tab == ThaumicWonders.CREATIVE_TAB || tab == CreativeTabs.field_78027_g) {
            if (!this.func_77614_k()) {
                super.func_150895_a(tab, (NonNullList)items);
            }
            else {
                for (final int meta : this.variantsMeta) {
                    items.add((Object)new ItemStack((Item)this, 1, meta));
                }
            }
        }
    }
    
    public Item getItem() {
        return this;
    }
    
    public String[] getVariantNames() {
        return this.variants;
    }
    
    public int[] getVariantMeta() {
        return this.variantsMeta;
    }
    
    public ModelResourceLocation getCustomModelResourceLocation(final String variant) {
        if (this.baseName.equals(variant)) {
            return new ModelResourceLocation("thaumicwonders:" + this.baseName);
        }
        return new ModelResourceLocation("thaumicwonders:" + this.baseName, variant);
    }
}
