// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters.filters;

import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;
import java.util.ArrayList;
import net.minecraft.item.Item;
import java.util.HashSet;
import com.latmod.mods.itemfilters.api.StringValueFilterVariant;
import java.util.Collection;

public class ModFilter extends StringValueFilter
{
    public String getID() {
        return "mod";
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public Collection<StringValueFilterVariant> getValueVariants() {
        final HashSet<String> modIDs = new HashSet<String>();
        for (final Item item : Item.field_150901_e) {
            modIDs.add(item.getRegistryName().func_110624_b());
        }
        final Collection<StringValueFilterVariant> variants = new ArrayList<StringValueFilterVariant>();
        for (final String id : modIDs) {
            final ModContainer container = Loader.instance().getIndexedModList().get(id);
            final StringValueFilterVariant variant = new StringValueFilterVariant(container.getModId());
            variant.title = container.getName();
            variants.add(variant);
        }
        return variants;
    }
    
    public boolean filter(final ItemStack stack) {
        return !this.getValue().isEmpty() && stack.func_77973_b().getRegistryName().func_110624_b().equals(this.getValue());
    }
}
