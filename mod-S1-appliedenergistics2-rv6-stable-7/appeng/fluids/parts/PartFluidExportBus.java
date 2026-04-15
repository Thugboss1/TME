// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.parts;

import appeng.parts.PartModel;
import javax.annotation.Nonnull;
import appeng.api.parts.IPartCollisionHelper;
import appeng.api.storage.IMEMonitor;
import net.minecraft.tileentity.TileEntity;
import appeng.me.GridAccessException;
import appeng.api.config.Actionable;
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

public class PartFluidExportBus extends PartSharedFluidBus
{
    public static final ResourceLocation MODEL_BASE;
    @PartModels
    public static final IPartModel MODELS_OFF;
    @PartModels
    public static final IPartModel MODELS_ON;
    @PartModels
    public static final IPartModel MODELS_HAS_CHANNEL;
    private final IActionSource source;
    
    public PartFluidExportBus(final ItemStack is) {
        super(is);
        this.getConfigManager().registerSetting(Settings.REDSTONE_CONTROLLED, RedstoneMode.IGNORE);
        this.getConfigManager().registerSetting(Settings.FUZZY_MODE, FuzzyMode.IGNORE_ALL);
        this.getConfigManager().registerSetting(Settings.CRAFT_ONLY, YesNo.NO);
        this.getConfigManager().registerSetting(Settings.SCHEDULING_MODE, SchedulingMode.DEFAULT);
        this.source = new MachineSource(this);
    }
    
    @Override
    public TickingRequest getTickingRequest(final IGridNode node) {
        return new TickingRequest(TickRates.FluidExportBus.getMin(), TickRates.FluidExportBus.getMax(), this.isSleeping(), false);
    }
    
    @Override
    public TickRateModulation tickingRequest(final IGridNode node, final int ticksSinceLastCall) {
        return this.canDoBusWork() ? this.doBusWork() : TickRateModulation.IDLE;
    }
    
    @Override
    protected boolean canDoBusWork() {
        return this.getProxy().isActive();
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
                    for (int i = 0; i < this.getConfig().getSlots(); ++i) {
                        final IAEFluidStack fluid = this.getConfig().getFluidInSlot(i);
                        if (fluid != null) {
                            final IAEFluidStack toExtract = fluid.copy();
                            toExtract.setStackSize(this.calculateAmountToSend());
                            final IAEFluidStack out = inv.extractItems(toExtract, Actionable.SIMULATE, this.source);
                            if (out != null) {
                                final int wasInserted = fh.fill(out.getFluidStack(), true);
                                if (wasInserted > 0) {
                                    toExtract.setStackSize(wasInserted);
                                    inv.extractItems(toExtract, Actionable.MODULATE, this.source);
                                    return TickRateModulation.FASTER;
                                }
                            }
                        }
                    }
                    return TickRateModulation.SLOWER;
                }
            }
            catch (final GridAccessException ex) {}
        }
        return TickRateModulation.SLEEP;
    }
    
    @Override
    public void getBoxes(final IPartCollisionHelper bch) {
        bch.addBox(4.0, 4.0, 12.0, 12.0, 12.0, 14.0);
        bch.addBox(5.0, 5.0, 14.0, 11.0, 11.0, 15.0);
        bch.addBox(6.0, 6.0, 15.0, 10.0, 10.0, 16.0);
        bch.addBox(6.0, 6.0, 11.0, 10.0, 10.0, 12.0);
    }
    
    @Override
    public RedstoneMode getRSMode() {
        return (RedstoneMode)this.getConfigManager().getSetting(Settings.REDSTONE_CONTROLLED);
    }
    
    @Nonnull
    @Override
    public IPartModel getStaticModels() {
        if (this.isActive() && this.isPowered()) {
            return PartFluidExportBus.MODELS_HAS_CHANNEL;
        }
        if (this.isPowered()) {
            return PartFluidExportBus.MODELS_ON;
        }
        return PartFluidExportBus.MODELS_OFF;
    }
    
    static {
        MODEL_BASE = new ResourceLocation("appliedenergistics2", "part/fluid_export_bus_base");
        MODELS_OFF = new PartModel(new ResourceLocation[] { PartFluidExportBus.MODEL_BASE, new ResourceLocation("appliedenergistics2", "part/fluid_export_bus_off") });
        MODELS_ON = new PartModel(new ResourceLocation[] { PartFluidExportBus.MODEL_BASE, new ResourceLocation("appliedenergistics2", "part/fluid_export_bus_on") });
        MODELS_HAS_CHANNEL = new PartModel(new ResourceLocation[] { PartFluidExportBus.MODEL_BASE, new ResourceLocation("appliedenergistics2", "part/fluid_export_bus_has_channel") });
    }
}
