// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.Vec3d;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.client.models.IOBJModelCallback;

public class TileEntityRelayHV extends TileEntityConnectorHV implements IOBJModelCallback<IBlockState>
{
    @Override
    public Vec3d getConnectionOffset(final ImmersiveNetHandler.Connection con) {
        final EnumFacing side = this.facing.func_176734_d();
        final double conRadius = con.cableType.getRenderDiameter() / 2.0;
        return new Vec3d(0.5 + side.func_82601_c() * (0.375 - conRadius), 0.5 + side.func_96559_d() * (0.375 - conRadius), 0.5 + side.func_82599_e() * (0.375 - conRadius));
    }
    
    @Override
    protected boolean isRelay() {
        return true;
    }
    
    @Override
    public boolean shouldRenderGroup(final IBlockState object, final String group) {
        return MinecraftForgeClient.getRenderLayer() == BlockRenderLayer.TRANSLUCENT;
    }
}
