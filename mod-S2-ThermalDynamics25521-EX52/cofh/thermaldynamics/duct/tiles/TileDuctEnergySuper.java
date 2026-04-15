// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.tiles;

import cofh.thermaldynamics.duct.Attachment;
import cofh.thermaldynamics.duct.energy.DuctUnitEnergySuper;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.duct.TDDucts;
import cofh.redstoneflux.api.IEnergyReceiver;
import cofh.redstoneflux.api.IEnergyProvider;

public class TileDuctEnergySuper extends TileGridSingle implements IEnergyProvider, IEnergyReceiver
{
    public TileDuctEnergySuper() {
        super(DuctToken.ENERGY, TDDucts.energySuperCond);
    }
    
    public DuctUnit createDuctUnit(final DuctToken token, final Duct ductType) {
        return new DuctUnitEnergySuper(this, ductType, 100, 100);
    }
    
    public boolean addAttachment(final Attachment attachment) {
        return false;
    }
}
