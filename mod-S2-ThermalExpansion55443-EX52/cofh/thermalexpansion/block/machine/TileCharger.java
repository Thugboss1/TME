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
import cofh.core.util.helpers.ServerHelper;
import cofh.core.util.helpers.MathHelper;
import cofh.core.util.helpers.AugmentHelper;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidStack;
import cofh.thermalexpansion.gui.container.machine.ContainerCharger;
import net.minecraft.tileentity.TileEntity;
import cofh.thermalexpansion.gui.client.machine.GuiCharger;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.energy.CapabilityEnergy;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermalexpansion.util.managers.machine.ChargerManager;
import cofh.thermalexpansion.item.ItemCapacitor;
import com.google.common.collect.Iterables;
import net.minecraft.entity.Entity;
import cofh.core.util.helpers.BaublesHelper;
import net.minecraft.entity.player.InventoryPlayer;
import java.util.Iterator;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import cofh.core.util.helpers.EnergyHelper;
import cofh.thermalfoundation.init.TFFluids;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import cofh.core.util.core.EnergyConfig;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import java.util.HashSet;
import cofh.core.util.core.SlotConfig;
import cofh.core.util.core.SideConfig;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import cofh.core.fluid.FluidTankCore;
import net.minecraftforge.energy.IEnergyStorage;
import cofh.redstoneflux.api.IEnergyContainerItem;

public class TileCharger extends TileMachineBase
{
    private static final int TYPE;
    private static final int[] ENERGY_TRANSFER;
    public static int basePower;
    public static int repairEnergy;
    public static int repairFluid;
    public static int wirelessRange;
    private int inputTracker;
    private int outputTracker;
    private IEnergyContainerItem containerItem;
    private boolean hasContainerItem;
    private IEnergyStorage handler;
    private boolean hasEnergyHandler;
    private boolean hasRepairItem;
    private FluidTankCore tank;
    private List<EntityPlayer> players;
    protected boolean augmentThroughput;
    protected boolean augmentRepair;
    protected boolean augmentWireless;
    protected boolean flagRepair;
    protected boolean flagWireless;
    
    public static void initialize() {
        TileCharger.SIDE_CONFIGS[TileCharger.TYPE] = new SideConfig();
        TileCharger.SIDE_CONFIGS[TileCharger.TYPE].numConfig = 5;
        TileCharger.SIDE_CONFIGS[TileCharger.TYPE].slotGroups = new int[][] { new int[0], { 0 }, { 2 }, { 0, 2 }, { 0, 2 } };
        TileCharger.SIDE_CONFIGS[TileCharger.TYPE].sideTypes = new int[] { 0, 1, 4, 7, 8 };
        TileCharger.SIDE_CONFIGS[TileCharger.TYPE].defaultSides = new byte[] { 1, 1, 2, 2, 2, 2 };
        TileCharger.ALT_SIDE_CONFIGS[TileCharger.TYPE] = new SideConfig();
        TileCharger.ALT_SIDE_CONFIGS[TileCharger.TYPE].numConfig = 2;
        TileCharger.ALT_SIDE_CONFIGS[TileCharger.TYPE].slotGroups = new int[][] { new int[0], { 0 }, { 2 }, { 0, 2 }, { 0, 2 } };
        TileCharger.ALT_SIDE_CONFIGS[TileCharger.TYPE].sideTypes = new int[] { 0, 7 };
        TileCharger.ALT_SIDE_CONFIGS[TileCharger.TYPE].defaultSides = new byte[] { 1, 1, 1, 1, 1, 1 };
        TileCharger.SLOT_CONFIGS[TileCharger.TYPE] = new SlotConfig();
        TileCharger.SLOT_CONFIGS[TileCharger.TYPE].allowInsertionSlot = new boolean[] { true, false, false, false };
        TileCharger.SLOT_CONFIGS[TileCharger.TYPE].allowExtractionSlot = new boolean[] { false, false, true, false };
        (TileCharger.VALID_AUGMENTS[TileCharger.TYPE] = new HashSet<String>()).add("machineChargerThroughput");
        TileCharger.VALID_AUGMENTS[TileCharger.TYPE].add("machineChargerRepair");
        TileCharger.VALID_AUGMENTS[TileCharger.TYPE].add("machineChargerWireless");
        TileCharger.LIGHT_VALUES[TileCharger.TYPE] = 7;
        for (int i = 0; i < TileCharger.ENERGY_TRANSFER.length; ++i) {
            final int[] energy_TRANSFER = TileCharger.ENERGY_TRANSFER;
            final int n = i;
            energy_TRANSFER[n] *= 2000;
        }
        GameRegistry.registerTileEntity((Class)TileCharger.class, "thermalexpansion:machine_charger");
        config();
    }
    
