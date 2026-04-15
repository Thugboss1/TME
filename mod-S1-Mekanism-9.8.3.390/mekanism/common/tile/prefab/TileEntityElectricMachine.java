// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile.prefab;

import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.recipe.inputs.MachineInput;
import net.minecraft.util.EnumFacing;
import java.util.Map;
import mekanism.common.recipe.RecipeHandler;
import mekanism.common.MekanismItems;
import javax.annotation.Nonnull;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.common.util.ChargeUtils;
import mekanism.common.tile.TileEntityFactory;
import mekanism.common.tile.component.TileComponentEjector;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.SideData;
import mekanism.common.util.InventoryUtils;
import mekanism.api.EnumColor;
import mekanism.common.tile.component.TileComponentConfig;
import mekanism.api.transmitters.TransmissionType;
import mekanism.common.util.MekanismUtils;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.recipe.outputs.ItemStackOutput;
import mekanism.common.recipe.inputs.ItemStackInput;
import mekanism.common.recipe.machines.BasicMachineRecipe;

public abstract class TileEntityElectricMachine<RECIPE extends BasicMachineRecipe<RECIPE>> extends TileEntityUpgradeableMachine<ItemStackInput, ItemStackOutput, RECIPE>
{
    private static final String[] methods;
    
    public TileEntityElectricMachine(final String soundPath, final BlockStateMachine.MachineType type, final int ticksRequired) {
        super(soundPath, type, 3, ticksRequired, MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiBasicMachine.png"));
        (this.configComponent = new TileComponentConfig(this, new TransmissionType[] { TransmissionType.ITEM, TransmissionType.ENERGY })).addOutput(TransmissionType.ITEM, new SideData("None", EnumColor.GREY, InventoryUtils.EMPTY));
        this.configComponent.addOutput(TransmissionType.ITEM, new SideData("Input", EnumColor.DARK_RED, new int[] { 0 }));
        this.configComponent.addOutput(TransmissionType.ITEM, new SideData("Output", EnumColor.DARK_BLUE, new int[] { 2 }));
        this.configComponent.addOutput(TransmissionType.ITEM, new SideData("Energy", EnumColor.DARK_GREEN, new int[] { 1 }));
        this.configComponent.setConfig(TransmissionType.ITEM, new byte[] { 3, 1, 0, 0, 0, 2 });
        this.configComponent.setInputConfig(TransmissionType.ENERGY);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(4, (Object)ItemStack.field_190927_a);
        (this.ejectorComponent = new TileComponentEjector(this)).setOutputData(TransmissionType.ITEM, this.configComponent.getOutputs(TransmissionType.ITEM).get(2));
    }
    
    @Override
    protected void upgradeInventory(final TileEntityFactory factory) {
        factory.inventory.set(5, this.inventory.get(0));
        factory.inventory.set(1, this.inventory.get(1));
        factory.inventory.set(8, this.inventory.get(2));
        factory.inventory.set(0, this.inventory.get(3));
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.field_145850_b.field_72995_K) {
            ChargeUtils.discharge(1, this);
            final RECIPE recipe = this.getRecipe();
            if (this.canOperate(recipe) && MekanismUtils.canFunction(this) && this.getEnergy() >= this.energyPerTick) {
                this.setActive(true);
                this.electricityStored -= this.energyPerTick;
                if (this.operatingTicks + 1 < this.ticksRequired) {
                    ++this.operatingTicks;
                }
                else if (this.operatingTicks + 1 >= this.ticksRequired) {
                    this.operate(recipe);
                    this.operatingTicks = 0;
                }
            }
            else if (this.prevEnergy >= this.getEnergy()) {
                this.setActive(false);
            }
            if (!this.canOperate(recipe)) {
                this.operatingTicks = 0;
            }
            this.prevEnergy = this.getEnergy();
        }
    }
    
    public boolean func_94041_b(final int slotID, @Nonnull final ItemStack itemstack) {
        if (slotID == 2) {
            return false;
        }
        if (slotID == 3) {
            return itemstack.func_77973_b() == MekanismItems.SpeedUpgrade || itemstack.func_77973_b() == MekanismItems.EnergyUpgrade;
        }
        if (slotID == 0) {
            return RecipeHandler.isInRecipe(itemstack, this.getRecipes());
        }
        return slotID == 1 && ChargeUtils.canBeDischarged(itemstack);
    }
    
    @Override
    public ItemStackInput getInput() {
        return new ItemStackInput((ItemStack)this.inventory.get(0));
    }
    
    @Override
    public RECIPE getRecipe() {
        final ItemStackInput input = this.getInput();
        if (this.cachedRecipe == null || !input.testEquality(((MachineRecipe<ItemStackInput, OUTPUT, RECIPE>)this.cachedRecipe).getInput())) {
            this.cachedRecipe = RecipeHandler.getRecipe(input, (Map<ItemStackInput, RECIPE>)this.getRecipes());
        }
        return (RECIPE)this.cachedRecipe;
    }
    
    @Override
    public void operate(final RECIPE recipe) {
        recipe.operate(this.inventory, 0, 2);
        this.func_70296_d();
    }
    
    @Override
    public boolean canOperate(final RECIPE recipe) {
        return recipe != null && recipe.canOperate(this.inventory, 0, 2);
    }
    
    public boolean func_180461_b(final int slotID, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        if (slotID == 1) {
            return ChargeUtils.canBeOutputted(itemstack, false);
        }
        return slotID == 2;
    }
    
    @Override
    public String[] getMethods() {
        return TileEntityElectricMachine.methods;
    }
    
    @Override
    public Object[] invoke(final int method, final Object[] arguments) throws NoSuchMethodException {
        switch (method) {
            case 0: {
                return new Object[] { this.getEnergy() };
            }
            case 1: {
                return new Object[] { this.operatingTicks };
            }
            case 2: {
                return new Object[] { this.isActive };
            }
            case 3: {
                return new Object[] { this.facing };
            }
            case 4: {
                return new Object[] { this.canOperate(this.getRecipe()) };
            }
            case 5: {
                return new Object[] { this.getMaxEnergy() };
            }
            case 6: {
                return new Object[] { this.getMaxEnergy() - this.getEnergy() };
            }
            default: {
                throw new NoSuchMethodException();
            }
        }
    }
    
    static {
        methods = new String[] { "getEnergy", "getProgress", "isActive", "facing", "canOperate", "getMaxEnergy", "getEnergyNeeded" };
    }
}
