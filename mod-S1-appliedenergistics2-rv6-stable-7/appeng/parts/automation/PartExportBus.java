// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.automation;

import java.util.Iterator;
import appeng.parts.PartModel;
import appeng.api.networking.energy.IEnergySource;
import appeng.core.AELog;
import appeng.util.item.AEItemStack;
import appeng.api.config.PowerMultiplier;
import appeng.api.config.Actionable;
import appeng.api.networking.crafting.ICraftingLink;
import com.google.common.collect.ImmutableSet;
import appeng.core.settings.TickRates;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.networking.IGridNode;
import appeng.core.sync.GuiBridge;
import appeng.util.Platform;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.util.AECableType;
import appeng.api.parts.IPartCollisionHelper;
import com.google.common.collect.UnmodifiableIterator;
import appeng.api.networking.crafting.ICraftingGrid;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.api.storage.IMEMonitor;
import appeng.util.InventoryAdaptor;
import appeng.me.GridAccessException;
import appeng.api.storage.IMEInventory;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import appeng.api.config.Upgrades;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import appeng.api.networking.ticking.TickRateModulation;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.networking.security.IActionHost;
import appeng.me.helpers.MachineSource;
import appeng.api.config.SchedulingMode;
import appeng.api.config.YesNo;
import appeng.api.config.FuzzyMode;
import appeng.api.config.RedstoneMode;
import appeng.api.config.Settings;
import net.minecraft.item.ItemStack;
import appeng.api.networking.security.IActionSource;
import appeng.helpers.MultiCraftingTracker;
import appeng.items.parts.PartModels;
import appeng.api.parts.IPartModel;
import net.minecraft.util.ResourceLocation;
import appeng.api.networking.crafting.ICraftingRequester;

public class PartExportBus extends PartSharedItemBus implements ICraftingRequester
{
    public static final ResourceLocation MODEL_BASE;
    @PartModels
    public static final IPartModel MODELS_OFF;
    @PartModels
    public static final IPartModel MODELS_ON;
    @PartModels
    public static final IPartModel MODELS_HAS_CHANNEL;
    private final MultiCraftingTracker craftingTracker;
    private final IActionSource mySrc;
    private long itemToSend;
    private boolean didSomething;
    private int nextSlot;
    
    public PartExportBus(final ItemStack is) {
        super(is);
        this.craftingTracker = new MultiCraftingTracker(this, 9);
        this.itemToSend = 1L;
        this.didSomething = false;
        this.nextSlot = 0;
        this.getConfigManager().registerSetting(Settings.REDSTONE_CONTROLLED, RedstoneMode.IGNORE);
        this.getConfigManager().registerSetting(Settings.FUZZY_MODE, FuzzyMode.IGNORE_ALL);
        this.getConfigManager().registerSetting(Settings.CRAFT_ONLY, YesNo.NO);
        this.getConfigManager().registerSetting(Settings.SCHEDULING_MODE, SchedulingMode.DEFAULT);
        this.mySrc = new MachineSource(this);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound extra) {
        super.readFromNBT(extra);
        this.craftingTracker.readFromNBT(extra);
        this.nextSlot = extra.func_74762_e("nextSlot");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound extra) {
        super.writeToNBT(extra);
        this.craftingTracker.writeToNBT(extra);
        extra.func_74768_a("nextSlot", this.nextSlot);
    }
    
