// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.adapter;

import java.util.Iterator;
import hellfirepvp.modularmachinery.common.crafting.RecipeRegistry;
import java.util.ArrayList;
import hellfirepvp.modularmachinery.common.crafting.MachineRecipe;
import java.util.Collection;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;
import hellfirepvp.modularmachinery.common.modifier.RecipeModifier;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.util.ResourceLocation;
import hellfirepvp.modularmachinery.common.machine.DynamicMachine;

public class DynamicMachineRecipeAdapter extends RecipeAdapter
{
    private final DynamicMachine originalMachine;
    
    public DynamicMachineRecipeAdapter(@Nonnull final ResourceLocation registryName, final DynamicMachine originalMachine) {
        super(registryName);
        this.originalMachine = originalMachine;
    }
    
    @Nonnull
    @Override
    public Collection<MachineRecipe> createRecipesFor(final ResourceLocation owningMachineName, final List<RecipeModifier> modifiers, final List<ComponentRequirement<?, ?>> additionalRequirements) {
        final String newIdentifier = owningMachineName.func_110624_b() + "." + owningMachineName.func_110623_a();
        final List<MachineRecipe> recipesNew = new ArrayList<MachineRecipe>();
        for (final MachineRecipe recipe : RecipeRegistry.getRegistry().getRecipesFor(this.originalMachine)) {
            final MachineRecipe newRecipe = recipe.copy(res -> {
                new ResourceLocation("modularmachinery", res.func_110623_a() + ".copy." + newIdentifier);
                return;
            }, owningMachineName, modifiers);
            for (final ComponentRequirement<?, ?> additionalRequirement : additionalRequirements) {
                newRecipe.addRequirement(additionalRequirement.deepCopy());
            }
            recipesNew.add(newRecipe);
        }
        return recipesNew;
    }
}
