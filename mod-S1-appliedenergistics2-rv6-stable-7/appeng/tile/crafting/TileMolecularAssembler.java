// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.crafting;

import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import appeng.util.InventoryAdaptor;
import appeng.api.config.PowerMultiplier;
import appeng.api.config.Actionable;
import appeng.api.storage.data.IAEItemStack;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketAssemblerAnimation;
import appeng.core.sync.network.NetworkHandler;
import appeng.util.item.AEItemStack;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraft.inventory.IInventory;
import appeng.util.Platform;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.networking.IGridNode;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import appeng.util.inv.InvOperation;
import net.minecraft.tileentity.TileEntity;
import appeng.api.util.DimensionalCoord;
import appeng.api.util.AECableType;
import net.minecraft.world.World;
import appeng.items.misc.ItemEncodedPattern;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import appeng.api.config.Upgrades;
import appeng.me.GridAccessException;
import appeng.util.helpers.ItemHandlerUtil;
import net.minecraft.util.EnumFacing;
import appeng.api.definitions.ITileDefinition;
import net.minecraft.inventory.Container;
import appeng.container.ContainerNull;
import appeng.api.definitions.IItemDefinition;
import appeng.parts.automation.DefinitionUpgradeInventory;
import appeng.api.config.RedstoneMode;
import appeng.api.config.Settings;
import appeng.util.ConfigManager;
import appeng.api.AEApi;
import appeng.util.inv.WrapperChainedItemHandler;
import appeng.util.inv.filter.IAEItemFilter;
import appeng.util.inv.WrapperFilteredItemHandler;
import appeng.util.inv.IAEAppEngInventory;
import appeng.api.networking.crafting.ICraftingPatternDetails;
import net.minecraft.item.ItemStack;
import appeng.api.util.AEPartLocation;
import appeng.parts.automation.UpgradeInventory;
import appeng.api.util.IConfigManager;
import net.minecraftforge.items.IItemHandler;
import appeng.tile.inventory.AppEngInternalInventory;
import net.minecraft.inventory.InventoryCrafting;
import appeng.api.implementations.IPowerChannelState;
import appeng.api.implementations.tiles.ICraftingMachine;
import appeng.api.networking.ticking.IGridTickable;
import appeng.util.IConfigManagerHost;
import appeng.api.implementations.IUpgradeableHost;
import appeng.tile.grid.AENetworkInvTile;

public class TileMolecularAssembler extends AENetworkInvTile implements IUpgradeableHost, IConfigManagerHost, IGridTickable, ICraftingMachine, IPowerChannelState
{
    private final InventoryCrafting craftingInv;
    private final AppEngInternalInventory gridInv;
    private final AppEngInternalInventory patternInv;
    private final IItemHandler gridInvExt;
    private final IItemHandler internalInv;
    private final IConfigManager settings;
    private final UpgradeInventory upgrades;
    private boolean isPowered;
    private AEPartLocation pushDirection;
    private ItemStack myPattern;
    private ICraftingPatternDetails myPlan;
    private double progress;
    private boolean isAwake;
    private boolean forcePlan;
    private boolean reboot;
    
    public TileMolecularAssembler() {
        this.gridInv = new AppEngInternalInventory(this, 10, 1);
        this.patternInv = new AppEngInternalInventory(this, 1, 1);
        this.gridInvExt = (IItemHandler)new WrapperFilteredItemHandler((IItemHandler)this.gridInv, new CraftingGridFilter());
        this.internalInv = (IItemHandler)new WrapperChainedItemHandler(new IItemHandler[] { (IItemHandler)this.gridInv, (IItemHandler)this.patternInv });
        this.isPowered = false;
        this.pushDirection = AEPartLocation.INTERNAL;
        this.myPattern = ItemStack.field_190927_a;
        this.myPlan = null;
        this.progress = 0.0;
        this.isAwake = false;
        this.forcePlan = false;
        this.reboot = true;
        final ITileDefinition assembler = AEApi.instance().definitions().blocks().molecularAssembler();
        (this.settings = new ConfigManager(this)).registerSetting(Settings.REDSTONE_CONTROLLED, RedstoneMode.IGNORE);
        this.getProxy().setIdlePowerUsage(0.0);
        this.upgrades = new DefinitionUpgradeInventory(assembler, this, this.getUpgradeSlots());
        this.craftingInv = new InventoryCrafting((Container)new ContainerNull(), 3, 3);
    }
    
    private int getUpgradeSlots() {
        return 5;
    }
    