    public static void config() {
        final String category = "Machine.Charger";
        BlockMachine.enable[TileCharger.TYPE] = ThermalExpansion.CONFIG.get(category, "Enable", true);
        String comment = "Adjust this value to change the Energy consumption (in RF/t) for an Energetic Infuser. This base value will scale with block level and Augments.";
        TileCharger.basePower = ThermalExpansion.CONFIG.getConfiguration().getInt("BasePower", category, TileCharger.basePower, 10, 5000, comment);
        (TileCharger.ENERGY_CONFIGS[TileCharger.TYPE] = new EnergyConfig()).setDefaultParams(TileCharger.basePower, TileCharger.smallStorage);
        comment = "Adjust this value to change the amount of RF per point of durability in the Energetic Infuser with the Flux Reconstruction augment.";
        TileCharger.repairEnergy = ThermalExpansion.CONFIG.getConfiguration().getInt("RepairEnergy", category, TileCharger.repairEnergy, 100, 10000, comment);
        comment = "Adjust this value to change the amount of Essence of Knowledge per point of durability in the Energetic Infuser with the Flux Reconstruction augment.";
        TileCharger.repairFluid = ThermalExpansion.CONFIG.getConfiguration().getInt("RepairFluid", category, TileCharger.repairFluid, 1, 1000, comment);
        comment = "Adjust this value to change the wireless range for the Energetic Infuser with the Parabolic Flux Coupling augment.";
        TileCharger.wirelessRange = ThermalExpansion.CONFIG.getConfiguration().getInt("WirelessRange", category, TileCharger.wirelessRange, 8, 128, comment);
        TileCharger.wirelessRange *= TileCharger.wirelessRange;
    }
    
    public TileCharger() {
        this.containerItem = null;
        this.hasContainerItem = false;
        this.handler = null;
        this.hasEnergyHandler = false;
        this.hasRepairItem = false;
        this.tank = new FluidTankCore(4000);
        this.players = new ArrayList<EntityPlayer>();
        Arrays.fill(this.inventory = new ItemStack[4], ItemStack.field_190927_a);
        this.createAllSlots(this.inventory.length);
        this.tank.setLock(TFFluids.fluidExperience);
    }
    
    public int getType() {
        return TileCharger.TYPE;
    }
    
    private void updateContainerItem() {
        final boolean curActive = this.isActive;
        if (this.augmentWireless || this.augmentRepair) {
            this.transferContainerItem();
            this.processOff();
        }
        else if (this.isActive) {
            this.processTickContainerItem();
            if (this.canFinishContainerItem()) {
                this.transferContainerItem();
                this.transferOutput();
                this.transferInput();
                if (!this.redstoneControlOrDisable() || !this.canStartContainerItem()) {
                    this.processOff();
                }
                else {
                    this.processTickContainerItem();
                }
            }
        }
        else if (this.redstoneControlOrDisable()) {
            if (this.timeCheck()) {
                this.transferOutput();
                this.transferInput();
            }
            if (this.timeCheckEighth() && this.canStartContainerItem()) {
                this.processTickContainerItem();
                this.isActive = true;
            }
        }
        this.updateIfChanged(curActive);
        this.chargeEnergy();
    }
    
    private boolean canStartContainerItem() {
        if (!EnergyHelper.isEnergyContainerItem(this.inventory[1]) || this.augmentRepair || this.augmentWireless) {
            this.containerItem = null;
            return this.hasContainerItem = false;
        }
        return true;
    }
    
    private boolean canFinishContainerItem() {
        return this.containerItem.getEnergyStored(this.inventory[1]) >= this.containerItem.getMaxEnergyStored(this.inventory[1]) || this.augmentRepair || this.augmentWireless;
    }
    
    private int processTickContainerItem() {
        final int energy = this.containerItem.receiveEnergy(this.inventory[1], this.calcEnergyItem(), false);
        this.energyStorage.modifyEnergyStored(-energy);
        return energy;
    }
    
