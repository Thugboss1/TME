// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.adapter;

import hellfirepvp.modularmachinery.common.crafting.MachineRecipe;
import java.util.Collection;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;
import hellfirepvp.modularmachinery.common.modifier.RecipeModifier;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.IForgeRegistryEntry;

public abstract class RecipeAdapter implements IForgeRegistryEntry<RecipeAdapter>
{
    private final ResourceLocation registryName;
    
    public RecipeAdapter(@Nonnull final ResourceLocation registryName) {
        this.registryName = registryName;
    }
    
    @Nonnull
    public final ResourceLocation getRegistryName() {
        return this.registryName;
    }
    
    public RecipeAdapter setRegistryName(final ResourceLocation registryName) {
        return this;
    }
    
    public Class<RecipeAdapter> getRegistryType() {
        return RecipeAdapter.class;
    }
    
    @Nonnull
    public abstract Collection<MachineRecipe> createRecipesFor(final ResourceLocation p0, final List<RecipeModifier> p1, final List<ComponentRequirement<?, ?>> p2);
    
    @Nonnull
    public MachineRecipe createRecipeShell(final ResourceLocation uniqueRecipeName, final ResourceLocation owningMachineName, final int tickTime, final int priority, final boolean voidPerTickFailure) {
        return new MachineRecipe("internal/adapter/" + this.registryName.func_110624_b() + "/" + this.registryName.func_110623_a(), uniqueRecipeName, owningMachineName, tickTime, priority, voidPerTickFailure);
    }
}
