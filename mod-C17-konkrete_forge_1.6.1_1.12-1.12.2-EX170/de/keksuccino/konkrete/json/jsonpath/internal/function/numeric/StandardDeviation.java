// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.function.numeric;

public class StandardDeviation extends AbstractAggregation
{
    private Double sumSq;
    private Double sum;
    private Double count;
    
    public StandardDeviation() {
        this.sumSq = 0.0;
        this.sum = 0.0;
        this.count = 0.0;
    }
    
    @Override
    protected void next(final Number value) {
        this.sum += value.doubleValue();
        this.sumSq += value.doubleValue() * value.doubleValue();
        final Double count = this.count;
        ++this.count;
    }
    
    @Override
    protected Number getValue() {
        return Math.sqrt(this.sumSq / this.count - this.sum * this.sum / this.count / this.count);
    }
}
