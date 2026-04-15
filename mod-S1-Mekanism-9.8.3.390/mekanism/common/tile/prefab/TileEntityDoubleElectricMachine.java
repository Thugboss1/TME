// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile.prefab;

import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.recipe.inputs.MachineInput;
import net.minecraft.util.EnumFacing;
import java.util.Map;
import mekanism.common.recipe.RecipeHandler;
import java.util.Iterator;
import net.minecraftforge.items.ItemHandlerHelper;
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
import mekanism.common.recipe.inputs.DoubleMachineInput;
import mekanism.common.recipe.machines.DoubleMachineRecipe;

public abstract class TileEntityDoubleElectricMachine<RECIPE extends DoubleMachineRecipe<RECIPE>> extends TileEntityUpgradeableMachine<DoubleMachineInput, ItemStackOutput, RECIPE>
{
    private static final String[] methods;
    
    public TileEntityDoubleElectricMachine(final String soundPath, final BlockStateMachine.MachineType type, final int ticksRequired) {
        super(soundPath, type, 4, ticksRequired, MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "guibasicmachine.png"));
        (this.configComponent = new TileComponentConfig(this, new TransmissionType[] { TransmissionType.ITEM, TransmissionType.ENERGY })).addOutput(TransmissionType.ITEM, new SideData("None", EnumColor.GREY, InventoryUtils.EMPTY));
        this.configComponent.addOutput(TransmissionType.ITEM, new SideData("Input", EnumColor.DARK_RED, new int[] { 0 }));
        this.configComponent.addOutput(TransmissionType.ITEM, new SideData("Output", EnumColor.DARK_BLUE, new int[] { 2 }));
        this.configComponent.addOutput(TransmissionType.ITEM, new SideData("Energy", EnumColor.DARK_GREEN, new int[] { 3 }));
        this.configComponent.addOutput(TransmissionType.ITEM, new SideData("Extra", EnumColor.PURPLE, new int[] { 1 }));
        this.configComponent.setConfig(TransmissionType.ITEM, new byte[] { 4, 1, 0, 3, 0, 2 });
        this.configComponent.setInputConfig(TransmissionType.ENERGY);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(5, (Object)ItemStack.field_190927_a);
        (this.ejectorComponent = new TileComponentEjector(this)).setOutputData(TransmissionType.ITEM, this.configComponent.getOutputs(TransmissionType.ITEM).get(2));
    }
    
    @Override
    protected void upgradeInventory(final TileEntityFactory factory) {
        factory.inventory.set(5, this.inventory.get(0));
        factory.inventory.set(4, this.inventory.get(1));
        factory.inventory.set(8, this.inventory.get(2));
        factory.inventory.set(1, this.inventory.get(3));
        factory.inventory.set(0, this.inventory.get(4));
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.field_145850_b.field_72995_K) {
            ChargeUtils.discharge(3, this);
            boolean inactive = false;
            final RECIPE recipe = this.getRecipe();
            if (this.canOperate(recipe) && MekanismUtils.canFunction(this) && this.getEnergy() >= this.energyPerTick) {
                this.setActive(true);
                ++this.operatingTicks;
                if (this.operatingTicks >= this.ticksRequired) {
                    this.operate(recipe);
                    this.operatingTicks = 0;
                }
                this.electricityStored -= this.energyPerTick;
            }
            else {
                inactive = true;
                this.setActive(false);
            }
            if (inactive && this.getRecipe() == null) {
                this.operatingTicks = 0;
            }
            this.prevEnergy = this.getEnergy();
        }
    }
    
    public boolean func_94041_b(final int slotID, @Nonnull final ItemStack itemstack) {
        if (slotID == 2) {
            return false;
        }
        if (slotID == 4) {
            return itemstack.func_77973_b() == MekanismItems.SpeedUpgrade || itemstack.func_77973_b() == MekanismItems.EnergyUpgrade;
        }
        if (slotID == 0) {
            for (final DoubleMachineInput input : this.getRecipes().keySet()) {
                if (ItemHandlerHelper.canItemStacksStack(input.itemStack, itemstack)) {
                    return true;
                }
            }
        }
        else {
            if (slotID == 3) {
                return ChargeUtils.canBeDischarged(itemstack);
            }
            if (slotID == 1) {
                for (final DoubleMachineInput input : this.getRecipes().keySet()) {
                    if (ItemHandlerHelper.canItemStacksStack(input.extraStack, itemstack)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    @Override
    public DoubleMachineInput getInput() {
        return new DoubleMachineInput((ItemStack)this.inventory.get(0), (ItemStack)this.inventory.get(1));
    }
    
    @Override
    public RECIPE getRecipe() {
        final DoubleMachineInput input = this.getInput();
        if (this.cachedRecipe == null || !input.testEquality(((MachineRecipe<DoubleMachineInput, OUTPUT, RECIPE>)this.cachedRecipe).getInput())) {
            this.cachedRecipe = RecipeHandler.getRecipe(input, (Map<DoubleMachineInput, RECIPE>)this.getRecipes());
        }
        return (RECIPE)this.cachedRecipe;
    }
    
    @Override
    public void operate(final RECIPE recipe) {
        recipe.operate(this.inventory, 0, 1, 2);
        this.func_70296_d();
    }
    
    @Override
    public boolean canOperate(final RECIPE recipe) {
        return recipe != null && recipe.canOperate(this.inventory, 0, 1, 2);
    }
    
    public boolean func_180461_b(final int slotID, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        if (slotID == 3) {
            return ChargeUtils.canBeOutputted(itemstack, false);
        }
        return slotID == 2;
    }
    
    @Override
    public String[] getMethods() {
        return TileEntityDoubleElectricMachine.methods;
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
                return new Object[] { this.maxEnergy };
            }
            case 6: {
                return new Object[] { this.maxEnergy - this.getEnergy() };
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
