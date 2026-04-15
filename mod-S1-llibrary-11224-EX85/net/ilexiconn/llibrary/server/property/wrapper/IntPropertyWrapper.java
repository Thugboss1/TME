// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.property.wrapper;

import java.text.NumberFormat;
import net.ilexiconn.llibrary.server.property.IIntProperty;

public class IntPropertyWrapper extends IntPropertyWrapperBase<IIntProperty>
{
    public IntPropertyWrapper(final int value, final NumberFormat numberFormat) {
        this(new IIntProperty.WithState(value), numberFormat);
    }
    
    public IntPropertyWrapper(final IIntProperty delegateFor, final NumberFormat numberFormat) {
        super(delegateFor, numberFormat);
    }
}
