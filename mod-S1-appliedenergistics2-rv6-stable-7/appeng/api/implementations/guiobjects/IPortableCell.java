// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.implementations.guiobjects;

import appeng.api.networking.energy.IEnergySource;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.IMEMonitor;
import appeng.api.storage.ITerminalHost;

public interface IPortableCell extends ITerminalHost, IMEMonitor<IAEItemStack>, IEnergySource, IGuiItemObject
{
}
