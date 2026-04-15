// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters.api;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Collections;
import java.util.Collection;

public interface IStringValueFilter extends IItemFilter
{
    void setValue(final String p0);
    
    String getValue();
    
    @SideOnly(Side.CLIENT)
    default Collection<StringValueFilterVariant> getValueVariants() {
        return (Collection<StringValueFilterVariant>)Collections.emptyList();
    }
}
