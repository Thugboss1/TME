// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.property;

public interface IDoubleRangeProperty extends IDoubleProperty
{
    default boolean isValidDouble(final double value) {
        return value >= this.getMinDoubleValue() && value <= this.getMaxDoubleValue();
    }
    
    double getMinDoubleValue();
    
    double getMaxDoubleValue();
    
    default double getDoubleValueRange() {
        return this.getMaxDoubleValue() - this.getMinDoubleValue();
    }
    
    public static class WithState extends IDoubleProperty.WithState implements IDoubleRangeProperty
    {
        private final double minDoubleValue;
        private final double maxDoubleValue;
        
        public WithState(final double value, final double minDoubleValue, final double maxDoubleValue) {
            super(value);
            this.minDoubleValue = minDoubleValue;
            this.maxDoubleValue = maxDoubleValue;
        }
        
        @Override
        public double getMinDoubleValue() {
            return this.minDoubleValue;
        }
        
        @Override
        public double getMaxDoubleValue() {
            return this.maxDoubleValue;
        }
    }
}
