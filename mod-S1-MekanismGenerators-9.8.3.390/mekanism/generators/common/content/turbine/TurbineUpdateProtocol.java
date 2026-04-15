// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.content.turbine;

import mekanism.common.multiblock.SynchronizedData;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import java.util.List;
import mekanism.generators.common.MekanismGenerators;
import mekanism.common.multiblock.MultiblockManager;
import mekanism.common.multiblock.MultiblockCache;
import java.util.Iterator;
import java.util.Set;
import mekanism.generators.common.tile.turbine.TileEntityTurbineVent;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import mekanism.api.Coord4D;
import java.util.HashSet;
import net.minecraft.tileentity.TileEntity;
import mekanism.generators.common.tile.turbine.TileEntitySaturatingCondenser;
import mekanism.generators.common.tile.turbine.TileEntityElectromagneticCoil;
import mekanism.common.tile.TileEntityPressureDisperser;
import mekanism.generators.common.tile.turbine.TileEntityRotationalComplex;
import mekanism.generators.common.tile.turbine.TileEntityTurbineRotor;
import mekanism.generators.common.block.states.BlockStateGenerator;
import net.minecraft.util.math.BlockPos;
import mekanism.common.tile.TileEntityMultiblock;
import mekanism.generators.common.tile.turbine.TileEntityTurbineCasing;
import mekanism.common.multiblock.UpdateProtocol;

public class TurbineUpdateProtocol extends UpdateProtocol<SynchronizedTurbineData>
{
    public static final int FLUID_PER_TANK = 64000;
    public static final int MAX_BLADES = 28;
    
    public TurbineUpdateProtocol(final TileEntityTurbineCasing tileEntity) {
        super((TileEntityMultiblock)tileEntity);
    }
    
    protected boolean isValidFrame(final int x, final int y, final int z) {
        return BlockStateGenerator.GeneratorType.get(this.pointer.func_145831_w().func_180495_p(new BlockPos(x, y, z))) == BlockStateGenerator.GeneratorType.TURBINE_CASING;
    }
    
    protected boolean isValidInnerNode(final int x, final int y, final int z) {
        if (super.isValidInnerNode(x, y, z)) {
            return true;
        }
        final TileEntity tile = this.pointer.func_145831_w().func_175625_s(new BlockPos(x, y, z));
        return tile instanceof TileEntityTurbineRotor || tile instanceof TileEntityRotationalComplex || tile instanceof TileEntityPressureDisperser || tile instanceof TileEntityElectromagneticCoil || tile instanceof TileEntitySaturatingCondenser;
    }
    