    private void updateHandler() {
        final boolean curActive = this.isActive;
        if (this.augmentWireless || this.augmentRepair) {
            this.transferHandler();
            this.processOff();
        }
        else if (this.isActive) {
            this.processTickHandler();
            if (this.canFinishHandler()) {
                this.transferHandler();
                this.transferOutput();
                this.transferInput();
                if (!this.redstoneControlOrDisable() || !this.canStartHandler()) {
                    this.processOff();
                }
                else {
                    this.processTickHandler();
                }
            }
        }
        else if (this.redstoneControlOrDisable()) {
            if (this.timeCheck()) {
                this.transferOutput();
                this.transferInput();
            }
            if (this.timeCheckEighth() && this.canStartHandler()) {
                this.processTickHandler();
                this.isActive = true;
            }
        }
        this.updateIfChanged(curActive);
        this.chargeEnergy();
    }
    
    private boolean canStartHandler() {
        if (!EnergyHelper.isEnergyHandler(this.inventory[1]) || this.augmentRepair || this.augmentWireless) {
            this.handler = null;
            return this.hasEnergyHandler = false;
        }
        return true;
    }
    
    private boolean canFinishHandler() {
        return (this.handler.canReceive() && this.handler.getEnergyStored() >= this.handler.getMaxEnergyStored()) || this.augmentRepair || this.augmentWireless;
    }
    
    private int processTickHandler() {
        final int energy = this.handler.receiveEnergy(this.calcEnergyItem(), false);
        this.energyStorage.modifyEnergyStored(-energy);
        return energy;
    }
    
    public void updateRepairItem() {
        final boolean curActive = this.isActive;
        if (this.isActive) {
            this.processTickRepairItem();
            if (this.canFinishRepairItem()) {
                this.transferRepairItem();
                this.transferOutput();
                this.transferInput();
                this.energyStorage.modifyEnergyStored(this.processRem);
                this.processRem = 0;
                if (!this.redstoneControlOrDisable() || !this.canStartRepairItem()) {
                    this.processOff();
                }
                else {
                    this.processTickRepairItem();
                }
            }
        }
        else if (this.redstoneControlOrDisable()) {
            if (this.timeCheck()) {
                this.transferOutput();
                this.transferInput();
            }
            if (this.timeCheckEighth() && this.canStartRepairItem()) {
                this.processTickRepairItem();
                this.isActive = true;
            }
        }
        this.updateIfChanged(curActive);
        this.chargeEnergy();
    }
    
    private boolean canStartRepairItem() {
        return (this.inventory[1].func_77984_f() && this.augmentRepair) || (this.hasRepairItem = false);
    }
    
    private boolean canFinishRepairItem() {
        return this.inventory[1].func_77952_i() <= 0 || !this.augmentRepair;
    }
    
    private int processTickRepairItem() {
        if (this.inventory[1].func_77952_i() <= 0) {
            return 0;
        }
        final int energy = this.calcEnergyRepair();
        this.processRem += energy;
        if (this.processRem >= TileCharger.repairEnergy) {
            this.inventory[1].func_77964_b(this.inventory[1].func_77952_i() - 1);
            this.tank.modifyFluidStored(-TileCharger.repairFluid);
            this.processRem -= TileCharger.repairEnergy;
        }
        this.energyStorage.modifyEnergyStored(-energy);
        return energy;
    }
    
    public void updateWireless() {
        final boolean curActive = this.isActive;
        if (this.timeCheckEighth()) {
            this.findPlayersInRange();
        }
        if (this.isActive) {
            this.processTickWireless();
            if (!this.redstoneControlOrDisable() || this.calcEnergyWireless() <= 0) {
                this.processOff();
            }
        }
        else if (this.redstoneControlOrDisable() && this.timeCheckEighth() && this.calcEnergyWireless() > 0) {
            this.processTickWireless();
            this.isActive = true;
        }
        this.updateIfChanged(curActive);
        this.chargeEnergy();
    }
    
    private void findPlayersInRange() {
        this.players.clear();
        final Vec3d posCenter = new Vec3d((Vec3i)this.field_174879_c).func_72441_c(0.5, 0.5, 0.5);
        for (final EntityPlayer player : this.field_145850_b.field_73010_i) {
            if (player.func_174791_d().func_72436_e(posCenter) < TileCharger.wirelessRange) {
                this.players.add(player);
            }
        }
    }
    
