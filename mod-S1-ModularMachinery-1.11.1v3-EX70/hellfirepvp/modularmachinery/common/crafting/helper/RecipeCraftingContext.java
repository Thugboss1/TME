// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.helper;

import java.util.function.Function;
import java.util.Comparator;
import hellfirepvp.modularmachinery.common.modifier.ModifierReplacement;
import hellfirepvp.modularmachinery.common.machine.MachineComponent;
import com.google.common.collect.Iterables;
import java.util.function.Predicate;
import hellfirepvp.modularmachinery.common.util.ResultChance;
import net.minecraft.command.ICommandSender;
import hellfirepvp.modularmachinery.common.util.PriorityProvider;
import java.util.Iterator;
import com.google.common.collect.Iterators;
import java.util.Collections;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import hellfirepvp.modularmachinery.common.machine.IOType;
import java.util.Collection;
import hellfirepvp.modularmachinery.common.lib.RequirementTypesMM;
import javax.annotation.Nonnull;
import hellfirepvp.modularmachinery.common.crafting.MachineRecipe;
import com.google.common.collect.Lists;
import java.util.HashMap;
import java.util.LinkedList;
import hellfirepvp.modularmachinery.common.modifier.RecipeModifier;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementType;
import java.util.Map;
import java.util.List;
import hellfirepvp.modularmachinery.common.crafting.command.ControllerCommandSender;
import hellfirepvp.modularmachinery.common.tiles.TileMachineController;
import hellfirepvp.modularmachinery.common.crafting.ActiveMachineRecipe;
import java.util.Random;

public class RecipeCraftingContext
{
    private static final Random RAND;
    private final ActiveMachineRecipe activeRecipe;
    private final TileMachineController machineController;
    private final ControllerCommandSender commandSender;
    private int currentCraftingTick;
    private List<ProcessingComponent<?>> typeComponents;
    private Map<RequirementType<?, ?>, List<RecipeModifier>> modifiers;
    private List<ComponentOutputRestrictor> currentRestrictions;
    
    public RecipeCraftingContext(final ActiveMachineRecipe activeRecipe, final TileMachineController controller) {
        this.currentCraftingTick = 0;
        this.typeComponents = new LinkedList<ProcessingComponent<?>>();
        this.modifiers = new HashMap<RequirementType<?, ?>, List<RecipeModifier>>();
        this.currentRestrictions = Lists.newArrayList();
        this.activeRecipe = activeRecipe;
        this.machineController = controller;
        this.commandSender = new ControllerCommandSender(this.machineController);
    }
    
    public TileMachineController getMachineController() {
        return this.machineController;
    }
    
    public MachineRecipe getParentRecipe() {
        return this.activeRecipe.getRecipe();
    }
    
    public ActiveMachineRecipe getActiveRecipe() {
        return this.activeRecipe;
    }
    
    public void setCurrentCraftingTick(final int currentCraftingTick) {
        this.currentCraftingTick = currentCraftingTick;
    }
    
    public int getCurrentCraftingTick() {
        return this.currentCraftingTick;
    }
    
    @Nonnull
    public List<RecipeModifier> getModifiers(final RequirementType<?, ?> target) {
        return this.modifiers.computeIfAbsent(target, t -> new LinkedList());
    }
    
    public float getDurationMultiplier() {
        final float dur = (float)this.getParentRecipe().getRecipeTotalTickTime();
        final float result = RecipeModifier.applyModifiers(this.getModifiers(RequirementTypesMM.REQUIREMENT_DURATION), RequirementTypesMM.REQUIREMENT_DURATION, null, dur, false);
        return dur / result;
    }
    
    public void addRestriction(final ComponentOutputRestrictor restrictor) {
        this.currentRestrictions.add(restrictor);
    }
    
