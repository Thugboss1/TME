// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.networking;

import net.minecraft.item.ItemStack;
import appeng.util.inv.InvOperation;
import net.minecraftforge.items.wrapper.EmptyHandler;
import net.minecraftforge.items.IItemHandler;
import appeng.api.config.Actionable;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.me.GridAccessException;
import appeng.api.util.AECableType;
import appeng.api.util.AEPartLocation;
import appeng.tile.grid.AENetworkPowerTile;

public class TileEnergyAcceptor extends AENetworkPowerTile
{
    public TileEnergyAcceptor() {
        this.getProxy().setIdlePowerUsage(0.0);
        this.setInternalMaxPower(0.0);
    }
    
    @Override
    public AECableType getCableConnectionType(final AEPartLocation dir) {
        return AECableType.COVERED;
    }
    
    @Override
    protected double getFunnelPowerDemand(final double maxRequired) {
        try {
            final IEnergyGrid grid = this.getProxy().getEnergy();
            return grid.getEnergyDemand(maxRequired);
        }
        catch (final GridAccessException e) {
            return this.getInternalMaxPower();
        }
    }
    
    @Override
    protected double funnelPowerIntoStorage(final double power, final Actionable mode) {
        try {
            final IEnergyGrid grid = this.getProxy().getEnergy();
            final double leftOver = grid.injectPower(power, mode);
            return leftOver;
        }
        catch (final GridAccessException e) {
            return super.funnelPowerIntoStorage(power, mode);
        }
    }
    
    @Override
    public IItemHandler getInternalInventory() {
        return EmptyHandler.INSTANCE;
    }
    
    @Override
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removed, final ItemStack added) {
    }
}
