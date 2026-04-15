// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.recipes;

import java.util.HashSet;
import forestry.api.recipes.IForestryRecipe;
import java.util.Collection;
import java.util.Collections;
import javax.annotation.Nullable;
import java.util.Iterator;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.Fluid;
import forestry.api.recipes.IHygroregulatorRecipe;
import java.util.Set;
import forestry.api.recipes.IHygroregulatorManager;

public class HygroregulatorManager implements IHygroregulatorManager
{
    private static final Set<IHygroregulatorRecipe> recipes;
    private static final Set<Fluid> recipeFluids;
    
    @Override
    public void addRecipe(final FluidStack resource, final int transferTime, final float tempChange, final float humidChange) {
        this.addRecipe((IHygroregulatorRecipe)new HygroregulatorRecipe(resource, transferTime, humidChange, tempChange));
    }
    
    @Nullable
    public static IHygroregulatorRecipe findMatchingRecipe(final FluidStack liquid) {
        if (liquid.amount <= 0) {
            return null;
        }
        for (final IHygroregulatorRecipe recipe : HygroregulatorManager.recipes) {
            final FluidStack resource = recipe.getResource();
            if (resource.isFluidEqual(liquid)) {
                return recipe;
            }
        }
        return null;
    }
    
    @Override
    public boolean addRecipe(final IHygroregulatorRecipe recipe) {
        return HygroregulatorManager.recipes.add(recipe);
    }
    
    @Override
    public boolean removeRecipe(final IHygroregulatorRecipe recipe) {
        return HygroregulatorManager.recipes.remove(recipe);
    }
    
    public static Set<Fluid> getRecipeFluids() {
        if (HygroregulatorManager.recipeFluids.isEmpty()) {
            for (final IHygroregulatorRecipe recipe : HygroregulatorManager.recipes) {
                final FluidStack fluidStack = recipe.getResource();
                HygroregulatorManager.recipeFluids.add(fluidStack.getFluid());
            }
        }
        return Collections.unmodifiableSet((Set<? extends Fluid>)HygroregulatorManager.recipeFluids);
    }
    
    @Override
    public Set<IHygroregulatorRecipe> recipes() {
        return Collections.unmodifiableSet((Set<? extends IHygroregulatorRecipe>)HygroregulatorManager.recipes);
    }
    
    static {
        recipes = new HashSet<IHygroregulatorRecipe>();
        recipeFluids = new HashSet<Fluid>();
    }
}
