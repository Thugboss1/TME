// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.property.wrapper;

import java.text.ParseException;
import java.text.NumberFormat;
import net.ilexiconn.llibrary.server.property.IStringProperty;
import net.ilexiconn.llibrary.server.property.IFloatProperty;
import net.ilexiconn.llibrary.server.property.IDoubleProperty;
import net.ilexiconn.llibrary.server.property.IIntProperty;

public abstract class IntPropertyWrapperBase<T extends IIntProperty> implements IIntProperty, IDoubleProperty, IFloatProperty, IStringProperty
{
    protected final T delegateFor;
    protected final NumberFormat numberFormat;
    
    public IntPropertyWrapperBase(final T delegateFor, final NumberFormat numberFormat) {
        this.delegateFor = delegateFor;
        this.numberFormat = numberFormat;
    }
    
    @Override
    public int getInt() {
        return this.delegateFor.getInt();
    }
    
    @Override
    public void setInt(final int value) {
        this.delegateFor.setInt(value);
    }
    
    @Override
    public boolean isValidInt(final int value) {
        return this.delegateFor.isValidInt(value);
    }
    
    @Override
    public double getDouble() {
        return this.getInt();
    }
    
    @Override
    public void setDouble(final double value) {
        this.setInt((int)Math.round(value));
    }
    
    @Override
    public boolean isValidDouble(final double value) {
        return this.isValidInt((int)Math.round(value));
    }
    
    @Override
    public float getFloat() {
        return (float)this.getInt();
    }
    
    @Override
    public void setFloat(final float value) {
        this.setInt(Math.round(value));
    }
    
    @Override
    public boolean isValidFloat(final float value) {
        return this.isValidInt(Math.round(value));
    }
    
    @Override
    public String getString() {
        return this.numberFormat.format(this.getInt());
    }
    
    @Override
    public void setString(final String value) {
        try {
            this.setInt(this.numberFormat.parse(value).intValue());
        }
        catch (final ParseException ex) {}
    }
    
    @Override
    public boolean isValidString(final String value) {
        try {
            return this.isValidInt(this.numberFormat.parse(value).intValue());
        }
        catch (final ParseException e) {
            return false;
        }
    }
}
