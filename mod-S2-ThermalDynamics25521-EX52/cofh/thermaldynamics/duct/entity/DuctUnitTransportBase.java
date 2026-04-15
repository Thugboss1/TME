// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.entity;

import cofh.thermaldynamics.multiblock.Route;
import net.minecraft.entity.Entity;
import cofh.thermaldynamics.duct.ConnectionType;
import cofh.thermaldynamics.multiblock.IGridTile;
import cofh.thermaldynamics.block.BlockDuct;
import javax.annotation.Nonnull;
import cofh.thermaldynamics.duct.tiles.DuctToken;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import cofh.thermaldynamics.multiblock.IGridTileRoute;
import cofh.thermaldynamics.duct.tiles.DuctUnit;

public abstract class DuctUnitTransportBase extends DuctUnit<DuctUnitTransportBase, GridTransport, TransportDestination> implements IGridTileRoute<DuctUnitTransportBase, GridTransport>
{
    public DuctUnitTransportBase(final TileGrid parent, final Duct duct) {
        super(parent, duct);
    }
    
    @Nonnull
    @Override
    public DuctToken<DuctUnitTransportBase, GridTransport, TransportDestination> getToken() {
        return DuctToken.TRANSPORT;
    }
    
    public void advanceEntity(final EntityTransport t) {
        t.progress += t.step;
        if (t.myPath == null) {
            t.bouncePassenger(this);
        }
        else if (t.progress >= 100) {
            t.progress %= 100;
            this.advanceToNextTile(t);
        }
        else if (t.progress >= 50 && t.progress - t.step < 50 && (t.reRoute || this.getRenderConnectionType(t.direction) == BlockDuct.ConnectionType.NONE)) {
            t.bouncePassenger(this);
        }
    }
    
    public void advanceToNextTile(final EntityTransport t) {
    }
    
    public IGridTile getPhysicalConnectedSide(final byte direction) {
        return super.getConnectedSide((int)direction);
    }
    
    public boolean advanceEntityClient(final EntityTransport t) {
        t.progress += t.step;
        return t.progress >= 100 && !t.trySimpleAdvance();
    }
    
    @Override
    public int getWeight() {
        return 1;
    }
    
    @Override
    public boolean canStuffItem() {
        return false;
    }
    
    @Override
    public boolean isOutput() {
        return this.nodeMask != 0;
    }
    
    @Override
    public int getMaxRange() {
        return 0;
    }
    
    @Override
    public ConnectionType getConnectionType(final byte side) {
        return this.parent.getConnectionType(side);
    }
    
    @Override
    public DuctUnitTransportBase getCachedTile(final byte side) {
        return ((DuctUnitTransportBase[])this.ductCache)[side];
    }
    
    @Override
    public byte getStuffedSide() {
        return 0;
    }
    
    @Override
    public boolean acceptingStuff() {
        return false;
    }
    
    public abstract boolean isRoutable();
    
    public abstract boolean isCrossover();
    
    public boolean isLongRange() {
        return !this.isRoutable() && !this.isCrossover();
    }
    
    public boolean hasTooManyConnections() {
        return false;
    }
    
    public abstract Route getRoute(final Entity p0, final int p1, final byte p2);
    
    @Override
    protected TransportDestination[] createTileCache() {
        return new TransportDestination[6];
    }
    
    @Override
    protected DuctUnitTransportBase[] createDuctCache() {
        return new DuctUnitTransportBase[6];
    }
    
    public static class TransportDestination
    {
    }
}
