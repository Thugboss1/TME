// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.function.numeric;

public class Max extends AbstractAggregation
{
    private Double max;
    
    public Max() {
        this.max = Double.MIN_VALUE;
    }
    
    @Override
    protected void next(final Number value) {
        if (this.max < value.doubleValue()) {
            this.max = value.doubleValue();
        }
    }
    
    @Override
    protected Number getValue() {
        return this.max;
    }
}
