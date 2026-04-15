// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.machine;

import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidTankInfo;
import net.minecraftforge.fluids.capability.FluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import cofh.core.util.helpers.AugmentHelper;
import cofh.api.item.IAugmentItem;
import cofh.core.network.PacketBase;
import net.minecraftforge.fluids.FluidStack;
import cofh.thermalexpansion.gui.container.machine.ContainerInsolator;
import net.minecraft.tileentity.TileEntity;
import cofh.thermalexpansion.gui.client.machine.GuiInsolator;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import cofh.core.util.helpers.ItemHelper;
import net.minecraftforge.fluids.FluidRegistry;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import cofh.core.util.core.EnergyConfig;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import java.util.HashSet;
import cofh.core.util.core.SlotConfig;
import cofh.core.util.core.SideConfig;
import cofh.core.fluid.FluidTankCore;
import cofh.thermalexpansion.util.managers.machine.InsolatorManager;

public class TileInsolator extends TileMachineBase
{
    private static final int TYPE;
    public static int basePower;
    public static final int MONOCULTURE_ENERGY_MOD = 50;
    private InsolatorManager.InsolatorRecipe curRecipe;
    private int inputTrackerPrimary;
    private int inputTrackerSecondary;
    private int outputTrackerPrimary;
    private int outputTrackerSecondary;
    public boolean lockPrimary;
    private FluidTankCore tank;
    protected boolean augmentTree;
    protected boolean augmentMonoculture;
    
    public static void initialize() {
        TileInsolator.SIDE_CONFIGS[TileInsolator.TYPE] = new SideConfig();
        TileInsolator.SIDE_CONFIGS[TileInsolator.TYPE].numConfig = 9;
        TileInsolator.SIDE_CONFIGS[TileInsolator.TYPE].slotGroups = new int[][] { new int[0], { 0, 1 }, { 2 }, { 3 }, { 2, 3 }, { 0 }, { 1 }, { 0, 1, 2, 3 }, { 0, 1, 2, 3 } };
        TileInsolator.SIDE_CONFIGS[TileInsolator.TYPE].sideTypes = new int[] { 0, 1, 2, 3, 4, 5, 6, 7, 8 };
        TileInsolator.SIDE_CONFIGS[TileInsolator.TYPE].defaultSides = new byte[] { 3, 1, 2, 2, 2, 2 };
        TileInsolator.ALT_SIDE_CONFIGS[TileInsolator.TYPE] = new SideConfig();
        TileInsolator.ALT_SIDE_CONFIGS[TileInsolator.TYPE].numConfig = 2;
        TileInsolator.ALT_SIDE_CONFIGS[TileInsolator.TYPE].slotGroups = new int[][] { new int[0], { 0, 1 }, { 2 }, { 3 }, { 2, 3 }, { 0 }, { 1 }, { 0, 1, 2, 3 }, { 0, 1, 2, 3 } };
        TileInsolator.ALT_SIDE_CONFIGS[TileInsolator.TYPE].sideTypes = new int[] { 0, 7 };
        TileInsolator.ALT_SIDE_CONFIGS[TileInsolator.TYPE].defaultSides = new byte[] { 1, 1, 1, 1, 1, 1 };
        TileInsolator.SLOT_CONFIGS[TileInsolator.TYPE] = new SlotConfig();
        TileInsolator.SLOT_CONFIGS[TileInsolator.TYPE].allowInsertionSlot = new boolean[] { true, true, false, false, false };
        TileInsolator.SLOT_CONFIGS[TileInsolator.TYPE].allowExtractionSlot = new boolean[] { false, false, true, true, false };
        (TileInsolator.VALID_AUGMENTS[TileInsolator.TYPE] = new HashSet<String>()).add("machineInsolatorFertilizer");
        TileInsolator.VALID_AUGMENTS[TileInsolator.TYPE].add("machineInsolatorMonoculture");
        TileInsolator.VALID_AUGMENTS[TileInsolator.TYPE].add("machineInsolatorTree");
        TileInsolator.VALID_AUGMENTS[TileInsolator.TYPE].add("machineSecondary");
        TileInsolator.VALID_AUGMENTS[TileInsolator.TYPE].add("machineSecondaryNull");
        TileInsolator.LIGHT_VALUES[TileInsolator.TYPE] = 14;
        GameRegistry.registerTileEntity((Class)TileInsolator.class, "thermalexpansion:machine_insolator");
        config();
    }
    
