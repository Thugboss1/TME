// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.misc;

import appeng.api.features.IInscriberRecipeBuilder;
import java.util.Collection;
import com.google.common.collect.Lists;
import net.minecraft.nbt.NBTBase;
import javax.annotation.Nonnull;
import appeng.api.networking.energy.IEnergySource;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.api.config.PowerMultiplier;
import appeng.api.config.Actionable;
import appeng.api.config.Upgrades;
import appeng.api.features.InscriberProcessType;
import appeng.api.networking.ticking.TickRateModulation;
import java.util.Iterator;
import appeng.api.definitions.IComparableDefinition;
import appeng.util.Platform;
import javax.annotation.Nullable;
import appeng.core.settings.TickRates;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.networking.IGridNode;
import appeng.me.GridAccessException;
import appeng.util.inv.InvOperation;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.io.IOException;
import net.minecraft.item.ItemStack;
import appeng.util.item.AEItemStack;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.util.AECableType;
import appeng.api.util.AEPartLocation;
import appeng.util.inv.filter.IAEItemFilter;
import appeng.api.definitions.ITileDefinition;
import appeng.util.inv.WrapperFilteredItemHandler;
import appeng.api.definitions.IItemDefinition;
import appeng.parts.automation.DefinitionUpgradeInventory;
import appeng.api.AEApi;
import appeng.util.ConfigManager;
import java.util.EnumSet;
import net.minecraft.util.EnumFacing;
import appeng.util.inv.WrapperChainedItemHandler;
import appeng.util.inv.IAEAppEngInventory;
import net.minecraftforge.items.IItemHandlerModifiable;
import appeng.api.features.IInscriberRecipe;
import net.minecraftforge.items.IItemHandler;
import appeng.tile.inventory.AppEngInternalInventory;
import appeng.parts.automation.UpgradeInventory;
import appeng.api.util.IConfigManager;
import appeng.util.IConfigManagerHost;
import appeng.api.implementations.IUpgradeableHost;
import appeng.api.networking.ticking.IGridTickable;
import appeng.tile.grid.AENetworkPowerTile;

public class TileInscriber extends AENetworkPowerTile implements IGridTickable, IUpgradeableHost, IConfigManagerHost
{
    private final int maxProcessingTime = 100;
    private final IConfigManager settings;
    private final UpgradeInventory upgrades;
    private int processingTime;
    private boolean smash;
    private int finalStep;
    private long clientStart;
    private final AppEngInternalInventory topItemHandler;
    private final AppEngInternalInventory bottomItemHandler;
    private final AppEngInternalInventory sideItemHandler;
    private final IItemHandler topItemHandlerExtern;
    private final IItemHandler bottomItemHandlerExtern;
    private final IItemHandler sideItemHandlerExtern;
    private IInscriberRecipe cachedTask;
    private final IItemHandlerModifiable inv;
    
    public TileInscriber() {
        this.processingTime = 0;
        this.topItemHandler = new AppEngInternalInventory(this, 1, 1);
        this.bottomItemHandler = new AppEngInternalInventory(this, 1, 1);
        this.sideItemHandler = new AppEngInternalInventory(this, 2, 1);
        this.cachedTask = null;
        this.inv = (IItemHandlerModifiable)new WrapperChainedItemHandler(new IItemHandler[] { (IItemHandler)this.topItemHandler, (IItemHandler)this.bottomItemHandler, (IItemHandler)this.sideItemHandler });
        this.getProxy().setValidSides(EnumSet.noneOf(EnumFacing.class));
        this.setInternalMaxPower(1600.0);
        this.getProxy().setIdlePowerUsage(0.0);
        this.settings = new ConfigManager(this);
        final ITileDefinition inscriberDefinition = AEApi.instance().definitions().blocks().inscriber();
        this.upgrades = new DefinitionUpgradeInventory(inscriberDefinition, this, this.getUpgradeSlots());
        this.sideItemHandler.setMaxStackSize(1, 64);
        final IAEItemFilter filter = new ItemHandlerFilter();
        this.topItemHandlerExtern = (IItemHandler)new WrapperFilteredItemHandler((IItemHandler)this.topItemHandler, filter);
        this.bottomItemHandlerExtern = (IItemHandler)new WrapperFilteredItemHandler((IItemHandler)this.bottomItemHandler, filter);
        this.sideItemHandlerExtern = (IItemHandler)new WrapperFilteredItemHandler((IItemHandler)this.sideItemHandler, filter);
    }
    
