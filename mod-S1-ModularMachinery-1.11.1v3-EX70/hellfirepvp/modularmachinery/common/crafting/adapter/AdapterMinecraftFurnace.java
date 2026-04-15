// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.adapter;

import javax.annotation.Nonnull;
import java.util.Iterator;
import hellfirepvp.modularmachinery.common.crafting.requirement.RequirementEnergy;
import hellfirepvp.modularmachinery.common.crafting.requirement.RequirementItem;
import hellfirepvp.modularmachinery.common.util.ItemUtils;
import hellfirepvp.modularmachinery.common.machine.IOType;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementType;
import hellfirepvp.modularmachinery.common.lib.RequirementTypesMM;
import net.minecraft.item.ItemStack;
import java.util.Map;
import java.util.ArrayList;
import net.minecraft.item.crafting.FurnaceRecipes;
import hellfirepvp.modularmachinery.common.crafting.MachineRecipe;
import java.util.Collection;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;
import hellfirepvp.modularmachinery.common.modifier.RecipeModifier;
import java.util.List;
import net.minecraft.util.ResourceLocation;

public class AdapterMinecraftFurnace extends RecipeAdapter
{
    public AdapterMinecraftFurnace() {
        super(new ResourceLocation("minecraft", "furnace"));
    }
    
    @Nonnull
    @Override
    public Collection<MachineRecipe> createRecipesFor(final ResourceLocation owningMachineName, final List<RecipeModifier> modifiers, final List<ComponentRequirement<?, ?>> additionalRequirements) {
        final Map<ItemStack, ItemStack> inputOutputMap = FurnaceRecipes.func_77602_a().func_77599_b();
        final List<MachineRecipe> smeltingRecipes = new ArrayList<MachineRecipe>(inputOutputMap.size());
        int incId = 0;
        for (final Map.Entry<ItemStack, ItemStack> smelting : inputOutputMap.entrySet()) {
            final int tickTime = Math.round(Math.max(1.0f, RecipeModifier.applyModifiers(modifiers, RequirementTypesMM.REQUIREMENT_DURATION, null, 120.0f, false)));
            final MachineRecipe recipe = this.createRecipeShell(new ResourceLocation("minecraft", "smelting_recipe_" + incId), owningMachineName, tickTime, 0, false);
            final int inAmount = Math.round(RecipeModifier.applyModifiers(modifiers, RequirementTypesMM.REQUIREMENT_ITEM, IOType.INPUT, (float)smelting.getKey().func_190916_E(), false));
            if (inAmount > 0) {
                recipe.addRequirement(new RequirementItem(IOType.INPUT, ItemUtils.copyStackWithSize(smelting.getKey(), inAmount)));
            }
            final int outAmount = Math.round(RecipeModifier.applyModifiers(modifiers, RequirementTypesMM.REQUIREMENT_ITEM, IOType.OUTPUT, (float)smelting.getKey().func_190916_E(), false));
            if (outAmount > 0) {
                recipe.addRequirement(new RequirementItem(IOType.OUTPUT, ItemUtils.copyStackWithSize(smelting.getValue(), outAmount)));
            }
            final int inEnergy = Math.round(RecipeModifier.applyModifiers(modifiers, RequirementTypesMM.REQUIREMENT_ENERGY, IOType.INPUT, 20.0f, false));
            if (inEnergy > 0) {
                recipe.addRequirement(new RequirementEnergy(IOType.INPUT, inEnergy));
            }
            for (final ComponentRequirement<?, ?> additionalRequirement : additionalRequirements) {
                recipe.addRequirement(additionalRequirement.deepCopy());
            }
            smeltingRecipes.add(recipe);
            ++incId;
        }
        return smeltingRecipes;
    }
}