    private int processTickWireless() {
        int energy = 0;
        for (final EntityPlayer player : this.players) {
            energy += this.chargeInventoryItem(player.field_71071_by, false);
        }
        return energy;
    }
    
    private int chargeInventoryItem(final InventoryPlayer inventory, final boolean simulate) {
        final Iterable<ItemStack> equipment = Iterables.concat((Iterable)Arrays.asList(BaublesHelper.getBaubles((Entity)inventory.field_70458_d), (Iterable)inventory.field_70462_a));
        for (final ItemStack stack : equipment) {
            if (this.energyStorage.getEnergyStored() <= 0) {
                return 0;
            }
            if (stack.func_190926_b() || !(stack.func_77973_b() instanceof ItemCapacitor)) {
                continue;
            }
            final int energy = ((IEnergyContainerItem)stack.func_77973_b()).receiveEnergy(stack, Math.min(this.energyStorage.getEnergyStored(), this.getEnergyTransfer(this.level) / 2), simulate);
            if (energy > 0) {
                if (!simulate) {
                    this.energyStorage.modifyEnergyStored(-energy);
                }
                return energy;
            }
        }
        return 0;
    }
    
    @Override
    public void func_73660_a() {
        if (this.hasContainerItem) {
            this.updateContainerItem();
        }
        else if (this.hasEnergyHandler) {
            this.updateHandler();
        }
        else if (this.hasRepairItem) {
            this.updateRepairItem();
        }
        else if (this.augmentWireless) {
            this.updateWireless();
        }
        else {
            super.func_73660_a();
        }
    }
    
    @Override
    protected int getMaxInputSlot() {
        return -1;
    }
    
    @Override
    protected boolean canStart() {
        if (!this.inventory[1].func_190926_b()) {
            if (this.energyStorage.getEnergyStored() <= 0 || this.hasContainerItem || this.hasEnergyHandler) {
                return false;
            }
            if (!this.augmentWireless) {
                final ChargerManager.ChargerRecipe recipe = ChargerManager.getRecipe(this.inventory[1]);
                if (recipe == null) {
                    return false;
                }
                if (this.inventory[1].func_190916_E() < recipe.getInput().func_190916_E()) {
                    return false;
                }
                final ItemStack output = recipe.getOutput();
                return this.inventory[2].func_190926_b() || (this.inventory[2].func_77969_a(output) && this.inventory[2].func_190916_E() + output.func_190916_E() <= output.func_77976_d());
            }
        }
        if (this.inventory[0].func_190926_b() || this.energyStorage.getEnergyStored() <= 0) {
            return false;
        }
        if (!this.augmentWireless && !this.augmentRepair) {
            if (!this.hasContainerItem && EnergyHelper.isEnergyContainerItem(this.inventory[0])) {
                this.inventory[1] = ItemHelper.cloneStack(this.inventory[0], 1);
                this.inventory[0].func_190918_g(1);
                if (this.inventory[0].func_190916_E() <= 0) {
                    this.inventory[0] = ItemStack.field_190927_a;
                }
                this.containerItem = (IEnergyContainerItem)this.inventory[1].func_77973_b();
                this.hasContainerItem = true;
                return false;
            }
            if (!this.hasEnergyHandler && EnergyHelper.isEnergyHandler(this.inventory[0])) {
                this.inventory[1] = ItemHelper.cloneStack(this.inventory[0], 1);
                this.inventory[0].func_190918_g(1);
                if (this.inventory[0].func_190916_E() <= 0) {
                    this.inventory[0] = ItemStack.field_190927_a;
                }
                this.handler = (IEnergyStorage)this.inventory[1].getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
                this.hasEnergyHandler = true;
                return false;
            }
        }
        else {
            if (this.augmentWireless) {
                return true;
            }
            if (!this.hasRepairItem && this.inventory[0].func_77984_f()) {
                this.inventory[1] = ItemHelper.cloneStack(this.inventory[0], 1);
                this.inventory[0].func_190918_g(1);
                if (this.inventory[0].func_190916_E() <= 0) {
                    this.inventory[0] = ItemStack.field_190927_a;
                }
                this.processRem = 0;
                this.hasRepairItem = true;
                return false;
            }
        }
        final ChargerManager.ChargerRecipe recipe = ChargerManager.getRecipe(this.inventory[0]);
        if (recipe == null) {
            return false;
        }
        if (this.inventory[0].func_190916_E() < recipe.getInput().func_190916_E()) {
            return false;
        }
        final ItemStack output = recipe.getOutput();
        return this.inventory[2].func_190926_b() || (this.inventory[2].func_77969_a(output) && this.inventory[2].func_190916_E() + output.func_190916_E() <= output.func_77976_d());
    }
    
