// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.networking;

import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import appeng.util.inv.InvOperation;
import net.minecraftforge.items.wrapper.EmptyHandler;
import net.minecraftforge.items.IItemHandler;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkControllerChange;
import appeng.api.networking.events.MENetworkEvent;
import appeng.api.networking.energy.IAEPowerStorage;
import appeng.api.networking.events.MENetworkPowerStorage;
import appeng.api.config.Actionable;
import appeng.api.networking.energy.IEnergyGrid;
import net.minecraft.block.properties.IProperty;
import appeng.me.GridAccessException;
import appeng.api.networking.pathing.ControllerState;
import appeng.block.networking.BlockController;
import java.util.EnumSet;
import net.minecraft.util.EnumFacing;
import appeng.api.util.AECableType;
import appeng.api.util.AEPartLocation;
import appeng.api.networking.GridFlags;
import appeng.tile.grid.AENetworkPowerTile;

public class TileController extends AENetworkPowerTile
{
    private boolean isValid;
    
    public TileController() {
        this.isValid = false;
        this.setInternalMaxPower(8000.0);
        this.setInternalPublicPowerStorage(true);
        this.getProxy().setIdlePowerUsage(3.0);
        this.getProxy().setFlags(GridFlags.CANNOT_CARRY, GridFlags.DENSE_CAPACITY);
    }
    
    @Override
    public AECableType getCableConnectionType(final AEPartLocation dir) {
        return AECableType.DENSE_SMART;
    }
    
    @Override
    public void onReady() {
        this.onNeighborChange(true);
        super.onReady();
    }
    
    public void onNeighborChange(final boolean force) {
        final boolean xx = this.checkController(this.field_174879_c.func_177972_a(EnumFacing.EAST)) && this.checkController(this.field_174879_c.func_177972_a(EnumFacing.WEST));
        final boolean yy = this.checkController(this.field_174879_c.func_177972_a(EnumFacing.UP)) && this.checkController(this.field_174879_c.func_177972_a(EnumFacing.DOWN));
        final boolean zz = this.checkController(this.field_174879_c.func_177972_a(EnumFacing.NORTH)) && this.checkController(this.field_174879_c.func_177972_a(EnumFacing.SOUTH));
        final boolean oldValid = this.isValid;
        this.isValid = ((xx && !yy && !zz) || (!xx && yy && !zz) || (!xx && !yy && zz) || ((xx + yy + zz) ? 1 : 0) <= 1);
        if (oldValid != this.isValid || force) {
            if (this.isValid) {
                this.getProxy().setValidSides(EnumSet.allOf(EnumFacing.class));
            }
            else {
                this.getProxy().setValidSides(EnumSet.noneOf(EnumFacing.class));
            }
            this.updateMeta();
        }
    }
    
    private void updateMeta() {
        if (!this.getProxy().isReady()) {
            return;
        }
        BlockController.ControllerBlockState metaState = BlockController.ControllerBlockState.offline;
        try {
            if (this.getProxy().getEnergy().isNetworkPowered()) {
                metaState = BlockController.ControllerBlockState.online;
                if (this.getProxy().getPath().getControllerState() == ControllerState.CONTROLLER_CONFLICT) {
                    metaState = BlockController.ControllerBlockState.conflicted;
                }
            }
        }
        catch (final GridAccessException e) {
            metaState = BlockController.ControllerBlockState.offline;
        }
        if (this.checkController(this.field_174879_c) && this.field_145850_b.func_180495_p(this.field_174879_c).func_177229_b((IProperty)BlockController.CONTROLLER_STATE) != metaState) {
            this.field_145850_b.func_175656_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177226_a((IProperty)BlockController.CONTROLLER_STATE, (Comparable)metaState));
        }
    }
    
    @Override
    protected double getFunnelPowerDemand(final double maxReceived) {
        try {
            final IEnergyGrid grid = this.getProxy().getEnergy();
            return grid.getEnergyDemand(maxReceived);
        }
        catch (final GridAccessException e) {
            return super.getFunnelPowerDemand(maxReceived);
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
    protected void PowerEvent(final MENetworkPowerStorage.PowerEventType x) {
        try {
            this.getProxy().getGrid().postEvent(new MENetworkPowerStorage(this, x));
        }
        catch (final GridAccessException ex) {}
    }
    
    @MENetworkEventSubscribe
    public void onControllerChange(final MENetworkControllerChange status) {
        this.updateMeta();
    }
    
    @MENetworkEventSubscribe
    public void onPowerChange(final MENetworkPowerStatusChange status) {
        this.updateMeta();
    }
    
    @Override
    public IItemHandler getInternalInventory() {
        return EmptyHandler.INSTANCE;
    }
    
    @Override
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removed, final ItemStack added) {
    }
    
    private boolean checkController(final BlockPos pos) {
        return this.field_145850_b.func_72863_F().func_186026_b(pos.func_177958_n() >> 4, pos.func_177952_p() >> 4) != null && this.field_145850_b.func_175625_s(pos) instanceof TileController;
    }
}
