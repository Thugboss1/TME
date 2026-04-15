// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.apiimpl;

import net.bdew.gendustry.fluids.LiquidDNASources$;
import net.bdew.gendustry.fluids.ProteinSources$;
import net.bdew.gendustry.fluids.FluidSourceRegistry;
import net.bdew.gendustry.fluids.MutagenSources$;
import net.bdew.gendustry.api.registries.IFluidSourceRegistry;
import net.bdew.gendustry.api.registries.IMutatronOverrides;
import net.bdew.gendustry.api.registries.IRegistriesApi;

public final class RegistriesApiImpl$ implements IRegistriesApi
{
    public static final RegistriesApiImpl$ MODULE$;
    private final FluidSourceWrapper getMutagenRegistry;
    private final FluidSourceWrapper getProteinRegistry;
    private final FluidSourceWrapper getLiquidDnaRegistry;
    
    static {
        new RegistriesApiImpl$();
    }
    
    @Override
    public FluidSourceWrapper getMutagenRegistry() {
        return this.getMutagenRegistry;
    }
    
    @Override
    public FluidSourceWrapper getProteinRegistry() {
        return this.getProteinRegistry;
    }
    
    @Override
    public FluidSourceWrapper getLiquidDnaRegistry() {
        return this.getLiquidDnaRegistry;
    }
    
    @Override
    public MutatronOverridesImpl$ getMutatronOverrides() {
        return MutatronOverridesImpl$.MODULE$;
    }
    
    public void mergeToMainRegistry() {
        this.getMutagenRegistry().doMerge();
        this.getProteinRegistry().doMerge();
        this.getLiquidDnaRegistry().doMerge();
    }
    
    private RegistriesApiImpl$() {
        MODULE$ = this;
        this.getMutagenRegistry = new FluidSourceWrapper("Mutagen", MutagenSources$.MODULE$);
        this.getProteinRegistry = new FluidSourceWrapper("Protein", ProteinSources$.MODULE$);
        this.getLiquidDnaRegistry = new FluidSourceWrapper("LiquidDNA", LiquidDNASources$.MODULE$);
    }
}
