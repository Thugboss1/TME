// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.property;

import java.util.Set;

public interface IStringSelectionProperty extends IStringProperty
{
    default boolean isValidString(final String value) {
        final Set<String> validStringValues = this.getValidStringValues();
        return validStringValues == null || validStringValues.contains(value);
    }
    
    Set<String> getValidStringValues();
    
    public static class WithState extends IStringProperty.WithState implements IStringSelectionProperty
    {
        private final Set<String> validValues;
        
        public WithState(final String value) {
            this(value, null);
        }
        
        public WithState(final String value, final Set<String> validValues) {
            super(value);
            this.validValues = validValues;
        }
        
        @Override
        public Set<String> getValidStringValues() {
            return this.validValues;
        }
    }
}
