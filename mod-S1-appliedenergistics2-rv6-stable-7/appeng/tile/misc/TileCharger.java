// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.misc;

import appeng.api.definitions.IItemDefinition;
import appeng.api.implementations.items.IAEItemPowerStorage;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.core.settings.TickRates;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.networking.IGridNode;
import java.util.List;
import java.util.ArrayList;
import appeng.util.Platform;
import net.minecraft.tileentity.TileEntity;
import appeng.api.util.DimensionalCoord;
import net.minecraft.entity.player.EntityPlayer;
import appeng.me.GridAccessException;
import appeng.util.inv.InvOperation;
import net.minecraftforge.items.IItemHandler;
import appeng.api.definitions.IMaterials;
import appeng.api.config.PowerMultiplier;
import appeng.api.AEApi;
import appeng.api.config.Actionable;
import appeng.api.config.PowerUnits;
import java.io.IOException;
import appeng.api.storage.data.IAEItemStack;
import net.minecraft.item.ItemStack;
import appeng.util.item.AEItemStack;
import io.netty.buffer.ByteBuf;
import appeng.api.util.AECableType;
import appeng.api.util.AEPartLocation;
import appeng.api.networking.GridFlags;
import java.util.EnumSet;
import net.minecraft.util.EnumFacing;
import appeng.util.inv.filter.IAEItemFilter;
import appeng.util.inv.IAEAppEngInventory;
import appeng.tile.inventory.AppEngInternalInventory;
import appeng.api.networking.ticking.IGridTickable;
import appeng.api.implementations.tiles.ICrankable;
import appeng.tile.grid.AENetworkPowerTile;

public class TileCharger extends AENetworkPowerTile implements ICrankable, IGridTickable
{
    private static final int POWER_MAXIMUM_AMOUNT = 1600;
    private static final int POWER_THRESHOLD = 1599;
    private static final int POWER_PER_CRANK_TURN = 160;
    private final AppEngInternalInventory inv;
    
    public TileCharger() {
        this.inv = new AppEngInternalInventory(this, 1, 1, new ChargerInvFilter());
        this.getProxy().setValidSides(EnumSet.noneOf(EnumFacing.class));
        this.getProxy().setFlags(new GridFlags[0]);
        this.setInternalMaxPower(1600.0);
        this.getProxy().setIdlePowerUsage(0.0);
    }
    
    @Override
    public AECableType getCableConnectionType(final AEPartLocation dir) {
        return AECableType.COVERED;
    }
    
    @Override
    protected boolean readFromStream(final ByteBuf data) throws IOException {
        final boolean c = super.readFromStream(data);
        try {
            final IAEItemStack item = AEItemStack.fromPacket(data);
            final ItemStack is = item.createItemStack();
            this.inv.setStackInSlot(0, is);
        }
        catch (final Throwable t) {
            this.inv.setStackInSlot(0, ItemStack.field_190927_a);
        }
        return c;
    }
    
    @Override
    protected void writeToStream(final ByteBuf data) throws IOException {
        super.writeToStream(data);
        final AEItemStack is = AEItemStack.fromItemStack(this.inv.getStackInSlot(0));
        if (is != null) {
            is.writeToPacket(data);
        }
    }
    
    @Override
    public void setOrientation(final EnumFacing inForward, final EnumFacing inUp) {
        super.setOrientation(inForward, inUp);
        this.getProxy().setValidSides(EnumSet.of(this.getUp(), this.getUp().func_176734_d()));
        this.setPowerSides(EnumSet.of(this.getUp(), this.getUp().func_176734_d()));
    }
    
    @Override
    public boolean requiresTESR() {
        return true;
    }
    
    @Override
    public boolean canTurn() {
        return this.getInternalCurrentPower() < this.getInternalMaxPower();
    }
    
    @Override
    public void applyTurn() {
        this.injectExternalPower(PowerUnits.AE, 160.0, Actionable.MODULATE);
        final ItemStack myItem = this.inv.getStackInSlot(0);
        if (this.getInternalCurrentPower() > 1599.0) {
            final IMaterials materials = AEApi.instance().definitions().materials();
            if (materials.certusQuartzCrystal().isSameAs(myItem)) {
                this.extractAEPower(this.getInternalMaxPower(), Actionable.MODULATE, PowerMultiplier.CONFIG);
                materials.certusQuartzCrystalCharged().maybeStack(myItem.func_190916_E()).ifPresent(charged -> this.inv.setStackInSlot(0, charged));
            }
        }
    }
    
    @Override
    public boolean canCrankAttach(final EnumFacing directionToCrank) {
        return this.getUp() == directionToCrank || this.getUp().func_176734_d() == directionToCrank;
    }
    
    @Override
    public IItemHandler getInternalInventory() {
        return (IItemHandler)this.inv;
    }
    