    @Override
    public boolean pushPattern(final ICraftingPatternDetails patternDetails, final InventoryCrafting table, final EnumFacing where) {
        if (this.myPattern.func_190926_b()) {
            final boolean isEmpty = ItemHandlerUtil.isEmpty((IItemHandler)this.gridInv) && ItemHandlerUtil.isEmpty((IItemHandler)this.patternInv);
            if (isEmpty && patternDetails.isCraftable()) {
                this.forcePlan = true;
                this.myPlan = patternDetails;
                this.pushDirection = AEPartLocation.fromFacing(where);
                for (int x = 0; x < table.func_70302_i_(); ++x) {
                    this.gridInv.setStackInSlot(x, table.func_70301_a(x));
                }
                this.updateSleepiness();
                this.saveChanges();
                return true;
            }
        }
        return false;
    }
    
    private void updateSleepiness() {
        final boolean wasEnabled = this.isAwake;
        this.isAwake = ((this.myPlan != null && this.hasMats()) || this.canPush());
        if (wasEnabled != this.isAwake) {
            try {
                if (this.isAwake) {
                    this.getProxy().getTick().wakeDevice(this.getProxy().getNode());
                }
                else {
                    this.getProxy().getTick().sleepDevice(this.getProxy().getNode());
                }
            }
            catch (final GridAccessException ex) {}
        }
    }
    
    private boolean canPush() {
        return !this.gridInv.getStackInSlot(9).func_190926_b();
    }
    
    private boolean hasMats() {
        if (this.myPlan == null) {
            return false;
        }
        for (int x = 0; x < this.craftingInv.func_70302_i_(); ++x) {
            this.craftingInv.func_70299_a(x, this.gridInv.getStackInSlot(x));
        }
        return !this.myPlan.getOutput(this.craftingInv, this.func_145831_w()).func_190926_b();
    }
    
    @Override
    public boolean acceptsPlans() {
        return ItemHandlerUtil.isEmpty((IItemHandler)this.patternInv);
    }
    
    @Override
    public int getInstalledUpgrades(final Upgrades u) {
        return this.upgrades.getInstalledUpgrades(u);
    }
    
    @Override
    protected boolean readFromStream(final ByteBuf data) throws IOException {
        final boolean c = super.readFromStream(data);
        final boolean oldPower = this.isPowered;
        this.isPowered = data.readBoolean();
        return this.isPowered != oldPower || c;
    }
    
    @Override
    protected void writeToStream(final ByteBuf data) throws IOException {
        super.writeToStream(data);
        data.writeBoolean(this.isPowered);
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound data) {
        super.func_189515_b(data);
        if (this.forcePlan && this.myPlan != null) {
            final ItemStack pattern = this.myPlan.getPattern();
            if (!pattern.func_190926_b()) {
                final NBTTagCompound compound = new NBTTagCompound();
                pattern.func_77955_b(compound);
                data.func_74782_a("myPlan", (NBTBase)compound);
                data.func_74768_a("pushDirection", this.pushDirection.ordinal());
            }
        }
        this.upgrades.writeToNBT(data, "upgrades");
        this.settings.writeToNBT(data);
        return data;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound data) {
        super.func_145839_a(data);
        if (data.func_74764_b("myPlan")) {
            final ItemStack myPat = new ItemStack(data.func_74775_l("myPlan"));
            if (!myPat.func_190926_b() && myPat.func_77973_b() instanceof ItemEncodedPattern) {
                final World w = this.func_145831_w();
                final ItemEncodedPattern iep = (ItemEncodedPattern)myPat.func_77973_b();
                final ICraftingPatternDetails ph = iep.getPatternForItem(myPat, w);
                if (ph != null && ph.isCraftable()) {
                    this.forcePlan = true;
                    this.myPlan = ph;
                    this.pushDirection = AEPartLocation.fromOrdinal(data.func_74762_e("pushDirection"));
                }
            }
        }
        this.upgrades.readFromNBT(data, "upgrades");
        this.settings.readFromNBT(data);
        this.recalculatePlan();
    }
    
    private void recalculatePlan() {
        this.reboot = true;
        if (this.forcePlan) {
            return;
        }
        final ItemStack is = this.patternInv.getStackInSlot(0);
        if (!is.func_190926_b() && is.func_77973_b() instanceof ItemEncodedPattern) {
            if (!ItemStack.func_179545_c(is, this.myPattern)) {
                final World w = this.func_145831_w();
                final ItemEncodedPattern iep = (ItemEncodedPattern)is.func_77973_b();
                final ICraftingPatternDetails ph = iep.getPatternForItem(is, w);
                if (ph != null && ph.isCraftable()) {
                    this.progress = 0.0;
                    this.myPattern = is;
                    this.myPlan = ph;
                }
            }
        }
        else {
            this.progress = 0.0;
            this.forcePlan = false;
            this.myPlan = null;
            this.myPattern = ItemStack.field_190927_a;
            this.pushDirection = AEPartLocation.INTERNAL;
        }
        this.updateSleepiness();
    }
    
