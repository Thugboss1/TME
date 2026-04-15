// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.misc;

import net.minecraft.item.Item;
import appeng.util.Platform;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.api.config.Actionable;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.core.settings.TickRates;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.networking.IGridNode;
import net.minecraft.tileentity.TileEntity;
import appeng.api.util.DimensionalCoord;
import net.minecraft.tileentity.TileEntityFurnace;
import appeng.me.GridAccessException;
import net.minecraft.item.ItemStack;
import appeng.util.inv.InvOperation;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTTagCompound;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import appeng.api.util.AECableType;
import appeng.api.util.AEPartLocation;
import appeng.api.networking.GridFlags;
import appeng.util.inv.filter.IAEItemFilter;
import appeng.util.inv.WrapperFilteredItemHandler;
import appeng.util.inv.IAEAppEngInventory;
import net.minecraftforge.items.IItemHandler;
import appeng.tile.inventory.AppEngInternalInventory;
import appeng.api.networking.ticking.IGridTickable;
import appeng.tile.grid.AENetworkInvTile;

public class TileVibrationChamber extends AENetworkInvTile implements IGridTickable
{
    public static final double POWER_PER_TICK = 5.0;
    public static final int MIN_BURN_SPEED = 20;
    public static final int MAX_BURN_SPEED = 200;
    public static final double DILATION_SCALING = 25.0;
    private final AppEngInternalInventory inv;
    private final IItemHandler invExt;
    private int burnSpeed;
    private double burnTime;
    private double maxBurnTime;
    public boolean isOn;
    
    public TileVibrationChamber() {
        this.inv = new AppEngInternalInventory(this, 1);
        this.invExt = (IItemHandler)new WrapperFilteredItemHandler((IItemHandler)this.inv, new FuelSlotFilter());
        this.burnSpeed = 100;
        this.burnTime = 0.0;
        this.maxBurnTime = 0.0;
        this.getProxy().setIdlePowerUsage(0.0);
        this.getProxy().setFlags(new GridFlags[0]);
    }
    
    @Override
    public AECableType getCableConnectionType(final AEPartLocation dir) {
        return AECableType.COVERED;
    }
    
    @Override
    protected boolean readFromStream(final ByteBuf data) throws IOException {
        final boolean c = super.readFromStream(data);
        final boolean wasOn = this.isOn;
        this.isOn = data.readBoolean();
        return wasOn != this.isOn || c;
    }
    
    @Override
    protected void writeToStream(final ByteBuf data) throws IOException {
        super.writeToStream(data);
        data.writeBoolean(this.getBurnTime() > 0.0);
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound data) {
        super.func_189515_b(data);
        data.func_74780_a("burnTime", this.getBurnTime());
        data.func_74780_a("maxBurnTime", this.getMaxBurnTime());
        data.func_74768_a("burnSpeed", this.getBurnSpeed());
        return data;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound data) {
        super.func_145839_a(data);
        this.setBurnTime(data.func_74769_h("burnTime"));
        this.setMaxBurnTime(data.func_74769_h("maxBurnTime"));
        this.setBurnSpeed(data.func_74762_e("burnSpeed"));
    }
    
    @Override
    protected IItemHandler getItemHandlerForSide(@Nonnull final EnumFacing facing) {
        return this.invExt;
    }
    
    @Override
    public IItemHandler getInternalInventory() {
        return (IItemHandler)this.inv;
    }
    
