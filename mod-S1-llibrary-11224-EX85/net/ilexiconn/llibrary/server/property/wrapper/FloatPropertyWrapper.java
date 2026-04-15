// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.property.wrapper;

import java.text.DecimalFormat;
import net.ilexiconn.llibrary.server.property.IFloatProperty;

public class FloatPropertyWrapper extends FloatPropertyWrapperBase<IFloatProperty>
{
    public FloatPropertyWrapper(final float value, final DecimalFormat decimalFormat) {
        this(new IFloatProperty.WithState(value), decimalFormat);
    }
    
    public FloatPropertyWrapper(final IFloatProperty delegateFor, final DecimalFormat decimalFormat) {
        super(delegateFor, decimalFormat);
    }
}
