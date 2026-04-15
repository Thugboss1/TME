// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.property.wrapper;

import java.text.DecimalFormat;
import net.ilexiconn.llibrary.server.property.IDoubleProperty;

public class DoublePropertyWrapper extends DoublePropertyWrapperBase<IDoubleProperty>
{
    public DoublePropertyWrapper(final double value, final DecimalFormat decimalFormat) {
        this(new IDoubleProperty.WithState(value), decimalFormat);
    }
    
    public DoublePropertyWrapper(final IDoubleProperty delegateFor, final DecimalFormat decimalFormat) {
        super(delegateFor, decimalFormat);
    }
}
