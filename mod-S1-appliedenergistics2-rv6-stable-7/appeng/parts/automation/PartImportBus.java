// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.automation;

import appeng.parts.PartModel;
import appeng.util.item.AEItemStack;
import appeng.api.storage.IMEInventory;
import appeng.api.config.Upgrades;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.util.InventoryAdaptor;
import appeng.api.networking.energy.IEnergySource;
import appeng.api.networking.ticking.TickRateModulation;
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
import appeng.api.storage.IMEMonitor;
import appeng.me.GridAccessException;
import appeng.api.config.Actionable;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import net.minecraft.init.Items;
import appeng.api.networking.security.IActionHost;
import appeng.me.helpers.MachineSource;
import appeng.api.config.FuzzyMode;
import appeng.api.config.RedstoneMode;
import appeng.api.config.Settings;
import net.minecraft.item.ItemStack;
import appeng.api.networking.security.IActionSource;
import appeng.items.parts.PartModels;
import appeng.api.parts.IPartModel;
import net.minecraft.util.ResourceLocation;
import appeng.util.inv.IInventoryDestination;

public class PartImportBus extends PartSharedItemBus implements IInventoryDestination
{
    public static final ResourceLocation MODEL_BASE;
    @PartModels
    public static final IPartModel MODELS_OFF;
    @PartModels
    public static final IPartModel MODELS_ON;
    @PartModels
    public static final IPartModel MODELS_HAS_CHANNEL;
    private final IActionSource source;
    private int itemsToSend;
    private boolean worked;
    
    public PartImportBus(final ItemStack is) {
        super(is);
        this.getConfigManager().registerSetting(Settings.REDSTONE_CONTROLLED, RedstoneMode.IGNORE);
        this.getConfigManager().registerSetting(Settings.FUZZY_MODE, FuzzyMode.IGNORE_ALL);
        this.source = new MachineSource(this);
    }
    
    @Override
    public boolean canInsert(final ItemStack stack) {
        if (stack.func_190926_b() || stack.func_77973_b() == Items.field_190931_a) {
            return false;
        }
        try {
            final IMEMonitor<IAEItemStack> inv = this.getProxy().getStorage().getInventory((IStorageChannel<IAEItemStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class));
            final IAEItemStack out = inv.injectItems(AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createStack(stack), Actionable.SIMULATE, this.source);
            return out == null || out.getStackSize() != stack.func_190916_E();
        }
        catch (final GridAccessException ex) {
            return false;
        }
    }
    
    @Override
    public void getBoxes(final IPartCollisionHelper bch) {
        bch.addBox(6.0, 6.0, 11.0, 10.0, 10.0, 13.0);
        bch.addBox(5.0, 5.0, 13.0, 11.0, 11.0, 14.0);
        bch.addBox(4.0, 4.0, 14.0, 12.0, 12.0, 16.0);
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
        return new TickingRequest(TickRates.ImportBus.getMin(), TickRates.ImportBus.getMax(), this.isSleeping(), false);
    }
    
    @Override
    public TickRateModulation tickingRequest(final IGridNode node, final int ticksSinceLastCall) {
        return this.doBusWork();
    }
    
    @Override
    protected TickRateModulation doBusWork() {
        if (!this.getProxy().isActive() || !this.canDoBusWork()) {
            return TickRateModulation.IDLE;
        }
        this.worked = false;
        final InventoryAdaptor myAdaptor = this.getHandler();
        final FuzzyMode fzMode = (FuzzyMode)this.getConfigManager().getSetting(Settings.FUZZY_MODE);
        if (myAdaptor != null) {
            try {
                this.itemsToSend = this.calculateItemsToSend();
                final IMEMonitor<IAEItemStack> inv = this.getProxy().getStorage().getInventory((IStorageChannel<IAEItemStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class));
                final IEnergyGrid energy = this.getProxy().getEnergy();
                boolean Configured = false;
                for (int x = 0; x < this.availableSlots(); ++x) {
                    final IAEItemStack ais = this.getConfig().getAEStackInSlot(x);
                    if (ais != null && this.itemsToSend > 0) {
                        Configured = true;
                        while (this.itemsToSend > 0 && !this.importStuff(myAdaptor, ais, inv, energy, fzMode)) {}
                    }
                }
                if (!Configured) {
                    while (this.itemsToSend > 0 && !this.importStuff(myAdaptor, null, inv, energy, fzMode)) {}
                }
            }
            catch (final GridAccessException ex) {}
            return this.worked ? TickRateModulation.FASTER : TickRateModulation.SLOWER;
        }
        return TickRateModulation.SLEEP;
    }
    
