// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.fruitpress.recipes;

import com.google.common.collect.ArrayListMultimap;
import binnie.core.api.IBinnieRecipe;
import java.util.Collection;
import javax.annotation.Nullable;
import java.util.Iterator;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import binnie.extratrees.api.recipes.IFruitPressRecipe;
import net.minecraft.item.Item;
import com.google.common.collect.Multimap;
import binnie.extratrees.api.recipes.IFruitPressManager;

public class FruitPressRecipeManager implements IFruitPressManager
{
    private static final Multimap<Item, IFruitPressRecipe> recipes;
    
    public static boolean isInput(final ItemStack itemstack) {
        return getOutput(itemstack) != null;
    }
    
    @Nullable
    public static FluidStack getOutput(final ItemStack itemstack) {
        if (itemstack.func_190926_b()) {
            return null;
        }
        final Item item = itemstack.func_77973_b();
        for (final IFruitPressRecipe recipe : FruitPressRecipeManager.recipes.get((Object)item)) {
            if (itemstack.func_77969_a(recipe.getInput())) {
                return recipe.getOutput();
            }
        }
        return null;
    }
    
    @Override
    public void addRecipe(final ItemStack stack, final FluidStack fluid) {
        if (getOutput(stack) != null) {
            return;
        }
        final Item item = stack.func_77973_b();
        FruitPressRecipeManager.recipes.put((Object)item, (Object)new FruitPressRecipe(stack, fluid));
    }
    
    @Override
    public boolean addRecipe(final IFruitPressRecipe recipe) {
        final Item item = recipe.getInput().func_77973_b();
        return FruitPressRecipeManager.recipes.put((Object)item, (Object)recipe);
    }
    
    @Override
    public boolean removeRecipe(final IFruitPressRecipe recipe) {
        final Item item = recipe.getInput().func_77973_b();
        return FruitPressRecipeManager.recipes.get((Object)item).remove(recipe);
    }
    
    @Override
    public Collection<IFruitPressRecipe> recipes() {
        return FruitPressRecipeManager.recipes.values();
    }
    
    static {
        recipes = (Multimap)ArrayListMultimap.create();
    }
}