    @Override
    protected TickRateModulation doBusWork() {
        if (!this.getProxy().isActive() || !this.canDoBusWork()) {
            return TickRateModulation.IDLE;
        }
        this.itemToSend = this.calculateItemsToSend();
        this.didSomething = false;
        try {
            final InventoryAdaptor destination = this.getHandler();
            final IMEMonitor<IAEItemStack> inv = this.getProxy().getStorage().getInventory((IStorageChannel<IAEItemStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class));
            final IEnergyGrid energy = this.getProxy().getEnergy();
            final ICraftingGrid cg = this.getProxy().getCrafting();
            final FuzzyMode fzMode = (FuzzyMode)this.getConfigManager().getSetting(Settings.FUZZY_MODE);
            final SchedulingMode schedulingMode = (SchedulingMode)this.getConfigManager().getSetting(Settings.SCHEDULING_MODE);
            if (destination == null) {
                return TickRateModulation.SLEEP;
            }
            int x;
            int slotToExport;
            IAEItemStack ais;
            long before;
            UnmodifiableIterator iterator;
            IAEItemStack o;
            for (x = 0, x = 0; x < this.availableSlots() && this.itemToSend > 0L; ++x) {
                slotToExport = this.getStartingSlot(schedulingMode, x);
                ais = this.getConfig().getAEStackInSlot(slotToExport);
                if (ais == null || this.itemToSend <= 0L || this.craftOnly()) {
                    if (this.isCraftingEnabled()) {
                        this.didSomething = (this.craftingTracker.handleCrafting(slotToExport, this.itemToSend, ais, destination, this.getTile().func_145831_w(), this.getProxy().getGrid(), cg, this.mySrc) || this.didSomething);
                    }
                }
                else {
                    before = this.itemToSend;
                    if (this.getInstalledUpgrades(Upgrades.FUZZY) > 0) {
                        iterator = ImmutableList.copyOf((Collection)inv.getStorageList().findFuzzy(ais, fzMode)).iterator();
                        while (((Iterator)iterator).hasNext()) {
                            o = (IAEItemStack)((Iterator)iterator).next();
                            this.pushItemIntoTarget(destination, energy, inv, o);
                            if (this.itemToSend <= 0L) {
                                break;
                            }
                        }
                    }
                    else {
                        this.pushItemIntoTarget(destination, energy, inv, ais);
                    }
                    if (this.itemToSend == before && this.isCraftingEnabled()) {
                        this.didSomething = (this.craftingTracker.handleCrafting(slotToExport, this.itemToSend, ais, destination, this.getTile().func_145831_w(), this.getProxy().getGrid(), cg, this.mySrc) || this.didSomething);
                    }
                }
            }
            this.updateSchedulingMode(schedulingMode, x);
        }
        catch (final GridAccessException ex) {}
        return this.didSomething ? TickRateModulation.FASTER : TickRateModulation.SLOWER;
    }
    
    @Override
    public void getBoxes(final IPartCollisionHelper bch) {
        bch.addBox(4.0, 4.0, 12.0, 12.0, 12.0, 14.0);
        bch.addBox(5.0, 5.0, 14.0, 11.0, 11.0, 15.0);
        bch.addBox(6.0, 6.0, 15.0, 10.0, 10.0, 16.0);
        bch.addBox(6.0, 6.0, 11.0, 10.0, 10.0, 12.0);
    }
    
    @Override
    public float getCableConnectionLength(final AECableType cable) {
        return 5.0f;
    }
    
    @Override
    public boolean onPartActivate(final EntityPlayer player, final EnumHand hand, final Vec3d pos) {
        if (Platform.isServer()) {
            Platform.openGUI(player, this.getHost().getTile(), this.getSide(), GuiBridge.GUI_BUS);
        }
        return true;
    }
    
    @Override
    public TickingRequest getTickingRequest(final IGridNode node) {
        return new TickingRequest(TickRates.ExportBus.getMin(), TickRates.ExportBus.getMax(), this.isSleeping(), false);
    }
    
    @Override
    public RedstoneMode getRSMode() {
        return (RedstoneMode)this.getConfigManager().getSetting(Settings.REDSTONE_CONTROLLED);
    }
    
    @Override
    public TickRateModulation tickingRequest(final IGridNode node, final int ticksSinceLastCall) {
        return this.doBusWork();
    }
    
    @Override
    public ImmutableSet<ICraftingLink> getRequestedJobs() {
        return this.craftingTracker.getRequestedJobs();
    }
    
