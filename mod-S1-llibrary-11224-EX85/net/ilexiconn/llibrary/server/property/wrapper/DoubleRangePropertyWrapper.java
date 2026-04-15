// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.property.wrapper;

import java.text.DecimalFormat;
import net.ilexiconn.llibrary.server.property.IIntRangeProperty;
import net.ilexiconn.llibrary.server.property.IFloatRangeProperty;
import net.ilexiconn.llibrary.server.property.IDoubleRangeProperty;

public class DoubleRangePropertyWrapper extends DoublePropertyWrapperBase<IDoubleRangeProperty> implements IDoubleRangeProperty, IFloatRangeProperty, IIntRangeProperty
{
    public DoubleRangePropertyWrapper(final double value, final double minDoubleValue, final double maxDoubleValue, final DecimalFormat decimalFormat) {
        super(new IDoubleRangeProperty.WithState(value, minDoubleValue, maxDoubleValue), decimalFormat);
    }
    
    public DoubleRangePropertyWrapper(final IDoubleRangeProperty delegateFor, final DecimalFormat decimalFormat) {
        super(delegateFor, decimalFormat);
    }
    
    @Override
    public double getMinDoubleValue() {
        return ((IDoubleRangeProperty)this.delegateFor).getMinDoubleValue();
    }
    
    @Override
    public double getMaxDoubleValue() {
        return ((IDoubleRangeProperty)this.delegateFor).getMaxDoubleValue();
    }
    
    @Override
    public float getMinFloatValue() {
        return (float)this.getMinDoubleValue();
    }
    
    @Override
    public float getMaxFloatValue() {
        return (float)this.getMaxDoubleValue();
    }
    
    @Override
    public int getMinIntValue() {
        return (int)Math.ceil(this.getMinDoubleValue());
    }
    
    @Override
    public int getMaxIntValue() {
        return (int)Math.floor(this.getMaxDoubleValue());
    }
}
