// 
// Decompiled by Procyon v0.6.0
// 

package me.bob302.modulardecorations.common.crafting.requirment;

import me.bob302.modulardecorations.common.integration.jei.component.JEIComponentAnimation;
import hellfirepvp.modularmachinery.common.modifier.RecipeModifier;
import javax.annotation.Nonnull;
import java.util.Iterator;
import hellfirepvp.modularmachinery.common.crafting.helper.CraftCheck;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentOutputRestrictor;
import java.util.List;
import com.google.common.collect.Lists;
import hellfirepvp.modularmachinery.common.util.ResultChance;
import hellfirepvp.modularmachinery.common.machine.MachineComponent;
import me.bob302.modulardecorations.common.crafting.component.ComponentAnimation;
import me.bob302.modulardecorations.common.tile.AnimatedMachineComponentTile;
import hellfirepvp.modularmachinery.common.crafting.helper.RecipeCraftingContext;
import hellfirepvp.modularmachinery.common.crafting.helper.ProcessingComponent;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementType;
import hellfirepvp.modularmachinery.common.machine.IOType;
import hellfirepvp.modularmachinery.common.lib.RegistriesMM;
import me.bob302.modulardecorations.common.crafting.requirment.types.RequirmentTypeAnimation;
import me.bob302.modulardecorations.common.integration.jei.ingredient.Animation;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;

public class RequirementAnimation extends ComponentRequirement.PerTick<Animation, RequirmentTypeAnimation>
{
    public RequirementAnimation() {
        super((RequirementType)RegistriesMM.REQUIREMENT_TYPE_REGISTRY.getValue(ModularDecorationRequirements.KEY_REQUIREMENT_ANIMATION), IOType.OUTPUT);
    }
    
    public boolean isValidComponent(final ProcessingComponent<?> component, final RecipeCraftingContext ctx) {
        final MachineComponent cpn = component.getComponent();
        return cpn.getContainerProvider() instanceof AnimatedMachineComponentTile && cpn.getComponentType() instanceof ComponentAnimation && cpn.getIOType() == this.getActionType();
    }
    
    public boolean startCrafting(final ProcessingComponent<?> component, final RecipeCraftingContext context, final ResultChance chance) {
        return this.canStartCrafting(component, context, Lists.newArrayList()).isSuccess();
    }
    
    @Nonnull
    public CraftCheck finishCrafting(final ProcessingComponent<?> component, final RecipeCraftingContext context, final ResultChance chance) {
        for (final ProcessingComponent<?> pc : context.getComponentsFor((ComponentRequirement)this, this.getTag())) {
            final AnimatedMachineComponentTile provider = (AnimatedMachineComponentTile)pc.getComponent().getContainerProvider();
            provider.setTicks(10);
            provider.markForUpdate();
        }
        return CraftCheck.success();
    }
    
    @Nonnull
    public CraftCheck canStartCrafting(final ProcessingComponent<?> component, final RecipeCraftingContext context, final List<ComponentOutputRestrictor> restrictions) {
        return CraftCheck.success();
    }
    
    public ComponentRequirement<Animation, RequirmentTypeAnimation> deepCopy() {
        return (ComponentRequirement<Animation, RequirmentTypeAnimation>)this;
    }
    
    public ComponentRequirement<Animation, RequirmentTypeAnimation> deepCopyModified(final List<RecipeModifier> modifiers) {
        return (ComponentRequirement<Animation, RequirmentTypeAnimation>)this;
    }
    
    public void startRequirementCheck(final ResultChance contextChance, final RecipeCraftingContext context) {
    }
    
    public void endRequirementCheck() {
    }
    
    @Nonnull
    public String getMissingComponentErrorMessage(final IOType ioType) {
        return "error.modulardecorations.component.invalid";
    }
    
    public ComponentRequirement.JEIComponent<Animation> provideJEIComponent() {
        return new JEIComponentAnimation(this);
    }
    
    public void startIOTick(final RecipeCraftingContext context, final float durationMultiplier) {
    }
    
    @Nonnull
    public CraftCheck resetIOTick(final RecipeCraftingContext context) {
        return CraftCheck.success();
    }
    
    @Nonnull
    public CraftCheck doIOTick(final ProcessingComponent<?> component, final RecipeCraftingContext context) {
        if (context.getCurrentCraftingTick() % 20 != 0) {
            return CraftCheck.success();
        }
        for (final ProcessingComponent<?> pc : context.getComponentsFor((ComponentRequirement)this, this.getTag())) {
            final AnimatedMachineComponentTile provider = (AnimatedMachineComponentTile)pc.getComponent().getContainerProvider();
            provider.setTicks(30);
            provider.markForUpdate();
        }
        return CraftCheck.success();
    }
}
