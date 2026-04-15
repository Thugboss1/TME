// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.property.wrapper;

import java.text.NumberFormat;
import net.ilexiconn.llibrary.server.property.IFloatRangeProperty;
import net.ilexiconn.llibrary.server.property.IDoubleRangeProperty;
import net.ilexiconn.llibrary.server.property.IIntRangeProperty;

public class IntRangePropertyWrapper extends IntPropertyWrapperBase<IIntRangeProperty> implements IIntRangeProperty, IDoubleRangeProperty, IFloatRangeProperty
{
    public IntRangePropertyWrapper(final int value, final int minFloatValue, final int maxFloatValue, final NumberFormat numberFormat) {
        this(new IIntRangeProperty.WithState(value, minFloatValue, maxFloatValue), numberFormat);
    }
    
    public IntRangePropertyWrapper(final IIntRangeProperty delegateFor, final NumberFormat numberFormat) {
        super(delegateFor, numberFormat);
    }
    
    @Override
    public int getMinIntValue() {
        return ((IIntRangeProperty)this.delegateFor).getMinIntValue();
    }
    
    @Override
    public int getMaxIntValue() {
        return ((IIntRangeProperty)this.delegateFor).getMaxIntValue();
    }
    
    @Override
    public double getMinDoubleValue() {
        return this.getMinIntValue();
    }
    
    @Override
    public double getMaxDoubleValue() {
        return this.getMaxIntValue();
    }
    
    @Override
    public float getMinFloatValue() {
        return (float)this.getMinIntValue();
    }
    
    @Override
    public float getMaxFloatValue() {
        return (float)this.getMaxIntValue();
    }
}
