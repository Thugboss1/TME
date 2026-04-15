// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.implementations.parts;

import net.minecraft.util.EnumFacing;
import java.util.EnumSet;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.util.AECableType;
import appeng.api.util.AEColor;
import appeng.api.parts.BusSupport;
import appeng.api.networking.IGridHost;
import appeng.api.parts.IPart;

public interface IPartCable extends IPart, IGridHost
{
    BusSupport supportsBuses();
    
    AEColor getCableColor();
    
    AECableType getCableConnectionType();
    
    boolean changeColor(final AEColor p0, final EntityPlayer p1);
    
    void setValidSides(final EnumSet<EnumFacing> p0);
    
    boolean isConnected(final EnumFacing p0);
}
