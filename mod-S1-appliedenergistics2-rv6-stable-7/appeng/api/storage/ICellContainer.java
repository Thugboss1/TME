// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.storage;

import appeng.api.networking.security.IActionHost;

public interface ICellContainer extends IActionHost, ICellProvider, ISaveProvider
{
    void blinkCell(final int p0);
}