    protected boolean canForm(final SynchronizedTurbineData structure) {
        if (structure.volLength % 2 != 1 || structure.volWidth % 2 != 1) {
            return false;
        }
        final int innerRadius = (Math.min(structure.volLength, structure.volWidth) - 3) / 2;
        if (innerRadius < Math.ceil((structure.volHeight - 2) / 4)) {
            return false;
        }
        final int centerX = structure.minLocation.x + (structure.volLength - 1) / 2;
        final int centerZ = structure.minLocation.z + (structure.volWidth - 1) / 2;
        Coord4D complex = null;
        final Set<Coord4D> turbines = new HashSet<Coord4D>();
        final Set<Coord4D> dispersers = new HashSet<Coord4D>();
        final Set<Coord4D> coils = new HashSet<Coord4D>();
        final Set<Coord4D> condensers = new HashSet<Coord4D>();
        for (final Coord4D coord : this.innerNodes) {
            final TileEntity tile = coord.getTileEntity((IBlockAccess)this.pointer.func_145831_w());
            if (tile instanceof TileEntityRotationalComplex) {
                if (complex != null || coord.x != centerX || coord.z != centerZ) {
                    return false;
                }
                structure.internalLocations.add(coord);
                complex = coord;
            }
            else if (tile instanceof TileEntityTurbineRotor) {
                if (coord.x != centerX || coord.z != centerZ) {
                    return false;
                }
                turbines.add(coord);
            }
            else if (tile instanceof TileEntityPressureDisperser) {
                dispersers.add(coord);
            }
            else if (tile instanceof TileEntityElectromagneticCoil) {
                coils.add(coord);
            }
            else {
                if (!(tile instanceof TileEntitySaturatingCondenser)) {
                    continue;
                }
                condensers.add(coord);
            }
        }
        if (complex == null) {
            return false;
        }
        for (int x = complex.x - innerRadius; x <= complex.x + innerRadius; ++x) {
            for (int z = complex.z - innerRadius; z <= complex.z + innerRadius; ++z) {
                if (x != centerX || z != centerZ) {
                    final TileEntity tile = this.pointer.func_145831_w().func_175625_s(new BlockPos(x, complex.y, z));
                    if (!(tile instanceof TileEntityPressureDisperser)) {
                        return false;
                    }
                    dispersers.remove(new Coord4D((double)x, (double)complex.y, (double)z, this.pointer.func_145831_w().field_73011_w.getDimension()));
                }
            }
        }
        if (!dispersers.isEmpty()) {
            return false;
        }
        for (final Coord4D coord : condensers) {
            if (coord.y <= complex.y) {
                return false;
            }
        }
        structure.condensers = condensers.size();
        int turbineHeight = 0;
        int blades = 0;
        for (int y = complex.y - 1; y > structure.minLocation.y; --y) {
            final TileEntity tile2 = this.pointer.func_145831_w().func_175625_s(new BlockPos(centerX, y, centerZ));
            if (!(tile2 instanceof TileEntityTurbineRotor)) {
                return false;
            }
            final TileEntityTurbineRotor rotor = (TileEntityTurbineRotor)tile2;
            ++turbineHeight;
            blades += rotor.getHousedBlades();
            structure.internalLocations.add(Coord4D.get(tile2));
            turbines.remove(new Coord4D((double)centerX, (double)y, (double)centerZ, this.pointer.func_145831_w().field_73011_w.getDimension()));
        }
        if (!turbines.isEmpty()) {
            return false;
        }
        structure.blades = blades;
        final Coord4D startCoord = complex.offset(EnumFacing.UP);
        if (startCoord.getTileEntity((IBlockAccess)this.pointer.func_145831_w()) instanceof TileEntityElectromagneticCoil) {
            structure.coils = new UpdateProtocol.NodeCounter((UpdateProtocol.NodeChecker)new UpdateProtocol.NodeChecker() {
                public boolean isValid(final Coord4D coord) {
                    return coord.getTileEntity((IBlockAccess)TurbineUpdateProtocol.this.pointer.func_145831_w()) instanceof TileEntityElectromagneticCoil;
                }
            }).calculate(startCoord);
        }
        if (coils.size() > structure.coils) {
            return false;
        }
        for (final Coord4D coord2 : structure.locations) {
            if (coord2.getTileEntity((IBlockAccess)this.pointer.func_145831_w()) instanceof TileEntityTurbineVent) {
                if (coord2.y < complex.y) {
                    return false;
                }
                ++structure.vents;
            }
        }
        structure.lowerVolume = structure.volLength * structure.volWidth * turbineHeight;
        structure.complex = complex;
        return true;
    }
    
    protected MultiblockCache<SynchronizedTurbineData> getNewCache() {
        return new TurbineCache();
    }
    
    protected SynchronizedTurbineData getNewStructure() {
        return new SynchronizedTurbineData();
    }
    
    protected MultiblockManager<SynchronizedTurbineData> getManager() {
        return MekanismGenerators.turbineManager;
    }
    
    protected void mergeCaches(final List<ItemStack> rejectedItems, final MultiblockCache<SynchronizedTurbineData> cache, final MultiblockCache<SynchronizedTurbineData> merge) {
        final TurbineCache turbineCache = (TurbineCache)cache;
        final TurbineCache mergeCache = (TurbineCache)merge;
        if (turbineCache.fluid == null) {
            turbineCache.fluid = mergeCache.fluid;
        }
        else if (mergeCache.fluid != null && turbineCache.fluid.isFluidEqual(mergeCache.fluid)) {
            final FluidStack fluid = turbineCache.fluid;
            fluid.amount += mergeCache.fluid.amount;
        }
        final TurbineCache turbineCache2 = turbineCache;
        turbineCache2.electricity += mergeCache.electricity;
        turbineCache.dumpMode = mergeCache.dumpMode;
    }
    
    protected void onFormed() {
        super.onFormed();
        if (((SynchronizedTurbineData)this.structureFound).fluidStored != null) {
            ((SynchronizedTurbineData)this.structureFound).fluidStored.amount = Math.min(((SynchronizedTurbineData)this.structureFound).fluidStored.amount, ((SynchronizedTurbineData)this.structureFound).getFluidCapacity());
        }
        ((SynchronizedTurbineData)this.structureFound).electricityStored = Math.min(((SynchronizedTurbineData)this.structureFound).electricityStored, ((SynchronizedTurbineData)this.structureFound).getEnergyCapacity());
    }
}
