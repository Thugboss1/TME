// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.cluster.implementations;

import net.minecraft.block.Block;
import net.minecraft.tileentity.TileEntity;
import appeng.api.definitions.IBlocks;
import appeng.api.definitions.IBlockDefinition;
import net.minecraft.world.IBlockAccess;
import appeng.api.AEApi;
import net.minecraft.util.math.BlockPos;
import appeng.me.cluster.IAECluster;
import net.minecraft.world.World;
import appeng.api.util.WorldCoord;
import appeng.me.cluster.IAEMultiBlock;
import appeng.tile.qnb.TileQuantumBridge;
import appeng.me.cluster.MBCalculator;

public class QuantumCalculator extends MBCalculator
{
    private final TileQuantumBridge tqb;
    
    public QuantumCalculator(final IAEMultiBlock t) {
        super(t);
        this.tqb = (TileQuantumBridge)t;
    }
    
    @Override
    public boolean checkMultiblockScale(final WorldCoord min, final WorldCoord max) {
        if ((max.x - min.x + 1) * (max.y - min.y + 1) * (max.z - min.z + 1) == 9) {
            final int ones = ((max.x - min.x == 0) + (max.y - min.y == 0) + (max.z - min.z == 0)) ? 1 : 0;
            final int threes = ((max.x - min.x == 2) + (max.y - min.y == 2) + (max.z - min.z == 2)) ? 1 : 0;
            return ones == 1 && threes == 2;
        }
        return false;
    }
    
    @Override
    public IAECluster createCluster(final World w, final WorldCoord min, final WorldCoord max) {
        return new QuantumCluster(min, max);
    }
    
    @Override
    public boolean verifyInternalStructure(final World w, final WorldCoord min, final WorldCoord max) {
        byte num = 0;
        for (int x = min.x; x <= max.x; ++x) {
            for (int y = min.y; y <= max.y; ++y) {
                for (int z = min.z; z <= max.z; ++z) {
                    final BlockPos p = new BlockPos(x, y, z);
                    final IAEMultiBlock te = (IAEMultiBlock)w.func_175625_s(p);
                    if (!te.isValid()) {
                        return false;
                    }
                    ++num;
                    final IBlocks blocks = AEApi.instance().definitions().blocks();
                    if (num == 5) {
                        if (!this.isBlockAtLocation((IBlockAccess)w, p, blocks.quantumLink())) {
                            return false;
                        }
                    }
                    else if (!this.isBlockAtLocation((IBlockAccess)w, p, blocks.quantumRing())) {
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
        byte num = 0;
        byte ringNum = 0;
        final QuantumCluster c = (QuantumCluster)cl;
        for (int x = min.x; x <= max.x; ++x) {
            for (int y = min.y; y <= max.y; ++y) {
                for (int z = min.z; z <= max.z; ++z) {
                    final TileQuantumBridge te = (TileQuantumBridge)w.func_175625_s(new BlockPos(x, y, z));
                    ++num;
                    byte flags;
                    if (num == 5) {
                        flags = num;
                        c.setCenter(te);
                    }
                    else {
                        if (num == 1 || num == 3 || num == 7 || num == 9) {
                            flags = (byte)(this.tqb.getCorner() | num);
                        }
                        else {
                            flags = num;
                        }
                        c.getRing()[ringNum] = te;
                        ++ringNum;
                    }
                    te.updateStatus(c, flags, true);
                }
            }
        }
    }
    
    @Override
    public boolean isValidTile(final TileEntity te) {
        return te instanceof TileQuantumBridge;
    }
    
    private boolean isBlockAtLocation(final IBlockAccess w, final BlockPos pos, final IBlockDefinition def) {
        return def.maybeBlock().map(block -> block == w.func_180495_p(pos).func_177230_c()).orElse(false);
    }
}
