// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.items.covers;

import forestry.api.core.IErrorLogicSource;

public final class ErrorSensorAnyError$ implements ErrorSensor
{
    public static final ErrorSensorAnyError$ MODULE$;
    
    static {
        new ErrorSensorAnyError$();
    }
    
    @Override
    public String id() {
        return "anyError";
    }
    
    @Override
    public boolean isActive(final IErrorLogicSource te) {
        return te.getErrorLogic().hasErrors();
    }
    
    @Override
    public String getUnLocalizedName() {
        return "gendustry.cover.error.any";
    }
    
    private ErrorSensorAnyError$() {
        MODULE$ = this;
    }
}
