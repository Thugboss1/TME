// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.integration.crafttweaker;

import hellfirepvp.modularmachinery.common.crafting.RecipeRegistry;
import net.minecraft.item.ItemStack;
import hellfirepvp.modularmachinery.common.crafting.requirement.RequirementItem;
import mekanism.api.gas.Gas;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementTypeFluid;
import hellfirepvp.modularmachinery.common.lib.RequirementTypesMM;
import mekanism.api.gas.GasStack;
import mekanism.api.gas.GasRegistry;
import net.minecraftforge.fluids.FluidStack;
import hellfirepvp.modularmachinery.common.crafting.requirement.RequirementFluid;
import crafttweaker.api.minecraft.CraftTweakerMC;
import hellfirepvp.modularmachinery.common.crafting.requirement.RequirementEnergy;
import crafttweaker.api.oredict.IOreDictEntry;
import crafttweaker.api.item.IItemStack;
import net.minecraftforge.fml.common.Optional;
import crafttweaker.api.liquid.ILiquidStack;
import hellfirepvp.modularmachinery.common.machine.IOType;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentSelectorTag;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.CraftTweakerAPI;
import java.util.LinkedList;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;
import hellfirepvp.modularmachinery.common.crafting.PreparedRecipe;

@ZenRegister
@ZenClass("mods.modularmachinery.RecipePrimer")
public class RecipePrimer implements PreparedRecipe
{
    private final ResourceLocation name;
    private final ResourceLocation machineName;
    private final int tickTime;
    private final int priority;
    private final boolean doesVoidPerTick;
    private List<ComponentRequirement> components;
    private ComponentRequirement lastComponent;
    
    public RecipePrimer(final ResourceLocation registryName, final ResourceLocation owningMachine, final int tickTime, final int configuredPriority, final boolean doesVoidPerTick) {
        this.components = new LinkedList<ComponentRequirement>();
        this.lastComponent = null;
        this.name = registryName;
        this.machineName = owningMachine;
        this.tickTime = tickTime;
        this.priority = configuredPriority;
        this.doesVoidPerTick = doesVoidPerTick;
    }
    
    @ZenMethod
    public RecipePrimer setChance(final float chance) {
        if (this.lastComponent != null) {
            if (this.lastComponent instanceof ComponentRequirement.ChancedRequirement) {
                ((ComponentRequirement.ChancedRequirement)this.lastComponent).setChance(chance);
            }
            else {
                CraftTweakerAPI.logWarning("Cannot set chance for not-chance-based Component: " + this.lastComponent.getClass().toString());
            }
        }
        return this;
    }
    
    @ZenMethod
    public RecipePrimer setTag(final String selectorTag) {
        if (this.lastComponent != null) {
            this.lastComponent.setTag(new ComponentSelectorTag(selectorTag));
        }
        return this;
    }
    
    @ZenMethod
    public RecipePrimer addEnergyPerTickInput(final int perTick) {
        this.requireEnergy(IOType.INPUT, perTick);
        return this;
    }
    
    @ZenMethod
    public RecipePrimer addEnergyPerTickOutput(final int perTick) {
        this.requireEnergy(IOType.OUTPUT, perTick);
        return this;
    }
    
    @ZenMethod
    public RecipePrimer addFluidInput(final ILiquidStack stack) {
        this.requireFluid(IOType.INPUT, stack);
        return this;
    }
    
    @ZenMethod
    public RecipePrimer addFluidOutput(final ILiquidStack stack) {
        this.requireFluid(IOType.OUTPUT, stack);
        return this;
    }
    
    @ZenMethod
    @Optional.Method(modid = "mekanism")
    public RecipePrimer addGasInput(final String gasName, final int amount) {
        this.requireGas(IOType.INPUT, gasName, amount);
        return this;
    }
    
    @ZenMethod
    @Optional.Method(modid = "mekanism")
    public RecipePrimer addGasOutput(final String gasName, final int amount) {
        this.requireGas(IOType.OUTPUT, gasName, amount);
        return this;
    }
    
    @ZenMethod
    public RecipePrimer addItemInput(final IItemStack stack) {
        this.requireItem(IOType.INPUT, stack);
        return this;
    }
    
    @ZenMethod
    public RecipePrimer addItemInput(final IOreDictEntry oreDict) {
        return this.addItemInput(oreDict, 1);
    }
    
