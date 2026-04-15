// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.function.numeric;

public class Sum extends AbstractAggregation
{
    private Double summation;
    
    public Sum() {
        this.summation = 0.0;
    }
    
    @Override
    protected void next(final Number value) {
        this.summation += value.doubleValue();
    }
    
    @Override
    protected Number getValue() {
        return this.summation;
    }
}
