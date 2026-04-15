// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.misc;

import appeng.core.sync.GuiBridge;
import appeng.api.AEApi;
import javax.annotation.Nullable;
import net.minecraftforge.common.capabilities.Capability;
import appeng.api.config.Actionable;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.networking.crafting.ICraftingLink;
import com.google.common.collect.ImmutableSet;
import appeng.api.config.Upgrades;
import appeng.api.networking.crafting.ICraftingProviderHelper;
import net.minecraft.inventory.InventoryCrafting;
import appeng.api.networking.crafting.ICraftingPatternDetails;
import appeng.api.util.IConfigManager;
import net.minecraft.tileentity.TileEntity;
import appeng.util.inv.InvOperation;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.networking.IGridNode;
import net.minecraftforge.items.IItemHandler;
import appeng.api.util.DimensionalCoord;
import appeng.api.util.AECableType;
import appeng.api.util.AEPartLocation;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.EnumSet;
import appeng.util.Platform;
import net.minecraft.util.EnumFacing;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkChannelsChanged;
import appeng.helpers.DualityInterface;
import appeng.helpers.IPriorityHost;
import appeng.helpers.IInterfaceHost;
import appeng.util.inv.IInventoryDestination;
import appeng.api.networking.ticking.IGridTickable;
import appeng.tile.grid.AENetworkInvTile;

public class TileInterface extends AENetworkInvTile implements IGridTickable, IInventoryDestination, IInterfaceHost, IPriorityHost
{
    private final DualityInterface duality;
    private boolean omniDirectional;
    
    public TileInterface() {
        this.duality = new DualityInterface(this.getProxy(), this);
        this.omniDirectional = true;
    }
    
    @MENetworkEventSubscribe
    public void stateChange(final MENetworkChannelsChanged c) {
        this.duality.notifyNeighbors();
    }
    
    @MENetworkEventSubscribe
    public void stateChange(final MENetworkPowerStatusChange c) {
        this.duality.notifyNeighbors();
    }
    
    public void setSide(final EnumFacing facing) {
        if (Platform.isClient()) {
            return;
        }
        EnumFacing newForward = facing;
        if (!this.omniDirectional && this.getForward() == facing.func_176734_d()) {
            newForward = facing;
        }
        else if (!this.omniDirectional && (this.getForward() == facing || this.getForward() == facing.func_176734_d())) {
            this.omniDirectional = true;
        }
        else if (this.omniDirectional) {
            newForward = facing.func_176734_d();
            this.omniDirectional = false;
        }
        else {
            newForward = Platform.rotateAround(this.getForward(), facing);
        }
        if (this.omniDirectional) {
            this.setOrientation(EnumFacing.NORTH, EnumFacing.UP);
        }
        else {
            EnumFacing newUp = EnumFacing.UP;
            if (newForward == EnumFacing.UP || newForward == EnumFacing.DOWN) {
                newUp = EnumFacing.NORTH;
            }
            this.setOrientation(newForward, newUp);
        }
        this.configureNodeSides();
        this.markForUpdate();
        this.saveChanges();
    }
    
    private void configureNodeSides() {
        if (this.omniDirectional) {
            this.getProxy().setValidSides(EnumSet.allOf(EnumFacing.class));
        }
        else {
            this.getProxy().setValidSides((EnumSet<EnumFacing>)EnumSet.complementOf((EnumSet<Enum>)EnumSet.of((E)this.getForward())));
        }
    }
    
    @Override
    public void getDrops(final World w, final BlockPos pos, final List<ItemStack> drops) {
        this.duality.addDrops(drops);
    }
    
    @Override
    public void gridChanged() {
        this.duality.gridChanged();
    }
    
    @Override
    public void onReady() {
        this.configureNodeSides();
        super.onReady();
        this.duality.initialize();
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound data) {
        super.func_189515_b(data);
        data.func_74757_a("omniDirectional", this.omniDirectional);
        this.duality.writeToNBT(data);
        return data;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound data) {
        super.func_145839_a(data);
        this.omniDirectional = data.func_74767_n("omniDirectional");
        this.duality.readFromNBT(data);
    }
    
    @Override
    protected boolean readFromStream(final ByteBuf data) throws IOException {
        final boolean c = super.readFromStream(data);
        final boolean oldOmniDirectional = this.omniDirectional;
        this.omniDirectional = data.readBoolean();
        return oldOmniDirectional != this.omniDirectional || c;
    }
    
    @Override
    protected void writeToStream(final ByteBuf data) throws IOException {
        super.writeToStream(data);
        data.writeBoolean(this.omniDirectional);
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
    public boolean canInsert(final ItemStack stack) {
        return this.duality.canInsert(stack);
    }
    
    @Override
    public IItemHandler getInventoryByName(final String name) {
        return this.duality.getInventoryByName(name);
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
    public IItemHandler getInternalInventory() {
        return this.duality.getInternalInventory();
    }
    
    @Override
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removed, final ItemStack added) {
        this.duality.onChangeInventory(inv, slot, mc, removed, added);
    }
    
    @Override
    public DualityInterface getInterfaceDuality() {
        return this.duality;
    }
    
    @Override
    public EnumSet<EnumFacing> getTargets() {
        if (this.omniDirectional) {
            return EnumSet.allOf(EnumFacing.class);
        }
        return EnumSet.of(this.getForward());
    }
    
    @Override
    public TileEntity getTileEntity() {
        return this;
    }
    
    @Override
    public IConfigManager getConfigManager() {
        return this.duality.getConfigManager();
    }
    
    @Override
    public boolean pushPattern(final ICraftingPatternDetails patternDetails, final InventoryCrafting table) {
        return this.duality.pushPattern(patternDetails, table);
    }
    
    @Override
    public boolean isBusy() {
        return this.duality.isBusy();
    }
    
    @Override
    public void provideCrafting(final ICraftingProviderHelper craftingTracker) {
        this.duality.provideCrafting(craftingTracker);
    }
    
    @Override
    public int getInstalledUpgrades(final Upgrades u) {
        return this.duality.getInstalledUpgrades(u);
    }
    
    @Override
    public ImmutableSet<ICraftingLink> getRequestedJobs() {
        return this.duality.getRequestedJobs();
    }
    
    @Override
    public IAEItemStack injectCraftedItems(final ICraftingLink link, final IAEItemStack items, final Actionable mode) {
        return this.duality.injectCraftedItems(link, items, mode);
    }
    
    @Override
    public void jobStateChange(final ICraftingLink link) {
        this.duality.jobStateChange(link);
    }
    
    @Override
    public int getPriority() {
        return this.duality.getPriority();
    }
    
    @Override
    public void setPriority(final int newValue) {
        this.duality.setPriority(newValue);
    }
    
    public boolean isOmniDirectional() {
        return this.omniDirectional;
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return this.duality.hasCapability(capability, facing) || super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        final T result = this.duality.getCapability(capability, facing);
        if (result != null) {
            return result;
        }
        return super.getCapability(capability, facing);
    }
    
    @Override
    public ItemStack getItemStackRepresentation() {
        return AEApi.instance().definitions().blocks().iface().maybeStack(1).orElse(ItemStack.field_190927_a);
    }
    
    @Override
    public GuiBridge getGuiBridge() {
        return GuiBridge.GUI_INTERFACE;
    }
}
