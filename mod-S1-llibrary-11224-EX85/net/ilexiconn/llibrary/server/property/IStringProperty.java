// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.property;

public interface IStringProperty
{
    String getString();
    
    void setString(final String p0);
    
    boolean isValidString(final String p0);
    
    default boolean trySetString(final String value) {
        if (this.isValidString(value)) {
            this.setString(value);
            return true;
        }
        return false;
    }
    
    public static class WithState implements IStringProperty
    {
        private String value;
        
        public WithState(final String value) {
            this.value = value;
        }
        
        @Override
        public String getString() {
            return this.value;
        }
        
        @Override
        public void setString(final String value) {
            this.value = value;
        }
        
        @Override
        public boolean isValidString(final String value) {
            return true;
        }
    }
}
