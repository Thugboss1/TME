// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters.filters;

import java.util.Iterator;
import java.util.Collection;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import java.util.ArrayList;
import com.latmod.mods.itemfilters.api.StringValueFilterVariant;
import java.util.List;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraft.creativetab.CreativeTabs;
import java.lang.reflect.Field;

public class CreativeTabFilter extends StringValueFilter
{
    private static Field labelField;
    private CreativeTabs tab;
    
    public CreativeTabFilter() {
        this.tab = null;
    }
    
    public static String getTabID(final CreativeTabs tab) {
        if (CreativeTabFilter.labelField == null) {
            (CreativeTabFilter.labelField = ReflectionHelper.findField((Class)CreativeTabs.class, new String[] { "field_78034_o" })).setAccessible(true);
        }
        try {
            return CreativeTabFilter.labelField.get(tab).toString();
        }
        catch (final Exception ex) {
            return "";
        }
    }
    
    public String getID() {
        return "creative_tab";
    }
    
    @Override
    public void setValue(final String v) {
        super.setValue(v);
        this.tab = null;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<StringValueFilterVariant> getValueVariants() {
        final List<StringValueFilterVariant> variants = new ArrayList<StringValueFilterVariant>();
        for (final CreativeTabs t : CreativeTabs.field_78032_a) {
            if (t != CreativeTabs.field_78027_g) {
                if (t != CreativeTabs.field_78036_m) {
                    final StringValueFilterVariant variant = new StringValueFilterVariant(getTabID(t));
                    variant.title = I18n.func_135052_a(t.func_78024_c(), new Object[0]);
                    variant.icon = t.func_151244_d();
                    variants.add(variant);
                }
            }
        }
        return variants;
    }
    
    public CreativeTabs getTab() {
        if (this.tab == null) {
            for (final CreativeTabs t : CreativeTabs.field_78032_a) {
                if (this.getValue().equals(getTabID(t))) {
                    return this.tab = t;
                }
            }
            if (this.tab == null) {
                this.tab = CreativeTabs.field_78026_f;
            }
        }
        return this.tab;
    }
    
    public boolean filter(final ItemStack stack) {
        if (this.getValue().isEmpty()) {
            return false;
        }
        for (final CreativeTabs t : stack.func_77973_b().getCreativeTabs()) {
            if (t == this.getTab()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void getValidItems(final List<ItemStack> list) {
        if (this.cachedItems == null) {
            final NonNullList<ItemStack> allItems = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            for (final Item item : Item.field_150901_e) {
                try {
                    item.func_150895_a(this.getTab(), (NonNullList)allItems);
                }
                catch (final Throwable t) {}
            }
            this.cachedItems = FilterBase.compress((Collection<ItemStack>)allItems);
        }
        if (!this.cachedItems.isEmpty()) {
            list.addAll(this.cachedItems);
        }
    }
}
