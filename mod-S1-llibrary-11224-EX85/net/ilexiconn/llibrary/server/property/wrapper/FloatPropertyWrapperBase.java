// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.property.wrapper;

import java.text.ParseException;
import java.text.DecimalFormat;
import net.ilexiconn.llibrary.server.property.IStringProperty;
import net.ilexiconn.llibrary.server.property.IIntProperty;
import net.ilexiconn.llibrary.server.property.IDoubleProperty;
import net.ilexiconn.llibrary.server.property.IFloatProperty;

public abstract class FloatPropertyWrapperBase<T extends IFloatProperty> implements IFloatProperty, IDoubleProperty, IIntProperty, IStringProperty
{
    protected final T delegateFor;
    protected final DecimalFormat decimalFormat;
    
    public FloatPropertyWrapperBase(final T delegateFor, final DecimalFormat decimalFormat) {
        this.delegateFor = delegateFor;
        this.decimalFormat = decimalFormat;
    }
    
    @Override
    public float getFloat() {
        return this.delegateFor.getFloat();
    }
    
    @Override
    public void setFloat(final float value) {
        this.delegateFor.setFloat(value);
    }
    
    @Override
    public boolean isValidFloat(final float value) {
        return this.delegateFor.isValidFloat(value);
    }
    
    @Override
    public double getDouble() {
        return this.getFloat();
    }
    
    @Override
    public void setDouble(final double value) {
        this.setFloat((float)value);
    }
    
    @Override
    public boolean isValidDouble(final double value) {
        return this.isValidFloat((float)value);
    }
    
    @Override
    public int getInt() {
        return Math.round(this.getFloat());
    }
    
    @Override
    public void setInt(final int value) {
        this.setFloat((float)value);
    }
    
    @Override
    public boolean isValidInt(final int value) {
        return this.isValidFloat((float)value);
    }
    
    @Override
    public String getString() {
        return this.decimalFormat.format(this.getFloat());
    }
    
    @Override
    public void setString(final String value) {
        try {
            this.setFloat(this.decimalFormat.parse(value).floatValue());
        }
        catch (final ParseException ex) {}
    }
    
    @Override
    public boolean isValidString(final String value) {
        try {
            return this.isValidFloat(this.decimalFormat.parse(value).floatValue());
        }
        catch (final ParseException e) {
            return false;
        }
    }
}
