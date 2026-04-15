// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.match.item;

public class ItemMatchParams
{
    public boolean useNBT;
    public boolean useOredict;
    public boolean useDamage;
    public boolean useCount;
    public boolean useMod;
    
    public ItemMatchParams() {
        this.useNBT = false;
        this.useOredict = false;
        this.useDamage = false;
        this.useCount = false;
        this.useMod = false;
    }
    
    public ItemMatchParams setUseNBT(final boolean nbt) {
        this.useNBT = nbt;
        return this;
    }
    
    public ItemMatchParams setUseOredict(final boolean od) {
        this.useOredict = od;
        return this;
    }
    
    public ItemMatchParams setUseDamage(final boolean dmg) {
        this.useDamage = dmg;
        return this;
    }
    
    public ItemMatchParams setUseCount(final boolean ctn) {
        this.useCount = ctn;
        return this;
    }
    
    public ItemMatchParams setUseMod(final boolean mod) {
        this.useMod = mod;
        return this;
    }
}