    private boolean importStuff(final InventoryAdaptor myAdaptor, final IAEItemStack whatToImport, final IMEMonitor<IAEItemStack> inv, final IEnergySource energy, final FuzzyMode fzMode) {
        final int toSend = this.calculateMaximumAmountToImport(myAdaptor, whatToImport, inv, fzMode);
        ItemStack newItems;
        if (this.getInstalledUpgrades(Upgrades.FUZZY) > 0) {
            newItems = myAdaptor.removeSimilarItems(toSend, (whatToImport == null) ? ItemStack.field_190927_a : whatToImport.getDefinition(), fzMode, this);
        }
        else {
            newItems = myAdaptor.removeItems(toSend, (whatToImport == null) ? ItemStack.field_190927_a : whatToImport.getDefinition(), this);
        }
        if (newItems.func_190926_b()) {
            return true;
        }
        final IAEItemStack aeStack = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createStack(newItems);
        final IAEItemStack failed = Platform.poweredInsert(energy, inv, aeStack, this.source);
        if (failed != null) {
            final IAEItemStack spill = inv.injectItems(failed, Actionable.MODULATE, this.source);
            if (spill != null) {
                myAdaptor.addItems(spill.createItemStack());
            }
            return true;
        }
        this.itemsToSend -= newItems.func_190916_E();
        this.worked = true;
        return false;
    }
    
    private int calculateMaximumAmountToImport(final InventoryAdaptor myAdaptor, final IAEItemStack whatToImport, final IMEMonitor<IAEItemStack> inv, final FuzzyMode fzMode) {
        final int toSend = Math.min(this.itemsToSend, 64);
        ItemStack itemStackToImport;
        if (whatToImport == null) {
            itemStackToImport = ItemStack.field_190927_a;
        }
        else {
            itemStackToImport = whatToImport.getDefinition();
        }
        ItemStack simResult;
        IAEItemStack itemAmountNotStorable;
        if (this.getInstalledUpgrades(Upgrades.FUZZY) > 0) {
            simResult = myAdaptor.simulateSimilarRemove(toSend, itemStackToImport, fzMode, this);
            itemAmountNotStorable = inv.injectItems(AEItemStack.fromItemStack(simResult), Actionable.SIMULATE, this.source);
        }
        else {
            simResult = myAdaptor.simulateRemove(toSend, itemStackToImport, this);
            itemAmountNotStorable = inv.injectItems(AEItemStack.fromItemStack(simResult), Actionable.SIMULATE, this.source);
        }
        if (itemAmountNotStorable != null) {
            return (int)Math.min(simResult.func_190916_E() - itemAmountNotStorable.getStackSize(), toSend);
        }
        return toSend;
    }
    
    @Override
    protected boolean isSleeping() {
        return this.getHandler() == null || super.isSleeping();
    }
    
    @Override
    public RedstoneMode getRSMode() {
        return (RedstoneMode)this.getConfigManager().getSetting(Settings.REDSTONE_CONTROLLED);
    }
    
    @Override
    public IPartModel getStaticModels() {
        if (this.isActive() && this.isPowered()) {
            return PartImportBus.MODELS_HAS_CHANNEL;
        }
        if (this.isPowered()) {
            return PartImportBus.MODELS_ON;
        }
        return PartImportBus.MODELS_OFF;
    }
    
    static {
        MODEL_BASE = new ResourceLocation("appliedenergistics2", "part/import_bus_base");
        MODELS_OFF = new PartModel(new ResourceLocation[] { PartImportBus.MODEL_BASE, new ResourceLocation("appliedenergistics2", "part/import_bus_off") });
        MODELS_ON = new PartModel(new ResourceLocation[] { PartImportBus.MODEL_BASE, new ResourceLocation("appliedenergistics2", "part/import_bus_on") });
        MODELS_HAS_CHANNEL = new PartModel(new ResourceLocation[] { PartImportBus.MODEL_BASE, new ResourceLocation("appliedenergistics2", "part/import_bus_has_channel") });
    }
}
