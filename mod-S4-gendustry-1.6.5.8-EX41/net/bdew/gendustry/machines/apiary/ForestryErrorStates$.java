// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.apiary;

import forestry.api.core.ForestryAPI;
import forestry.api.core.IErrorState;
import forestry.api.core.IErrorStateRegistry;

public final class ForestryErrorStates$
{
    public static final ForestryErrorStates$ MODULE$;
    private final IErrorStateRegistry errorStates;
    private final IErrorState noPower;
    private final IErrorState noRedstone;
    private final IErrorState disabledRedstone;
    
    static {
        new ForestryErrorStates$();
    }
    
    public IErrorStateRegistry errorStates() {
        return this.errorStates;
    }
    
    public IErrorState noPower() {
        return this.noPower;
    }
    
    public IErrorState noRedstone() {
        return this.noRedstone;
    }
    
    public IErrorState disabledRedstone() {
        return this.disabledRedstone;
    }
    
    private ForestryErrorStates$() {
        MODULE$ = this;
        this.errorStates = ForestryAPI.errorStateRegistry;
        this.noPower = this.errorStates().getErrorState("forestry:no_power");
        this.noRedstone = this.errorStates().getErrorState("forestry:no_redstone");
        this.disabledRedstone = this.errorStates().getErrorState("forestry:disabled_redstone");
    }
}