    private int getUpgradeSlots() {
        return 3;
    }
    
    @Override
    public AECableType getCableConnectionType(final AEPartLocation dir) {
        return AECableType.COVERED;
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound data) {
        super.func_189515_b(data);
        this.upgrades.writeToNBT(data, "upgrades");
        this.settings.writeToNBT(data);
        return data;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound data) {
        super.func_145839_a(data);
        this.upgrades.readFromNBT(data, "upgrades");
        this.settings.readFromNBT(data);
    }
    
    @Override
    protected boolean readFromStream(final ByteBuf data) throws IOException {
        final boolean c = super.readFromStream(data);
        final int slot = data.readByte();
        final boolean oldSmash = this.isSmash();
        final boolean newSmash = (slot & 0x40) == 0x40;
        if (oldSmash != newSmash && newSmash) {
            this.setSmash(true);
            this.setClientStart(System.currentTimeMillis());
        }
        for (int num = 0; num < this.inv.getSlots(); ++num) {
            if ((slot & 1 << num) > 0) {
                this.inv.setStackInSlot(num, AEItemStack.fromPacket(data).createItemStack());
            }
            else {
                this.inv.setStackInSlot(num, ItemStack.field_190927_a);
            }
        }
        this.cachedTask = null;
        return c;
    }
    
    @Override
    protected void writeToStream(final ByteBuf data) throws IOException {
        super.writeToStream(data);
        int slot = this.isSmash() ? 64 : 0;
        for (int num = 0; num < this.inv.getSlots(); ++num) {
            if (!this.inv.getStackInSlot(num).func_190926_b()) {
                slot |= 1 << num;
            }
        }
        data.writeByte(slot);
        for (int num = 0; num < this.inv.getSlots(); ++num) {
            if ((slot & 1 << num) > 0) {
                final AEItemStack st = AEItemStack.fromItemStack(this.inv.getStackInSlot(num));
                st.writeToPacket(data);
            }
        }
    }
    
    @Override
    public void setOrientation(final EnumFacing inForward, final EnumFacing inUp) {
        super.setOrientation(inForward, inUp);
        this.getProxy().setValidSides((EnumSet<EnumFacing>)EnumSet.complementOf((EnumSet<Enum>)EnumSet.of((E)this.getForward())));
        this.setPowerSides((EnumSet<EnumFacing>)EnumSet.complementOf((EnumSet<Enum>)EnumSet.of((E)this.getForward())));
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
    public boolean requiresTESR() {
        return true;
    }
    
    @Override
    public IItemHandler getInternalInventory() {
        return (IItemHandler)this.inv;
    }
    
    @Override
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removed, final ItemStack added) {
        try {
            if (slot == 0) {
                this.setProcessingTime(0);
            }
            if (!this.isSmash()) {
                this.markForUpdate();
            }
            this.cachedTask = null;
            this.getProxy().getTick().wakeDevice(this.getProxy().getNode());
        }
        catch (final GridAccessException ex) {}
    }
    
    @Override
    public TickingRequest getTickingRequest(final IGridNode node) {
        return new TickingRequest(TickRates.Inscriber.getMin(), TickRates.Inscriber.getMax(), !this.hasWork(), false);
    }
    
    private boolean hasWork() {
        if (this.getTask() != null) {
            return true;
        }
        this.setProcessingTime(0);
        return this.isSmash();
    }
    
    @Nullable
    public IInscriberRecipe getTask() {
        if (this.cachedTask == null) {
            this.cachedTask = this.getTask(this.sideItemHandler.getStackInSlot(0), this.topItemHandler.getStackInSlot(0), this.bottomItemHandler.getStackInSlot(0));
        }
        return this.cachedTask;
    }
    
