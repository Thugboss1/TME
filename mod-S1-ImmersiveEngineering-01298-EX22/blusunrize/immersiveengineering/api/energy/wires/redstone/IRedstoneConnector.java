// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.energy.wires.redstone;

import net.minecraft.world.World;
import blusunrize.immersiveengineering.api.energy.wires.IImmersiveConnectable;

public interface IRedstoneConnector extends IImmersiveConnectable
{
    void setNetwork(final RedstoneWireNetwork p0);
    
    RedstoneWireNetwork getNetwork();
    
    void onChange();
    
    World getConnectorWorld();
    
    void updateInput(final byte[] p0);
}
