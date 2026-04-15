// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.adapter;

import java.util.Iterator;
import net.minecraftforge.registries.IForgeRegistryEntry;
import hellfirepvp.modularmachinery.common.machine.DynamicMachine;
import hellfirepvp.modularmachinery.common.machine.MachineRegistry;
import javax.annotation.Nullable;
import hellfirepvp.modularmachinery.common.lib.RegistriesMM;
import hellfirepvp.modularmachinery.common.crafting.MachineRecipe;
import java.util.Collection;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;
import hellfirepvp.modularmachinery.common.modifier.RecipeModifier;
import java.util.List;
import net.minecraft.util.ResourceLocation;

public class RecipeAdapterRegistry
{
    @Nullable
    public static Collection<MachineRecipe> createRecipesFor(final ResourceLocation owningMachine, final ResourceLocation adapterKey, final List<RecipeModifier> modifiers, final List<ComponentRequirement<?, ?>> additionalRequirements) {
        final RecipeAdapter adapter = (RecipeAdapter)RegistriesMM.ADAPTER_REGISTRY.getValue(adapterKey);
        if (adapter == null) {
            return null;
        }
        return adapter.createRecipesFor(owningMachine, modifiers, additionalRequirements);
    }
    
    public static void registerDynamicMachineAdapters() {
        for (final DynamicMachine machine : MachineRegistry.getRegistry()) {
            RegistriesMM.ADAPTER_REGISTRY.register((IForgeRegistryEntry)new DynamicMachineRecipeAdapter(machine.getRegistryName(), machine));
        }
    }
}
