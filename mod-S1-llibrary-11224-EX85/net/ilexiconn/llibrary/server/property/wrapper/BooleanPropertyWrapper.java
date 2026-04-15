// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.property.wrapper;

import java.util.HashSet;
import java.util.Set;
import net.ilexiconn.llibrary.server.property.IStringSelectionProperty;
import net.ilexiconn.llibrary.server.property.IBooleanProperty;

public class BooleanPropertyWrapper implements IBooleanProperty, IStringSelectionProperty
{
    private final IBooleanProperty delegateFor;
    private final String trueName;
    private final String falseName;
    
    public BooleanPropertyWrapper(final boolean value, final String trueName, final String falseName) {
        this(new IBooleanProperty.WithState(value), trueName, falseName);
    }
    
    public BooleanPropertyWrapper(final IBooleanProperty delegateFor, final String trueName, final String falseName) {
        this.delegateFor = delegateFor;
        this.trueName = trueName;
        this.falseName = falseName;
    }
    
    @Override
    public boolean getBoolean() {
        return this.delegateFor.getBoolean();
    }
    
    @Override
    public void setBoolean(final boolean value) {
        this.delegateFor.setBoolean(value);
    }
    
    @Override
    public boolean isValidBoolean(final boolean value) {
        return true;
    }
    
    @Override
    public String getString() {
        return this.getBoolean() ? this.trueName : this.falseName;
    }
    
    @Override
    public void setString(final String value) {
        if (value.equals(this.trueName)) {
            this.setBoolean(true);
        }
        else if (value.equals(this.falseName)) {
            this.setBoolean(false);
        }
    }
    
    @Override
    public boolean isValidString(final String value) {
        if (value.equals(this.trueName)) {
            return this.isValidBoolean(true);
        }
        if (value.equals(this.falseName)) {
            return this.isValidBoolean(false);
        }
        return this.isValidBoolean(Boolean.parseBoolean(value));
    }
    
    @Override
    public Set<String> getValidStringValues() {
        final Set<String> result = new HashSet<String>();
        if (this.isValidBoolean(true)) {
            result.add(this.trueName);
        }
        if (this.isValidBoolean(false)) {
            result.add(this.falseName);
        }
        return result;
    }
}
