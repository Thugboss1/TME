// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.property;

public interface IFloatProperty
{
    float getFloat();
    
    void setFloat(final float p0);
    
    boolean isValidFloat(final float p0);
    
    default boolean trySetFloat(final float value) {
        if (this.isValidFloat(value)) {
            this.setFloat(value);
            return true;
        }
        return false;
    }
    
    public static class WithState implements IFloatProperty
    {
        private float value;
        
        public WithState(final float value) {
            this.value = value;
        }
        
        @Override
        public float getFloat() {
            return this.value;
        }
        
        @Override
        public void setFloat(final float value) {
            this.value = value;
        }
        
        @Override
        public boolean isValidFloat(final float value) {
            return true;
        }
    }
}
