// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.fluid;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraftforge.fluids.FluidStack;
import cofh.core.util.helpers.BlockHelper;
import cofh.thermaldynamics.duct.tiles.DuctToken;
import cofh.thermaldynamics.duct.tiles.IDuctHolder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import com.google.common.collect.Iterables;
import java.io.ByteArrayInputStream;
import cofh.core.network.PacketBase;

public class PacketFluid extends PacketBase
{
    public ByteArrayInputStream stream;
    
    public PacketFluid() {
    }
    
    public PacketFluid(final GridFluid grid, final int size) {
        this.addFluidStack(grid.getRenderFluid());
        this.addVarInt(size);
        for (final Object block : Iterables.concat((Iterable)grid.nodeSet, (Iterable)grid.idleSet)) {
            final DuctUnitFluid duct = (DuctUnitFluid)block;
            if (!duct.getDuctType().opaque) {
                this.addVarInt(duct.x());
                this.addVarInt(duct.y());
                this.addVarInt(duct.z());
            }
        }
    }
    
    public void handlePacket(final EntityPlayer player, final boolean isServer) {
        final FluidStack fluid = this.getFluidStack();
        final int n = this.getVarInt();
        final World world = player.field_70170_p;
        for (int i = 0; i < n; ++i) {
            final int x = this.getVarInt();
            final int y = this.getVarInt();
            final int z = this.getVarInt();
            final BlockPos pos = new BlockPos(x, y, z);
            if (world.func_175667_e(pos)) {
                final TileEntity tile = world.func_175625_s(pos);
                if (tile instanceof IDuctHolder) {
                    final DuctUnitFluid duct = ((IDuctHolder)tile).getDuct(DuctToken.FLUID);
                    if (duct != null) {
                        duct.myRenderFluid = fluid;
                        duct.updateLighting();
                        BlockHelper.callBlockUpdate(world, new BlockPos(x, y, z));
                    }
                }
            }
        }
    }
}