    public static void config() {
        final String category = "Machine.Insolator";
        BlockMachine.enable[TileInsolator.TYPE] = ThermalExpansion.CONFIG.get(category, "Enable", true);
        final String comment = "Adjust this value to change the Energy consumption (in RF/t) for a Phytogenic Insolator. This base value will scale with block level and Augments.";
        TileInsolator.basePower = ThermalExpansion.CONFIG.getConfiguration().getInt("BasePower", category, TileInsolator.basePower, 10, 5000, comment);
        (TileInsolator.ENERGY_CONFIGS[TileInsolator.TYPE] = new EnergyConfig()).setDefaultParams(TileInsolator.basePower, TileInsolator.smallStorage);
    }
    
    public TileInsolator() {
        this.lockPrimary = true;
        this.tank = new FluidTankCore(10000);
        Arrays.fill(this.inventory = new ItemStack[5], ItemStack.field_190927_a);
        this.createAllSlots(this.inventory.length);
        this.tank.setLock(FluidRegistry.WATER);
    }
    
    public int getType() {
        return TileInsolator.TYPE;
    }
    
    public int getMaxInputSlot() {
        return 1;
    }
    
    @Override
    protected boolean canStart() {
        if (this.inventory[0].func_190926_b() || this.inventory[1].func_190926_b() || this.energyStorage.getEnergyStored() <= 0) {
            return false;
        }
        this.getRecipe();
        if (this.curRecipe == null) {
            return false;
        }
        if (this.tank.getFluidAmount() < this.curRecipe.getWater()) {
            return false;
        }
        if (this.curRecipe.getType() == InsolatorManager.Type.TREE && !this.augmentTree) {
            return false;
        }
        if (InsolatorManager.isRecipeReversed(this.inventory[0], this.inventory[1])) {
            if (this.curRecipe.getPrimaryInput().func_190916_E() > this.inventory[1].func_190916_E() || this.curRecipe.getSecondaryInput().func_190916_E() > this.inventory[0].func_190916_E()) {
                return false;
            }
        }
        else if (this.curRecipe.getPrimaryInput().func_190916_E() > this.inventory[0].func_190916_E() || this.curRecipe.getSecondaryInput().func_190916_E() > this.inventory[1].func_190916_E()) {
            return false;
        }
        final ItemStack primaryItem = this.curRecipe.getPrimaryOutput();
        final ItemStack secondaryItem = this.curRecipe.getSecondaryOutput();
        if (!secondaryItem.func_190926_b() && !this.inventory[3].func_190926_b() && !this.augmentSecondaryNull) {
            if (!this.inventory[3].func_77969_a(secondaryItem)) {
                return false;
            }
            if (this.inventory[3].func_190916_E() + secondaryItem.func_190916_E() > secondaryItem.func_77976_d()) {
                return false;
            }
        }
        return this.inventory[2].func_190926_b() || (this.inventory[2].func_77969_a(primaryItem) && this.inventory[2].func_190916_E() + primaryItem.func_190916_E() <= primaryItem.func_77976_d());
    }
    
    @Override
    protected boolean hasValidInput() {
        if (this.curRecipe == null) {
            this.getRecipe();
        }
        if (this.curRecipe == null) {
            return false;
        }
        if (InsolatorManager.isRecipeReversed(this.inventory[0], this.inventory[1])) {
            return this.curRecipe.getPrimaryInput().func_190916_E() <= this.inventory[1].func_190916_E() && this.curRecipe.getSecondaryInput().func_190916_E() <= this.inventory[0].func_190916_E();
        }
        return this.curRecipe.getPrimaryInput().func_190916_E() <= this.inventory[0].func_190916_E() && this.curRecipe.getSecondaryInput().func_190916_E() <= this.inventory[1].func_190916_E();
    }
    
    @Override
    protected void clearRecipe() {
        this.curRecipe = null;
    }
    
    @Override
    protected void getRecipe() {
        this.curRecipe = InsolatorManager.getRecipe(this.inventory[1], this.inventory[0]);
    }
    
    @Override
    protected void processStart() {
        this.processMax = this.curRecipe.getEnergy() * this.energyMod / 100;
        this.processRem = this.processMax;
    }
    
