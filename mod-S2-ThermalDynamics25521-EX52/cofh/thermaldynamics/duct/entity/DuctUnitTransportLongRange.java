// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.entity;

import cofh.thermaldynamics.multiblock.MultiBlockGrid;
import cofh.thermaldynamics.block.BlockDuct;
import cofh.thermaldynamics.multiblock.Route;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraft.tileentity.TileEntity;
import cofh.thermaldynamics.duct.tiles.DuctUnit;
import net.minecraft.util.EnumFacing;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.duct.tiles.TileGrid;

public class DuctUnitTransportLongRange extends DuctUnitTransportBase
{
    public DuctUnitTransportLongRange(final TileGrid parent, final Duct duct) {
        super(parent, duct);
    }
    
    @Override
    public GridTransport createGrid() {
        return null;
    }
    
    @Override
    public void formGrid() {
        this.onNeighborBlockChange();
        for (byte i = 0; i < EnumFacing.field_82609_l.length; ++i) {
            if (((DuctUnitTransportBase[])this.ductCache)[i] instanceof DuctUnitTransportLongRange) {
                ((DuctUnitTransportBase[])this.ductCache)[i].onNeighborBlockChange();
            }
        }
    }
    
    @Override
    public boolean isValidForForming() {
        return false;
    }
    
    public byte nextDirection(final byte k) {
        byte dir = -1;
        for (int i = 0; i < 6; ++i) {
            if (k != (i ^ 0x1)) {
                if (((DuctUnitTransportBase[])this.ductCache)[i] != null) {
                    if (dir != -1) {
                        return -1;
                    }
                    dir = (byte)i;
                }
            }
        }
        return dir;
    }
    
    @Override
    public void advanceEntity(final EntityTransport t) {
        int v = t.progress;
        v += t.step * 2;
        t.progress = (byte)(v % 100);
        if (v >= 100) {
            if (((DuctUnitTransportBase[])this.ductCache)[t.direction] != null) {
                final DuctUnitTransportBase newHome = ((DuctUnit<DuctUnitTransportBase, G, C>)this).getConnectedSide((int)t.direction);
                newHome.onNeighborBlockChange();
                if (((DuctUnitTransportBase[])newHome.ductCache)[t.direction ^ 0x1] != null) {
                    t.pos = newHome.pos();
                    t.oldDirection = t.direction;
                    if (newHome instanceof DuctUnitTransportLongRange) {
                        final DuctUnitTransportLongRange lr = (DuctUnitTransportLongRange)newHome;
                        t.direction = lr.nextDirection(t.direction);
                        if (t.direction == -1) {
                            t.dropPassenger();
                        }
                    }
                    else if (t.myPath != null) {
                        if (t.myPath.hasNextDirection()) {
                            t.direction = t.myPath.getNextDirection();
                        }
                        else {
                            t.reRoute = true;
                        }
                    }
                }
            }
            else {
                t.dropPassenger();
            }
        }
        else if (t.progress >= 50 && t.progress - t.step < 50 && ((DuctUnitTransportBase[])this.ductCache)[t.direction] == null) {
            t.dropPassenger();
        }
    }
    
    @Override
    public boolean advanceEntityClient(final EntityTransport t) {
        int v = t.progress;
        v += t.step + t.step;
        t.progress = (byte)(v % 100);
        return v >= 100 && !t.trySimpleAdvance();
    }
    
    @Override
    public boolean isRoutable() {
        return false;
    }
    
    @Override
    public boolean isCrossover() {
        return false;
    }
    
    @Override
    public boolean canConnectToOtherDuct(final DuctUnit<DuctUnitTransportBase, GridTransport, TransportDestination> adjDuct, final byte side, final byte oppositeSide) {
        return adjDuct.cast().isLongRange() || adjDuct.cast().isCrossover();
    }
    
    @Nullable
    @Override
    public TransportDestination cacheTile(@Nonnull final TileEntity tile, final byte side) {
        return null;
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        super.writeToNBT(nbt);
        return nbt;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        super.readFromNBT(nbt);
    }
    
    @Override
    public boolean hasTooManyConnections() {
        int i = 0;
        for (final DuctUnitTransportBase ductUnitTransportBase : (DuctUnitTransportBase[])this.ductCache) {
            if (ductUnitTransportBase != null && ++i > 2) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public Route getRoute(final Entity entityTransport, final int direction, final byte step) {
        return null;
    }
    
    @Nonnull
    @Override
    protected BlockDuct.ConnectionType getConnectionTypeDuct(final DuctUnitTransportBase duct, final int side) {
        if (this.hasTooManyConnections() || duct.hasTooManyConnections()) {
            return BlockDuct.ConnectionType.NONE;
        }
        return super.getConnectionTypeDuct(duct, side);
    }
}
