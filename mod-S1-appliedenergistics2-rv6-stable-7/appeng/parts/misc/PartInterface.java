// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.misc;

import appeng.api.AEApi;
import net.minecraftforge.common.capabilities.Capability;
import appeng.api.parts.IPartModel;
import appeng.api.config.Actionable;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.networking.crafting.ICraftingLink;
import com.google.common.collect.ImmutableSet;
import appeng.api.networking.crafting.ICraftingProviderHelper;
import net.minecraft.inventory.InventoryCrafting;
import appeng.api.networking.crafting.ICraftingPatternDetails;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import java.util.EnumSet;
import appeng.util.inv.InvOperation;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.networking.IGridNode;
import appeng.api.storage.IMEMonitor;
import appeng.api.storage.data.IAEStack;
import appeng.api.storage.IStorageChannel;
import appeng.core.sync.GuiBridge;
import appeng.util.Platform;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.items.IItemHandler;
import appeng.api.util.IConfigManager;
import appeng.api.util.AECableType;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.config.Upgrades;
import appeng.api.parts.IPartCollisionHelper;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkChannelsChanged;
import net.minecraft.item.ItemStack;
import appeng.helpers.DualityInterface;
import appeng.items.parts.PartModels;
import appeng.parts.PartModel;
import net.minecraft.util.ResourceLocation;
import appeng.helpers.IPriorityHost;
import appeng.util.inv.IAEAppEngInventory;
import appeng.helpers.IInterfaceHost;
import appeng.util.inv.IInventoryDestination;
import appeng.api.storage.IStorageMonitorable;
import appeng.api.networking.ticking.IGridTickable;
import appeng.parts.PartBasicState;

public class PartInterface extends PartBasicState implements IGridTickable, IStorageMonitorable, IInventoryDestination, IInterfaceHost, IAEAppEngInventory, IPriorityHost
{
    public static final ResourceLocation MODEL_BASE;
    @PartModels
    public static final PartModel MODELS_OFF;
    @PartModels
    public static final PartModel MODELS_ON;
    @PartModels
    public static final PartModel MODELS_HAS_CHANNEL;
    private final DualityInterface duality;
    
    public PartInterface(final ItemStack is) {
        super(is);
        this.duality = new DualityInterface(this.getProxy(), this);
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
    public void getBoxes(final IPartCollisionHelper bch) {
        bch.addBox(2.0, 2.0, 14.0, 14.0, 14.0, 16.0);
        bch.addBox(5.0, 5.0, 12.0, 11.0, 11.0, 14.0);
    }
    
    @Override
    public int getInstalledUpgrades(final Upgrades u) {
        return this.duality.getInstalledUpgrades(u);
    }
    
    @Override
    public void gridChanged() {
        this.duality.gridChanged();
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound data) {
        super.readFromNBT(data);
        this.duality.readFromNBT(data);
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound data) {
        super.writeToNBT(data);
        this.duality.writeToNBT(data);
    }
    
    @Override
    public void addToWorld() {
        super.addToWorld();
        this.duality.initialize();
    }
    
    @Override
    public void getDrops(final List<ItemStack> drops, final boolean wrenched) {
        this.duality.addDrops(drops);
    }
    
    @Override
    public float getCableConnectionLength(final AECableType cable) {
        return 4.0f;
    }
    
    @Override
    public IConfigManager getConfigManager() {
        return this.duality.getConfigManager();
    }
    
    @Override
    public IItemHandler getInventoryByName(final String name) {
        return this.duality.getInventoryByName(name);
    }
    
    @Override
    public boolean onPartActivate(final EntityPlayer p, final EnumHand hand, final Vec3d pos) {
        if (Platform.isServer()) {
            Platform.openGUI(p, this.getTileEntity(), this.getSide(), GuiBridge.GUI_INTERFACE);
        }
        return true;
    }
    
    @Override
    public boolean canInsert(final ItemStack stack) {
        return this.duality.canInsert(stack);
    }
    
    @Override
    public <T extends IAEStack<T>> IMEMonitor<T> getInventory(final IStorageChannel<T> channel) {
        return this.duality.getInventory(channel);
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
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removedStack, final ItemStack newStack) {
        this.duality.onChangeInventory(inv, slot, mc, removedStack, newStack);
    }
    
    @Override
    public DualityInterface getInterfaceDuality() {
        return this.duality;
    }
    
    @Override
    public EnumSet<EnumFacing> getTargets() {
        return EnumSet.of(this.getSide().getFacing());
    }
    
    @Override
    public TileEntity getTileEntity() {
        return super.getHost().getTile();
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
    
    @Override
    public IPartModel getStaticModels() {
        if (this.isActive() && this.isPowered()) {
            return PartInterface.MODELS_HAS_CHANNEL;
        }
        if (this.isPowered()) {
            return PartInterface.MODELS_ON;
        }
        return PartInterface.MODELS_OFF;
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capabilityClass) {
        return this.duality.hasCapability(capabilityClass, this.getSide().getFacing());
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capabilityClass) {
        return this.duality.getCapability(capabilityClass, this.getSide().getFacing());
    }
    
    @Override
    public ItemStack getItemStackRepresentation() {
        return AEApi.instance().definitions().parts().iface().maybeStack(1).orElse(ItemStack.field_190927_a);
    }
    
    @Override
    public GuiBridge getGuiBridge() {
        return GuiBridge.GUI_INTERFACE;
    }
    
    static {
        MODEL_BASE = new ResourceLocation("appliedenergistics2", "part/interface_base");
        MODELS_OFF = new PartModel(new ResourceLocation[] { PartInterface.MODEL_BASE, new ResourceLocation("appliedenergistics2", "part/interface_off") });
        MODELS_ON = new PartModel(new ResourceLocation[] { PartInterface.MODEL_BASE, new ResourceLocation("appliedenergistics2", "part/interface_on") });
        MODELS_HAS_CHANNEL = new PartModel(new ResourceLocation[] { PartInterface.MODEL_BASE, new ResourceLocation("appliedenergistics2", "part/interface_has_channel") });
    }
}
