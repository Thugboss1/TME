// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import blusunrize.immersiveengineering.api.energy.wires.WireType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.Vec3d;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;

public class TileEntityConnectorMV extends TileEntityConnectorLV
{
    @Override
    protected boolean canTakeMV() {
        return true;
    }
    
    @Override
    protected boolean canTakeLV() {
        return false;
    }
    
    @Override
    public Vec3d getConnectionOffset(final ImmersiveNetHandler.Connection con) {
        final EnumFacing side = this.facing.func_176734_d();
        final double conRadius = con.cableType.getRenderDiameter() / 2.0;
        return new Vec3d(0.5 + side.func_82601_c() * (0.0625 - conRadius), 0.5 + side.func_96559_d() * (0.0625 - conRadius), 0.5 + side.func_82599_e() * (0.0625 - conRadius));
    }
    
    @Override
    int getRenderRadiusIncrease() {
        return WireType.ELECTRUM.getMaxLength();
    }
    
    @Override
    public int getMaxInput() {
        return TileEntityConnectorMV.connectorInputValues[1];
    }
    
    @Override
    public int getMaxOutput() {
        return TileEntityConnectorMV.connectorInputValues[1];
    }
}
