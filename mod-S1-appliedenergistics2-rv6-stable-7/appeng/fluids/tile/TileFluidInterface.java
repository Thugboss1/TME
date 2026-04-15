// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.tile;

import appeng.core.sync.GuiBridge;
import appeng.api.AEApi;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import appeng.api.util.IConfigManager;
import appeng.api.config.Upgrades;
import javax.annotation.Nullable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.EnumFacing;
import java.util.EnumSet;
import appeng.api.util.DimensionalCoord;
import appeng.api.util.AECableType;
import appeng.api.util.AEPartLocation;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.networking.IGridNode;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkChannelsChanged;
import appeng.fluids.helper.DualityFluidInterface;
import appeng.helpers.IPriorityHost;
import appeng.fluids.helper.IFluidInterfaceHost;
import appeng.api.networking.ticking.IGridTickable;
import appeng.tile.grid.AENetworkTile;

public class TileFluidInterface extends AENetworkTile implements IGridTickable, IFluidInterfaceHost, IPriorityHost
{
    private final DualityFluidInterface duality;
    
    public TileFluidInterface() {
        this.duality = new DualityFluidInterface(this.getProxy(), this);
    }
    
    @MENetworkEventSubscribe
    public void stateChange(final MENetworkChannelsChanged c) {
        this.duality.notifyNeighbors();
    }
    
    @MENetworkEventSubscribe
    public void stateChange(final MENetworkPowerStatusChange c) {
        this.duality.notifyNeighbors();
    }
    
    @Override
    public TickingRequest getTickingRequest(final IGridNode node) {
        return this.duality.getTickingRequest(node);
    }
    
    @Override
    public TickRateModulation tickingRequest(final IGridNode node, final int ticksSinceLastCall) {
        return this.duality.tickingRequest(node, ticksSinceLastCall);
    }
    
    @Override
    public DualityFluidInterface getDualityFluidInterface() {
        return this.duality;
    }
    
    @Override
    public TileEntity getTileEntity() {
        return this;
    }
    
    @Override
    public void gridChanged() {
        this.duality.gridChanged();
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound data) {
        super.func_189515_b(data);
        this.duality.writeToNBT(data);
        return data;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound data) {
        super.func_145839_a(data);
        this.duality.readFromNBT(data);
    }
    
    @Override
    public AECableType getCableConnectionType(final AEPartLocation dir) {
        return this.duality.getCableConnectionType(dir);
    }
    
    @Override
    public DimensionalCoord getLocation() {
        return this.duality.getLocation();
    }
    
    @Override
    public EnumSet<EnumFacing> getTargets() {
        return EnumSet.allOf(EnumFacing.class);
    }
    
    @Override
    public int getPriority() {
        return this.duality.getPriority();
    }
    
    @Override
    public void setPriority(final int newValue) {
        this.duality.setPriority(newValue);
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return this.duality.hasCapability(capability, facing) || super.hasCapability((Capability)capability, facing);
    }
    
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        final T result = this.duality.getCapability(capability, facing);
        if (result != null) {
            return result;
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    @Override
    public int getInstalledUpgrades(final Upgrades u) {
        return this.duality.getInstalledUpgrades(u);
    }
    
    public IConfigManager getConfigManager() {
        return this.duality.getConfigManager();
    }
    
    public IItemHandler getInventoryByName(final String name) {
        return this.duality.getInventoryByName(name);
    }
    
    @Override
    public ItemStack getItemStackRepresentation() {
        return AEApi.instance().definitions().blocks().fluidIface().maybeStack(1).orElse(ItemStack.field_190927_a);
    }
    
    @Override
    public GuiBridge getGuiBridge() {
        return GuiBridge.GUI_FLUID_INTERFACE;
    }
}