    public Iterable<ProcessingComponent<?>> getComponentsFor(final ComponentRequirement<?, ?> requirement, @Nullable final ComponentSelectorTag tag) {
        final List<ProcessingComponent<?>> validComponents = this.typeComponents.stream().filter(comp -> requirement.isValidComponent(comp, this)).collect((Collector<? super Object, ?, List<ProcessingComponent<?>>>)Collectors.toList());
        if (tag == null) {
            return (Iterable<ProcessingComponent<?>>)Collections.unmodifiableList((List<?>)validComponents);
        }
        return new PriorityProvider<ProcessingComponent<?>>((Collection<ProcessingComponent<?>>)validComponents, compList -> Iterators.tryFind((Iterator)compList.iterator(), comp -> tag.equals(comp.getTag())).orNull());
    }
    
    public CraftingCheckResult ioTick(final int currentTick) {
        final float durMultiplier = this.getDurationMultiplier();
        for (final ComponentRequirement<?, ?> requirement : this.getParentRecipe().getCraftingRequirements()) {
            if (requirement instanceof ComponentRequirement.PerTick) {
                if (requirement.getActionType() == IOType.OUTPUT) {
                    continue;
                }
                final ComponentRequirement.PerTick<?, ?> perTickRequirement = (ComponentRequirement.PerTick)requirement;
                perTickRequirement.resetIOTick(this);
                perTickRequirement.startIOTick(this, durMultiplier);
                for (final ProcessingComponent<?> component : this.getComponentsFor(requirement, requirement.getTag())) {
                    final CraftCheck result = perTickRequirement.doIOTick(component, this);
                    if (result.isSuccess()) {
                        break;
                    }
                }
                final CraftCheck result2 = perTickRequirement.resetIOTick(this);
                if (!result2.isSuccess()) {
                    final CraftingCheckResult res = new CraftingCheckResult();
                    res.addError(result2.getUnlocalizedMessage());
                    return res;
                }
                continue;
            }
        }
        for (final ComponentRequirement<?, ?> requirement : this.getParentRecipe().getCraftingRequirements()) {
            if (requirement instanceof ComponentRequirement.PerTick) {
                if (requirement.getActionType() == IOType.INPUT) {
                    continue;
                }
                final ComponentRequirement.PerTick<?, ?> perTickRequirement = (ComponentRequirement.PerTick)requirement;
                perTickRequirement.resetIOTick(this);
                perTickRequirement.startIOTick(this, durMultiplier);
                for (final ProcessingComponent<?> component : this.getComponentsFor(requirement, requirement.getTag())) {
                    final CraftCheck result = perTickRequirement.doIOTick(component, this);
                    if (result.isSuccess()) {
                        break;
                    }
                }
                perTickRequirement.resetIOTick(this);
            }
        }
        this.getParentRecipe().getCommandContainer().runTickCommands((ICommandSender)this.commandSender, currentTick);
        return CraftingCheckResult.SUCCESS;
    }
    
    public void startCrafting() {
        this.startCrafting(RecipeCraftingContext.RAND.nextLong());
    }
    
    public void startCrafting(final long seed) {
        final ResultChance chance = new ResultChance(seed);
        for (final ComponentRequirement<?, ?> requirement : this.getParentRecipe().getCraftingRequirements()) {
            requirement.startRequirementCheck(chance, this);
            for (final ProcessingComponent<?> component : this.getComponentsFor(requirement, requirement.getTag())) {
                if (requirement.startCrafting(component, this, chance)) {
                    requirement.endRequirementCheck();
                    break;
                }
            }
            requirement.endRequirementCheck();
        }
        this.getParentRecipe().getCommandContainer().runStartCommands((ICommandSender)this.commandSender);
    }
    
    public void finishCrafting() {
        this.finishCrafting(RecipeCraftingContext.RAND.nextLong());
    }
    
    public void finishCrafting(final long seed) {
        final ResultChance chance = new ResultChance(seed);
        for (final ComponentRequirement<?, ?> requirement : this.getParentRecipe().getCraftingRequirements()) {
            requirement.startRequirementCheck(chance, this);
            for (final ProcessingComponent<?> component : this.getComponentsFor(requirement, requirement.getTag())) {
                final CraftCheck check = requirement.finishCrafting(component, this, chance);
                if (check.isSuccess()) {
                    requirement.endRequirementCheck();
                    break;
                }
            }
            requirement.endRequirementCheck();
        }
        this.getParentRecipe().getCommandContainer().runFinishCommands((ICommandSender)this.commandSender);
    }
    
