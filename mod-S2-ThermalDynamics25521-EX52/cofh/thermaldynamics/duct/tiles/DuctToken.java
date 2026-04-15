// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.tiles;

import javax.annotation.Nonnull;
import cofh.thermaldynamics.duct.light.GridLight;
import cofh.thermaldynamics.duct.light.DuctUnitLight;
import cofh.thermaldynamics.duct.entity.GridTransport;
import cofh.thermaldynamics.duct.entity.DuctUnitTransportBase;
import cofh.thermaldynamics.duct.fluid.GridFluid;
import cofh.thermaldynamics.duct.fluid.DuctUnitFluid;
import cofh.thermaldynamics.duct.item.GridItem;
import cofh.thermaldynamics.duct.item.DuctUnitItem;
import cofh.redstoneflux.api.IEnergyReceiver;
import cofh.thermaldynamics.duct.energy.GridEnergy;
import cofh.thermaldynamics.duct.energy.DuctUnitEnergy;
import cofh.thermaldynamics.duct.GridStructural;
import cofh.thermaldynamics.duct.DuctUnitStructural;
import cofh.thermaldynamics.multiblock.MultiBlockGrid;

public class DuctToken<T extends DuctUnit<T, G, C>, G extends MultiBlockGrid<T>, C> implements Comparable<DuctToken>
{
    public static final DuctToken<DuctUnitStructural, GridStructural, Void> STRUCTURAL;
    public static final DuctToken<DuctUnitEnergy, GridEnergy, IEnergyReceiver> ENERGY;
    public static final DuctToken<DuctUnitItem, GridItem, DuctUnitItem.Cache> ITEMS;
    public static final DuctToken<DuctUnitFluid, GridFluid, DuctUnitFluid.Cache> FLUID;
    public static final DuctToken<DuctUnitTransportBase, GridTransport, DuctUnitTransportBase.TransportDestination> TRANSPORT;
    public static final DuctToken<DuctUnitLight, GridLight, Void> LIGHT;
    public static final DuctToken[] TOKENS;
    public final String key;
    private byte id;
    
    public DuctToken(final String key) {
        this.key = key;
    }
    
    public byte getId() {
        return this.id;
    }
    
    @Override
    public String toString() {
        return "[" + this.key + "=" + this.id + "]";
    }
    
    @Override
    public int compareTo(@Nonnull final DuctToken o) {
        return Integer.compare(this.id, o.id);
    }
    
    static {
        STRUCTURAL = new DuctToken<DuctUnitStructural, GridStructural, Void>("Structural");
        ENERGY = new DuctToken<DuctUnitEnergy, GridEnergy, IEnergyReceiver>("Energy");
        ITEMS = new DuctToken<DuctUnitItem, GridItem, DuctUnitItem.Cache>("Item");
        FLUID = new DuctToken<DuctUnitFluid, GridFluid, DuctUnitFluid.Cache>("Fluid");
        TRANSPORT = new DuctToken<DuctUnitTransportBase, GridTransport, DuctUnitTransportBase.TransportDestination>("Transport");
        LIGHT = new DuctToken<DuctUnitLight, GridLight, Void>("Light");
        TOKENS = new DuctToken[] { DuctToken.STRUCTURAL, DuctToken.ENERGY, DuctToken.ITEMS, DuctToken.FLUID, DuctToken.TRANSPORT, DuctToken.LIGHT };
        for (int i = 0; i < DuctToken.TOKENS.length; ++i) {
            DuctToken.TOKENS[i].id = (byte)i;
        }
    }
}