    @Override
    protected void processFinish() {
        if (this.curRecipe == null) {
            this.getRecipe();
        }
        if (this.curRecipe == null) {
            this.processOff();
            return;
        }
        this.tank.modifyFluidStored(-this.curRecipe.getWater());
        final ItemStack primaryItem = this.curRecipe.getPrimaryOutput();
        final ItemStack secondaryItem = this.curRecipe.getSecondaryOutput();
        final boolean hasFertilizer = this.curRecipe.hasFertilizer();
        if (hasFertilizer) {
            final ItemStack input = this.curRecipe.getPrimaryInput();
            if (this.inventory[2].func_190926_b()) {
                this.inventory[2] = ItemHelper.cloneStack(primaryItem);
            }
            else {
                this.inventory[2].func_190917_f(primaryItem.func_190916_E());
            }
            if (!secondaryItem.func_190926_b()) {
                final int modifiedChance = this.secondaryChance;
                int recipeChance = this.curRecipe.getSecondaryOutputChance();
                if (this.augmentMonoculture && secondaryItem.func_77969_a(input)) {
                    recipeChance -= 100;
                }
                if (recipeChance >= 100 || this.field_145850_b.field_73012_v.nextInt(modifiedChance) < recipeChance) {
                    if (this.inventory[3].func_190926_b()) {
                        this.inventory[3] = ItemHelper.cloneStack(secondaryItem);
                    }
                    else if (this.inventory[3].func_77969_a(secondaryItem)) {
                        this.inventory[3].func_190917_f(secondaryItem.func_190916_E());
                    }
                    if (this.field_145850_b.field_73012_v.nextInt(100) < recipeChance - modifiedChance) {
                        this.inventory[3].func_190917_f(secondaryItem.func_190916_E());
                    }
                    if (this.inventory[3].func_190916_E() > this.inventory[3].func_77976_d()) {
                        this.inventory[3].func_190920_e(this.inventory[3].func_77976_d());
                    }
                }
            }
            final int countInput = this.augmentMonoculture ? 0 : this.curRecipe.getPrimaryInput().func_190916_E();
            final int countFertilizer = this.curRecipe.getSecondaryInput().func_190916_E();
            if (this.reuseChance > 0) {
                if (InsolatorManager.isItemFertilizer(this.inventory[0])) {
                    if (this.field_145850_b.field_73012_v.nextInt(100) >= this.reuseChance) {
                        this.inventory[0].func_190918_g(countFertilizer);
                    }
                    this.inventory[1].func_190918_g(countInput);
                }
                else {
                    if (this.field_145850_b.field_73012_v.nextInt(100) >= this.reuseChance) {
                        this.inventory[1].func_190918_g(countFertilizer);
                    }
                    this.inventory[0].func_190918_g(countInput);
                }
            }
            else if (InsolatorManager.isItemFertilizer(this.inventory[0])) {
                this.inventory[0].func_190918_g(countFertilizer);
                this.inventory[1].func_190918_g(countInput);
            }
            else {
                this.inventory[1].func_190918_g(countFertilizer);
                this.inventory[0].func_190918_g(countInput);
            }
        }
        else {
            if (this.inventory[2].func_190926_b()) {
                this.inventory[2] = ItemHelper.cloneStack(primaryItem);
            }
            else {
                this.inventory[2].func_190917_f(primaryItem.func_190916_E());
            }
            if (!secondaryItem.func_190926_b()) {
                final int modifiedChance2 = this.secondaryChance;
                final int recipeChance2 = this.curRecipe.getSecondaryOutputChance();
                if (recipeChance2 >= 100 || this.field_145850_b.field_73012_v.nextInt(modifiedChance2) < recipeChance2) {
                    if (this.inventory[3].func_190926_b()) {
                        this.inventory[3] = ItemHelper.cloneStack(secondaryItem);
                        if (this.field_145850_b.field_73012_v.nextInt(100) < recipeChance2 - modifiedChance2) {
                            this.inventory[3].func_190917_f(secondaryItem.func_190916_E());
                        }
                    }
                    else if (this.inventory[3].func_77969_a(secondaryItem)) {
                        this.inventory[3].func_190917_f(secondaryItem.func_190916_E());
                        if (this.field_145850_b.field_73012_v.nextInt(100) < recipeChance2 - modifiedChance2) {
                            this.inventory[3].func_190917_f(secondaryItem.func_190916_E());
                        }
                    }
                    if (this.inventory[3].func_190916_E() > this.inventory[3].func_77976_d()) {
                        this.inventory[3].func_190920_e(this.inventory[3].func_77976_d());
                    }
                }
            }
            final int count1 = this.curRecipe.getPrimaryInput().func_190916_E();
            final int count2 = this.curRecipe.getSecondaryInput().func_190916_E();
            if (InsolatorManager.isRecipeReversed(this.inventory[0], this.inventory[1])) {
                this.inventory[1].func_190918_g(count1);
                this.inventory[0].func_190918_g(count2);
            }
            else {
                this.inventory[0].func_190918_g(count1);
                this.inventory[1].func_190918_g(count2);
            }
        }
        if (this.inventory[0].func_190916_E() <= 0) {
            this.inventory[0] = ItemStack.field_190927_a;
        }
        if (this.inventory[1].func_190916_E() <= 0) {
            this.inventory[1] = ItemStack.field_190927_a;
        }
    }
    
