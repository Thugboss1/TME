// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.boiler;

import mekanism.common.multiblock.SynchronizedData;
import mekanism.common.content.tank.SynchronizedTankData;
import mekanism.common.tile.TileEntityBoilerValve;
import net.minecraftforge.fluids.FluidStack;
import mekanism.common.multiblock.MultiblockCache;
import net.minecraft.item.ItemStack;
import java.util.List;
import mekanism.common.Mekanism;
import mekanism.common.multiblock.MultiblockManager;
import java.util.Iterator;
import java.util.Set;
import java.util.HashSet;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.tile.TileEntitySuperheatingElement;
import mekanism.common.tile.TileEntityPressureDisperser;
import net.minecraft.world.IBlockAccess;
import mekanism.api.Coord4D;
import mekanism.common.block.states.BlockStateBasic;
import net.minecraft.util.math.BlockPos;
import mekanism.common.tile.TileEntityMultiblock;
import mekanism.common.tile.TileEntityBoilerCasing;
import mekanism.common.multiblock.UpdateProtocol;

public class BoilerUpdateProtocol extends UpdateProtocol<SynchronizedBoilerData>
{
    public static final int WATER_PER_TANK = 16000;
    public static final int STEAM_PER_TANK = 160000;
    
    public BoilerUpdateProtocol(final TileEntityBoilerCasing tileEntity) {
        super(tileEntity);
    }
    
    @Override
    protected boolean isValidFrame(final int x, final int y, final int z) {
        return BlockStateBasic.BasicBlockType.get(this.pointer.func_145831_w().func_180495_p(new BlockPos(x, y, z))) == BlockStateBasic.BasicBlockType.BOILER_CASING;
    }
    
    @Override
    protected boolean isValidInnerNode(final int x, final int y, final int z) {
        if (super.isValidInnerNode(x, y, z)) {
            return true;
        }
        final TileEntity tile = new Coord4D(x, y, z, this.pointer.func_145831_w().field_73011_w.getDimension()).getTileEntity((IBlockAccess)this.pointer.func_145831_w());
        return tile instanceof TileEntityPressureDisperser || tile instanceof TileEntitySuperheatingElement;
    }
    
    @Override
    protected boolean canForm(final SynchronizedBoilerData structure) {
        if (structure.volHeight < 3) {
            return false;
        }
        final Set<Coord4D> dispersers = new HashSet<Coord4D>();
        final Set<Coord4D> elements = new HashSet<Coord4D>();
        for (final Coord4D coord : this.innerNodes) {
            final TileEntity tile = coord.getTileEntity((IBlockAccess)this.pointer.func_145831_w());
            if (tile instanceof TileEntityPressureDisperser) {
                dispersers.add(coord);
            }
            else {
                if (!(tile instanceof TileEntitySuperheatingElement)) {
                    continue;
                }
                structure.internalLocations.add(coord);
                elements.add(coord);
            }
        }
        if (dispersers.isEmpty()) {
            return false;
        }
        final Coord4D initDisperser = dispersers.iterator().next();
        final Coord4D pos = new Coord4D(structure.renderLocation.x, initDisperser.y, structure.renderLocation.z, this.pointer.func_145831_w().field_73011_w.getDimension());
        for (int x = 1; x < structure.volLength - 1; ++x) {
            for (int z = 1; z < structure.volWidth - 1; ++z) {
                final Coord4D coord4D = pos.translate(x, 0, z);
                final TileEntity tile2 = coord4D.getTileEntity((IBlockAccess)this.pointer.func_145831_w());
                if (!(tile2 instanceof TileEntityPressureDisperser)) {
                    return false;
                }
                dispersers.remove(coord4D);
            }
        }
        if (!dispersers.isEmpty()) {
            return false;
        }
        if (elements.size() > 0) {
            structure.superheatingElements = new NodeCounter(new NodeChecker() {
                @Override
                public boolean isValid(final Coord4D coord) {
                    return coord.getTileEntity((IBlockAccess)BoilerUpdateProtocol.this.pointer.func_145831_w()) instanceof TileEntitySuperheatingElement;
                }
            }).calculate(elements.iterator().next());
        }
        if (elements.size() > structure.superheatingElements) {
            return false;
        }
        Coord4D initAir = null;
        int totalAir = 0;
        for (int x2 = structure.renderLocation.x; x2 < structure.renderLocation.x + structure.volLength; ++x2) {
            for (int y = structure.renderLocation.y; y < initDisperser.y; ++y) {
                for (int z2 = structure.renderLocation.z; z2 < structure.renderLocation.z + structure.volWidth; ++z2) {
                    if (this.pointer.func_145831_w().func_175623_d(new BlockPos(x2, y, z2)) || this.isViableNode(x2, y, z2)) {
                        initAir = new Coord4D(x2, y, z2, this.pointer.func_145831_w().field_73011_w.getDimension());
                        ++totalAir;
                    }
                }
            }
        }
        if (initAir == null) {
            return false;
        }
        final Coord4D renderLocation = structure.renderLocation;
        final int volLength = structure.volLength;
        final int volWidth = structure.volWidth;
        structure.waterVolume = new NodeCounter(new NodeChecker() {
            @Override
            public final boolean isValid(final Coord4D coord) {
                return coord.y >= renderLocation.y - 1 && coord.y < initDisperser.y && coord.x >= renderLocation.x && coord.x < renderLocation.x + volLength && coord.z >= renderLocation.z && coord.z < renderLocation.z + volWidth && (coord.isAirBlock((IBlockAccess)BoilerUpdateProtocol.this.pointer.func_145831_w()) || BoilerUpdateProtocol.this.isViableNode(coord.getPos()));
            }
        }).calculate(initAir);
        if (totalAir > structure.waterVolume) {
            return false;
        }
        final int steamHeight = structure.renderLocation.y + structure.volHeight - 2 - initDisperser.y;
        structure.steamVolume = structure.volWidth * structure.volLength * steamHeight;
        structure.upperRenderLocation = new Coord4D(structure.renderLocation.x, initDisperser.y + 1, structure.renderLocation.z, this.pointer.func_145831_w().field_73011_w.getDimension());
        return true;
    }
    