    @Override
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removed, final ItemStack added) {
        if (this.getBurnTime() <= 0.0 && this.canEatFuel()) {
            try {
                this.getProxy().getTick().wakeDevice(this.getProxy().getNode());
            }
            catch (final GridAccessException ex) {}
        }
    }
    
    private boolean canEatFuel() {
        final ItemStack is = this.inv.getStackInSlot(0);
        if (!is.func_190926_b()) {
            final int newBurnTime = TileEntityFurnace.func_145952_a(is);
            if (newBurnTime > 0 && is.func_190916_E() > 0) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public DimensionalCoord getLocation() {
        return new DimensionalCoord(this);
    }
    
    @Override
    public TickingRequest getTickingRequest(final IGridNode node) {
        if (this.getBurnTime() <= 0.0) {
            this.eatFuel();
        }
        return new TickingRequest(TickRates.VibrationChamber.getMin(), TickRates.VibrationChamber.getMax(), this.getBurnTime() <= 0.0, false);
    }
    
    @Override
    public TickRateModulation tickingRequest(final IGridNode node, final int ticksSinceLastCall) {
        if (this.getBurnTime() <= 0.0) {
            this.eatFuel();
            if (this.getBurnTime() > 0.0) {
                return TickRateModulation.URGENT;
            }
            this.setBurnSpeed(100);
            return TickRateModulation.SLEEP;
        }
        else {
            this.setBurnSpeed(Math.max(20, Math.min(this.getBurnSpeed(), 200)));
            final double dilation = this.getBurnSpeed() / 25.0;
            double timePassed = ticksSinceLastCall * dilation;
            this.setBurnTime(this.getBurnTime() - timePassed);
            if (this.getBurnTime() < 0.0) {
                timePassed += this.getBurnTime();
                this.setBurnTime(0.0);
            }
            try {
                final IEnergyGrid grid = this.getProxy().getEnergy();
                final double newPower = timePassed * 5.0;
                final double overFlow = grid.injectPower(newPower, Actionable.SIMULATE);
                grid.injectPower(Math.max(0.0, newPower - overFlow), Actionable.MODULATE);
                if (overFlow > 0.0) {
                    this.setBurnSpeed(this.getBurnSpeed() - ticksSinceLastCall);
                }
                else {
                    this.setBurnSpeed(this.getBurnSpeed() + ticksSinceLastCall);
                }
                this.setBurnSpeed(Math.max(20, Math.min(this.getBurnSpeed(), 200)));
                return (overFlow > 0.0) ? TickRateModulation.SLOWER : TickRateModulation.FASTER;
            }
            catch (final GridAccessException e) {
                this.setBurnSpeed(this.getBurnSpeed() - ticksSinceLastCall);
                this.setBurnSpeed(Math.max(20, Math.min(this.getBurnSpeed(), 200)));
                return TickRateModulation.SLOWER;
            }
        }
    }
    
    private void eatFuel() {
        final ItemStack is = this.inv.getStackInSlot(0);
        if (!is.func_190926_b()) {
            final int newBurnTime = TileEntityFurnace.func_145952_a(is);
            if (newBurnTime > 0 && is.func_190916_E() > 0) {
                this.setBurnTime(this.getBurnTime() + newBurnTime);
                this.setMaxBurnTime(this.getBurnTime());
                final Item fuelItem = is.func_77973_b();
                is.func_190918_g(1);
                if (is.func_190926_b()) {
                    this.inv.setStackInSlot(0, fuelItem.getContainerItem(is));
                }
                else {
                    this.inv.setStackInSlot(0, is);
                }
                this.saveChanges();
            }
        }
        if (this.getBurnTime() > 0.0) {
            try {
                this.getProxy().getTick().wakeDevice(this.getProxy().getNode());
            }
            catch (final GridAccessException ex) {}
        }
        if ((!this.isOn && this.getBurnTime() > 0.0) || (this.isOn && this.getBurnTime() <= 0.0)) {
            this.isOn = (this.getBurnTime() > 0.0);
            this.markForUpdate();
            if (this.func_145830_o()) {
                Platform.notifyBlocksOfNeighbors(this.field_145850_b, this.field_174879_c);
            }
        }
    }
    
    public int getBurnSpeed() {
        return this.burnSpeed;
    }
    
    private void setBurnSpeed(final int burnSpeed) {
        this.burnSpeed = burnSpeed;
    }
    
    public double getMaxBurnTime() {
        return this.maxBurnTime;
    }
    
    private void setMaxBurnTime(final double maxBurnTime) {
        this.maxBurnTime = maxBurnTime;
    }
    
    public double getBurnTime() {
        return this.burnTime;
    }
    
    private void setBurnTime(final double burnTime) {
        this.burnTime = burnTime;
    }
    
    private class FuelSlotFilter implements IAEItemFilter
    {
        @Override
        public boolean allowExtract(final IItemHandler inv, final int slot, final int amount) {
            return !TileEntityFurnace.func_145954_b(inv.getStackInSlot(slot));
        }
        
        @Override
        public boolean allowInsert(final IItemHandler inv, final int slot, final ItemStack stack) {
            return TileEntityFurnace.func_145954_b(stack);
        }
    }
}
