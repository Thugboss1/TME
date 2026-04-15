// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.circuits;

import forestry.core.circuits.ISpeedUpgradable;
import forestry.core.circuits.Circuit;

public class CircuitSpeedUpgrade extends Circuit
{
    private final double speedBoost;
    private final float powerDraw;
    
    public CircuitSpeedUpgrade(final String uid, final double speedBoost, final float powerDraw) {
        super(uid);
        this.speedBoost = speedBoost;
        this.powerDraw = powerDraw;
    }
    
    @Override
    public boolean isCircuitable(final Object tile) {
        return tile instanceof ISpeedUpgradable;
    }
    
    @Override
    public void onInsertion(final int slot, final Object tile) {
        if (!this.isCircuitable(tile)) {
            return;
        }
        if (tile instanceof ISpeedUpgradable) {
            final ISpeedUpgradable machine = (ISpeedUpgradable)tile;
            machine.applySpeedUpgrade(this.speedBoost, this.powerDraw);
        }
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
        if (tile instanceof ISpeedUpgradable) {
            final ISpeedUpgradable machine = (ISpeedUpgradable)tile;
            machine.applySpeedUpgrade(-this.speedBoost, -this.powerDraw);
        }
    }
    
    @Override
    public void onTick(final int slot, final Object tile) {
    }
}
