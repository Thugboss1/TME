// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.part;

import thaumicenergistics.integration.appeng.ThEPartModel;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkChannelsChanged;
import appeng.api.util.AECableType;
import appeng.api.parts.IPartCollisionHelper;
import thaumcraft.api.aspects.IAspectContainer;
import thaumicenergistics.integration.appeng.grid.EssentiaContainerAdapter;
import java.util.Collections;
import java.util.List;
import appeng.api.storage.IStorageChannel;
import thaumicenergistics.client.gui.GuiHandler;
import thaumicenergistics.init.ModGUIs;
import thaumicenergistics.util.ForgeUtil;
import thaumicenergistics.util.AEUtil;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.networking.IGrid;
import appeng.api.networking.events.MENetworkEvent;
import appeng.api.networking.events.MENetworkCellArrayUpdate;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import appeng.api.storage.ICellInventory;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.storage.IBaseMonitor;
import appeng.api.networking.ticking.TickRateModulation;
import thaumicenergistics.api.ThEApi;
import appeng.api.networking.ticking.TickingRequest;
import javax.annotation.Nonnull;
import appeng.api.networking.IGridNode;
import thaumicenergistics.item.ItemPartBase;
import thaumicenergistics.item.part.ItemEssentiaStorageBus;
import appeng.api.storage.IMEInventoryHandler;
import appeng.api.parts.IPartModel;
import net.minecraft.util.ResourceLocation;
import thaumicenergistics.api.storage.IAEEssentiaStack;
import appeng.api.storage.IMEMonitorHandlerReceiver;
import appeng.api.storage.ICellContainer;

public class PartEssentiaStorageBus extends PartSharedEssentiaBus implements ICellContainer, IMEMonitorHandlerReceiver<IAEEssentiaStack>
{
    public static ResourceLocation[] MODELS;
    private static IPartModel MODEL_ON;
    private static IPartModel MODEL_OFF;
    private static IPartModel MODEL_HAS_CHANNEL;
    private IMEInventoryHandler<IAEEssentiaStack> handler;
    private boolean wasActive;
    
    public PartEssentiaStorageBus(final ItemEssentiaStorageBus item) {
        super(item, 63, 5);
        this.wasActive = false;
    }
    
    @Nonnull
    public TickingRequest getTickingRequest(@Nonnull final IGridNode node) {
        return new TickingRequest(ThEApi.instance().config().tickTimeEssentiaStorageBusMin(), ThEApi.instance().config().tickTimeEssentiaStorageBusMax(), false, false);
    }
    
    public boolean canWork() {
        return false;
    }
    
    @Nonnull
    public TickRateModulation tickingRequest(@Nonnull final IGridNode node, final int ticksSinceLastCall) {
        if (!this.canWork()) {
            return TickRateModulation.IDLE;
        }
        return TickRateModulation.SLOWER;
    }
    
    public void postChange(final IBaseMonitor<IAEEssentiaStack> monitor, final Iterable<IAEEssentiaStack> change, final IActionSource actionSource) {
    }
    
    public void onListUpdate() {
    }
    
    public void saveChanges(final ICellInventory<?> iCellInventory) {
    }
    
    public void onNeighborChanged(final IBlockAccess access, final BlockPos pos, final BlockPos neighbor) {
        if (pos == null || neighbor == null) {
            return;
        }
        if (pos.func_177972_a(this.side.getFacing()).equals((Object)neighbor) && this.getGridNode() != null) {
            final IGrid grid = this.getGridNode().getGrid();
            if (grid != null) {
                grid.postEvent((MENetworkEvent)new MENetworkCellArrayUpdate());
            }
        }
        super.onNeighborChanged(access, pos, neighbor);
    }
    
    public boolean onActivate(final EntityPlayer player, final EnumHand hand, final Vec3d vec3d) {
        if (player.func_70093_af() && AEUtil.isWrench(player.func_184586_b(hand), player, this.getTile().func_174877_v())) {
            return false;
        }
        if (ForgeUtil.isServer()) {
            GuiHandler.openGUI(ModGUIs.ESSENTIA_STORAGE_BUS, player, this.hostTile.func_174877_v(), this.side);
        }
        return true;
    }
    
    public void blinkCell(final int slot) {
    }
    
    public List<IMEInventoryHandler> getCellArray(final IStorageChannel<?> channel) {
        if (channel != this.getChannel() || this.getHandler() == null) {
            return Collections.emptyList();
        }
        return (List<IMEInventoryHandler>)Collections.singletonList(this.getHandler());
    }
    
    public int getPriority() {
        return 0;
    }
    
    public boolean isValid(final Object verificationToken) {
        return this.handler == verificationToken;
    }
    
    @Nonnull
    public IPartModel getStaticModels() {
        if (!this.isPowered()) {
            return PartEssentiaStorageBus.MODEL_OFF;
        }
        if (this.isActive()) {
            return PartEssentiaStorageBus.MODEL_HAS_CHANNEL;
        }
        return PartEssentiaStorageBus.MODEL_ON;
    }
    
    private IMEInventoryHandler<IAEEssentiaStack> getHandler() {
        if (this.getConnectedContainer() != null) {
            return this.handler = (IMEInventoryHandler<IAEEssentiaStack>)new EssentiaContainerAdapter(this.getConnectedContainer(), this.config);
        }
        return null;
    }
    
    private IAspectContainer getConnectedContainer() {
        return (this.getConnectedTE() instanceof IAspectContainer) ? this.getConnectedTE() : null;
    }
    
    public void getBoxes(final IPartCollisionHelper box) {
        box.addBox(3.0, 3.0, 15.0, 13.0, 13.0, 16.0);
        box.addBox(2.0, 2.0, 14.0, 14.0, 14.0, 15.0);
        box.addBox(5.0, 5.0, 12.0, 11.0, 11.0, 14.0);
    }
    
    @Override
    public float getCableConnectionLength(final AECableType aeCableType) {
        return 4.0f;
    }
    
    @MENetworkEventSubscribe
    public void updateChannels(final MENetworkChannelsChanged changedChannels) {
        final boolean currentActive = this.getGridNode().isActive();
        if (this.wasActive != currentActive) {
            this.wasActive = currentActive;
            this.gridNode.getGrid().postEvent((MENetworkEvent)new MENetworkCellArrayUpdate());
            this.host.markForUpdate();
        }
    }
    
    static {
        PartEssentiaStorageBus.MODELS = new ResourceLocation[] { new ResourceLocation("thaumicenergistics", "part/essentia_storage_bus/base"), new ResourceLocation("thaumicenergistics", "part/essentia_storage_bus/on"), new ResourceLocation("thaumicenergistics", "part/essentia_storage_bus/off"), new ResourceLocation("thaumicenergistics", "part/essentia_storage_bus/has_channel") };
        PartEssentiaStorageBus.MODEL_ON = (IPartModel)new ThEPartModel(new ResourceLocation[] { PartEssentiaStorageBus.MODELS[0], PartEssentiaStorageBus.MODELS[1] });
        PartEssentiaStorageBus.MODEL_OFF = (IPartModel)new ThEPartModel(new ResourceLocation[] { PartEssentiaStorageBus.MODELS[0], PartEssentiaStorageBus.MODELS[2] });
        PartEssentiaStorageBus.MODEL_HAS_CHANNEL = (IPartModel)new ThEPartModel(new ResourceLocation[] { PartEssentiaStorageBus.MODELS[0], PartEssentiaStorageBus.MODELS[3] });
    }
}
