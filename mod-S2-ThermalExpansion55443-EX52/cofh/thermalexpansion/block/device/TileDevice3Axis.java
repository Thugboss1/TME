// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.device;

import net.minecraftforge.fml.relauncher.Side;

public abstract class TileDevice3Axis extends TileDeviceBase
{
    public boolean allowYAxisFacing() {
        return true;
    }
    
    @Override
    public boolean setFacing(final int side, final boolean alternate) {
        if (side < 0 || side > 5) {
            return false;
        }
        this.facing = (byte)side;
        this.sideCache[this.facing] = 0;
        this.sideCache[this.facing ^ 0x1] = 1;
        this.markChunkDirty();
        this.sendTilePacket(Side.CLIENT);
        return true;
    }
}
