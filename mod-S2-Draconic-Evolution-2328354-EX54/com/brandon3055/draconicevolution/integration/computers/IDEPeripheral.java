// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.integration.computers;

public interface IDEPeripheral
{
    String getPeripheralName();
    
    String[] getMethodNames();
    
    Object[] callMethod(final String p0, final ArgHelper p1);
}
