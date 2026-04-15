// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.property;

public interface IIntProperty
{
    int getInt();
    
    void setInt(final int p0);
    
    boolean isValidInt(final int p0);
    
    default boolean trySetInt(final int value) {
        if (this.isValidInt(value)) {
            this.setInt(value);
            return true;
        }
        return false;
    }
    
    public static class WithState implements IIntProperty
    {
        private int value;
        
        public WithState(final int value) {
            this.value = value;
        }
        
        @Override
        public int getInt() {
            return this.value;
        }
        
        @Override
        public void setInt(final int value) {
            this.value = value;
        }
        
        @Override
        public boolean isValidInt(final int value) {
            return true;
        }
    }
}
