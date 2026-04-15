// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.api.registries;

import net.bdew.gendustry.api.EnumMutationSetting;
import forestry.api.genetics.IAlleleSpecies;

public interface IMutatronOverrides
{
    void set(final IAlleleSpecies p0, final EnumMutationSetting p1);
    
    void set(final String p0, final EnumMutationSetting p1);
}