    @Override
    protected boolean hasValidInput() {
        if (this.augmentWireless) {
            return true;
        }
        if (this.hasContainerItem || this.hasEnergyHandler || (this.augmentRepair && this.hasRepairItem)) {
            return true;
        }
        final ChargerManager.ChargerRecipe recipe = ChargerManager.getRecipe(this.inventory[1]);
        return recipe != null && recipe.getInput().func_190916_E() <= this.inventory[1].func_190916_E();
    }
    
    @Override
    protected void processStart() {
        if (!this.inventory[1].func_190926_b()) {
            final ChargerManager.ChargerRecipe recipe = ChargerManager.getRecipe(this.inventory[1]);
            this.processMax = recipe.getEnergy() * this.energyMod / 100;
            this.processRem = this.processMax;
        }
        else {
            final ChargerManager.ChargerRecipe recipe = ChargerManager.getRecipe(this.inventory[0]);
            this.processMax = recipe.getEnergy() * this.energyMod / 100;
            this.processRem = this.processMax;
            this.inventory[1] = ItemHelper.cloneStack(this.inventory[0], recipe.getInput().func_190916_E());
            this.inventory[0].func_190918_g(recipe.getInput().func_190916_E());
            if (this.inventory[0].func_190916_E() <= 0) {
                this.inventory[0] = ItemStack.field_190927_a;
            }
        }
    }
    
    @Override
    protected void processFinish() {
        final ChargerManager.ChargerRecipe recipe = ChargerManager.getRecipe(this.inventory[1]);
        if (recipe == null) {
            this.processOff();
            return;
        }
        final ItemStack output = recipe.getOutput();
        if (this.inventory[2].func_190926_b()) {
            this.inventory[2] = ItemHelper.cloneStack(output);
        }
        else {
            this.inventory[2].func_190917_f(output.func_190916_E());
        }
        this.inventory[1] = ItemStack.field_190927_a;
    }
    
    @Override
    protected void transferInput() {
        if (!this.getTransferIn()) {
            return;
        }
        for (int i = this.inputTracker + 1; i <= this.inputTracker + 6; ++i) {
            final int side = i % 6;
            if (SideConfig.isPrimaryInput(this.sideConfig.sideTypes[this.sideCache[side]]) && this.extractItem(0, TileCharger.ITEM_TRANSFER[this.level], EnumFacing.field_82609_l[side])) {
                this.inputTracker = side;
                break;
            }
        }
    }
    
    @Override
    protected void transferOutput() {
        if (!this.getTransferOut()) {
            return;
        }
        if (this.inventory[2].func_190926_b()) {
            return;
        }
        for (int i = this.outputTracker + 1; i <= this.outputTracker + 6; ++i) {
            final int side = i % 6;
            if (SideConfig.isPrimaryOutput(this.sideConfig.sideTypes[this.sideCache[side]]) && this.transferItem(2, TileCharger.ITEM_TRANSFER[this.level], EnumFacing.field_82609_l[side])) {
                this.outputTracker = side;
                break;
            }
        }
    }
    
    private void transferContainerItem() {
        if (this.hasContainerItem) {
            if (this.inventory[2].func_190926_b()) {
                this.inventory[2] = ItemHelper.cloneStack(this.inventory[1], 1);
                this.inventory[1] = ItemStack.field_190927_a;
                this.containerItem = null;
                this.hasContainerItem = false;
            }
            else if (ItemHelper.itemsIdentical(this.inventory[1], this.inventory[2]) && this.inventory[1].func_77976_d() > 1 && this.inventory[2].func_190916_E() + 1 <= this.inventory[2].func_77976_d()) {
                this.inventory[2].func_190917_f(1);
                this.inventory[1] = ItemStack.field_190927_a;
                this.containerItem = null;
                this.hasContainerItem = false;
            }
        }
        if (!this.hasContainerItem && EnergyHelper.isEnergyContainerItem(this.inventory[0]) && !this.augmentRepair) {
            this.inventory[1] = ItemHelper.cloneStack(this.inventory[0], 1);
            this.inventory[0].func_190918_g(1);
            if (this.inventory[0].func_190916_E() <= 0) {
                this.inventory[0] = ItemStack.field_190927_a;
            }
            this.containerItem = (IEnergyContainerItem)this.inventory[1].func_77973_b();
            this.hasContainerItem = true;
        }
    }
    
