// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.implementations.parts;

import appeng.api.networking.IGridHost;
import appeng.api.parts.IPart;

public interface IPartMonitor extends IPart, IGridHost
{
    boolean isPowered();
}
