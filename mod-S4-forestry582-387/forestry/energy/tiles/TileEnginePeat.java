// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.tiles;

import forestry.energy.gui.ContainerEnginePeat;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.energy.gui.GuiEnginePeat;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.Optional;
import forestry.factory.triggers.FactoryTriggers;
import javax.annotation.Nonnull;
import buildcraft.api.statements.ITriggerExternal;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Collection;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.block.properties.IProperty;
import forestry.core.blocks.BlockBase;
import net.minecraft.util.EnumFacing;
import forestry.core.utils.InventoryUtil;
import net.minecraftforge.items.wrapper.InvWrapper;
import forestry.core.inventory.wrappers.InventoryMapper;
import net.minecraft.inventory.IInventory;
import forestry.api.fuels.EngineCopperFuel;
import forestry.api.fuels.FuelManager;
import forestry.core.tiles.TemperatureState;
import forestry.api.core.IErrorState;
import forestry.core.errors.EnumErrorCode;
import forestry.core.ModuleCore;
import forestry.core.inventory.IInventoryAdapter;
import forestry.energy.inventory.InventoryEnginePeat;
import net.minecraft.tileentity.TileEntity;
import forestry.core.inventory.AdjacentInventoryCache;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.ISidedInventory;
import forestry.core.tiles.TileEngine;

public class TileEnginePeat extends TileEngine implements ISidedInventory
{
    private ItemStack fuel;
    private int burnTime;
    private int totalBurnTime;
    private int ashProduction;
    private final int ashForItem;
    private final AdjacentInventoryCache inventoryCache;
    
    public TileEnginePeat() {
        super("engine.copper", 10000, 200000);
        this.fuel = ItemStack.field_190927_a;
        this.inventoryCache = new AdjacentInventoryCache(this, this.getTileCache());
        this.ashForItem = 7500;
        this.setInternalInventory(new InventoryEnginePeat(this));
    }
    
    private int getFuelSlot() {
        final IInventoryAdapter inventory = this.getInternalInventory();
        if (inventory.func_70301_a(0).func_190926_b()) {
            return -1;
        }
        if (determineFuelValue(inventory.func_70301_a(0)) > 0) {
            return 0;
        }
        return -1;
    }
    
    private int getFreeWasteSlot() {
        final IInventoryAdapter inventory = this.getInternalInventory();
        for (int i = 1; i <= 4; ++i) {
            final ItemStack waste = inventory.func_70301_a(i);
            if (waste.func_190926_b()) {
                return i;
            }
            if (waste.func_77973_b() == ModuleCore.getItems().ash) {
                if (waste.func_190916_E() < waste.func_77976_d()) {
                    return i;
                }
            }
        }
        return -1;
    }
    
    public void updateServerSide() {
        super.updateServerSide();
        if (!this.updateOnInterval(40)) {
            return;
        }
        this.dumpStash();
        final int fuelSlot = this.getFuelSlot();
        final boolean hasFuel = fuelSlot >= 0 && determineBurnDuration(this.getInternalInventory().func_70301_a(fuelSlot)) > 0;
        this.getErrorLogic().setCondition(!hasFuel, EnumErrorCode.NO_FUEL);
    }
    
    public void burn() {
        this.currentOutput = 0;
        if (this.burnTime > 0) {
            --this.burnTime;
            this.addAsh(1);
            if (this.isRedstoneActivated()) {
                this.currentOutput = determineFuelValue(this.fuel);
                this.energyManager.generateEnergy(this.currentOutput);
                this.field_145850_b.func_175666_e(this.field_174879_c, this.func_145838_q());
            }
        }
        else if (this.isRedstoneActivated()) {
            final int fuelSlot = this.getFuelSlot();
            final int wasteSlot = this.getFreeWasteSlot();
            if (fuelSlot >= 0 && wasteSlot >= 0) {
                final IInventoryAdapter inventory = this.getInternalInventory();
                final ItemStack fuelStack = inventory.func_70301_a(fuelSlot);
                final int determineBurnDuration = determineBurnDuration(fuelStack);
                this.totalBurnTime = determineBurnDuration;
                this.burnTime = determineBurnDuration;
                if (this.burnTime > 0 && !fuelStack.func_190926_b()) {
                    this.fuel = fuelStack.func_77946_l();
                    this.func_70298_a(fuelSlot, 1);
                }
            }
        }
    }
    
    public int dissipateHeat() {
        if (this.heat <= 0) {
            return 0;
        }
        int loss = 0;
        if (!this.isBurning()) {
            ++loss;
        }
        final TemperatureState tempState = this.getTemperatureState();
        if (tempState == TemperatureState.OVERHEATING || tempState == TemperatureState.OPERATING_TEMPERATURE) {
            ++loss;
        }
        this.heat -= loss;
        return loss;
    }
    
