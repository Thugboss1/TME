// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.matrix;

import mekanism.common.multiblock.SynchronizedData;
import java.util.Iterator;
import java.util.Collection;
import mekanism.common.util.StackUtils;
import mekanism.common.multiblock.MultiblockCache;
import net.minecraft.item.ItemStack;
import java.util.List;
import mekanism.common.Mekanism;
import mekanism.common.multiblock.MultiblockManager;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.tile.TileEntityInductionProvider;
import mekanism.common.tile.TileEntityInductionCell;
import net.minecraft.world.IBlockAccess;
import mekanism.api.Coord4D;
import net.minecraft.block.state.IBlockState;
import mekanism.common.MekanismBlocks;
import net.minecraft.util.math.BlockPos;
import mekanism.common.tile.TileEntityMultiblock;
import mekanism.common.tile.TileEntityInductionCasing;
import mekanism.common.multiblock.UpdateProtocol;

public class MatrixUpdateProtocol extends UpdateProtocol<SynchronizedMatrixData>
{
    public MatrixUpdateProtocol(final TileEntityInductionCasing tileEntity) {
        super(tileEntity);
    }
    
    @Override
    protected boolean isValidFrame(final int x, final int y, final int z) {
        final IBlockState state = this.pointer.func_145831_w().func_180495_p(new BlockPos(x, y, z));
        return state.func_177230_c() == MekanismBlocks.BasicBlock2 && state.func_177230_c().func_176201_c(state) == 1;
    }
    
    public boolean isValidInnerNode(final int x, final int y, final int z) {
        if (super.isValidInnerNode(x, y, z)) {
            return true;
        }
        final TileEntity tile = new Coord4D(x, y, z, this.pointer.func_145831_w().field_73011_w.getDimension()).getTileEntity((IBlockAccess)this.pointer.func_145831_w());
        return tile instanceof TileEntityInductionCell || tile instanceof TileEntityInductionProvider;
    }
    
    @Override
    protected MatrixCache getNewCache() {
        return new MatrixCache();
    }
    
    @Override
    protected SynchronizedMatrixData getNewStructure() {
        return new SynchronizedMatrixData();
    }
    
    @Override
    protected MultiblockManager<SynchronizedMatrixData> getManager() {
        return Mekanism.matrixManager;
    }
    
    @Override
    protected void mergeCaches(final List<ItemStack> rejectedItems, final MultiblockCache<SynchronizedMatrixData> cache, final MultiblockCache<SynchronizedMatrixData> merge) {
        final MatrixCache matrixCache = (MatrixCache)cache;
        final MatrixCache mergeCache = (MatrixCache)merge;
        final List<ItemStack> rejects = StackUtils.getMergeRejects(matrixCache.inventory, mergeCache.inventory);
        if (!rejects.isEmpty()) {
            rejectedItems.addAll(rejects);
        }
        StackUtils.merge(matrixCache.inventory, mergeCache.inventory);
    }
    
    @Override
    protected void onStructureDestroyed(final SynchronizedMatrixData structure) {
        structure.tick(this.pointer.func_145831_w());
        super.onStructureDestroyed(structure);
    }
    
    @Override
    protected boolean canForm(final SynchronizedMatrixData structure) {
        for (final Coord4D coord : this.innerNodes) {
            final TileEntity tile = coord.getTileEntity((IBlockAccess)this.pointer.func_145831_w());
            if (tile instanceof TileEntityInductionCell) {
                structure.addCell(coord, (TileEntityInductionCell)tile);
            }
            else {
                if (!(tile instanceof TileEntityInductionProvider)) {
                    continue;
                }
                structure.addProvider(coord, (TileEntityInductionProvider)tile);
            }
        }
        return true;
    }
}
