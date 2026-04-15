// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.items.covers;

import forestry.api.core.IErrorLogicSource;

public final class ErrorSensorNoError$ implements ErrorSensor
{
    public static final ErrorSensorNoError$ MODULE$;
    
    static {
        new ErrorSensorNoError$();
    }
    
    @Override
    public String id() {
        return "noError";
    }
    
    @Override
    public boolean isActive(final IErrorLogicSource te) {
        return !te.getErrorLogic().hasErrors();
    }
    
    @Override
    public String getUnLocalizedName() {
        return "gendustry.cover.error.none";
    }
    
    private ErrorSensorNoError$() {
        MODULE$ = this;
    }
}