    @Override
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removed, final ItemStack added) {
        try {
            this.getProxy().getTick().wakeDevice(this.getProxy().getNode());
        }
        catch (final GridAccessException ex) {}
        this.markForUpdate();
    }
    
    public void activate(final EntityPlayer player) {
        if (!Platform.hasPermissions(new DimensionalCoord(this), player)) {
            return;
        }
        final ItemStack myItem = this.inv.getStackInSlot(0);
        if (myItem.func_190926_b()) {
            ItemStack held = player.field_71071_by.func_70448_g();
            if (AEApi.instance().definitions().materials().certusQuartzCrystal().isSameAs(held) || Platform.isChargeable(held)) {
                held = player.field_71071_by.func_70298_a(player.field_71071_by.field_70461_c, 1);
                this.inv.setStackInSlot(0, held);
            }
        }
        else {
            final List<ItemStack> drops = new ArrayList<ItemStack>();
            drops.add(myItem);
            this.inv.setStackInSlot(0, ItemStack.field_190927_a);
            Platform.spawnDrops(this.field_145850_b, this.field_174879_c.func_177972_a(this.getForward()), drops);
        }
    }
    
    @Override
    public TickingRequest getTickingRequest(final IGridNode node) {
        return new TickingRequest(TickRates.Charger.getMin(), TickRates.Charger.getMin(), false, true);
    }
    
    @Override
    public TickRateModulation tickingRequest(final IGridNode node, final int TicksSinceLastCall) {
        return this.doWork() ? TickRateModulation.FASTER : TickRateModulation.SLEEP;
    }
    
    private boolean doWork() {
        final ItemStack myItem = this.inv.getStackInSlot(0);
        boolean changed = false;
        if (!myItem.func_190926_b()) {
            final IMaterials materials = AEApi.instance().definitions().materials();
            if (Platform.isChargeable(myItem)) {
                final IAEItemPowerStorage ps = (IAEItemPowerStorage)myItem.func_77973_b();
                if (ps.getAEMaxPower(myItem) > ps.getAECurrentPower(myItem)) {
                    final double chargeRate = AEApi.instance().registries().charger().getChargeRate(myItem.func_77973_b());
                    double extractedAmount = this.extractAEPower(chargeRate, Actionable.MODULATE, PowerMultiplier.CONFIG);
                    final double missingChargeRate = chargeRate - extractedAmount;
                    final double missingAEPower = ps.getAEMaxPower(myItem) - ps.getAECurrentPower(myItem);
                    final double toExtract = Math.min(missingChargeRate, missingAEPower);
                    try {
                        extractedAmount += this.getProxy().getEnergy().extractAEPower(toExtract, Actionable.MODULATE, PowerMultiplier.ONE);
                    }
                    catch (final GridAccessException ex) {}
                    if (extractedAmount > 0.0) {
                        final double adjustment = ps.injectAEPower(myItem, extractedAmount, Actionable.MODULATE);
                        this.setInternalCurrentPower(this.getInternalCurrentPower() + adjustment);
                        changed = true;
                    }
                }
            }
            else if (this.getInternalCurrentPower() > 1599.0 && materials.certusQuartzCrystal().isSameAs(myItem) && Platform.getRandomFloat() > 0.8f) {
                this.extractAEPower(this.getInternalMaxPower(), Actionable.MODULATE, PowerMultiplier.CONFIG);
                materials.certusQuartzCrystalCharged().maybeStack(myItem.func_190916_E()).ifPresent(charged -> this.inv.setStackInSlot(0, charged));
                changed = true;
            }
        }
        if (this.getInternalCurrentPower() < 1599.0) {
            try {
                final double toExtract2 = Math.min(800.0, this.getInternalMaxPower() - this.getInternalCurrentPower());
                final double extracted = this.getProxy().getEnergy().extractAEPower(toExtract2, Actionable.MODULATE, PowerMultiplier.ONE);
                this.injectExternalPower(PowerUnits.AE, extracted, Actionable.MODULATE);
            }
            catch (final GridAccessException ex2) {}
            changed = true;
        }
        if (changed) {
            this.markForUpdate();
        }
        return true;
    }
    
    private class ChargerInvFilter implements IAEItemFilter
    {
        @Override
        public boolean allowInsert(final IItemHandler inv, final int i, final ItemStack itemstack) {
            final IItemDefinition cert = AEApi.instance().definitions().materials().certusQuartzCrystal();
            return Platform.isChargeable(itemstack) || cert.isSameAs(itemstack);
        }
        
        @Override
        public boolean allowExtract(final IItemHandler inv, final int slotIndex, final int amount) {
            final ItemStack extractedItem = inv.getStackInSlot(slotIndex);
            if (Platform.isChargeable(extractedItem)) {
                final IAEItemPowerStorage ips = (IAEItemPowerStorage)extractedItem.func_77973_b();
                if (ips.getAECurrentPower(extractedItem) >= ips.getAEMaxPower(extractedItem)) {
                    return true;
                }
            }
            return AEApi.instance().definitions().materials().certusQuartzCrystalCharged().isSameAs(extractedItem);
        }
    }
}
