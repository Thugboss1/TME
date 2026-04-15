// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.tiles;

import cofh.thermaldynamics.duct.entity.DuctUnitTransportLongRange;
import cofh.thermaldynamics.duct.entity.DuctUnitTransportLinking;
import net.minecraft.entity.player.EntityPlayer;
import cofh.thermaldynamics.duct.entity.EntityTransport;
import cofh.CoFHCore;
import codechicken.lib.raytracer.IndexedCuboid6;
import java.util.List;
import com.google.common.collect.ImmutableList;
import javax.annotation.Nullable;
import cofh.thermaldynamics.multiblock.MultiBlockGrid;
import javax.annotation.Nonnull;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.duct.entity.DuctUnitTransport;
import cofh.thermaldynamics.duct.DuctTransport;
import cofh.thermaldynamics.duct.TDDucts;
import cofh.thermaldynamics.duct.entity.DuctUnitTransportBase;

public class TileTransportDuct extends TileGrid
{
    DuctUnitTransportBase transport;
    
    public TileTransportDuct() {
        this(TDDucts.transportBasic);
    }
    
    public TileTransportDuct(final DuctTransport transportBasic) {
        this.transport = this.createDuctUnit(transportBasic);
    }
    
    @Nonnull
    public DuctUnitTransportBase createDuctUnit(final DuctTransport transportBasic) {
        return new DuctUnitTransport(this, transportBasic);
    }
    
    @Nullable
    public <T extends DuctUnit<T, G, C>, G extends MultiBlockGrid<T>, C> T getDuct(final DuctToken<T, G, C> token) {
        if (token == DuctToken.TRANSPORT) {
            return (T)this.transport;
        }
        return null;
    }
    
    @Override
    public Iterable<DuctUnit> getDuctUnits() {
        return (Iterable<DuctUnit>)ImmutableList.of((Object)this.transport);
    }
    
    @Override
    public Duct getDuctType() {
        return this.transport.getDuctType();
    }
    
    @Override
    public void addTraceableCuboids(final List<IndexedCuboid6> cuboids) {
        final EntityPlayer player = CoFHCore.proxy.getClientPlayer();
        if (player != null && player.func_184187_bx() != null && player.func_184187_bx().getClass() == EntityTransport.class) {
            return;
        }
        super.addTraceableCuboids(cuboids);
    }
    
    public static class Linking extends TileTransportDuct
    {
        public Linking() {
            super(TDDucts.transportLinking);
        }
        
        @Nonnull
        @Override
        public DuctUnitTransportBase createDuctUnit(final DuctTransport duct) {
            return new DuctUnitTransportLinking(this, duct);
        }
    }
    
    public static class LongRange extends TileTransportDuct
    {
        public LongRange() {
            super(TDDucts.transportLongRange);
        }
        
        @Nonnull
        @Override
        public DuctUnitTransportBase createDuctUnit(final DuctTransport duct) {
            return new DuctUnitTransportLongRange(this, duct);
        }
    }
}
