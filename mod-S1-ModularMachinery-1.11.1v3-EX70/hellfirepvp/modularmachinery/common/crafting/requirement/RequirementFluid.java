// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.requirement;

import net.minecraft.util.EnumFacing;
import hellfirepvp.modularmachinery.common.util.HybridGasTank;
import java.util.Iterator;
import hellfirepvp.modularmachinery.common.util.CopyHandlerHelper;
import hellfirepvp.modularmachinery.common.util.nbt.NBTMatchingHelper;
import hellfirepvp.modularmachinery.common.base.Mods;
import hellfirepvp.modularmachinery.common.util.HybridTank;
import hellfirepvp.modularmachinery.common.crafting.helper.CraftCheck;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentOutputRestrictor;
import hellfirepvp.modularmachinery.common.machine.MachineComponent;
import hellfirepvp.modularmachinery.common.lib.ComponentTypesMM;
import hellfirepvp.modularmachinery.common.crafting.helper.ProcessingComponent;
import javax.annotation.Nonnull;
import net.minecraft.util.ResourceLocation;
import hellfirepvp.modularmachinery.common.crafting.helper.RecipeCraftingContext;
import hellfirepvp.modularmachinery.common.util.ResultChance;
import javax.annotation.Nullable;
import hellfirepvp.modularmachinery.common.crafting.requirement.jei.JEIComponentHybridFluid;
import java.util.Collection;
import hellfirepvp.modularmachinery.common.modifier.RecipeModifier;
import java.util.List;
import net.minecraftforge.fml.common.Optional;
import hellfirepvp.modularmachinery.common.integration.ingredient.HybridFluidGas;
import mekanism.api.gas.GasStack;
import hellfirepvp.modularmachinery.common.lib.RequirementTypesMM;
import net.minecraftforge.fluids.FluidStack;
import hellfirepvp.modularmachinery.common.machine.IOType;
import net.minecraft.nbt.NBTTagCompound;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementTypeFluid;
import hellfirepvp.modularmachinery.common.integration.ingredient.HybridFluid;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;

public class RequirementFluid extends ComponentRequirement<HybridFluid, RequirementTypeFluid> implements ChancedRequirement
{
    public final HybridFluid required;
    public float chance;
    private HybridFluid requirementCheck;
    private boolean doesntConsumeInput;
    private NBTTagCompound tagMatch;
    private NBTTagCompound tagDisplay;
    
    public RequirementFluid(final IOType ioType, final FluidStack fluid) {
        this(RequirementTypesMM.REQUIREMENT_FLUID, ioType, new HybridFluid(fluid));
    }
    
    private RequirementFluid(final RequirementTypeFluid type, final IOType ioType, final HybridFluid required) {
        super(type, ioType);
        this.chance = 1.0f;
        this.tagMatch = null;
        this.tagDisplay = null;
        this.required = required.copy();
        this.requirementCheck = this.required.copy();
    }
    
    @Optional.Method(modid = "mekanism")
    public static RequirementFluid createMekanismGasRequirement(final RequirementTypeFluid type, final IOType ioType, final GasStack gasStack) {
        return new RequirementFluid(type, ioType, new HybridFluidGas(gasStack));
    }
    
    @Override
    public int getSortingWeight() {
        return 100;
    }
    
    @Override
    public ComponentRequirement<HybridFluid, RequirementTypeFluid> deepCopy() {
        final RequirementFluid fluid = new RequirementFluid(((ComponentRequirement<T, RequirementTypeFluid>)this).getRequirementType(), this.getActionType(), this.required.copy());
        fluid.chance = this.chance;
        fluid.tagMatch = this.getTagMatch();
        fluid.tagDisplay = this.getTagDisplay();
        return fluid;
    }
    
    @Override
    public ComponentRequirement<HybridFluid, RequirementTypeFluid> deepCopyModified(final List<RecipeModifier> modifiers) {
        final HybridFluid hybrid = this.required.copy();
        hybrid.setAmount(Math.round(RecipeModifier.applyModifiers(modifiers, this, (float)hybrid.getAmount(), false)));
        final RequirementFluid fluid = new RequirementFluid(((ComponentRequirement<T, RequirementTypeFluid>)this).getRequirementType(), this.getActionType(), hybrid);
        fluid.chance = RecipeModifier.applyModifiers(modifiers, this, this.chance, true);
        fluid.tagMatch = this.getTagMatch();
        fluid.tagDisplay = this.getTagDisplay();
        return fluid;
    }
    
    @Override
    public JEIComponent<HybridFluid> provideJEIComponent() {
        return new JEIComponentHybridFluid(this);
    }
    
    public void setMatchNBTTag(@Nullable final NBTTagCompound tag) {
        this.tagMatch = tag;
    }
    
