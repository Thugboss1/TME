// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.apiary;

import forestry.api.core.IErrorState;
import forestry.api.core.ForestryAPI;

public final class GendustryErrorStates$
{
    public static final GendustryErrorStates$ MODULE$;
    private final GendustryErrorState Disabled;
    
    static {
        new GendustryErrorStates$();
    }
    
    public GendustryErrorState Disabled() {
        return this.Disabled;
    }
    
    public void init() {
        ForestryAPI.errorStateRegistry.registerErrorState((IErrorState)this.Disabled());
    }
    
    private GendustryErrorStates$() {
        MODULE$ = this;
        this.Disabled = new GendustryErrorState("disabled", (short)500);
    }
}
