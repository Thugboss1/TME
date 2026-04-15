// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.property.wrapper;

import java.text.DecimalFormat;
import net.ilexiconn.llibrary.server.property.IIntRangeProperty;
import net.ilexiconn.llibrary.server.property.IDoubleRangeProperty;
import net.ilexiconn.llibrary.server.property.IFloatRangeProperty;

public class FloatRangePropertyWrapper extends FloatPropertyWrapperBase<IFloatRangeProperty> implements IFloatRangeProperty, IDoubleRangeProperty, IIntRangeProperty
{
    public FloatRangePropertyWrapper(final float value, final float minFloatValue, final float maxFloatValue, final DecimalFormat decimalFormat) {
        this(new IFloatRangeProperty.WithState(value, minFloatValue, maxFloatValue), decimalFormat);
    }
    
    public FloatRangePropertyWrapper(final IFloatRangeProperty delegateFor, final DecimalFormat decimalFormat) {
        super(delegateFor, decimalFormat);
    }
    
    @Override
    public float getMinFloatValue() {
        return ((IFloatRangeProperty)this.delegateFor).getMinFloatValue();
    }
    
    @Override
    public float getMaxFloatValue() {
        return ((IFloatRangeProperty)this.delegateFor).getMaxFloatValue();
    }
    
    @Override
    public double getMinDoubleValue() {
        return this.getMinFloatValue();
    }
    
    @Override
    public double getMaxDoubleValue() {
        return this.getMaxFloatValue();
    }
    
    @Override
    public int getMinIntValue() {
        return (int)Math.ceil(this.getMinFloatValue());
    }
    
    @Override
    public int getMaxIntValue() {
        return (int)Math.floor(this.getMaxFloatValue());
    }
}