    @Nullable
    private IInscriberRecipe getTask(final ItemStack input, final ItemStack plateA, final ItemStack plateB) {
        if (input.func_190926_b() || input.func_190916_E() > 1) {
            return null;
        }
        if (!plateA.func_190926_b() && plateA.func_190916_E() > 1) {
            return null;
        }
        if (!plateB.func_190926_b() && plateB.func_190916_E() > 1) {
            return null;
        }
        final IComparableDefinition namePress = AEApi.instance().definitions().materials().namePress();
        final boolean isNameA = namePress.isSameAs(plateA);
        final boolean isNameB = namePress.isSameAs(plateB);
        if ((isNameA && isNameB) || (isNameA && plateB.func_190926_b())) {
            return this.makeNamePressRecipe(input, plateA, plateB);
        }
        if (plateA.func_190926_b() && isNameB) {
            return this.makeNamePressRecipe(input, plateB, plateA);
        }
        for (final IInscriberRecipe recipe : AEApi.instance().registries().inscriber().getRecipes()) {
            final boolean matchA = (plateA.func_190926_b() && !recipe.getTopOptional().isPresent()) || (Platform.itemComparisons().isSameItem(plateA, recipe.getTopOptional().orElse(ItemStack.field_190927_a)) && ((plateB.func_190926_b() && !recipe.getBottomOptional().isPresent()) || Platform.itemComparisons().isSameItem(plateB, recipe.getBottomOptional().orElse(ItemStack.field_190927_a))));
            final boolean matchB = (plateB.func_190926_b() && !recipe.getTopOptional().isPresent()) || (Platform.itemComparisons().isSameItem(plateB, recipe.getTopOptional().orElse(ItemStack.field_190927_a)) && ((plateA.func_190926_b() && !recipe.getBottomOptional().isPresent()) || Platform.itemComparisons().isSameItem(plateA, recipe.getBottomOptional().orElse(ItemStack.field_190927_a))));
            if (matchA || matchB) {
                for (final ItemStack option : recipe.getInputs()) {
                    if (Platform.itemComparisons().isSameItem(input, option)) {
                        return recipe;
                    }
                }
            }
        }
        return null;
    }
    
    @Override
    public TickRateModulation tickingRequest(final IGridNode node, final int ticksSinceLastCall) {
        if (this.isSmash()) {
            ++this.finalStep;
            if (this.finalStep == 8) {
                final IInscriberRecipe out = this.getTask();
                if (out != null) {
                    final ItemStack outputCopy = out.getOutput().func_77946_l();
                    if (this.sideItemHandler.insertItem(1, outputCopy, false).func_190926_b()) {
                        this.setProcessingTime(0);
                        if (out.getProcessType() == InscriberProcessType.PRESS) {
                            this.topItemHandler.setStackInSlot(0, ItemStack.field_190927_a);
                            this.bottomItemHandler.setStackInSlot(0, ItemStack.field_190927_a);
                        }
                        this.sideItemHandler.setStackInSlot(0, ItemStack.field_190927_a);
                    }
                }
                this.saveChanges();
            }
            else if (this.finalStep == 16) {
                this.finalStep = 0;
                this.setSmash(false);
                this.markForUpdate();
            }
        }
        else {
            try {
                final IEnergyGrid eg = this.getProxy().getEnergy();
                IEnergySource src = this;
                final int speedFactor = 1 + this.upgrades.getInstalledUpgrades(Upgrades.SPEED);
                final int powerConsumption = 10 * speedFactor;
                final double powerThreshold = powerConsumption - 0.01;
                double powerReq = this.extractAEPower(powerConsumption, Actionable.SIMULATE, PowerMultiplier.CONFIG);
                if (powerReq <= powerThreshold) {
                    src = eg;
                    powerReq = eg.extractAEPower(powerConsumption, Actionable.SIMULATE, PowerMultiplier.CONFIG);
                }
                if (powerReq > powerThreshold) {
                    src.extractAEPower(powerConsumption, Actionable.MODULATE, PowerMultiplier.CONFIG);
                    if (this.getProcessingTime() == 0) {
                        this.setProcessingTime(this.getProcessingTime() + speedFactor);
                    }
                    else {
                        this.setProcessingTime(this.getProcessingTime() + ticksSinceLastCall * speedFactor);
                    }
                }
            }
            catch (final GridAccessException ex) {}
            if (this.getProcessingTime() > this.getMaxProcessingTime()) {
                this.setProcessingTime(this.getMaxProcessingTime());
                final IInscriberRecipe out = this.getTask();
                if (out != null) {
                    final ItemStack outputCopy = out.getOutput().func_77946_l();
                    if (this.sideItemHandler.insertItem(1, outputCopy, true).func_190926_b()) {
                        this.setSmash(true);
                        this.finalStep = 0;
                        this.markForUpdate();
                    }
                }
            }
        }
        return this.hasWork() ? TickRateModulation.URGENT : TickRateModulation.SLEEP;
    }
    
