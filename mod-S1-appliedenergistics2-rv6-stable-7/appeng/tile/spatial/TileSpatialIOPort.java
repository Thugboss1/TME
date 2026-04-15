// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.spatial;

import appeng.util.inv.InvOperation;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import appeng.api.util.DimensionalCoord;
import appeng.api.util.AECableType;
import appeng.api.util.AEPartLocation;
import appeng.api.implementations.TransitionResult;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.api.networking.IGrid;
import appeng.api.util.WorldCoord;
import appeng.api.networking.events.MENetworkEvent;
import appeng.api.networking.IGridHost;
import appeng.api.networking.events.MENetworkSpatialEvent;
import appeng.api.config.PowerMultiplier;
import appeng.api.config.Actionable;
import appeng.api.networking.IGridCache;
import appeng.api.networking.spatial.ISpatialCache;
import appeng.me.cache.SpatialPylonCache;
import appeng.api.implementations.items.ISpatialStorageCell;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import appeng.hooks.TickHandler;
import appeng.util.Platform;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.networking.GridFlags;
import appeng.util.inv.filter.IAEItemFilter;
import appeng.util.inv.WrapperFilteredItemHandler;
import appeng.util.inv.IAEAppEngInventory;
import appeng.api.config.YesNo;
import net.minecraftforge.items.IItemHandler;
import appeng.tile.inventory.AppEngInternalInventory;
import appeng.util.IWorldCallable;
import appeng.tile.grid.AENetworkInvTile;

public class TileSpatialIOPort extends AENetworkInvTile implements IWorldCallable<Void>
{
    private final AppEngInternalInventory inv;
    private final IItemHandler invExt;
    private YesNo lastRedstoneState;
    
    public TileSpatialIOPort() {
        this.inv = new AppEngInternalInventory(this, 2);
        this.invExt = (IItemHandler)new WrapperFilteredItemHandler((IItemHandler)this.inv, new SpatialIOFilter());
        this.lastRedstoneState = YesNo.UNDECIDED;
        this.getProxy().setFlags(GridFlags.REQUIRE_CHANNEL);
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound data) {
        super.func_189515_b(data);
        data.func_74768_a("lastRedstoneState", this.lastRedstoneState.ordinal());
        return data;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound data) {
        super.func_145839_a(data);
        if (data.func_74764_b("lastRedstoneState")) {
            this.lastRedstoneState = YesNo.values()[data.func_74762_e("lastRedstoneState")];
        }
    }
    
    public boolean getRedstoneState() {
        if (this.lastRedstoneState == YesNo.UNDECIDED) {
            this.updateRedstoneState();
        }
        return this.lastRedstoneState == YesNo.YES;
    }
    
    public void updateRedstoneState() {
        final YesNo currentState = (this.field_145850_b.func_175687_A(this.field_174879_c) != 0) ? YesNo.YES : YesNo.NO;
        if (this.lastRedstoneState != currentState) {
            this.lastRedstoneState = currentState;
            if (this.lastRedstoneState == YesNo.YES) {
                this.triggerTransition();
            }
        }
    }
    
    private void triggerTransition() {
        if (Platform.isServer()) {
            final ItemStack cell = this.inv.getStackInSlot(0);
            if (this.isSpatialCell(cell)) {
                TickHandler.INSTANCE.addCallable(null, this);
            }
        }
    }
    
    private boolean isSpatialCell(final ItemStack cell) {
        if (!cell.func_190926_b() && cell.func_77973_b() instanceof ISpatialStorageCell) {
            final ISpatialStorageCell sc = (ISpatialStorageCell)cell.func_77973_b();
            return sc != null && sc.isSpatialStorage(cell);
        }
        return false;
    }
    
    @Override
    public Void call(final World world) throws Exception {
        final ItemStack cell = this.inv.getStackInSlot(0);
        if (this.isSpatialCell(cell) && this.inv.getStackInSlot(1).func_190926_b()) {
            final IGrid gi = this.getProxy().getGrid();
            final IEnergyGrid energy = this.getProxy().getEnergy();
            final ISpatialStorageCell sc = (ISpatialStorageCell)cell.func_77973_b();
            final SpatialPylonCache spc = gi.getCache(ISpatialCache.class);
            if (spc.hasRegion() && spc.isValidRegion()) {
                final double req = (double)spc.requiredPower();
                final double pr = energy.extractAEPower(req, Actionable.SIMULATE, PowerMultiplier.CONFIG);
                if (Math.abs(pr - req) < req * 0.001) {
                    final MENetworkEvent res = gi.postEvent(new MENetworkSpatialEvent(this, req));
                    if (!res.isCanceled()) {
                        int playerId = -1;
                        if (this.getProxy().getSecurity().isAvailable()) {
                            playerId = this.getProxy().getSecurity().getOwner();
                        }
                        final TransitionResult tr = sc.doSpatialTransition(cell, this.field_145850_b, spc.getMin(), spc.getMax(), playerId);
                        if (tr.success) {
                            energy.extractAEPower(req, Actionable.MODULATE, PowerMultiplier.CONFIG);
                            this.inv.setStackInSlot(0, ItemStack.field_190927_a);
                            this.inv.setStackInSlot(1, cell);
                        }
                    }
                }
            }
        }
        return null;
    }
    
    @Override
    public AECableType getCableConnectionType(final AEPartLocation dir) {
        return AECableType.SMART;
    }
    
    @Override
    public DimensionalCoord getLocation() {
        return new DimensionalCoord(this);
    }
    
    @Nonnull
    @Override
    protected IItemHandler getItemHandlerForSide(@Nonnull final EnumFacing side) {
        return this.invExt;
    }
    
    @Override
    public IItemHandler getInternalInventory() {
        return (IItemHandler)this.inv;
    }
    
    @Override
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removed, final ItemStack added) {
    }
    
    private class SpatialIOFilter implements IAEItemFilter
    {
        @Override
        public boolean allowExtract(final IItemHandler inv, final int slot, final int amount) {
            return slot == 1;
        }
        
        @Override
        public boolean allowInsert(final IItemHandler inv, final int slot, final ItemStack stack) {
            return slot == 0 && TileSpatialIOPort.this.isSpatialCell(stack);
        }
    }
}