    @Nullable
    public NBTTagCompound getTagMatch() {
        if (this.tagMatch == null) {
            return null;
        }
        return this.tagMatch.func_74737_b();
    }
    
    public void setDisplayNBTTag(@Nullable final NBTTagCompound tag) {
        this.tagDisplay = tag;
    }
    
    @Nullable
    public NBTTagCompound getTagDisplay() {
        if (this.tagDisplay == null) {
            return null;
        }
        return this.tagDisplay.func_74737_b();
    }
    
    @Override
    public void setChance(final float chance) {
        this.chance = chance;
    }
    
    @Override
    public void startRequirementCheck(final ResultChance contextChance, final RecipeCraftingContext context) {
        (this.requirementCheck = this.required.copy()).setAmount(Math.round(RecipeModifier.applyModifiers(context, this, (float)this.requirementCheck.getAmount(), false)));
        this.doesntConsumeInput = contextChance.canProduce(RecipeModifier.applyModifiers(context, this, this.chance, true));
    }
    
    @Override
    public void endRequirementCheck() {
        this.requirementCheck = this.required.copy();
        this.doesntConsumeInput = true;
    }
    
    @Nonnull
    @Override
    public String getMissingComponentErrorMessage(final IOType ioType) {
        final ResourceLocation compKey = ((ComponentRequirement<T, RequirementTypeFluid>)this).getRequirementType().getRegistryName();
        return String.format("component.missing.%s.%s.%s", compKey.func_110624_b(), compKey.func_110623_a(), ioType.name().toLowerCase());
    }
    
    @Override
    public boolean isValidComponent(final ProcessingComponent<?> component, final RecipeCraftingContext ctx) {
        final MachineComponent<?> cmp = component.getComponent();
        return (cmp.getComponentType().equals(ComponentTypesMM.COMPONENT_FLUID) || cmp.getComponentType().equals(ComponentTypesMM.COMPONENT_GAS)) && cmp instanceof MachineComponent.FluidHatch && cmp.getIOType() == this.getActionType();
    }
    
    @Nonnull
    @Override
    public CraftCheck canStartCrafting(final ProcessingComponent<?> component, final RecipeCraftingContext context, final List<ComponentOutputRestrictor> restrictions) {
        HybridTank handler = (HybridTank)component.getProvidedComponent();
        if (Mods.MEKANISM.isPresent()) {
            final java.util.Optional<CraftCheck> check = this.checkStartCraftingWithMekanism(component, context, handler, restrictions);
            if (check.isPresent()) {
                return check.get();
            }
        }
        switch (this.getActionType()) {
            case INPUT: {
                final FluidStack drained = handler.drainInternal(this.requirementCheck.copy().asFluidStack(), false);
                if (drained == null) {
                    return CraftCheck.failure("craftcheck.failure.fluid.input");
                }
                if (!NBTMatchingHelper.matchNBTCompound(this.tagMatch, drained.tag)) {
                    return CraftCheck.failure("craftcheck.failure.fluid.input");
                }
                this.requirementCheck.setAmount(Math.max(this.requirementCheck.getAmount() - drained.amount, 0));
                if (this.requirementCheck.getAmount() <= 0) {
                    return CraftCheck.success();
                }
                return CraftCheck.failure("craftcheck.failure.fluid.input");
            }
            case OUTPUT: {
                handler = CopyHandlerHelper.copyTank(handler);
                for (final ComponentOutputRestrictor restrictor : restrictions) {
                    if (restrictor instanceof ComponentOutputRestrictor.RestrictionTank) {
                        final ComponentOutputRestrictor.RestrictionTank tank = (ComponentOutputRestrictor.RestrictionTank)restrictor;
                        if (!tank.exactComponent.equals(component)) {
                            continue;
                        }
                        handler.fillInternal((tank.inserted == null) ? null : tank.inserted.copy().asFluidStack(), true);
                    }
                }
                final int filled = handler.fillInternal(this.requirementCheck.copy().asFluidStack(), false);
                final boolean didFill = filled >= this.requirementCheck.getAmount();
                if (didFill) {
                    context.addRestriction(new ComponentOutputRestrictor.RestrictionTank(this.requirementCheck.copy(), component));
                }
                if (didFill) {
                    return CraftCheck.success();
                }
                return CraftCheck.failure("craftcheck.failure.fluid.output.space");
            }
            default: {
                return CraftCheck.skipComponent();
            }
        }
    }
    
