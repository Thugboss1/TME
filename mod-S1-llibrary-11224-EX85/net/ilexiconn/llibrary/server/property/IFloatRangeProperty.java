// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.property;

public interface IFloatRangeProperty extends IFloatProperty
{
    default boolean isValidFloat(final float value) {
        return value >= this.getMinFloatValue() && value <= this.getMaxFloatValue();
    }
    
    float getMinFloatValue();
    
    float getMaxFloatValue();
    
    default float getFloatValueRange() {
        return this.getMaxFloatValue() - this.getMinFloatValue();
    }
    
    public static class WithState extends IFloatProperty.WithState implements IFloatRangeProperty
    {
        private final float minFloatValue;
        private final float maxFloatValue;
        
        public WithState(final float value, final float minFloatValue, final float maxFloatValue) {
            super(value);
            this.minFloatValue = minFloatValue;
            this.maxFloatValue = maxFloatValue;
        }
        
        @Override
        public float getMinFloatValue() {
            return this.minFloatValue;
        }
        
        @Override
        public float getMaxFloatValue() {
            return this.maxFloatValue;
        }
    }
}
