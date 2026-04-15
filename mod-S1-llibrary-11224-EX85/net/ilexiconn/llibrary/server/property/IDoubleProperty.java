// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.property;

public interface IDoubleProperty
{
    double getDouble();
    
    void setDouble(final double p0);
    
    boolean isValidDouble(final double p0);
    
    default boolean trySetDouble(final double value) {
        if (this.isValidDouble(value)) {
            this.setDouble(value);
            return true;
        }
        return false;
    }
    
    public static class WithState implements IDoubleProperty
    {
        private double value;
        
        public WithState(final double value) {
            this.value = value;
        }
        
        @Override
        public double getDouble() {
            return this.value;
        }
        
        @Override
        public void setDouble(final double value) {
            this.value = value;
        }
        
        @Override
        public boolean isValidDouble(final double value) {
            return true;
        }
    }
}
