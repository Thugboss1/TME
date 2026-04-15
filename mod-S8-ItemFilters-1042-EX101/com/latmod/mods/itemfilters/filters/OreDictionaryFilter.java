// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters.filters;

import java.util.Iterator;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;
import java.util.ArrayList;
import com.latmod.mods.itemfilters.api.StringValueFilterVariant;
import java.util.Collection;

public class OreDictionaryFilter extends StringValueFilter
{
    private int oreID;
    
    public OreDictionaryFilter() {
        this.oreID = -1;
    }
    
    public String getID() {
        return "ore";
    }
    
    @Override
    public void setValue(final String v) {
        super.setValue(v);
        this.oreID = -1;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public Collection<StringValueFilterVariant> getValueVariants() {
        final List<StringValueFilterVariant> variants = new ArrayList<StringValueFilterVariant>();
        for (final String s : OreDictionary.getOreNames()) {
            final List<ItemStack> list = (List<ItemStack>)OreDictionary.getOres(s);
            if (!list.isEmpty()) {
                final StringValueFilterVariant variant = new StringValueFilterVariant(s);
                variant.icon = list.get(0).func_77946_l();
                if (variant.icon.func_77952_i() == 32767) {
                    variant.icon.func_77964_b(0);
                }
                variants.add(variant);
            }
        }
        return variants;
    }
    
    public int getOreID() {
        if (this.oreID == -1) {
            this.oreID = OreDictionary.getOreID(this.getValue());
        }
        return this.oreID;
    }
    
    public boolean filter(final ItemStack stack) {
        if (this.getValue().isEmpty() || stack.func_190926_b()) {
            return false;
        }
        for (final int i : OreDictionary.getOreIDs(stack)) {
            if (i == this.getOreID()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void getValidItems(final List<ItemStack> list) {
        if (this.cachedItems == null) {
            this.cachedItems = new ArrayList<ItemStack>();
            if (!this.getValue().isEmpty()) {
                for (final ItemStack stack : OreDictionary.getOres(this.getValue())) {
                    if (stack.func_77960_j() == 32767) {
                        final NonNullList<ItemStack> list2 = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                        stack.func_77973_b().func_150895_a(CreativeTabs.field_78027_g, (NonNullList)list2);
                        this.cachedItems.addAll((Collection<? extends ItemStack>)list2);
                    }
                    else {
                        this.cachedItems.add(stack);
                    }
                }
            }
            this.cachedItems = FilterBase.compress(this.cachedItems);
        }
        if (!this.cachedItems.isEmpty()) {
            list.addAll(this.cachedItems);
        }
    }
}