    public int generateHeat() {
        int heatToAdd = 0;
        if (this.isBurning()) {
            ++heatToAdd;
            if (this.energyManager.getEnergyStored() / (double)this.energyManager.getMaxEnergyStored() > 0.5) {
                ++heatToAdd;
            }
        }
        this.addHeat(heatToAdd);
        return heatToAdd;
    }
    
    private void addAsh(final int amount) {
        this.ashProduction += amount;
        if (this.ashProduction < this.ashForItem) {
            return;
        }
        final int wasteSlot = this.getFreeWasteSlot();
        if (wasteSlot >= 0) {
            final IInventoryAdapter inventory = this.getInternalInventory();
            final ItemStack wasteStack = inventory.func_70301_a(wasteSlot);
            if (wasteStack.func_190926_b()) {
                inventory.func_70299_a(wasteSlot, ModuleCore.getItems().ash.getItemStack());
            }
            else {
                wasteStack.func_190917_f(1);
            }
        }
        this.ashProduction = 0;
        this.dumpStash();
    }
    
    private static int determineFuelValue(final ItemStack fuel) {
        if (FuelManager.copperEngineFuel.containsKey(fuel)) {
            return FuelManager.copperEngineFuel.get(fuel).getPowerPerCycle();
        }
        return 0;
    }
    
    private static int determineBurnDuration(final ItemStack fuel) {
        if (FuelManager.copperEngineFuel.containsKey(fuel)) {
            return FuelManager.copperEngineFuel.get(fuel).getBurnDuration();
        }
        return 0;
    }
    
    private IInventory getWasteInventory() {
        return (IInventory)new InventoryMapper((IInventory)this, 1, 4);
    }
    
    private void dumpStash() {
        final IInventory wasteInventory = this.getWasteInventory();
        final IItemHandler wasteItemHandler = (IItemHandler)new InvWrapper(wasteInventory);
        if (!InventoryUtil.moveOneItemToPipe(wasteItemHandler, this.getTileCache())) {
            final EnumFacing powerSide = (EnumFacing)this.field_145850_b.func_180495_p(this.func_174877_v()).func_177229_b((IProperty)BlockBase.FACING);
            final Collection<IItemHandler> inventories = this.inventoryCache.getAdjacentInventoriesOtherThan(powerSide);
            InventoryUtil.moveItemStack(wasteItemHandler, inventories);
        }
    }
    
    public boolean isBurning() {
        return this.mayBurn() && this.burnTime > 0;
    }
    
    @Override
    public int getBurnTimeRemainingScaled(final int i) {
        if (this.totalBurnTime == 0) {
            return 0;
        }
        return this.burnTime * i / this.totalBurnTime;
    }
    
    @Override
    public boolean hasFuelMin(final float percentage) {
        final int fuelSlot = this.getFuelSlot();
        if (fuelSlot < 0) {
            return false;
        }
        final IInventoryAdapter inventory = this.getInternalInventory();
        return inventory.func_70301_a(fuelSlot).func_190916_E() / (float)inventory.func_70301_a(fuelSlot).func_77976_d() > percentage;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        if (nbttagcompound.func_74764_b("EngineFuelItemStack")) {
            final NBTTagCompound fuelItemNbt = nbttagcompound.func_74775_l("EngineFuelItemStack");
            this.fuel = new ItemStack(fuelItemNbt);
        }
        this.burnTime = nbttagcompound.func_74762_e("EngineBurnTime");
        this.totalBurnTime = nbttagcompound.func_74762_e("EngineTotalTime");
        if (nbttagcompound.func_74764_b("AshProduction")) {
            this.ashProduction = nbttagcompound.func_74762_e("AshProduction");
        }
    }
    
    @Override
    public NBTTagCompound func_189515_b(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.func_189515_b(nbttagcompound);
        if (!this.fuel.func_190926_b()) {
            nbttagcompound.func_74782_a("EngineFuelItemStack", (NBTBase)this.fuel.serializeNBT());
        }
        nbttagcompound.func_74768_a("EngineBurnTime", this.burnTime);
        nbttagcompound.func_74768_a("EngineTotalTime", this.totalBurnTime);
        nbttagcompound.func_74768_a("AshProduction", this.ashProduction);
        return nbttagcompound;
    }
    
    @Override
    public void writeGuiData(final PacketBufferForestry data) {
        super.writeGuiData(data);
        data.writeInt(this.burnTime);
        data.writeInt(this.totalBurnTime);
    }
    
    @Override
    public void readGuiData(final PacketBufferForestry data) throws IOException {
        super.readGuiData(data);
        this.burnTime = data.readInt();
        this.totalBurnTime = data.readInt();
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public void addExternalTriggers(final Collection<ITriggerExternal> triggers, @Nonnull final EnumFacing side, final TileEntity tile) {
        super.addExternalTriggers(triggers, side, tile);
        triggers.add((ITriggerExternal)FactoryTriggers.lowFuel25);
        triggers.add((ITriggerExternal)FactoryTriggers.lowFuel10);
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        return new GuiEnginePeat(player.field_71071_by, this);
    }
    
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerEnginePeat(player.field_71071_by, this);
    }
}