    @Override
    protected void transferInput() {
        if (!this.getTransferIn()) {
            return;
        }
        for (int i = this.inputTrackerPrimary + 1; i <= this.inputTrackerPrimary + 6; ++i) {
            final int side = i % 6;
            if (SideConfig.isPrimaryInput(this.sideConfig.sideTypes[this.sideCache[side]]) && this.extractItem(0, TileInsolator.ITEM_TRANSFER[this.level], EnumFacing.field_82609_l[side])) {
                this.inputTrackerPrimary = side;
                break;
            }
        }
        for (int i = this.inputTrackerSecondary + 1; i <= this.inputTrackerSecondary + 6; ++i) {
            final int side = i % 6;
            if (SideConfig.isSecondaryInput(this.sideConfig.sideTypes[this.sideCache[side]]) && this.extractItem(1, TileInsolator.ITEM_TRANSFER[this.level], EnumFacing.field_82609_l[side])) {
                this.inputTrackerSecondary = side;
                break;
            }
        }
    }
    
    @Override
    protected void transferOutput() {
        if (!this.getTransferOut()) {
            return;
        }
        if (!this.inventory[2].func_190926_b()) {
            for (int i = this.outputTrackerPrimary + 1; i <= this.outputTrackerPrimary + 6; ++i) {
                final int side = i % 6;
                if (SideConfig.isPrimaryOutput(this.sideConfig.sideTypes[this.sideCache[side]]) && this.transferItem(2, TileInsolator.ITEM_TRANSFER[this.level], EnumFacing.field_82609_l[side])) {
                    this.outputTrackerPrimary = side;
                    break;
                }
            }
        }
        if (this.inventory[3].func_190926_b()) {
            return;
        }
        for (int i = this.outputTrackerSecondary + 1; i <= this.outputTrackerSecondary + 6; ++i) {
            final int side = i % 6;
            if (SideConfig.isSecondaryOutput(this.sideConfig.sideTypes[this.sideCache[side]]) && this.transferItem(3, TileInsolator.ITEM_TRANSFER[this.level], EnumFacing.field_82609_l[side])) {
                this.outputTrackerSecondary = side;
                break;
            }
        }
    }
    
    protected boolean readPortableTagInternal(final EntityPlayer player, final NBTTagCompound tag) {
        if (!super.readPortableTagInternal(player, tag)) {
            return false;
        }
        this.lockPrimary = tag.func_74767_n("SlotLock");
        return true;
    }
    
    protected boolean writePortableTagInternal(final EntityPlayer player, final NBTTagCompound tag) {
        if (!super.writePortableTagInternal(player, tag)) {
            return false;
        }
        tag.func_74757_a("SlotLock", this.lockPrimary);
        return true;
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiInsolator(inventory, (TileEntity)this);
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerInsolator(inventory, (TileEntity)this);
    }
    
    public FluidTankCore getTank() {
        return this.tank;
    }
    
    public FluidStack getTankFluid() {
        return this.tank.getFluid();
    }
    
    public void setMode(final boolean mode) {
        final boolean lastMode = this.lockPrimary;
        this.lockPrimary = mode;
        this.sendModePacket();
        this.lockPrimary = lastMode;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.inputTrackerPrimary = nbt.func_74762_e("TrackIn");
        this.inputTrackerSecondary = nbt.func_74762_e("TrackIn2");
        this.outputTrackerPrimary = nbt.func_74762_e("Tracker1");
        this.outputTrackerSecondary = nbt.func_74762_e("Tracker2");
        this.lockPrimary = nbt.func_74767_n("SlotLock");
        this.tank.readFromNBT(nbt);
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74768_a("TrackIn", this.inputTrackerPrimary);
        nbt.func_74768_a("TrackIn2", this.inputTrackerSecondary);
        nbt.func_74768_a("Tracker1", this.outputTrackerPrimary);
        nbt.func_74768_a("Tracker2", this.outputTrackerSecondary);
        nbt.func_74757_a("SlotLock", this.lockPrimary);
        this.tank.writeToNBT(nbt);
        return nbt;
    }
    