    @Override
    public IAEItemStack injectCraftedItems(final ICraftingLink link, final IAEItemStack items, final Actionable mode) {
        final InventoryAdaptor d = this.getHandler();
        try {
            if (d != null && this.getProxy().isActive()) {
                final IEnergyGrid energy = this.getProxy().getEnergy();
                final double power = (double)items.getStackSize();
                if (energy.extractAEPower(power, mode, PowerMultiplier.CONFIG) > power - 0.01) {
                    if (mode == Actionable.MODULATE) {
                        return AEItemStack.fromItemStack(d.addItems(items.createItemStack()));
                    }
                    return AEItemStack.fromItemStack(d.simulateAdd(items.createItemStack()));
                }
            }
        }
        catch (final GridAccessException e) {
            AELog.debug(e);
        }
        return items;
    }
    
    @Override
    public void jobStateChange(final ICraftingLink link) {
        this.craftingTracker.jobStateChange(link);
    }
    
    @Override
    protected boolean isSleeping() {
        return this.getHandler() == null || super.isSleeping();
    }
    
    private boolean craftOnly() {
        return this.getConfigManager().getSetting(Settings.CRAFT_ONLY) == YesNo.YES;
    }
    
    private boolean isCraftingEnabled() {
        return this.getInstalledUpgrades(Upgrades.CRAFTING) > 0;
    }
    
    private void pushItemIntoTarget(final InventoryAdaptor d, final IEnergyGrid energy, final IMEInventory<IAEItemStack> inv, IAEItemStack ais) {
        final ItemStack is = ais.createItemStack();
        is.func_190920_e((int)this.itemToSend);
        final ItemStack o = d.simulateAdd(is);
        final long canFit = o.func_190926_b() ? this.itemToSend : (this.itemToSend - o.func_190916_E());
        if (canFit > 0L) {
            ais = ais.copy();
            ais.setStackSize(canFit);
            final IAEItemStack itemsToAdd = Platform.poweredExtraction(energy, inv, ais, this.mySrc);
            if (itemsToAdd != null) {
                this.itemToSend -= itemsToAdd.getStackSize();
                final ItemStack failed = d.addItems(itemsToAdd.createItemStack());
                if (!failed.func_190926_b()) {
                    ais.setStackSize(failed.func_190916_E());
                    inv.injectItems(ais, Actionable.MODULATE, this.mySrc);
                }
                else {
                    this.didSomething = true;
                }
            }
        }
    }
    
    private int getStartingSlot(final SchedulingMode schedulingMode, final int x) {
        if (schedulingMode == SchedulingMode.RANDOM) {
            return Platform.getRandom().nextInt(this.availableSlots());
        }
        if (schedulingMode == SchedulingMode.ROUNDROBIN) {
            return (this.nextSlot + x) % this.availableSlots();
        }
        return x;
    }
    
    private void updateSchedulingMode(final SchedulingMode schedulingMode, final int x) {
        if (schedulingMode == SchedulingMode.ROUNDROBIN) {
            this.nextSlot = (this.nextSlot + x) % this.availableSlots();
        }
    }
    
    @Override
    public IPartModel getStaticModels() {
        if (this.isActive() && this.isPowered()) {
            return PartExportBus.MODELS_HAS_CHANNEL;
        }
        if (this.isPowered()) {
            return PartExportBus.MODELS_ON;
        }
        return PartExportBus.MODELS_OFF;
    }
    
    static {
        MODEL_BASE = new ResourceLocation("appliedenergistics2", "part/export_bus_base");
        MODELS_OFF = new PartModel(new ResourceLocation[] { PartExportBus.MODEL_BASE, new ResourceLocation("appliedenergistics2", "part/export_bus_off") });
        MODELS_ON = new PartModel(new ResourceLocation[] { PartExportBus.MODEL_BASE, new ResourceLocation("appliedenergistics2", "part/export_bus_on") });
        MODELS_HAS_CHANNEL = new PartModel(new ResourceLocation[] { PartExportBus.MODEL_BASE, new ResourceLocation("appliedenergistics2", "part/export_bus_has_channel") });
    }
}
