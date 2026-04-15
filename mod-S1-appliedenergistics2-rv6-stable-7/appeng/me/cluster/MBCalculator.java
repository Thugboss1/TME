// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.cluster;

import net.minecraft.tileentity.TileEntity;
import appeng.api.util.AEPartLocation;
import net.minecraft.util.math.BlockPos;
import appeng.core.AELog;
import appeng.util.Platform;
import appeng.api.util.WorldCoord;
import net.minecraft.world.World;

public abstract class MBCalculator
{
    private final IAEMultiBlock target;
    
    public MBCalculator(final IAEMultiBlock t) {
        this.target = t;
    }
    
    public void calculateMultiblock(final World world, final WorldCoord loc) {
        if (Platform.isClient()) {
            return;
        }
        try {
            final WorldCoord min = loc.copy();
            final WorldCoord max = loc.copy();
            while (this.isValidTileAt(world, min.x - 1, min.y, min.z)) {
                final WorldCoord worldCoord = min;
                --worldCoord.x;
            }
            while (this.isValidTileAt(world, min.x, min.y - 1, min.z)) {
                final WorldCoord worldCoord2 = min;
                --worldCoord2.y;
            }
            while (this.isValidTileAt(world, min.x, min.y, min.z - 1)) {
                final WorldCoord worldCoord3 = min;
                --worldCoord3.z;
            }
            while (this.isValidTileAt(world, max.x + 1, max.y, max.z)) {
                final WorldCoord worldCoord4 = max;
                ++worldCoord4.x;
            }
            while (this.isValidTileAt(world, max.x, max.y + 1, max.z)) {
                final WorldCoord worldCoord5 = max;
                ++worldCoord5.y;
            }
            while (this.isValidTileAt(world, max.x, max.y, max.z + 1)) {
                final WorldCoord worldCoord6 = max;
                ++worldCoord6.z;
            }
            if (this.checkMultiblockScale(min, max) && this.verifyUnownedRegion(world, min, max)) {
                IAECluster c = this.createCluster(world, min, max);
                try {
                    if (!this.verifyInternalStructure(world, min, max)) {
                        this.disconnect();
                        return;
                    }
                }
                catch (final Exception err) {
                    this.disconnect();
                    return;
                }
                boolean updateGrid = false;
                final IAECluster cluster = this.target.getCluster();
                if (cluster == null) {
                    this.updateTiles(c, world, min, max);
                    updateGrid = true;
                }
                else {
                    c = cluster;
                }
                c.updateStatus(updateGrid);
                return;
            }
        }
        catch (final Throwable err2) {
            AELog.debug(err2);
        }
        this.disconnect();
    }
    
    private boolean isValidTileAt(final World w, final int x, final int y, final int z) {
        return this.isValidTile(w.func_175625_s(new BlockPos(x, y, z)));
    }
    
    public abstract boolean checkMultiblockScale(final WorldCoord p0, final WorldCoord p1);
    
    private boolean verifyUnownedRegion(final World w, final WorldCoord min, final WorldCoord max) {
        for (final AEPartLocation side : AEPartLocation.SIDE_LOCATIONS) {
            if (this.verifyUnownedRegionInner(w, min.x, min.y, min.z, max.x, max.y, max.z, side)) {
                return false;
            }
        }
        return true;
    }
    
    public abstract IAECluster createCluster(final World p0, final WorldCoord p1, final WorldCoord p2);
    
    public abstract boolean verifyInternalStructure(final World p0, final WorldCoord p1, final WorldCoord p2);
    
    public abstract void disconnect();
    
    public abstract void updateTiles(final IAECluster p0, final World p1, final WorldCoord p2, final WorldCoord p3);
    
    public abstract boolean isValidTile(final TileEntity p0);
    
    private boolean verifyUnownedRegionInner(final World w, int minX, int minY, int minZ, int maxX, int maxY, int maxZ, final AEPartLocation side) {
        switch (side) {
            case WEST: {
                maxX = --minX;
                break;
            }
            case EAST: {
                minX = ++maxX;
                break;
            }
            case DOWN: {
                maxY = --minY;
                break;
            }
            case NORTH: {
                minZ = ++maxZ;
                break;
            }
            case SOUTH: {
                maxZ = --minZ;
                break;
            }
            case UP: {
                minY = ++maxY;
                break;
            }
            case INTERNAL: {
                return false;
            }
        }
        for (int x = minX; x <= maxX; ++x) {
            for (int y = minY; y <= maxY; ++y) {
                for (int z = minZ; z <= maxZ; ++z) {
                    final TileEntity te = w.func_175625_s(new BlockPos(x, y, z));
                    if (this.isValidTile(te)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
