// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.part;

import thaumicenergistics.integration.appeng.ThEPartModel;
import thaumicenergistics.client.gui.GuiHandler;
import thaumicenergistics.init.ModGUIs;
import thaumicenergistics.util.ForgeUtil;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import appeng.api.storage.IMEMonitor;
import thaumicenergistics.util.ThELog;
import appeng.api.storage.data.IAEStack;
import appeng.api.config.Actionable;
import thaumicenergistics.api.storage.IAEEssentiaStack;
import appeng.api.storage.IMEInventory;
import thaumicenergistics.util.AEUtil;
import thaumcraft.api.aspects.Aspect;
import appeng.api.storage.IStorageChannel;
import appeng.api.networking.storage.IStorageGrid;
import thaumcraft.api.aspects.IAspectContainer;
import appeng.api.networking.ticking.TickRateModulation;
import thaumicenergistics.api.ThEApi;
import appeng.api.networking.ticking.TickingRequest;
import javax.annotation.Nonnull;
import appeng.api.networking.IGridNode;
import thaumicenergistics.item.ItemPartBase;
import thaumicenergistics.item.part.ItemEssentiaExportBus;
import appeng.api.parts.IPartModel;
import net.minecraft.util.ResourceLocation;

public class PartEssentiaExportBus extends PartSharedEssentiaBus
{
    public static ResourceLocation[] MODELS;
    private static IPartModel MODEL_ON;
    private static IPartModel MODEL_OFF;
    private static IPartModel MODEL_HAS_CHANNEL;
    private boolean reportedWarning;
    
    public PartEssentiaExportBus(final ItemEssentiaExportBus item) {
        super(item);
        this.reportedWarning = false;
    }
    
    @Nonnull
    public TickingRequest getTickingRequest(@Nonnull final IGridNode node) {
        return new TickingRequest(ThEApi.instance().config().tickTimeEssentiaExportBusMin(), ThEApi.instance().config().tickTimeEssentiaExportBusMax(), false, false);
    }
    
    @Override
    public boolean canWork() {
        return this.getConnectedTE() != null && this.config.hasAspects();
    }
    
    @Nonnull
    public TickRateModulation tickingRequest(@Nonnull final IGridNode node, final int ticksSinceLastCall) {
        if (!this.canWork()) {
            return TickRateModulation.IDLE;
        }
        if (this.getConnectedTE() instanceof IAspectContainer) {
            final IAspectContainer container = (IAspectContainer)this.getConnectedTE();
            final IStorageGrid storageGrid = (IStorageGrid)this.getGridNode().getGrid().getCache((Class)IStorageGrid.class);
            final IMEMonitor<IAEEssentiaStack> storage = (IMEMonitor<IAEEssentiaStack>)storageGrid.getInventory((IStorageChannel)this.getChannel());
            for (final Aspect aspect : this.config) {
                if (aspect == null) {
                    continue;
                }
                if (container.doesContainerAccept(aspect) && AEUtil.doesStorageContain((IMEInventory)storage, aspect)) {
                    final IAEEssentiaStack extracted = (IAEEssentiaStack)storage.extractItems((IAEStack)AEUtil.getAEStackFromAspect(aspect, this.calculateAmountToSend()), Actionable.SIMULATE, this.source);
                    int notAdded;
                    try {
                        notAdded = container.addToContainer(extracted.getAspect(), (int)extracted.getStackSize());
                    }
                    catch (final NullPointerException ignored) {
                        if (!this.reportedWarning) {
                            ThELog.warn("container.addToContainer threw a NullPointerException. Thaumcraft Bug. Nividica/ThaumicEnergistics#361. Remove EssentiaExportBus from {}", (this.hostTile != null) ? this.hostTile.func_174877_v() : this.getConnectedTE().func_174877_v());
                        }
                        this.reportedWarning = true;
                        return TickRateModulation.IDLE;
                    }
                    this.reportedWarning = false;
                    extracted.decStackSize((long)notAdded);
                    storage.extractItems((IAEStack)extracted, Actionable.MODULATE, this.source);
                    return TickRateModulation.FASTER;
                }
            }
            return TickRateModulation.SLOWER;
        }
        return TickRateModulation.IDLE;
    }
    
    @Nonnull
    public IPartModel getStaticModels() {
        if (!this.isPowered()) {
            return PartEssentiaExportBus.MODEL_OFF;
        }
        if (this.isActive()) {
            return PartEssentiaExportBus.MODEL_HAS_CHANNEL;
        }
        return PartEssentiaExportBus.MODEL_ON;
    }
    
    @Override
    public boolean onActivate(final EntityPlayer player, final EnumHand hand, final Vec3d vec3d) {
        if (player.func_70093_af() && AEUtil.isWrench(player.func_184586_b(hand), player, this.getTile().func_174877_v())) {
            return false;
        }
        if (ForgeUtil.isServer()) {
            GuiHandler.openGUI(ModGUIs.ESSENTIA_EXPORT_BUS, player, this.hostTile.func_174877_v(), this.side);
        }
        return true;
    }
    
    static {
        PartEssentiaExportBus.MODELS = new ResourceLocation[] { new ResourceLocation("thaumicenergistics", "part/essentia_export_bus/base"), new ResourceLocation("thaumicenergistics", "part/essentia_export_bus/on"), new ResourceLocation("thaumicenergistics", "part/essentia_export_bus/off"), new ResourceLocation("thaumicenergistics", "part/essentia_export_bus/has_channel") };
        PartEssentiaExportBus.MODEL_ON = (IPartModel)new ThEPartModel(new ResourceLocation[] { PartEssentiaExportBus.MODELS[0], PartEssentiaExportBus.MODELS[1] });
        PartEssentiaExportBus.MODEL_OFF = (IPartModel)new ThEPartModel(new ResourceLocation[] { PartEssentiaExportBus.MODELS[0], PartEssentiaExportBus.MODELS[2] });
        PartEssentiaExportBus.MODEL_HAS_CHANNEL = (IPartModel)new ThEPartModel(new ResourceLocation[] { PartEssentiaExportBus.MODELS[0], PartEssentiaExportBus.MODELS[3] });
    }
}