    public CraftingCheckResult canStartCrafting() {
        return this.canStartCrafting(req -> true);
    }
    
    public CraftingCheckResult canStartCrafting(final Predicate<ComponentRequirement<?, ?>> requirementFilter) {
        this.currentRestrictions.clear();
        final CraftingCheckResult result = new CraftingCheckResult();
        float successfulRequirements = 0.0f;
        final List<ComponentRequirement<?, ?>> requirements = this.getParentRecipe().getCraftingRequirements().stream().filter((Predicate<? super Object>)requirementFilter).collect((Collector<? super Object, ?, List<ComponentRequirement<?, ?>>>)Collectors.toList());
    Label_0060:
        for (final ComponentRequirement<?, ?> requirement : requirements) {
            requirement.startRequirementCheck(ResultChance.GUARANTEED, this);
            final Iterable<ProcessingComponent<?>> components = this.getComponentsFor(requirement, requirement.getTag());
            if (!Iterables.isEmpty((Iterable)components)) {
                final List<String> errorMessages = Lists.newArrayList();
                for (final ProcessingComponent<?> component : components) {
                    final CraftCheck check = requirement.canStartCrafting(component, this, this.currentRestrictions);
                    if (check.isSuccess()) {
                        requirement.endRequirementCheck();
                        ++successfulRequirements;
                        continue Label_0060;
                    }
                    if (check.isInvalid() || check.getUnlocalizedMessage().isEmpty()) {
                        continue;
                    }
                    errorMessages.add(check.getUnlocalizedMessage());
                }
                errorMessages.forEach(x$0 -> rec$.addError(x$0));
            }
            else {
                result.addError(requirement.getMissingComponentErrorMessage(requirement.getActionType()));
            }
            requirement.endRequirementCheck();
        }
        result.setValidity(successfulRequirements / requirements.size());
        this.currentRestrictions.clear();
        return result;
    }
    
    public <T> void addComponent(final MachineComponent<T> component, @Nullable final ComponentSelectorTag tag) {
        this.typeComponents.add(new ProcessingComponent<Object>((MachineComponent<Object>)component, component.getContainerProvider(), tag));
    }
    
    public void addModifier(final ModifierReplacement modifier) {
        final List<RecipeModifier> modifiers = modifier.getModifiers();
        for (final RecipeModifier mod : modifiers) {
            RequirementType<?, ?> target = mod.getTarget();
            if (target == null) {
                target = RequirementTypesMM.REQUIREMENT_DURATION;
            }
            this.modifiers.computeIfAbsent(target, t -> new LinkedList()).add(mod);
        }
    }
    
    static {
        RAND = new Random();
    }
    
    public static class CraftingCheckResult
    {
        private static final CraftingCheckResult SUCCESS;
        private Map<String, Integer> unlocErrorMessages;
        private float validity;
        
        private CraftingCheckResult() {
            this.unlocErrorMessages = new HashMap<String, Integer>();
            this.validity = 0.0f;
        }
        
        private void setValidity(final float validity) {
            this.validity = validity;
        }
        
        private void addError(final String unlocError) {
            if (!unlocError.isEmpty()) {
                int count = this.unlocErrorMessages.getOrDefault(unlocError, 0);
                ++count;
                this.unlocErrorMessages.put(unlocError, count);
            }
        }
        
        public float getValidity() {
            return this.validity;
        }
        
        public List<String> getUnlocalizedErrorMessages() {
            return this.unlocErrorMessages.entrySet().stream().sorted(Comparator.comparing((Function<? super Object, ? extends Comparable>)Map.Entry::getValue)).map((Function<? super Object, ?>)Map.Entry::getKey).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        }
        
        public boolean isFailure() {
            return !this.unlocErrorMessages.isEmpty();
        }
        
        static {
            SUCCESS = new CraftingCheckResult();
        }
    }
}
