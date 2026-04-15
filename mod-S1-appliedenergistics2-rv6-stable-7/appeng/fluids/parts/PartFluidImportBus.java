// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.parts;

import appeng.parts.PartModel;
import javax.annotation.Nonnull;
import net.minecraftforge.fluids.FluidStack;
import appeng.api.storage.IMEMonitor;
import net.minecraft.tileentity.TileEntity;
import appeng.me.GridAccessException;
import appeng.api.config.Actionable;
import appeng.fluids.util.AEFluidStack;
import appeng.api.storage.data.IAEFluidStack;
import appeng.api.storage.IStorageChannel;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.core.settings.TickRates;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.networking.IGridNode;
import appeng.api.networking.security.IActionHost;
import appeng.me.helpers.MachineSource;
import appeng.api.config.SchedulingMode;
import appeng.api.config.YesNo;
import appeng.api.config.FuzzyMode;
import appeng.api.config.RedstoneMode;
import appeng.api.config.Settings;
import net.minecraft.item.ItemStack;
import appeng.api.networking.security.IActionSource;
import appeng.items.parts.PartModels;
import appeng.api.parts.IPartModel;
import net.minecraft.util.ResourceLocation;

public class PartFluidImportBus extends PartSharedFluidBus
{
    public static final ResourceLocation MODEL_BASE;
    @PartModels
    public static final IPartModel MODELS_OFF;
    @PartModels
    public static final IPartModel MODELS_ON;
    @PartModels
    public static final IPartModel MODELS_HAS_CHANNEL;
    private final IActionSource source;
    
    public PartFluidImportBus(final ItemStack is) {
        super(is);
        this.getConfigManager().registerSetting(Settings.REDSTONE_CONTROLLED, RedstoneMode.IGNORE);
        this.getConfigManager().registerSetting(Settings.FUZZY_MODE, FuzzyMode.IGNORE_ALL);
        this.getConfigManager().registerSetting(Settings.CRAFT_ONLY, YesNo.NO);
        this.getConfigManager().registerSetting(Settings.SCHEDULING_MODE, SchedulingMode.DEFAULT);
        this.source = new MachineSource(this);
    }
    
    @Override
    public TickingRequest getTickingRequest(final IGridNode node) {
        return new TickingRequest(TickRates.FluidImportBus.getMin(), TickRates.FluidImportBus.getMax(), this.isSleeping(), false);
    }
    
    @Override
    public TickRateModulation tickingRequest(final IGridNode node, final int ticksSinceLastCall) {
        return this.canDoBusWork() ? this.doBusWork() : TickRateModulation.IDLE;
    }
    
    @Override
    protected TickRateModulation doBusWork() {
        if (!this.canDoBusWork()) {
            return TickRateModulation.IDLE;
        }
        final TileEntity te = this.getConnectedTE();
        if (te != null && te.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, this.getSide().getFacing().func_176734_d())) {
            try {
                final IFluidHandler fh = (IFluidHandler)te.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, this.getSide().getFacing().func_176734_d());
                final IMEMonitor<IAEFluidStack> inv = this.getProxy().getStorage().getInventory((IStorageChannel<IAEFluidStack>)this.getChannel());
                if (fh != null) {
                    final FluidStack fluidStack = fh.drain(this.calculateAmountToSend(), false);
                    if (this.filterEnabled() && !this.isInFilter(fluidStack)) {
                        return TickRateModulation.SLOWER;
                    }
                    final AEFluidStack aeFluidStack = AEFluidStack.fromFluidStack(fluidStack);
                    if (aeFluidStack != null) {
                        final IAEFluidStack notInserted = inv.injectItems(aeFluidStack, Actionable.MODULATE, this.source);
                        if (notInserted != null && notInserted.getStackSize() > 0L) {
                            aeFluidStack.decStackSize(notInserted.getStackSize());
                        }
                        fh.drain(aeFluidStack.getFluidStack(), true);
                        return TickRateModulation.FASTER;
                    }
                    return TickRateModulation.IDLE;
                }
            }
            catch (final GridAccessException e) {
                e.printStackTrace();
            }
        }
        return TickRateModulation.SLEEP;
    }
    
    @Override
    protected boolean canDoBusWork() {
        return this.getProxy().isActive();
    }
    
    private boolean isInFilter(final FluidStack fluid) {
        for (int i = 0; i < this.getConfig().getSlots(); ++i) {
            final IAEFluidStack stack = this.getConfig().getFluidInSlot(i);
            if (stack != null && stack.equals(fluid)) {
                return true;
            }
        }
        return false;
    }
    
    private boolean filterEnabled() {
        for (int i = 0; i < this.getConfig().getSlots(); ++i) {
            final IAEFluidStack stack = this.getConfig().getFluidInSlot(i);
            if (stack != null) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public RedstoneMode getRSMode() {
        return (RedstoneMode)this.getConfigManager().getSetting(Settings.REDSTONE_CONTROLLED);
    }
    
    @Nonnull
    @Override
    public IPartModel getStaticModels() {
        if (this.isActive() && this.isPowered()) {
            return PartFluidImportBus.MODELS_HAS_CHANNEL;
        }
        if (this.isPowered()) {
            return PartFluidImportBus.MODELS_ON;
        }
        return PartFluidImportBus.MODELS_OFF;
    }
    
    static {
        MODEL_BASE = new ResourceLocation("appliedenergistics2", "part/fluid_import_bus_base");
        MODELS_OFF = new PartModel(new ResourceLocation[] { PartFluidImportBus.MODEL_BASE, new ResourceLocation("appliedenergistics2", "part/fluid_import_bus_off") });
        MODELS_ON = new PartModel(new ResourceLocation[] { PartFluidImportBus.MODEL_BASE, new ResourceLocation("appliedenergistics2", "part/fluid_import_bus_on") });
        MODELS_HAS_CHANNEL = new PartModel(new ResourceLocation[] { PartFluidImportBus.MODEL_BASE, new ResourceLocation("appliedenergistics2", "part/fluid_import_bus_has_channel") });
    }
}
