// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.apiimpl;

import scala.Predef;
import scala.collection.Seq;
import net.bdew.lib.Misc$;
import scala.Predef$;
import net.bdew.gendustry.Gendustry$;
import forestry.api.genetics.IAlleleSpecies;
import net.bdew.gendustry.api.EnumMutationSetting;
import scala.collection.immutable.Map;
import net.bdew.gendustry.api.registries.IMutatronOverrides;

public final class MutatronOverridesImpl$ implements IMutatronOverrides
{
    public static final MutatronOverridesImpl$ MODULE$;
    private Map<String, EnumMutationSetting> overrides;
    
    static {
        new MutatronOverridesImpl$();
    }
    
    public Map<String, EnumMutationSetting> overrides() {
        return this.overrides;
    }
    
    public void overrides_$eq(final Map<String, EnumMutationSetting> x$1) {
        this.overrides = x$1;
    }
    
    @Override
    public void set(final IAlleleSpecies species, final EnumMutationSetting setting) {
        this.set(species.getUID(), setting);
    }
    
    @Override
    public void set(final String speciesUid, final EnumMutationSetting setting) {
        Gendustry$.MODULE$.logInfo("Registering mutatron override from %s: %s -> %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { Misc$.MODULE$.getActiveModId(), speciesUid, setting }));
        this.overrides_$eq((Map<String, EnumMutationSetting>)this.overrides().$plus(Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)speciesUid), (Object)setting)));
    }
    
    private MutatronOverridesImpl$() {
        MODULE$ = this;
        this.overrides = (Map<String, EnumMutationSetting>)Predef$.MODULE$.Map().empty();
    }
}
