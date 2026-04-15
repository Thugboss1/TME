// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.circuits;

import forestry.api.farming.FarmDirection;
import javax.annotation.Nullable;
import forestry.api.farming.IFarmHousing;
import forestry.api.farming.IFarmProperties;
import forestry.api.farming.IFarmLogic;
import forestry.api.farming.IFarmCircuit;
import forestry.core.circuits.Circuit;

public class CircuitFarmLogic extends Circuit implements IFarmCircuit
{
    private final IFarmLogic logic;
    private boolean isManual;
    
    public CircuitFarmLogic(final String uid, final IFarmProperties instance, final boolean manual) {
        super(uid);
        this.isManual = false;
        this.logic = instance.getLogic(manual);
    }
    
    public CircuitFarmLogic(final String uid, final IFarmLogic logic) {
        super(uid);
        this.isManual = false;
        this.logic = logic;
    }
    
    @Override
    public String getUnlocalizedName() {
        return this.logic.getUnlocalizedName();
    }
    
    @Override
    public String getLocalizedName() {
        return this.logic.getName();
    }
    
    @Override
    public IFarmLogic getFarmLogic() {
        return this.logic;
    }
    
    @Deprecated
    public CircuitFarmLogic setManual() {
        this.isManual = true;
        return this;
    }
    
    @Override
    public boolean isCircuitable(final Object tile) {
        return tile instanceof IFarmHousing;
    }
    
    @Nullable
    private IFarmHousing getCircuitable(final Object tile) {
        if (!this.isCircuitable(tile)) {
            return null;
        }
        return (IFarmHousing)tile;
    }
    
    @Override
    public void onInsertion(final int slot, final Object tile) {
        final IFarmHousing housing = this.getCircuitable(tile);
        if (housing == null) {
            return;
        }
        this.logic.setManual(this.isManual);
        housing.setFarmLogic(FarmDirection.values()[slot], this.logic);
    }
    
    @Override
    public void onLoad(final int slot, final Object tile) {
        this.onInsertion(slot, tile);
    }
    
    @Override
    public void onRemoval(final int slot, final Object tile) {
        final IFarmHousing farmHousing = this.getCircuitable(tile);
        if (farmHousing == null) {
            return;
        }
        farmHousing.resetFarmLogic(FarmDirection.values()[slot]);
    }
    
    @Override
    public void onTick(final int slot, final Object tile) {
    }
}
