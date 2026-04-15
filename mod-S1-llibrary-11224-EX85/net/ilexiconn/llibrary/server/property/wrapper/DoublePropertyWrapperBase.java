// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.property.wrapper;

import java.text.ParseException;
import java.text.DecimalFormat;
import net.ilexiconn.llibrary.server.property.IStringProperty;
import net.ilexiconn.llibrary.server.property.IIntProperty;
import net.ilexiconn.llibrary.server.property.IFloatProperty;
import net.ilexiconn.llibrary.server.property.IDoubleProperty;

public abstract class DoublePropertyWrapperBase<T extends IDoubleProperty> implements IDoubleProperty, IFloatProperty, IIntProperty, IStringProperty
{
    protected final T delegateFor;
    protected final DecimalFormat decimalFormat;
    
    public DoublePropertyWrapperBase(final T delegateFor, final DecimalFormat decimalFormat) {
        this.delegateFor = delegateFor;
        this.decimalFormat = decimalFormat;
    }
    
    @Override
    public double getDouble() {
        return this.delegateFor.getDouble();
    }
    
    @Override
    public void setDouble(final double value) {
        this.delegateFor.setDouble(value);
    }
    
    @Override
    public boolean isValidDouble(final double value) {
        return this.delegateFor.isValidDouble(value);
    }
    
    @Override
    public float getFloat() {
        return (float)this.getDouble();
    }
    
    @Override
    public void setFloat(final float value) {
        this.setDouble(value);
    }
    
    @Override
    public boolean isValidFloat(final float value) {
        return this.isValidDouble(value);
    }
    
    @Override
    public int getInt() {
        return (int)Math.round(this.getDouble());
    }
    
    @Override
    public void setInt(final int value) {
        this.setDouble(value);
    }
    
    @Override
    public boolean isValidInt(final int value) {
        return this.isValidDouble(value);
    }
    
    @Override
    public String getString() {
        return this.decimalFormat.format(this.getDouble());
    }
    
    @Override
    public void setString(final String value) {
        try {
            this.setDouble(this.decimalFormat.parse(value).doubleValue());
        }
        catch (final ParseException ex) {}
    }
    
    @Override
    public boolean isValidString(final String value) {
        try {
            return this.isValidDouble(this.decimalFormat.parse(value).doubleValue());
        }
        catch (final ParseException e) {
            return false;
        }
    }
}