    @Override
    public AECableType getCableConnectionType(final AEPartLocation dir) {
        return AECableType.COVERED;
    }
    
    @Override
    public DimensionalCoord getLocation() {
        return new DimensionalCoord(this);
    }
    
    @Override
    public IConfigManager getConfigManager() {
        return this.settings;
    }
    
    @Override
    public IItemHandler getInventoryByName(final String name) {
        if (name.equals("upgrades")) {
            return (IItemHandler)this.upgrades;
        }
        if (name.equals("mac")) {
            return this.internalInv;
        }
        return null;
    }
    
    @Override
    public void updateSetting(final IConfigManager manager, final Enum settingName, final Enum newValue) {
    }
    
    @Override
    public IItemHandler getInternalInventory() {
        return this.internalInv;
    }
    
    @Override
    protected IItemHandler getItemHandlerForSide(final EnumFacing side) {
        return this.gridInvExt;
    }
    
    @Override
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removed, final ItemStack added) {
        if (inv == this.gridInv || inv == this.patternInv) {
            this.recalculatePlan();
        }
    }
    
    public int getCraftingProgress() {
        return (int)this.progress;
    }
    
    @Override
    public void getDrops(final World w, final BlockPos pos, final List<ItemStack> drops) {
        super.getDrops(w, pos, drops);
        for (int h = 0; h < this.upgrades.getSlots(); ++h) {
            final ItemStack is = this.upgrades.getStackInSlot(h);
            if (!is.func_190926_b()) {
                drops.add(is);
            }
        }
    }
    
    @Override
    public TickingRequest getTickingRequest(final IGridNode node) {
        this.recalculatePlan();
        this.updateSleepiness();
        return new TickingRequest(1, 1, !this.isAwake, false);
    }
    
    @Override
    public TickRateModulation tickingRequest(final IGridNode node, int ticksSinceLastCall) {
        if (!this.gridInv.getStackInSlot(9).func_190926_b()) {
            this.pushOut(this.gridInv.getStackInSlot(9));
            if (this.gridInv.getStackInSlot(9).func_190926_b()) {
                this.saveChanges();
            }
            this.ejectHeldItems();
            this.updateSleepiness();
            this.progress = 0.0;
            return this.isAwake ? TickRateModulation.IDLE : TickRateModulation.SLEEP;
        }
        if (this.myPlan == null) {
            this.updateSleepiness();
            return TickRateModulation.SLEEP;
        }
        if (this.reboot) {
            ticksSinceLastCall = 1;
        }
        if (!this.isAwake) {
            return TickRateModulation.SLEEP;
        }
        this.reboot = false;
        int speed = 10;
        switch (this.upgrades.getInstalledUpgrades(Upgrades.SPEED)) {
            case 0: {
                this.progress += this.userPower(ticksSinceLastCall, speed = 10, 1.0);
                break;
            }
            case 1: {
                this.progress += this.userPower(ticksSinceLastCall, speed = 13, 1.3);
                break;
            }
            case 2: {
                this.progress += this.userPower(ticksSinceLastCall, speed = 17, 1.7);
                break;
            }
            case 3: {
                this.progress += this.userPower(ticksSinceLastCall, speed = 20, 2.0);
                break;
            }
            case 4: {
                this.progress += this.userPower(ticksSinceLastCall, speed = 25, 2.5);
                break;
            }
            case 5: {
                this.progress += this.userPower(ticksSinceLastCall, speed = 50, 5.0);
                break;
            }
        }
        if (this.progress >= 100.0) {
            for (int x = 0; x < this.craftingInv.func_70302_i_(); ++x) {
                this.craftingInv.func_70299_a(x, this.gridInv.getStackInSlot(x));
            }
            this.progress = 0.0;
            final ItemStack output = this.myPlan.getOutput(this.craftingInv, this.func_145831_w());
            if (!output.func_190926_b()) {
                FMLCommonHandler.instance().firePlayerCraftingEvent(Platform.getPlayer((WorldServer)this.func_145831_w()), output, (IInventory)this.craftingInv);
                this.pushOut(output.func_77946_l());
                for (int x2 = 0; x2 < this.craftingInv.func_70302_i_(); ++x2) {
                    this.gridInv.setStackInSlot(x2, Platform.getContainerItem(this.craftingInv.func_70301_a(x2)));
                }
                if (ItemHandlerUtil.isEmpty((IItemHandler)this.patternInv)) {
                    this.forcePlan = false;
                    this.myPlan = null;
                    this.pushDirection = AEPartLocation.INTERNAL;
                }
                this.ejectHeldItems();
                try {
                    final NetworkRegistry.TargetPoint where = new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.getDimension(), (double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), 32.0);
                    final IAEItemStack item = AEItemStack.fromItemStack(output);
                    NetworkHandler.instance().sendToAllAround(new PacketAssemblerAnimation(this.field_174879_c, (byte)speed, item), where);
                }
                catch (final IOException ex) {}
                this.saveChanges();
                this.updateSleepiness();
                return this.isAwake ? TickRateModulation.IDLE : TickRateModulation.SLEEP;
            }
        }
        return TickRateModulation.FASTER;
    }
    
    private void ejectHeldItems() {
        if (this.gridInv.getStackInSlot(9).func_190926_b()) {
            for (int x = 0; x < 9; ++x) {
                final ItemStack is = this.gridInv.getStackInSlot(x);
                if (!is.func_190926_b() && (this.myPlan == null || !this.myPlan.isValidItemForSlot(x, is, this.field_145850_b))) {
                    this.gridInv.setStackInSlot(9, is);
                    this.gridInv.setStackInSlot(x, ItemStack.field_190927_a);
                    this.saveChanges();
                    return;
                }
            }
        }
    }
    
    private int userPower(final int ticksPassed, final int bonusValue, final double acceleratorTax) {
        try {
            return (int)(this.getProxy().getEnergy().extractAEPower(ticksPassed * bonusValue * acceleratorTax, Actionable.MODULATE, PowerMultiplier.CONFIG) / acceleratorTax);
        }
        catch (final GridAccessException e) {
            return 0;
        }
    }
    
    private void pushOut(ItemStack output) {
        if (this.pushDirection == AEPartLocation.INTERNAL) {
            for (final EnumFacing d : EnumFacing.field_82609_l) {
                output = this.pushTo(output, d);
            }
        }
        else {
            output = this.pushTo(output, this.pushDirection.getFacing());
        }
        if (output.func_190926_b() && this.forcePlan) {
            this.forcePlan = false;
            this.recalculatePlan();
        }
        this.gridInv.setStackInSlot(9, output);
    }
    
    private ItemStack pushTo(ItemStack output, final EnumFacing d) {
        if (output.func_190926_b()) {
            return output;
        }
        final TileEntity te = this.func_145831_w().func_175625_s(this.field_174879_c.func_177972_a(d));
        if (te == null) {
            return output;
        }
        final InventoryAdaptor adaptor = InventoryAdaptor.getAdaptor(te, d.func_176734_d());
        if (adaptor == null) {
            return output;
        }
        final int size = output.func_190916_E();
        output = adaptor.addItems(output);
        final int newSize = output.func_190926_b() ? 0 : output.func_190916_E();
        if (size != newSize) {
            this.saveChanges();
        }
        return output;
    }
    
    @MENetworkEventSubscribe
    public void onPowerEvent(final MENetworkPowerStatusChange p) {
        this.updatePowerState();
    }
    
    private void updatePowerState() {
        boolean newState = false;
        try {
            newState = (this.getProxy().isActive() && this.getProxy().getEnergy().extractAEPower(1.0, Actionable.SIMULATE, PowerMultiplier.CONFIG) > 1.0E-4);
        }
        catch (final GridAccessException ex) {}
        if (newState != this.isPowered) {
            this.isPowered = newState;
            this.markForUpdate();
        }
    }
    
    @Override
    public boolean isPowered() {
        return this.isPowered;
    }
    
    @Override
    public boolean isActive() {
        return this.isPowered;
    }
    
    private class CraftingGridFilter implements IAEItemFilter
    {
        private boolean hasPattern() {
            return TileMolecularAssembler.this.myPlan != null && !ItemHandlerUtil.isEmpty((IItemHandler)TileMolecularAssembler.this.patternInv);
        }
        
        @Override
        public boolean allowExtract(final IItemHandler inv, final int slot, final int amount) {
            return slot == 9;
        }
        
        @Override
        public boolean allowInsert(final IItemHandler inv, final int slot, final ItemStack stack) {
            return slot < 9 && this.hasPattern() && TileMolecularAssembler.this.myPlan.isValidItemForSlot(slot, stack, TileMolecularAssembler.this.func_145831_w());
        }
    }
}
