// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.api.registries;

public interface IRegistriesApi
{
    IFluidSourceRegistry getMutagenRegistry();
    
    IFluidSourceRegistry getLiquidDnaRegistry();
    
    IFluidSourceRegistry getProteinRegistry();
    
    IMutatronOverrides getMutatronOverrides();
}