    @Override
    protected BoilerCache getNewCache() {
        return new BoilerCache();
    }
    
    @Override
    protected SynchronizedBoilerData getNewStructure() {
        return new SynchronizedBoilerData();
    }
    
    @Override
    protected MultiblockManager<SynchronizedBoilerData> getManager() {
        return Mekanism.boilerManager;
    }
    
    @Override
    protected void mergeCaches(final List<ItemStack> rejectedItems, final MultiblockCache<SynchronizedBoilerData> cache, final MultiblockCache<SynchronizedBoilerData> merge) {
        final BoilerCache boilerCache = (BoilerCache)cache;
        final BoilerCache mergeCache = (BoilerCache)merge;
        if (boilerCache.water == null) {
            boilerCache.water = mergeCache.water;
        }
        else if (mergeCache.water != null && boilerCache.water.isFluidEqual(mergeCache.water)) {
            final FluidStack water = boilerCache.water;
            water.amount += mergeCache.water.amount;
        }
        if (boilerCache.steam == null) {
            boilerCache.steam = mergeCache.steam;
        }
        else if (mergeCache.steam != null && boilerCache.steam.isFluidEqual(mergeCache.steam)) {
            final FluidStack steam = boilerCache.steam;
            steam.amount += mergeCache.steam.amount;
        }
        boilerCache.temperature = Math.max(boilerCache.temperature, mergeCache.temperature);
    }
    
    @Override
    protected void onFormed() {
        super.onFormed();
        if (((SynchronizedBoilerData)this.structureFound).waterStored != null) {
            ((SynchronizedBoilerData)this.structureFound).waterStored.amount = Math.min(((SynchronizedBoilerData)this.structureFound).waterStored.amount, ((SynchronizedBoilerData)this.structureFound).waterVolume * 16000);
        }
        if (((SynchronizedBoilerData)this.structureFound).steamStored != null) {
            ((SynchronizedBoilerData)this.structureFound).steamStored.amount = Math.min(((SynchronizedBoilerData)this.structureFound).steamStored.amount, ((SynchronizedBoilerData)this.structureFound).steamVolume * 160000);
        }
    }
    
    @Override
    protected void onStructureCreated(final SynchronizedBoilerData structure, final int origX, final int origY, final int origZ, final int xmin, final int xmax, final int ymin, final int ymax, final int zmin, final int zmax) {
        for (final Coord4D obj : structure.locations) {
            if (obj.getTileEntity((IBlockAccess)this.pointer.func_145831_w()) instanceof TileEntityBoilerValve) {
                final SynchronizedTankData.ValveData data = new SynchronizedTankData.ValveData();
                data.location = obj;
                data.side = this.getSide(obj, origX + xmin, origX + xmax, origY + ymin, origY + ymax, origZ + zmin, origZ + zmax);
                structure.valves.add(data);
            }
        }
    }
}
