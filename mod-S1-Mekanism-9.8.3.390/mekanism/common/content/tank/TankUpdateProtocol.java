// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.tank;

import mekanism.common.multiblock.SynchronizedData;
import java.util.Iterator;
import net.minecraft.world.IBlockAccess;
import mekanism.common.tile.TileEntityDynamicValve;
import mekanism.api.Coord4D;
import net.minecraftforge.fluids.FluidStack;
import java.util.Collection;
import mekanism.common.util.StackUtils;
import mekanism.common.multiblock.MultiblockCache;
import net.minecraft.item.ItemStack;
import java.util.List;
import mekanism.common.Mekanism;
import mekanism.common.multiblock.MultiblockManager;
import net.minecraft.block.state.IBlockState;
import mekanism.common.block.states.BlockStateBasic;
import net.minecraft.block.properties.IProperty;
import mekanism.common.block.BlockBasic;
import mekanism.common.MekanismBlocks;
import net.minecraft.util.math.BlockPos;
import mekanism.common.tile.TileEntityMultiblock;
import mekanism.common.tile.TileEntityDynamicTank;
import mekanism.common.multiblock.UpdateProtocol;

public class TankUpdateProtocol extends UpdateProtocol<SynchronizedTankData>
{
    public static final int FLUID_PER_TANK = 64000;
    
    public TankUpdateProtocol(final TileEntityDynamicTank tileEntity) {
        super(tileEntity);
    }
    
    @Override
    protected boolean isValidFrame(final int x, final int y, final int z) {
        final IBlockState state = this.pointer.func_145831_w().func_180495_p(new BlockPos(x, y, z));
        return state.func_177230_c() == MekanismBlocks.BasicBlock && state.func_177229_b((IProperty)((BlockBasic)state.func_177230_c()).getTypeProperty()) == BlockStateBasic.BasicBlockType.DYNAMIC_TANK;
    }
    
    @Override
    protected TankCache getNewCache() {
        return new TankCache();
    }
    
    @Override
    protected SynchronizedTankData getNewStructure() {
        return new SynchronizedTankData();
    }
    
    @Override
    protected MultiblockManager<SynchronizedTankData> getManager() {
        return Mekanism.tankManager;
    }
    
    @Override
    protected void mergeCaches(final List<ItemStack> rejectedItems, final MultiblockCache<SynchronizedTankData> cache, final MultiblockCache<SynchronizedTankData> merge) {
        final TankCache tankCache = (TankCache)cache;
        final TankCache mergeCache = (TankCache)merge;
        if (tankCache.fluid == null) {
            tankCache.fluid = mergeCache.fluid;
        }
        else if (mergeCache.fluid != null && tankCache.fluid.isFluidEqual(mergeCache.fluid)) {
            final FluidStack fluid = tankCache.fluid;
            fluid.amount += mergeCache.fluid.amount;
        }
        tankCache.editMode = mergeCache.editMode;
        final List<ItemStack> rejects = StackUtils.getMergeRejects(tankCache.inventory, mergeCache.inventory);
        if (!rejects.isEmpty()) {
            rejectedItems.addAll(rejects);
        }
        StackUtils.merge(tankCache.inventory, mergeCache.inventory);
    }
    
    @Override
    protected void onFormed() {
        super.onFormed();
        if (((SynchronizedTankData)this.structureFound).fluidStored != null) {
            ((SynchronizedTankData)this.structureFound).fluidStored.amount = Math.min(((SynchronizedTankData)this.structureFound).fluidStored.amount, ((SynchronizedTankData)this.structureFound).volume * 64000);
        }
    }
    
    @Override
    protected void onStructureCreated(final SynchronizedTankData structure, final int origX, final int origY, final int origZ, final int xmin, final int xmax, final int ymin, final int ymax, final int zmin, final int zmax) {
        for (final Coord4D obj : structure.locations) {
            if (obj.getTileEntity((IBlockAccess)this.pointer.func_145831_w()) instanceof TileEntityDynamicValve) {
                final SynchronizedTankData.ValveData data = new SynchronizedTankData.ValveData();
                data.location = obj;
                data.side = this.getSide(obj, origX + xmin, origX + xmax, origY + ymin, origY + ymax, origZ + zmin, origZ + zmax);
                structure.valves.add(data);
            }
        }
    }
}