    private void transferHandler() {
        if (this.hasEnergyHandler) {
            if (this.inventory[2].func_190926_b()) {
                this.inventory[2] = ItemHelper.cloneStack(this.inventory[1], 1);
                this.inventory[1] = ItemStack.field_190927_a;
                this.handler = null;
                this.hasEnergyHandler = false;
            }
            else if (ItemHelper.itemsIdentical(this.inventory[1], this.inventory[2]) && this.inventory[1].func_77976_d() > 1 && this.inventory[2].func_190916_E() + 1 <= this.inventory[2].func_77976_d()) {
                this.inventory[2].func_190917_f(1);
                this.inventory[1] = ItemStack.field_190927_a;
                this.handler = null;
                this.hasEnergyHandler = false;
            }
        }
        if (!this.hasEnergyHandler && EnergyHelper.isEnergyHandler(this.inventory[0]) && !this.augmentRepair) {
            this.inventory[1] = ItemHelper.cloneStack(this.inventory[0], 1);
            this.inventory[0].func_190918_g(1);
            if (this.inventory[0].func_190916_E() <= 0) {
                this.inventory[0] = ItemStack.field_190927_a;
            }
            this.handler = (IEnergyStorage)this.inventory[1].getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
            this.hasEnergyHandler = true;
        }
    }
    
    private void transferRepairItem() {
        if (this.hasRepairItem) {
            if (this.inventory[2].func_190926_b()) {
                this.inventory[2] = ItemHelper.cloneStack(this.inventory[1], 1);
                this.inventory[1] = ItemStack.field_190927_a;
                this.hasRepairItem = false;
            }
            else if (ItemHelper.itemsIdentical(this.inventory[1], this.inventory[2]) && this.inventory[1].func_77976_d() > 1 && this.inventory[2].func_190916_E() + 1 <= this.inventory[2].func_77976_d()) {
                this.inventory[2].func_190917_f(1);
                this.inventory[1] = ItemStack.field_190927_a;
                this.hasRepairItem = false;
            }
        }
        if (!this.hasRepairItem && this.inventory[0].func_77984_f() && this.augmentRepair) {
            this.inventory[1] = ItemHelper.cloneStack(this.inventory[0], 1);
            this.inventory[0].func_190918_g(1);
            if (this.inventory[0].func_190916_E() <= 0) {
                this.inventory[0] = ItemStack.field_190927_a;
            }
            this.hasRepairItem = true;
        }
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiCharger(inventory, (TileEntity)this);
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerCharger(inventory, (TileEntity)this);
    }
    
    public FluidTankCore getTank() {
        return this.tank;
    }
    
    public FluidStack getTankFluid() {
        return this.tank.getFluid();
    }
    
    public boolean augmentRepair() {
        return this.augmentRepair && this.flagRepair;
    }
    
    public boolean augmentWireless() {
        return this.augmentWireless && this.flagWireless;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.inputTracker = nbt.func_74762_e("TrackIn");
        this.outputTracker = nbt.func_74762_e("TrackOut");
        if (this.augmentRepair && this.inventory[1].func_77984_f()) {
            this.hasRepairItem = true;
        }
        else if (EnergyHelper.isEnergyContainerItem(this.inventory[1])) {
            this.containerItem = (IEnergyContainerItem)this.inventory[1].func_77973_b();
            this.hasContainerItem = true;
        }
        else if (EnergyHelper.isEnergyHandler(this.inventory[1])) {
            this.handler = (IEnergyStorage)this.inventory[1].getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
            this.hasEnergyHandler = true;
        }
        else if (this.inventory[1].func_77984_f()) {
            this.hasRepairItem = true;
        }
        this.tank.readFromNBT(nbt);
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74768_a("TrackIn", this.inputTracker);
        nbt.func_74768_a("TrackOut", this.outputTracker);
        this.tank.writeToNBT(nbt);
        return nbt;
    }
    
    @Override
    public PacketBase getGuiPacket() {
        final PacketBase payload = super.getGuiPacket();
        payload.addBool(this.augmentThroughput);
        payload.addBool(this.augmentRepair);
        payload.addBool(this.augmentWireless);
        payload.addBool(this.hasContainerItem);
        payload.addBool(this.hasEnergyHandler);
        payload.addBool(this.hasRepairItem);
        payload.addFluidStack(this.tank.getFluid());
        return payload;
    }
    
