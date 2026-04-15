// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.requirement;

import com.google.common.collect.Lists;
import hellfirepvp.modularmachinery.common.util.IEnergyHandler;
import hellfirepvp.modularmachinery.common.crafting.helper.CraftCheck;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentOutputRestrictor;
import hellfirepvp.modularmachinery.common.machine.MachineComponent;
import hellfirepvp.modularmachinery.common.lib.ComponentTypesMM;
import hellfirepvp.modularmachinery.common.crafting.helper.ProcessingComponent;
import hellfirepvp.modularmachinery.common.crafting.requirement.jei.JEIComponentEnergy;
import javax.annotation.Nonnull;
import net.minecraft.util.ResourceLocation;
import hellfirepvp.modularmachinery.common.crafting.helper.RecipeCraftingContext;
import hellfirepvp.modularmachinery.common.util.ResultChance;
import java.util.Collection;
import hellfirepvp.modularmachinery.common.modifier.RecipeModifier;
import java.util.List;
import hellfirepvp.modularmachinery.common.lib.RequirementTypesMM;
import hellfirepvp.modularmachinery.common.machine.IOType;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementTypeEnergy;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;

public class RequirementEnergy extends PerTick<Long, RequirementTypeEnergy>
{
    public final long requirementPerTick;
    private long activeIO;
    
    public RequirementEnergy(final IOType ioType, final long requirementPerTick) {
        super(RequirementTypesMM.REQUIREMENT_ENERGY, ioType);
        this.requirementPerTick = requirementPerTick;
        this.activeIO = this.requirementPerTick;
    }
    
    @Override
    public int getSortingWeight() {
        return 50000000;
    }
    
    @Override
    public ComponentRequirement<Long, RequirementTypeEnergy> deepCopy() {
        final RequirementEnergy energy = new RequirementEnergy(this.getActionType(), this.requirementPerTick);
        energy.activeIO = this.activeIO;
        return energy;
    }
    
    @Override
    public ComponentRequirement<Long, RequirementTypeEnergy> deepCopyModified(final List<RecipeModifier> modifiers) {
        final int requirement = Math.round(RecipeModifier.applyModifiers(modifiers, this, (float)this.requirementPerTick, false));
        final RequirementEnergy energy = new RequirementEnergy(this.getActionType(), requirement);
        energy.activeIO = this.activeIO;
        return energy;
    }
    
    @Override
    public void startRequirementCheck(final ResultChance contextChance, final RecipeCraftingContext context) {
    }
    
    @Override
    public void endRequirementCheck() {
    }
    
    @Nonnull
    @Override
    public String getMissingComponentErrorMessage(final IOType ioType) {
        final ResourceLocation compKey = ((ComponentRequirement<T, RequirementTypeEnergy>)this).getRequirementType().getRegistryName();
        return String.format("component.missing.%s.%s.%s", compKey.func_110624_b(), compKey.func_110623_a(), ioType.name().toLowerCase());
    }
    
    public long getRequiredEnergyPerTick() {
        return this.requirementPerTick;
    }
    
    @Override
    public JEIComponent<Long> provideJEIComponent() {
        return new JEIComponentEnergy(this);
    }
    
    @Override
    public boolean isValidComponent(final ProcessingComponent<?> component, final RecipeCraftingContext ctx) {
        final MachineComponent<?> cmp = component.getComponent();
        return cmp.getComponentType().equals(ComponentTypesMM.COMPONENT_ENERGY) && cmp instanceof MachineComponent.EnergyHatch && cmp.getIOType() == this.getActionType();
    }
    
    @Nonnull
    @Override
    public CraftCheck canStartCrafting(final ProcessingComponent<?> component, final RecipeCraftingContext context, final List<ComponentOutputRestrictor> restrictions) {
        final IEnergyHandler handler = (IEnergyHandler)component.getProvidedComponent();
        switch (this.getActionType()) {
            case INPUT: {
                if (handler.getCurrentEnergy() >= RecipeModifier.applyModifiers(context, this, (float)this.requirementPerTick, false)) {
                    return CraftCheck.success();
                }
                break;
            }
            case OUTPUT: {
                return CraftCheck.success();
            }
        }
        return CraftCheck.failure("craftcheck.failure.energy.input");
    }
    
    @Override
    public boolean startCrafting(final ProcessingComponent<?> component, final RecipeCraftingContext context, final ResultChance chance) {
        return this.canStartCrafting(component, context, Lists.newArrayList()).isSuccess();
    }
    
    @Nonnull
    @Override
    public CraftCheck finishCrafting(final ProcessingComponent<?> component, final RecipeCraftingContext context, final ResultChance chance) {
        return CraftCheck.success();
    }
    
    @Override
    public void startIOTick(final RecipeCraftingContext context, final float durationMultiplier) {
        this.activeIO = Math.round(RecipeModifier.applyModifiers(context, this, (float)this.activeIO, false) * (double)durationMultiplier);
    }
    
    @Nonnull
    @Override
    public CraftCheck resetIOTick(final RecipeCraftingContext context) {
        final boolean enough = this.activeIO <= 0L;
        this.activeIO = this.requirementPerTick;
        return enough ? CraftCheck.success() : CraftCheck.failure("craftcheck.failure.energy.input");
    }
    
    @Nonnull
    @Override
    public CraftCheck doIOTick(final ProcessingComponent<?> component, final RecipeCraftingContext context) {
        final IEnergyHandler handler = (IEnergyHandler)component.getProvidedComponent();
        switch (this.getActionType()) {
            case INPUT: {
                if (handler.getCurrentEnergy() >= this.activeIO) {
                    handler.setCurrentEnergy(handler.getCurrentEnergy() - this.activeIO);
                    this.activeIO = 0L;
                    return CraftCheck.success();
                }
                this.activeIO -= handler.getCurrentEnergy();
                handler.setCurrentEnergy(0L);
                return CraftCheck.partialSuccess();
            }
            case OUTPUT: {
                final long remaining = handler.getRemainingCapacity();
                if (remaining - this.activeIO < 0L) {
                    handler.setCurrentEnergy(handler.getMaxEnergy());
                    this.activeIO -= remaining;
                    return CraftCheck.partialSuccess();
                }
                handler.setCurrentEnergy(Math.min(handler.getCurrentEnergy() + this.activeIO, handler.getMaxEnergy()));
                this.activeIO = 0L;
                return CraftCheck.success();
            }
            default: {
                return CraftCheck.skipComponent();
            }
        }
    }
}
