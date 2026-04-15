// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.match.fluid;

public class FluidMatchParams
{
    public boolean useNBT;
    public boolean useFluiddict;
    public boolean useCount;
    public boolean useMod;
    
    public FluidMatchParams() {
        this.useNBT = false;
        this.useFluiddict = false;
        this.useCount = false;
        this.useMod = false;
    }
    
    public FluidMatchParams setUseNBT(final boolean nbt) {
        this.useNBT = nbt;
        return this;
    }
    
    public FluidMatchParams setUseFluiddict(final boolean od) {
        this.useFluiddict = od;
        return this;
    }
    
    public FluidMatchParams setUseCount(final boolean ctn) {
        this.useCount = ctn;
        return this;
    }
    
    public FluidMatchParams setUseMod(final boolean mod) {
        this.useMod = mod;
        return this;
    }
}