    @Override
    protected void handleGuiPacket(final PacketBase payload) {
        super.handleGuiPacket(payload);
        this.augmentThroughput = payload.getBool();
        this.augmentRepair = payload.getBool();
        this.augmentWireless = payload.getBool();
        this.flagRepair = this.augmentRepair;
        this.flagWireless = this.augmentWireless;
        this.hasContainerItem = payload.getBool();
        this.hasEnergyHandler = payload.getBool();
        this.hasRepairItem = payload.getBool();
        this.tank.setFluid(payload.getFluidStack());
    }
    
    @Override
    protected void preAugmentInstall() {
        super.preAugmentInstall();
        this.augmentThroughput = false;
        this.augmentRepair = false;
        this.augmentWireless = false;
    }
    
    @Override
    protected void postAugmentInstall() {
        super.postAugmentInstall();
        if (this.augmentThroughput) {
            this.energyStorage.setMaxTransfer(this.getEnergyTransfer(this.level) * 4);
        }
        if (!this.augmentRepair) {
            this.tank.drain(this.tank.getCapacity(), true);
        }
        if (this.augmentWireless) {
            if (this.processRem > 0) {
                this.processOff();
            }
            this.energyStorage.setMaxTransfer(this.getEnergyTransfer(this.level) * 2);
        }
    }
    
    @Override
    protected boolean installAugmentToSlot(final int slot) {
        final String id = AugmentHelper.getAugmentIdentifier(this.augments[slot]);
        if (!this.augmentThroughput && "machineChargerThroughput".equals(id)) {
            this.augmentThroughput = true;
            return this.hasModeAugment = true;
        }
        if (!this.augmentRepair && "machineChargerRepair".equals(id)) {
            this.augmentRepair = true;
            this.hasModeAugment = true;
            this.tank.setLock(TFFluids.fluidExperience);
            return true;
        }
        if (!this.augmentWireless && "machineChargerWireless".equals(id)) {
            this.augmentWireless = true;
            return this.hasModeAugment = true;
        }
        return super.installAugmentToSlot(slot);
    }
    
    private int calcEnergyItem() {
        if (!this.augmentThroughput) {
            return this.calcEnergy();
        }
        return Math.min(this.energyStorage.getEnergyStored(), this.getEnergyTransfer(this.level));
    }
    
    private int calcEnergyRepair() {
        if (this.tank.getFluidAmount() < TileCharger.repairFluid) {
            return 0;
        }
        return Math.min(this.calcEnergy(), TileCharger.repairEnergy);
    }
    
    private int calcEnergyWireless() {
        if (this.energyStorage.getEnergyStored() <= 0) {
            return 0;
        }
        int energy = 0;
        for (final EntityPlayer player : this.players) {
            energy += this.chargeInventoryItem(player.field_71071_by, true);
        }
        return energy;
    }
    
    private int getEnergyTransfer(final int level) {
        return TileCharger.ENERGY_TRANSFER[MathHelper.clamp(level, 0, 4)];
    }
    
    @Override
    public int getInfoEnergyPerTick() {
        if (!this.isActive) {
            return 0;
        }
        if (this.augmentWireless) {
            return this.getEnergyTransfer(this.level) / 2;
        }
        if ((EnergyHelper.isEnergyContainerItem(this.inventory[1]) || EnergyHelper.isEnergyHandler(this.inventory[1])) && this.augmentThroughput) {
            return this.getEnergyTransfer(this.level);
        }
        return this.calcEnergy();
    }
    
    @Override
    public int getInfoMaxEnergyPerTick() {
        if (this.augmentWireless) {
            return this.getEnergyTransfer(this.level) / 2;
        }
        if ((EnergyHelper.isEnergyContainerItem(this.inventory[1]) || EnergyHelper.isEnergyHandler(this.inventory[1])) && this.augmentThroughput) {
            return this.getEnergyTransfer(this.level);
        }
        return this.energyConfig.maxPower;
    }
    
    @Override
    public int updateAccelerable() {
        if (this.hasContainerItem) {
            return this.processTickContainerItem();
        }
        if (this.hasEnergyHandler) {
            return this.processTickHandler();
        }
        if (this.hasRepairItem) {
            return this.processTickRepairItem();
        }
        if (this.augmentWireless) {
            return this.processTickWireless();
        }
        return this.processTick();
    }
    
