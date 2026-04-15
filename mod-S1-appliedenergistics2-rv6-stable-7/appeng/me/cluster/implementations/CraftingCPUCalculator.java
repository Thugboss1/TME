// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.cluster.implementations;

import net.minecraft.tileentity.TileEntity;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridNode;
import java.util.Iterator;
import appeng.api.networking.events.MENetworkEvent;
import appeng.api.networking.events.MENetworkCraftingCpuChange;
import appeng.api.util.AEPartLocation;
import appeng.api.networking.IGridHost;
import net.minecraft.util.math.BlockPos;
import appeng.me.cluster.IAECluster;
import net.minecraft.world.World;
import appeng.api.util.WorldCoord;
import appeng.me.cluster.IAEMultiBlock;
import appeng.tile.crafting.TileCraftingTile;
import appeng.me.cluster.MBCalculator;

public class CraftingCPUCalculator extends MBCalculator
{
    private final TileCraftingTile tqb;
    
    public CraftingCPUCalculator(final IAEMultiBlock t) {
        super(t);
        this.tqb = (TileCraftingTile)t;
    }
    
    @Override
    public boolean checkMultiblockScale(final WorldCoord min, final WorldCoord max) {
        return max.x - min.x <= 16 && max.y - min.y <= 16 && max.z - min.z <= 16;
    }
    
    @Override
    public IAECluster createCluster(final World w, final WorldCoord min, final WorldCoord max) {
        return new CraftingCPUCluster(min, max);
    }
    
    @Override
    public boolean verifyInternalStructure(final World w, final WorldCoord min, final WorldCoord max) {
        boolean storage = false;
        for (int x = min.x; x <= max.x; ++x) {
            for (int y = min.y; y <= max.y; ++y) {
                for (int z = min.z; z <= max.z; ++z) {
                    final IAEMultiBlock te = (IAEMultiBlock)w.func_175625_s(new BlockPos(x, y, z));
                    if (!te.isValid()) {
                        return false;
                    }
                    if (!storage && te instanceof TileCraftingTile) {
                        storage = (((TileCraftingTile)te).getStorageBytes() > 0);
                    }
                }
            }
        }
        return storage;
    }
    
    @Override
    public void disconnect() {
        this.tqb.disconnect(true);
    }
    
    @Override
    public void updateTiles(final IAECluster cl, final World w, final WorldCoord min, final WorldCoord max) {
        final CraftingCPUCluster c = (CraftingCPUCluster)cl;
        for (int x = min.x; x <= max.x; ++x) {
            for (int y = min.y; y <= max.y; ++y) {
                for (int z = min.z; z <= max.z; ++z) {
                    final TileCraftingTile te = (TileCraftingTile)w.func_175625_s(new BlockPos(x, y, z));
                    te.updateStatus(c);
                    c.addTile(te);
                }
            }
        }
        c.done();
        final Iterator<IGridHost> i = c.getTiles();
        while (i.hasNext()) {
            final IGridHost gh = i.next();
            final IGridNode n = gh.getGridNode(AEPartLocation.INTERNAL);
            if (n != null) {
                final IGrid g = n.getGrid();
                if (g != null) {
                    g.postEvent(new MENetworkCraftingCpuChange(n));
                    return;
                }
                continue;
            }
        }
    }
    
    @Override
    public boolean isValidTile(final TileEntity te) {
        return te instanceof TileCraftingTile;
    }
}
