// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.networking;

import appeng.api.config.PowerMultiplier;
import appeng.api.config.AccessRestriction;
import appeng.api.config.Actionable;
import appeng.api.util.AECableType;
import appeng.api.util.AEPartLocation;
import appeng.api.networking.energy.IAEPowerStorage;
import appeng.tile.grid.AENetworkTile;

public class TileCreativeEnergyCell extends AENetworkTile implements IAEPowerStorage
{
    public TileCreativeEnergyCell() {
        this.getProxy().setIdlePowerUsage(0.0);
    }
    
    @Override
    public AECableType getCableConnectionType(final AEPartLocation dir) {
        return AECableType.COVERED;
    }
    
    @Override
    public double injectAEPower(final double amt, final Actionable mode) {
        return 0.0;
    }
    
    @Override
    public double getAEMaxPower() {
        return 9.22337203685477E14;
    }
    
    @Override
    public double getAECurrentPower() {
        return 9.22337203685477E14;
    }
    
    @Override
    public boolean isAEPublicPowerStorage() {
        return true;
    }
    
    @Override
    public AccessRestriction getPowerFlow() {
        return AccessRestriction.READ_WRITE;
    }
    
    @Override
    public double extractAEPower(final double amt, final Actionable mode, final PowerMultiplier pm) {
        return amt;
    }
}
