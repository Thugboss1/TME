// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.part;

import thaumicenergistics.integration.appeng.ThEPartModel;
import appeng.api.parts.IPartCollisionHelper;
import thaumicenergistics.client.gui.GuiHandler;
import thaumicenergistics.init.ModGUIs;
import thaumicenergistics.util.ForgeUtil;
import thaumicenergistics.util.AEUtil;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.storage.IMEMonitor;
import thaumcraft.api.aspects.Aspect;
import appeng.api.config.Actionable;
import thaumicenergistics.api.storage.IAEEssentiaStack;
import appeng.api.storage.data.IAEStack;
import thaumicenergistics.integration.appeng.AEEssentiaStack;
import appeng.api.storage.IStorageChannel;
import appeng.api.networking.storage.IStorageGrid;
import thaumicenergistics.api.EssentiaStack;
import appeng.api.networking.ticking.TickRateModulation;
import thaumcraft.api.aspects.IAspectContainer;
import thaumicenergistics.api.ThEApi;
import appeng.api.networking.ticking.TickingRequest;
import javax.annotation.Nonnull;
import appeng.api.networking.IGridNode;
import thaumicenergistics.item.ItemPartBase;
import thaumicenergistics.item.part.ItemEssentiaImportBus;
import appeng.api.parts.IPartModel;
import net.minecraft.util.ResourceLocation;

public class PartEssentiaImportBus extends PartSharedEssentiaBus
{
    public static ResourceLocation[] MODELS;
    private static IPartModel MODEL_ON;
    private static IPartModel MODEL_OFF;
    private static IPartModel MODEL_HAS_CHANNEL;
    
    public PartEssentiaImportBus(final ItemEssentiaImportBus item) {
        super(item);
    }
    
    @Nonnull
    public TickingRequest getTickingRequest(@Nonnull final IGridNode node) {
        return new TickingRequest(ThEApi.instance().config().tickTimeEssentiaImportBusMin(), ThEApi.instance().config().tickTimeEssentiaImportBusMax(), false, false);
    }
    
    @Override
    public boolean canWork() {
        return this.getConnectedTE() instanceof IAspectContainer;
    }
    
    @Nonnull
    public TickRateModulation tickingRequest(@Nonnull final IGridNode node, final int ticksSinceLastCall) {
        if (!this.canWork()) {
            return TickRateModulation.IDLE;
        }
        final IAspectContainer container = (IAspectContainer)this.getConnectedTE();
        for (final Aspect aspect : container.getAspects().getAspects()) {
            if (!this.config.hasAspects() || this.config.isInFilter(aspect)) {
                final EssentiaStack inContainer = new EssentiaStack(aspect, Math.min(container.containerContains(aspect), this.calculateAmountToSend()));
                final IStorageGrid storageGrid = (IStorageGrid)this.getGridNode().getGrid().getCache((Class)IStorageGrid.class);
                final IMEMonitor<IAEEssentiaStack> storage = (IMEMonitor<IAEEssentiaStack>)storageGrid.getInventory((IStorageChannel)this.getChannel());
                final AEEssentiaStack toInsert = AEEssentiaStack.fromEssentiaStack(inContainer);
                if (storage.canAccept((IAEStack)toInsert)) {
                    final IAEEssentiaStack notInserted = (IAEEssentiaStack)storage.injectItems((IAEStack)toInsert, Actionable.SIMULATE, this.source);
                    if (notInserted != null && notInserted.getStackSize() > 0L) {
                        toInsert.decStackSize(notInserted.getStackSize());
                    }
                    container.takeFromContainer(toInsert.getAspect(), (int)toInsert.getStackSize());
                    storage.injectItems((IAEStack)toInsert, Actionable.MODULATE, this.source);
                    return TickRateModulation.FASTER;
                }
            }
        }
        return TickRateModulation.SLOWER;
    }
    
    @Nonnull
    public IPartModel getStaticModels() {
        if (!this.isPowered()) {
            return PartEssentiaImportBus.MODEL_OFF;
        }
        if (this.isActive()) {
            return PartEssentiaImportBus.MODEL_HAS_CHANNEL;
        }
        return PartEssentiaImportBus.MODEL_ON;
    }
    
    @Override
    public boolean onActivate(final EntityPlayer player, final EnumHand hand, final Vec3d vec3d) {
        if (player.func_70093_af() && AEUtil.isWrench(player.func_184586_b(hand), player, this.getTile().func_174877_v())) {
            return false;
        }
        if (ForgeUtil.isServer()) {
            GuiHandler.openGUI(ModGUIs.ESSENTIA_IMPORT_BUS, player, this.hostTile.func_174877_v(), this.side);
        }
        return true;
    }
    
    @Override
    public void getBoxes(final IPartCollisionHelper box) {
        box.addBox(6.0, 6.0, 11.0, 10.0, 10.0, 13.0);
        box.addBox(5.0, 5.0, 13.0, 11.0, 11.0, 14.0);
        box.addBox(4.0, 4.0, 14.0, 12.0, 12.0, 16.0);
    }
    
    static {
        PartEssentiaImportBus.MODELS = new ResourceLocation[] { new ResourceLocation("thaumicenergistics", "part/essentia_import_bus/base"), new ResourceLocation("thaumicenergistics", "part/essentia_import_bus/on"), new ResourceLocation("thaumicenergistics", "part/essentia_import_bus/off"), new ResourceLocation("thaumicenergistics", "part/essentia_import_bus/has_channel") };
        PartEssentiaImportBus.MODEL_ON = (IPartModel)new ThEPartModel(new ResourceLocation[] { PartEssentiaImportBus.MODELS[0], PartEssentiaImportBus.MODELS[1] });
        PartEssentiaImportBus.MODEL_OFF = (IPartModel)new ThEPartModel(new ResourceLocation[] { PartEssentiaImportBus.MODELS[0], PartEssentiaImportBus.MODELS[2] });
        PartEssentiaImportBus.MODEL_HAS_CHANNEL = (IPartModel)new ThEPartModel(new ResourceLocation[] { PartEssentiaImportBus.MODELS[0], PartEssentiaImportBus.MODELS[3] });
    }
}
