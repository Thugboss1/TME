// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.math.functions;

public abstract class ExpressionFunction
{
    public final String functionName;
    
    public ExpressionFunction(final String funcName) {
        this.functionName = funcName;
    }
    
    public boolean accepts(final String functionName, final double x) {
        return this.functionName.equalsIgnoreCase(functionName);
    }
    
    public double apply(final String functionName, final double x) {
        return this.apply(x);
    }
    
    @Deprecated
    public double apply(final double x) {
        return x;
    }
}