    public PacketBase getModePacket() {
        final PacketBase payload = super.getModePacket();
        payload.addBool(this.lockPrimary);
        return payload;
    }
    
    protected void handleModePacket(final PacketBase payload) {
        super.handleModePacket(payload);
        this.lockPrimary = payload.getBool();
        this.callNeighborTileChange();
    }
    
    @Override
    public PacketBase getGuiPacket() {
        final PacketBase payload = super.getGuiPacket();
        payload.addBool(this.lockPrimary);
        payload.addFluidStack(this.tank.getFluid());
        return payload;
    }
    
    @Override
    protected void handleGuiPacket(final PacketBase payload) {
        super.handleGuiPacket(payload);
        this.lockPrimary = payload.getBool();
        this.tank.setFluid(payload.getFluidStack());
    }
    
    @Override
    protected void preAugmentInstall() {
        super.preAugmentInstall();
        this.augmentTree = false;
        this.augmentMonoculture = false;
    }
    
    @Override
    protected boolean isValidAugment(final IAugmentItem.AugmentType type, final String id) {
        return (!this.augmentMonoculture || !"machineInsolatorMonoculture".equals(id)) && (!this.augmentTree || !"machineInsolatorTree".equals(id)) && super.isValidAugment(type, id);
    }
    
    @Override
    protected boolean installAugmentToSlot(final int slot) {
        final String id = AugmentHelper.getAugmentIdentifier(this.augments[slot]);
        if ("machineInsolatorFertilizer".equals(id)) {
            this.reuseChance += 20;
            this.energyMod += 15;
        }
        if (!this.augmentMonoculture && "machineInsolatorMonoculture".equals(id)) {
            this.augmentMonoculture = true;
            this.hasModeAugment = true;
            this.reuseChance += 10;
            this.energyMod += 50;
            return true;
        }
        if (!this.augmentTree && "machineInsolatorTree".equals(id)) {
            return this.augmentTree = true;
        }
        return super.installAugmentToSlot(slot);
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        if (this.lockPrimary) {
            if (slot == 0) {
                return InsolatorManager.isItemFertilizer(stack);
            }
            if (slot == 1) {
                return !InsolatorManager.isItemFertilizer(stack) && InsolatorManager.isItemValid(stack);
            }
        }
        return slot > 1 || InsolatorManager.isItemValid(stack);
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing from) {
        return super.hasCapability((Capability)capability, from) || capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY;
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing from) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new IFluidHandler() {
                public IFluidTankProperties[] getTankProperties() {
                    final FluidTankInfo info = TileInsolator.this.tank.getInfo();
                    return new IFluidTankProperties[] { (IFluidTankProperties)new FluidTankProperties(info.fluid, info.capacity, true, false) };
                }
                
                public int fill(final FluidStack resource, final boolean doFill) {
                    return TileInsolator.this.tank.fill(resource, doFill);
                }
                
                @Nullable
                public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                    if (TileInsolator.this.isActive) {
                        return null;
                    }
                    if (from == null || SideConfig.allowExtraction(TileInsolator.this.sideConfig.sideTypes[TileInsolator.this.sideCache[from.ordinal()]])) {
                        return TileInsolator.this.tank.drain(resource, doDrain);
                    }
                    return null;
                }
                
                @Nullable
                public FluidStack drain(final int maxDrain, final boolean doDrain) {
                    if (TileInsolator.this.isActive) {
                        return null;
                    }
                    if (from == null || SideConfig.allowExtraction(TileInsolator.this.sideConfig.sideTypes[TileInsolator.this.sideCache[from.ordinal()]])) {
                        return TileInsolator.this.tank.drain(maxDrain, doDrain);
                    }
                    return null;
                }
            });
        }
        return (T)super.getCapability((Capability)capability, from);
    }
    
    static {
        TYPE = BlockMachine.Type.INSOLATOR.getMetadata();
        TileInsolator.basePower = 20;
    }
}