    @Override
    public ItemStack func_70298_a(final int slot, final int amount) {
        final ItemStack stack = super.func_70298_a(slot, amount);
        if (ServerHelper.isServerWorld(this.field_145850_b) && slot == 1 && this.isActive && (this.inventory[slot].func_190926_b() || !this.hasValidInput())) {
            this.processOff();
            this.containerItem = null;
            this.hasContainerItem = false;
            this.handler = null;
            this.hasEnergyHandler = false;
            this.hasRepairItem = false;
        }
        return stack;
    }
    
    @Override
    public void func_70299_a(final int slot, final ItemStack stack) {
        if (ServerHelper.isServerWorld(this.field_145850_b) && slot == 1) {
            if (this.isActive && !this.inventory[slot].func_190926_b() && (stack.func_190926_b() || !stack.func_77969_a(this.inventory[slot]) || !this.hasValidInput())) {
                this.isActive = false;
                this.wasActive = true;
                this.tracker.markTime(this.field_145850_b);
                this.processRem = 0;
            }
            this.containerItem = null;
            this.hasContainerItem = false;
            this.handler = null;
            this.hasEnergyHandler = false;
            this.hasRepairItem = false;
        }
        this.inventory[slot] = stack;
        this.markChunkDirty();
    }
    
    @Override
    public void func_70296_d() {
        if (this.isActive && !this.hasValidInput()) {
            this.containerItem = null;
            this.hasContainerItem = false;
            this.handler = null;
            this.hasEnergyHandler = false;
            this.hasRepairItem = false;
        }
        super.func_70296_d();
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        if (this.augmentWireless) {
            return false;
        }
        if (this.augmentRepair) {
            return slot != 0 || stack.func_77984_f() || ChargerManager.recipeExists(stack);
        }
        if (slot != 0) {
            return true;
        }
        if (EnergyHelper.isEnergyContainerItem(stack)) {
            final IEnergyContainerItem containerItem = (IEnergyContainerItem)stack.func_77973_b();
            return containerItem.getEnergyStored(stack) < containerItem.getMaxEnergyStored(stack);
        }
        if (EnergyHelper.isEnergyHandler(stack)) {
            final IEnergyStorage containerItem2 = EnergyHelper.getEnergyHandler(stack);
            return containerItem2.getEnergyStored() < containerItem2.getMaxEnergyStored();
        }
        return ChargerManager.recipeExists(stack);
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing from) {
        return super.hasCapability((Capability)capability, from) || (this.augmentRepair && capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY);
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing from) {
        if (this.augmentRepair && capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new IFluidHandler() {
                public IFluidTankProperties[] getTankProperties() {
                    final FluidTankInfo info = TileCharger.this.tank.getInfo();
                    return new IFluidTankProperties[] { (IFluidTankProperties)new FluidTankProperties(info.fluid, info.capacity, true, false) };
                }
                
                public int fill(final FluidStack resource, final boolean doFill) {
                    return TileCharger.this.tank.fill(resource, doFill);
                }
                
                @Nullable
                public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                    if (TileCharger.this.isActive) {
                        return null;
                    }
                    if (from == null || SideConfig.allowExtraction(TileCharger.this.sideConfig.sideTypes[TileCharger.this.sideCache[from.ordinal()]])) {
                        return TileCharger.this.tank.drain(resource, doDrain);
                    }
                    return null;
                }
                
                @Nullable
                public FluidStack drain(final int maxDrain, final boolean doDrain) {
                    if (TileCharger.this.isActive) {
                        return null;
                    }
                    if (from == null || SideConfig.allowExtraction(TileCharger.this.sideConfig.sideTypes[TileCharger.this.sideCache[from.ordinal()]])) {
                        return TileCharger.this.tank.drain(maxDrain, doDrain);
                    }
                    return null;
                }
            });
        }
        return (T)super.getCapability((Capability)capability, from);
    }
    
    static {
        TYPE = BlockMachine.Type.CHARGER.getMetadata();
        ENERGY_TRANSFER = new int[] { 1, 4, 9, 16, 25 };
        TileCharger.basePower = 40;
        TileCharger.repairEnergy = 500;
        TileCharger.repairFluid = 5;
        TileCharger.wirelessRange = 32;
    }
}
