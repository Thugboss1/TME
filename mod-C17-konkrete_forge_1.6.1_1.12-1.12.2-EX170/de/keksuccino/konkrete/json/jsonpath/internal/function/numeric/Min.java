// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.function.numeric;

public class Min extends AbstractAggregation
{
    private Double min;
    
    public Min() {
        this.min = Double.MAX_VALUE;
    }
    
    @Override
    protected void next(final Number value) {
        if (this.min > value.doubleValue()) {
            this.min = value.doubleValue();
        }
    }
    
    @Override
    protected Number getValue() {
        return this.min;
    }
}