    @ZenMethod
    public RecipePrimer addItemInput(final IOreDictEntry oreDict, final int amount) {
        this.requireItem(IOType.INPUT, oreDict.getName(), amount);
        return this;
    }
    
    @ZenMethod
    public RecipePrimer addFuelItemInout(final int requiredTotalBurnTime) {
        return this.addFuelItemInput(requiredTotalBurnTime);
    }
    
    @ZenMethod
    public RecipePrimer addFuelItemInput(final int requiredTotalBurnTime) {
        this.requireItem(IOType.INPUT, requiredTotalBurnTime);
        return this;
    }
    
    @ZenMethod
    public RecipePrimer addItemOutput(final IItemStack stack) {
        this.requireItem(IOType.OUTPUT, stack);
        return this;
    }
    
    @ZenMethod
    public RecipePrimer addItemOutput(final IOreDictEntry oreDict) {
        return this.addItemOutput(oreDict, 1);
    }
    
    @ZenMethod
    public RecipePrimer addItemOutput(final IOreDictEntry oreDict, final int amount) {
        this.requireItem(IOType.OUTPUT, oreDict.getName(), amount);
        return this;
    }
    
    private void requireEnergy(final IOType ioType, final long perTick) {
        this.appendComponent(new RequirementEnergy(ioType, perTick));
    }
    
    private void requireFluid(final IOType ioType, final ILiquidStack stack) {
        final FluidStack mcFluid = CraftTweakerMC.getLiquidStack(stack);
        if (mcFluid == null) {
            CraftTweakerAPI.logError("FluidStack not found/unknown fluid: " + stack.toString());
            return;
        }
        if (stack.getTag() != null) {
            mcFluid.tag = CraftTweakerMC.getNBTCompound(stack.getTag());
        }
        final RequirementFluid rf = new RequirementFluid(ioType, mcFluid);
        this.appendComponent(rf);
    }
    
    @Optional.Method(modid = "mekanism")
    private void requireGas(final IOType ioType, final String gasName, int amount) {
        final Gas gas = GasRegistry.getGas(gasName);
        if (gas == null) {
            CraftTweakerAPI.logError("GasStack not found/unknown gas: " + gasName);
            return;
        }
        amount = Math.max(0, amount);
        final GasStack gasStack = new GasStack(gas, amount);
        final RequirementFluid req = RequirementFluid.createMekanismGasRequirement(RequirementTypesMM.REQUIREMENT_GAS, ioType, gasStack);
        this.appendComponent(req);
    }
    
    private void requireItem(final IOType ioType, final int requiredTotalBurnTime) {
        this.appendComponent(new RequirementItem(ioType, requiredTotalBurnTime));
    }
    
    private void requireItem(final IOType ioType, final IItemStack stack) {
        final ItemStack mcStack = CraftTweakerMC.getItemStack(stack);
        if (mcStack.func_190926_b()) {
            CraftTweakerAPI.logError("ItemStack not found/unknown item: " + stack.toString());
            return;
        }
        final RequirementItem ri = new RequirementItem(ioType, mcStack);
        if (stack.getTag().length() > 0) {
            ri.tag = CraftTweakerMC.getNBTCompound(stack.getTag());
            ri.previewDisplayTag = CraftTweakerMC.getNBTCompound(stack.getTag());
        }
        this.appendComponent(ri);
    }
    
    private void requireItem(final IOType ioType, final String oreDictName, final int amount) {
        this.appendComponent(new RequirementItem(ioType, oreDictName, amount));
    }
    
    public void appendComponent(final ComponentRequirement component) {
        this.components.add(component);
        this.lastComponent = component;
    }
    
    @ZenMethod
    public void build() {
        RecipeRegistry.getRegistry().registerRecipeEarly(this);
    }
    
    @Override
    public String getFilePath() {
        return "";
    }
    
    @Override
    public ResourceLocation getRecipeRegistryName() {
        return this.name;
    }
    
    @Override
    public ResourceLocation getAssociatedMachineName() {
        return this.machineName;
    }
    
    @Override
    public int getTotalProcessingTickTime() {
        return this.tickTime;
    }
    
    @Override
    public int getPriority() {
        return this.priority;
    }
    
    @Override
    public boolean voidPerTickFailure() {
        return this.doesVoidPerTick;
    }
    
    @Override
    public List<ComponentRequirement> getComponents() {
        return this.components;
    }
}
