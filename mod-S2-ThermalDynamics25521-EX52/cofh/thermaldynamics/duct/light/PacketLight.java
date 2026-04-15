// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.light;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import cofh.thermaldynamics.duct.tiles.DuctToken;
import cofh.thermaldynamics.duct.tiles.IDuctHolder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import cofh.thermaldynamics.multiblock.IGridTile;
import com.google.common.collect.Iterables;
import java.io.ByteArrayInputStream;
import cofh.core.network.PacketBase;

public class PacketLight extends PacketBase
{
    public ByteArrayInputStream stream;
    
    public PacketLight() {
    }
    
    public PacketLight(final boolean lit, final GridLight grid) {
        this.addBool(lit);
        this.addVarInt(grid.idleSet.size() + grid.nodeSet.size());
        for (final IGridTile iGridTile : Iterables.concat((Iterable)grid.nodeSet, (Iterable)grid.idleSet)) {
            this.addVarInt(iGridTile.x());
            this.addVarInt(iGridTile.y());
            this.addVarInt(iGridTile.z());
        }
    }
    
    public void handlePacket(final EntityPlayer player, final boolean isServer) {
        final boolean lit = this.getBool();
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
                    final DuctUnitLight lamp = ((IDuctHolder)tile).getDuct(DuctToken.LIGHT);
                    if (lamp != null) {
                        lamp.lit = lit;
                        lamp.checkLight();
                    }
                }
            }
        }
    }
}
