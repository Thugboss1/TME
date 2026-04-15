// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.cluster.implementations;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import appeng.api.util.DimensionalCoord;
import appeng.me.cluster.IAECluster;
import net.minecraft.world.World;
import appeng.api.util.WorldCoord;
import appeng.me.cluster.IAEMultiBlock;
import appeng.tile.spatial.TileSpatialPylon;
import appeng.me.cluster.MBCalculator;

public class SpatialPylonCalculator extends MBCalculator
{
    private final TileSpatialPylon tqb;
    
    public SpatialPylonCalculator(final IAEMultiBlock t) {
        super(t);
        this.tqb = (TileSpatialPylon)t;
    }
    
    @Override
    public boolean checkMultiblockScale(final WorldCoord min, final WorldCoord max) {
        return (min.x == max.x && min.y == max.y && min.z != max.z) || (min.x == max.x && min.y != max.y && min.z == max.z) || (min.x != max.x && min.y == max.y && min.z == max.z);
    }
    
    @Override
    public IAECluster createCluster(final World w, final WorldCoord min, final WorldCoord max) {
        return new SpatialPylonCluster(new DimensionalCoord(w, min.x, min.y, min.z), new DimensionalCoord(w, max.x, max.y, max.z));
    }
    
    @Override
    public boolean verifyInternalStructure(final World w, final WorldCoord min, final WorldCoord max) {
        for (int x = min.x; x <= max.x; ++x) {
            for (int y = min.y; y <= max.y; ++y) {
                for (int z = min.z; z <= max.z; ++z) {
                    final IAEMultiBlock te = (IAEMultiBlock)w.func_175625_s(new BlockPos(x, y, z));
                    if (!te.isValid()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    @Override
    public void disconnect() {
        this.tqb.disconnect(true);
    }
    
    @Override
    public void updateTiles(final IAECluster cl, final World w, final WorldCoord min, final WorldCoord max) {
        final SpatialPylonCluster c = (SpatialPylonCluster)cl;
        for (int x = min.x; x <= max.x; ++x) {
            for (int y = min.y; y <= max.y; ++y) {
                for (int z = min.z; z <= max.z; ++z) {
                    final TileSpatialPylon te = (TileSpatialPylon)w.func_175625_s(new BlockPos(x, y, z));
                    te.updateStatus(c);
                    c.getLine().add(te);
                }
            }
        }
    }
    
    @Override
    public boolean isValidTile(final TileEntity te) {
        return te instanceof TileSpatialPylon;
    }
}