    @Optional.Method(modid = "mekanism")
    private java.util.Optional<CraftCheck> checkStartCraftingWithMekanism(final ProcessingComponent<?> component, final RecipeCraftingContext context, final HybridTank handler, final List<ComponentOutputRestrictor> restrictions) {
        if (handler instanceof HybridGasTank) {
            HybridGasTank gasTank = (HybridGasTank)handler;
            switch (this.getActionType()) {
                case INPUT: {
                    if (!(this.requirementCheck instanceof HybridFluidGas)) {
                        break;
                    }
                    final GasStack drained = gasTank.drawGas(EnumFacing.UP, this.requirementCheck.getAmount(), false);
                    if (drained == null) {
                        return java.util.Optional.of(CraftCheck.failure("craftcheck.failure.gas.input"));
                    }
                    if (drained.getGas() != ((HybridFluidGas)this.requirementCheck).asGasStack().getGas()) {
                        return java.util.Optional.of(CraftCheck.failure("craftcheck.failure.gas.input"));
                    }
                    this.requirementCheck.setAmount(Math.max(this.requirementCheck.getAmount() - drained.amount, 0));
                    if (this.requirementCheck.getAmount() <= 0) {
                        return java.util.Optional.of(CraftCheck.success());
                    }
                    return java.util.Optional.of(CraftCheck.failure("craftcheck.failure.gas.input"));
                }
                case OUTPUT: {
                    if (!(this.requirementCheck instanceof HybridFluidGas)) {
                        break;
                    }
                    gasTank = (HybridGasTank)CopyHandlerHelper.copyTank(gasTank);
                    for (final ComponentOutputRestrictor restrictor : restrictions) {
                        if (restrictor instanceof ComponentOutputRestrictor.RestrictionTank) {
                            final ComponentOutputRestrictor.RestrictionTank tank = (ComponentOutputRestrictor.RestrictionTank)restrictor;
                            if (!tank.exactComponent.equals(component) || !(tank.inserted instanceof HybridFluidGas)) {
                                continue;
                            }
                            gasTank.receiveGas(EnumFacing.UP, ((HybridFluidGas)this.requirementCheck).asGasStack(), true);
                        }
                    }
                    final int gasFilled = gasTank.receiveGas(EnumFacing.UP, ((HybridFluidGas)this.requirementCheck).asGasStack(), false);
                    final boolean didFill = gasFilled >= this.requirementCheck.getAmount();
                    if (didFill) {
                        context.addRestriction(new ComponentOutputRestrictor.RestrictionTank(this.requirementCheck.copy(), component));
                    }
                    if (didFill) {
                        return java.util.Optional.of(CraftCheck.success());
                    }
                    return java.util.Optional.of(CraftCheck.failure("craftcheck.failure.gas.output.space"));
                }
            }
        }
        return java.util.Optional.empty();
    }
    
    @Override
    public boolean startCrafting(final ProcessingComponent<?> component, final RecipeCraftingContext context, final ResultChance chance) {
        final HybridTank handler = (HybridTank)component.getProvidedComponent();
        switch (this.getActionType()) {
            case INPUT: {
                if (Mods.MEKANISM.isPresent()) {
                    return this.startCraftingWithMekanismHandling(handler, chance);
                }
                final FluidStack drainedSimulated = handler.drainInternal(this.requirementCheck.copy().asFluidStack(), false);
                if (drainedSimulated == null) {
                    return false;
                }
                if (!NBTMatchingHelper.matchNBTCompound(this.tagMatch, drainedSimulated.tag)) {
                    return false;
                }
                if (this.doesntConsumeInput) {
                    this.requirementCheck.setAmount(Math.max(this.requirementCheck.getAmount() - drainedSimulated.amount, 0));
                    return this.requirementCheck.getAmount() <= 0;
                }
                final FluidStack actualDrained = handler.drainInternal(this.requirementCheck.copy().asFluidStack(), true);
                if (actualDrained == null) {
                    return false;
                }
                if (!NBTMatchingHelper.matchNBTCompound(this.tagMatch, actualDrained.tag)) {
                    return false;
                }
                this.requirementCheck.setAmount(Math.max(this.requirementCheck.getAmount() - actualDrained.amount, 0));
                return this.requirementCheck.getAmount() <= 0;
            }
            default: {
                return false;
            }
        }
    }
    
