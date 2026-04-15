// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.property;

public interface IIntRangeProperty extends IIntProperty
{
    default boolean isValidInt(final int value) {
        return value >= this.getMinIntValue() && value <= this.getMaxIntValue();
    }
    
    int getMinIntValue();
    
    int getMaxIntValue();
    
    default int getIntValueRange() {
        return this.getMaxIntValue() - this.getMinIntValue();
    }
    
    public static class WithState extends IIntProperty.WithState implements IIntRangeProperty
    {
        private final int minIntValue;
        private final int maxIntValue;
        
        public WithState(final int value, final int minIntValue, final int maxIntValue) {
            super(value);
            this.minIntValue = minIntValue;
            this.maxIntValue = maxIntValue;
        }
        
        @Override
        public int getMinIntValue() {
            return this.minIntValue;
        }
        
        @Override
        public int getMaxIntValue() {
            return this.maxIntValue;
        }
    }
}
