// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.tool;

import javax.annotation.Nullable;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.ShapelessRecipes;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.item.crafting.ShapedRecipes;
import net.minecraft.init.Items;
import net.minecraftforge.common.crafting.IShapedRecipe;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.ForgeHooks;
import blusunrize.immersiveengineering.common.util.FakePlayerUtil;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.util.NonNullList;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import net.minecraftforge.fluids.FluidUtil;
import java.util.Iterator;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import java.util.function.Function;
import java.util.List;
import net.minecraft.item.crafting.IRecipe;
import java.util.HashMap;

public class AssemblerHandler
{
    private static final HashMap<Class<? extends IRecipe>, IRecipeAdapter> registry;
    private static final List<Function<Object, RecipeQuery>> specialQueryConverters;
    public static final IRecipeAdapter<IRecipe> defaultAdapter;
    
    public static void registerRecipeAdapter(final Class<? extends IRecipe> recipeClass, final IRecipeAdapter adapter) {
        AssemblerHandler.registry.put(recipeClass, adapter);
    }
    
    @Nonnull
    public static IRecipeAdapter findAdapterForClass(final Class<? extends IRecipe> recipeClass) {
        IRecipeAdapter adapter = AssemblerHandler.registry.get(recipeClass);
        final boolean isSuperIRecipe = IRecipe.class.isAssignableFrom(recipeClass.getSuperclass());
        if (adapter == null) {
            if (recipeClass != IRecipe.class && isSuperIRecipe) {
                adapter = findAdapterForClass((Class<? extends IRecipe>)recipeClass.getSuperclass());
            }
            else {
                adapter = AssemblerHandler.defaultAdapter;
            }
            AssemblerHandler.registry.put(recipeClass, adapter);
        }
        return adapter;
    }
    
    @Nonnull
    public static IRecipeAdapter findAdapter(final IRecipe recipe) {
        return findAdapterForClass(recipe.getClass());
    }
    
    public static void registerSpecialQueryConverters(final Function<Object, RecipeQuery> func) {
        AssemblerHandler.specialQueryConverters.add(func);
    }
    
    public static RecipeQuery createQuery(final Object o) {
        if (o == null) {
            return null;
        }
        for (final Function<Object, RecipeQuery> func : AssemblerHandler.specialQueryConverters) {
            final RecipeQuery q = func.apply(o);
            if (q != null) {
                return q;
            }
        }
        if (o instanceof ItemStack) {
            return createQueryFromItemStack((ItemStack)o);
        }
        if (o instanceof Ingredient) {
            final ItemStack[] stacks = ((Ingredient)o).func_193365_a();
            if (stacks.length <= 0) {
                return null;
            }
            if (stacks.length == 1) {
                return createQueryFromItemStack(stacks[0]);
            }
            return new RecipeQuery(stacks, 1);
        }
        else {
            if (o instanceof IngredientStack) {
                return new RecipeQuery(o, ((IngredientStack)o).inputSize);
            }
            return new RecipeQuery(o, 1);
        }
    }
    
    public static RecipeQuery createQueryFromItemStack(final ItemStack stack) {
        if (FluidUtil.getFluidContained(stack) != null) {
            return new RecipeQuery(FluidUtil.getFluidContained(stack), stack.func_190916_E());
        }
        return new RecipeQuery(stack, stack.func_190916_E());
    }
    
    static {
        registry = new LinkedHashMap<Class<? extends IRecipe>, IRecipeAdapter>();
        specialQueryConverters = new ArrayList<Function<Object, RecipeQuery>>();
        registerRecipeAdapter(IRecipe.class, defaultAdapter = new IRecipeAdapter<IRecipe>() {
            @Override
            public RecipeQuery[] getQueriedInputs(final IRecipe recipe, final NonNullList<ItemStack> input) {
                final NonNullList<Ingredient> ingred = (NonNullList<Ingredient>)recipe.func_192400_c();
                final InventoryCrafting verificationInv = Utils.InventoryCraftingFalse.createFilledCraftingInventory(3, 3, input);
                ForgeHooks.setCraftingPlayer((EntityPlayer)FakePlayerUtil.getAnyFakePlayer());
                boolean matches;
                if (recipe instanceof IShapedRecipe) {
                    final IShapedRecipe shapedInput = (IShapedRecipe)recipe;
                    final ShapedRecipes verify = new ShapedRecipes("temp", shapedInput.getRecipeWidth(), shapedInput.getRecipeHeight(), (NonNullList)ingred, new ItemStack(Items.field_151016_H));
                    matches = verify.func_77569_a(verificationInv, (World)null);
                }
                else {
                    final ShapelessRecipes verify2 = new ShapelessRecipes("temp", new ItemStack(Blocks.field_150346_d), (NonNullList)ingred);
                    matches = verify2.func_77569_a(verificationInv, (World)null);
                }
                ForgeHooks.setCraftingPlayer((EntityPlayer)null);
                if (!matches) {
                    return null;
                }
                final RecipeQuery[] query = new RecipeQuery[ingred.size()];
                for (int i = 0; i < query.length; ++i) {
                    query[i] = AssemblerHandler.createQuery(ingred.get(i));
                }
                return query;
            }
        });
    }
    
    public interface IRecipeAdapter<R extends IRecipe>
    {
        @Nullable
        default RecipeQuery[] getQueriedInputs(final R recipe) {
            return this.getQueriedInputs(recipe, (NonNullList<ItemStack>)NonNullList.func_191196_a());
        }
        
        @Nullable
        default RecipeQuery[] getQueriedInputs(final R recipe, final NonNullList<ItemStack> input) {
            return this.getQueriedInputs(recipe);
        }
    }
    
    public static class RecipeQuery
    {
        public Object query;
        public int querySize;
        
        public RecipeQuery(final Object query, final int querySize) {
            this.query = query;
            this.querySize = querySize;
        }
    }
}