    @Optional.Method(modid = "mekanism")
    private boolean startCraftingWithMekanismHandling(final HybridTank handler, final ResultChance chance) {
        if (this.requirementCheck instanceof HybridFluidGas && handler instanceof HybridGasTank) {
            final HybridGasTank gasHandler = (HybridGasTank)handler;
            final GasStack drainSimulated = gasHandler.drawGas(EnumFacing.UP, this.requirementCheck.getAmount(), false);
            if (drainSimulated == null) {
                return false;
            }
            if (drainSimulated.getGas() != ((HybridFluidGas)this.requirementCheck).asGasStack().getGas()) {
                return false;
            }
            if (this.doesntConsumeInput) {
                this.requirementCheck.setAmount(Math.max(this.requirementCheck.getAmount() - drainSimulated.amount, 0));
                return this.requirementCheck.getAmount() <= 0;
            }
            final GasStack actualDrain = gasHandler.drawGas(EnumFacing.UP, this.requirementCheck.getAmount(), true);
            if (actualDrain == null) {
                return false;
            }
            if (actualDrain.getGas() != ((HybridFluidGas)this.requirementCheck).asGasStack().getGas()) {
                return false;
            }
            this.requirementCheck.setAmount(Math.max(this.requirementCheck.getAmount() - actualDrain.amount, 0));
            return this.requirementCheck.getAmount() <= 0;
        }
        else {
            final FluidStack drainedSimulated = handler.drainInternal(this.requirementCheck.copy().asFluidStack(), false);
            if (drainedSimulated == null) {
                return false;
            }
            if (!NBTMatchingHelper.matchNBTCompound(this.tagMatch, drainedSimulated.tag)) {
                return false;
            }
            if (this.doesntConsumeInput) {
                this.requirementCheck.setAmount(Math.max(this.requirementCheck.getAmount() - drainedSimulated.amount, 0));
                return this.requirementCheck.getAmount() <= 0;
            }
            final FluidStack actualDrained = handler.drainInternal(this.requirementCheck.copy().asFluidStack(), true);
            if (actualDrained == null) {
                return false;
            }
            if (!NBTMatchingHelper.matchNBTCompound(this.tagMatch, actualDrained.tag)) {
                return false;
            }
            this.requirementCheck.setAmount(Math.max(this.requirementCheck.getAmount() - actualDrained.amount, 0));
            return this.requirementCheck.getAmount() <= 0;
        }
    }
    
    @Nonnull
    @Override
    public CraftCheck finishCrafting(final ProcessingComponent<?> component, final RecipeCraftingContext context, final ResultChance chance) {
        final HybridTank handler = (HybridTank)component.getProvidedComponent();
        switch (this.getActionType()) {
            case OUTPUT: {
                if (Mods.MEKANISM.isPresent()) {
                    return this.finishWithMekanismHandling(handler, context, chance);
                }
                final FluidStack outStack = this.requirementCheck.asFluidStack();
                if (outStack == null) {
                    break;
                }
                final int fillableAmount = handler.fillInternal(outStack.copy(), false);
                if (chance.canProduce(RecipeModifier.applyModifiers(context, this, this.chance, true))) {
                    if (fillableAmount >= outStack.amount) {
                        return CraftCheck.success();
                    }
                    return CraftCheck.failure("craftcheck.failure.fluid.output.space");
                }
                else {
                    final FluidStack copyOut = outStack.copy();
                    if (this.tagDisplay != null) {
                        copyOut.tag = this.tagDisplay.func_74737_b();
                    }
                    if (fillableAmount >= outStack.amount && handler.fillInternal(copyOut.copy(), true) >= copyOut.amount) {
                        return CraftCheck.success();
                    }
                    return CraftCheck.failure("craftcheck.failure.fluid.output.space");
                }
                break;
            }
        }
        return CraftCheck.skipComponent();
    }
    
    @Optional.Method(modid = "mekanism")
    @Nonnull
    private CraftCheck finishWithMekanismHandling(final HybridTank handler, final RecipeCraftingContext context, final ResultChance chance) {
        if (this.requirementCheck instanceof HybridFluidGas && handler instanceof HybridGasTank) {
            final GasStack gasOut = ((HybridFluidGas)this.requirementCheck).asGasStack();
            final HybridGasTank gasTankHandler = (HybridGasTank)handler;
            final int fillableGas = gasTankHandler.receiveGas(EnumFacing.UP, gasOut, false);
            if (fillableGas < gasOut.amount) {
                return CraftCheck.failure("craftcheck.failure.gas.output.space");
            }
            if (chance.canProduce(RecipeModifier.applyModifiers(context, this, this.chance, true))) {
                return CraftCheck.success();
            }
            if (gasTankHandler.receiveGas(EnumFacing.UP, gasOut, true) >= gasOut.amount) {
                return CraftCheck.success();
            }
            return CraftCheck.failure("craftcheck.failure.gas.output.space");
        }
        else {
            final FluidStack outStack = this.requirementCheck.asFluidStack();
            if (outStack == null) {
                return CraftCheck.skipComponent();
            }
            final int fillableAmount = handler.fillInternal(outStack.copy(), false);
            if (fillableAmount < outStack.amount) {
                return CraftCheck.failure("craftcheck.failure.gas.output.space");
            }
            if (chance.canProduce(RecipeModifier.applyModifiers(context, this, this.chance, true))) {
                return CraftCheck.success();
            }
            final FluidStack copyOut = outStack.copy();
            if (this.tagDisplay != null) {
                copyOut.tag = this.tagDisplay.func_74737_b();
            }
            if (handler.fillInternal(copyOut.copy(), true) >= copyOut.amount) {
                return CraftCheck.success();
            }
            return CraftCheck.failure("craftcheck.failure.gas.output.space");
        }
    }
}
