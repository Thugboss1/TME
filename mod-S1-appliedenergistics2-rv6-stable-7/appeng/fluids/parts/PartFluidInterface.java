// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.parts;

import appeng.api.AEApi;
import net.minecraftforge.items.IItemHandler;
import appeng.api.util.IConfigManager;
import appeng.api.config.Upgrades;
import net.minecraftforge.common.capabilities.Capability;
import appeng.api.parts.IPartModel;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import java.util.EnumSet;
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
import appeng.api.util.AECableType;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.parts.IPartCollisionHelper;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkChannelsChanged;
import net.minecraft.item.ItemStack;
import appeng.fluids.helper.DualityFluidInterface;
import appeng.items.parts.PartModels;
import appeng.parts.PartModel;
import net.minecraft.util.ResourceLocation;
import appeng.helpers.IPriorityHost;
import appeng.fluids.helper.IFluidInterfaceHost;
import appeng.api.storage.IStorageMonitorable;
import appeng.api.networking.ticking.IGridTickable;
import appeng.parts.PartBasicState;

public class PartFluidInterface extends PartBasicState implements IGridTickable, IStorageMonitorable, IFluidInterfaceHost, IPriorityHost
{
    public static final ResourceLocation MODEL_BASE;
    @PartModels
    public static final PartModel MODELS_OFF;
    @PartModels
    public static final PartModel MODELS_ON;
    @PartModels
    public static final PartModel MODELS_HAS_CHANNEL;
    private final DualityFluidInterface duality;
    
    public PartFluidInterface(final ItemStack is) {
        super(is);
        this.duality = new DualityFluidInterface(this.getProxy(), this);
    }
    
    @Override
    public DualityFluidInterface getDualityFluidInterface() {
        return this.duality;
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
    public float getCableConnectionLength(final AECableType cable) {
        return 4.0f;
    }
    
    @Override
    public boolean onPartActivate(final EntityPlayer p, final EnumHand hand, final Vec3d pos) {
        if (Platform.isServer()) {
            Platform.openGUI(p, this.getTileEntity(), this.getSide(), GuiBridge.GUI_FLUID_INTERFACE);
        }
        return true;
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
    public EnumSet<EnumFacing> getTargets() {
        return EnumSet.of(this.getSide().getFacing());
    }
    
    @Override
    public TileEntity getTileEntity() {
        return super.getHost().getTile();
    }
    
    @Override
    public IPartModel getStaticModels() {
        if (this.isActive() && this.isPowered()) {
            return PartFluidInterface.MODELS_HAS_CHANNEL;
        }
        if (this.isPowered()) {
            return PartFluidInterface.MODELS_ON;
        }
        return PartFluidInterface.MODELS_OFF;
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
    public boolean hasCapability(final Capability<?> capabilityClass) {
        return this.duality.hasCapability(capabilityClass, this.getSide().getFacing());
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capabilityClass) {
        return this.duality.getCapability(capabilityClass, this.getSide().getFacing());
    }
    
    @Override
    public int getInstalledUpgrades(final Upgrades u) {
        return this.duality.getInstalledUpgrades(u);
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
    public ItemStack getItemStackRepresentation() {
        return AEApi.instance().definitions().parts().fluidIface().maybeStack(1).orElse(ItemStack.field_190927_a);
    }
    
    @Override
    public GuiBridge getGuiBridge() {
        return GuiBridge.GUI_FLUID_INTERFACE;
    }
    
    static {
        MODEL_BASE = new ResourceLocation("appliedenergistics2", "part/fluid_interface_base");
        MODELS_OFF = new PartModel(new ResourceLocation[] { PartFluidInterface.MODEL_BASE, new ResourceLocation("appliedenergistics2", "part/fluid_interface_off") });
        MODELS_ON = new PartModel(new ResourceLocation[] { PartFluidInterface.MODEL_BASE, new ResourceLocation("appliedenergistics2", "part/fluid_interface_on") });
        MODELS_HAS_CHANNEL = new PartModel(new ResourceLocation[] { PartFluidInterface.MODEL_BASE, new ResourceLocation("appliedenergistics2", "part/fluid_interface_has_channel") });
    }
}
