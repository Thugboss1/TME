// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.property;

public interface IBooleanProperty
{
    boolean getBoolean();
    
    void setBoolean(final boolean p0);
    
    boolean isValidBoolean(final boolean p0);
    
    default boolean trySetBoolean(final boolean value) {
        if (this.isValidBoolean(value)) {
            this.setBoolean(value);
            return true;
        }
        return false;
    }
    
    public static class WithState implements IBooleanProperty
    {
        private boolean value;
        
        public WithState(final boolean value) {
            this.value = value;
        }
        
        @Override
        public boolean getBoolean() {
            return this.value;
        }
        
        @Override
        public void setBoolean(final boolean value) {
            this.value = value;
        }
        
        @Override
        public boolean isValidBoolean(final boolean value) {
            return true;
        }
    }
}