    @Override
    public IConfigManager getConfigManager() {
        return this.settings;
    }
    
    @Override
    public IItemHandler getInventoryByName(final String name) {
        if (name.equals("inv")) {
            return this.getInternalInventory();
        }
        if (name.equals("upgrades")) {
            return (IItemHandler)this.upgrades;
        }
        return null;
    }
    
    @Override
    protected IItemHandler getItemHandlerForSide(@Nonnull final EnumFacing facing) {
        if (facing == this.getUp()) {
            return this.topItemHandlerExtern;
        }
        if (facing == this.getUp().func_176734_d()) {
            return this.bottomItemHandlerExtern;
        }
        return this.sideItemHandlerExtern;
    }
    
    @Override
    public int getInstalledUpgrades(final Upgrades u) {
        return this.upgrades.getInstalledUpgrades(u);
    }
    
    @Override
    public void updateSetting(final IConfigManager manager, final Enum settingName, final Enum newValue) {
    }
    
    public long getClientStart() {
        return this.clientStart;
    }
    
    private void setClientStart(final long clientStart) {
        this.clientStart = clientStart;
    }
    
    public boolean isSmash() {
        return this.smash;
    }
    
    public void setSmash(final boolean smash) {
        this.smash = smash;
    }
    
    public int getMaxProcessingTime() {
        this.getClass();
        return 100;
    }
    
    public int getProcessingTime() {
        return this.processingTime;
    }
    
    private void setProcessingTime(final int processingTime) {
        this.processingTime = processingTime;
    }
    
    private IInscriberRecipe makeNamePressRecipe(final ItemStack input, final ItemStack plateA, final ItemStack plateB) {
        String name = "";
        if (!plateA.func_190926_b()) {
            final NBTTagCompound tag = Platform.openNbtData(plateA);
            name += tag.func_74779_i("InscribeName");
        }
        if (!plateB.func_190926_b()) {
            final NBTTagCompound tag = Platform.openNbtData(plateB);
            name = name + " " + tag.func_74779_i("InscribeName");
        }
        final ItemStack startingItem = input.func_77946_l();
        final ItemStack renamedItem = input.func_77946_l();
        final NBTTagCompound tag2 = Platform.openNbtData(renamedItem);
        final NBTTagCompound display = tag2.func_74775_l("display");
        tag2.func_74782_a("display", (NBTBase)display);
        if (name.length() > 0) {
            display.func_74778_a("Name", name);
        }
        else {
            display.func_82580_o("Name");
        }
        final List<ItemStack> inputs = Lists.newArrayList((Object[])new ItemStack[] { startingItem });
        final InscriberProcessType type = InscriberProcessType.INSCRIBE;
        final IInscriberRecipeBuilder builder = AEApi.instance().registries().inscriber().builder();
        builder.withInputs(inputs).withOutput(renamedItem).withProcessType(type);
        if (!plateA.func_190926_b()) {
            builder.withTopOptional(plateA);
        }
        if (!plateB.func_190926_b()) {
            builder.withBottomOptional(plateB);
        }
        return builder.build();
    }
    
    private class ItemHandlerFilter implements IAEItemFilter
    {
        @Override
        public boolean allowExtract(final IItemHandler inv, final int slot, final int amount) {
            return !TileInscriber.this.isSmash() && (inv == TileInscriber.this.topItemHandler || inv == TileInscriber.this.bottomItemHandler || slot == 1);
        }
        
        @Override
        public boolean allowInsert(final IItemHandler inv, final int slot, final ItemStack stack) {
            if (slot == 1) {
                return false;
            }
            if (TileInscriber.this.isSmash()) {
                return false;
            }
            if (inv != TileInscriber.this.topItemHandler && inv != TileInscriber.this.bottomItemHandler) {
                return true;
            }
            if (AEApi.instance().definitions().materials().namePress().isSameAs(stack)) {
                return true;
            }
            for (final ItemStack optionals : AEApi.instance().registries().inscriber().getOptionals()) {
                if (Platform.itemComparisons().isSameItem(stack, optionals)) {
                    return true;
                }
            }
            return false;
        }
    }
}
