// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.function.numeric;

public class Average extends AbstractAggregation
{
    private Double summation;
    private Double count;
    
    public Average() {
        this.summation = 0.0;
        this.count = 0.0;
    }
    
    @Override
    protected void next(final Number value) {
        final Double count = this.count;
        ++this.count;
        this.summation += value.doubleValue();
    }
    
    @Override
    protected Number getValue() {
        if (this.count != 0.0) {
            return this.summation / this.count;
        }
        return 0.0;
    }
}
