// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.circuits;

import forestry.energy.tiles.TileEngineElectric;
import forestry.core.circuits.Circuit;

public abstract class CircuitElectricChange extends Circuit
{
    private int euChange;
    private int rfChange;
    
    protected CircuitElectricChange(final String uid) {
        super(uid);
        this.euChange = 7;
        this.rfChange = 20;
    }
    
    protected void configureChange(final int euChange, final int rfChange) {
        this.euChange = euChange;
        this.rfChange = rfChange;
    }
    
    @Override
    public boolean isCircuitable(final Object tile) {
        return tile instanceof TileEngineElectric;
    }
    
    @Override
    public void onInsertion(final int slot, final Object tile) {
        if (!this.isCircuitable(tile)) {
            return;
        }
        final TileEngineElectric engine = (TileEngineElectric)tile;
        engine.changeEnergyConfig(this.euChange, this.rfChange, 2 * this.euChange);
    }
    
    @Override
    public void onLoad(final int slot, final Object tile) {
        this.onInsertion(slot, tile);
    }
    
    @Override
    public void onRemoval(final int slot, final Object tile) {
        if (!this.isCircuitable(tile)) {
            return;
        }
        final TileEngineElectric engine = (TileEngineElectric)tile;
        engine.changeEnergyConfig(-this.euChange, -this.rfChange, -(2 * this.euChange));
    }
    
    @Override
    public void onTick(final int slot, final Object tile) {
    }
}
