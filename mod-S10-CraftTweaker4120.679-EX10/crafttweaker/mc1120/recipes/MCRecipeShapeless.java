// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.recipes;

import crafttweaker.api.player.IPlayer;
import net.minecraftforge.common.ForgeHooks;
import crafttweaker.api.item.ItemStackUnknown;
import java.util.Map;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.recipes.ICraftingInfo;
import crafttweaker.api.world.IWorld;
import crafttweaker.api.recipes.ICraftingInventory;
import crafttweaker.api.recipes.CraftingInfo;
import net.minecraft.inventory.IInventory;
import java.util.HashMap;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import crafttweaker.api.recipes.IRecipeAction;
import crafttweaker.api.recipes.IRecipeFunction;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.item.IIngredient;

public class MCRecipeShapeless extends MCRecipeBase
{
    private final IIngredient[] ingredients;
    
    public MCRecipeShapeless(final IIngredient[] ingredients, final IItemStack output, final IRecipeFunction recipeFunction, final IRecipeAction recipeAction, final boolean isHidden) {
        super(output, createIngredientList(ingredients), recipeFunction, recipeAction, isHidden);
        this.ingredients = ingredients;
    }
    
    private static NonNullList<Ingredient> createIngredientList(final IIngredient[] ingredients) {
        final NonNullList<Ingredient> ingredientList = (NonNullList<Ingredient>)NonNullList.func_191197_a(ingredients.length, (Object)Ingredient.field_193370_a);
        for (int index = 0; index < ingredients.length; ++index) {
            final IIngredient ingredient = ingredients[index];
            if (ingredient != null) {
                ingredientList.set(index, (Object)CraftTweakerMC.getIngredient(ingredients[index]));
            }
        }
        return ingredientList;
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World worldIn) {
        final boolean[] visited = new boolean[inv.func_70302_i_()];
        boolean matches = true;
        int ingredientIndex = 0;
    Label_0013:
        while (ingredientIndex < this.ingredients.length) {
            final IIngredient ingredient = this.ingredients[ingredientIndex];
            while (true) {
                for (int slot = 0; slot < inv.func_70302_i_(); ++slot) {
                    final ItemStack stackInSlot = inv.func_70301_a(slot);
                    if (!visited[slot]) {
                        if (!stackInSlot.func_190926_b()) {
                            if (ingredient.matches(CraftTweakerMC.getIItemStackForMatching(stackInSlot))) {
                                visited[slot] = true;
                                ++ingredientIndex;
                                continue Label_0013;
                            }
                        }
                    }
                }
                matches = false;
                continue;
            }
        }
        for (int slot2 = 0; slot2 < visited.length; ++slot2) {
            if (!visited[slot2]) {
                if (!inv.func_70301_a(slot2).func_190926_b()) {
                    return false;
                }
            }
        }
        return matches;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        if (this.recipeFunction == null) {
            return this.outputStack.func_77946_l();
        }
        final Map<String, IItemStack> marks = new HashMap<String, IItemStack>();
        final boolean[] visited = new boolean[inv.func_70302_i_()];
        for (int ingredientIndex = 0; ingredientIndex < this.ingredients.length; ++ingredientIndex) {
            final IIngredient ingredient = this.ingredients[ingredientIndex];
            if (ingredient != null) {
                if (ingredient.getMark() != null) {
                    for (int slot = 0; slot < inv.func_70302_i_(); ++slot) {
                        final ItemStack stackInSlot = inv.func_70301_a(slot);
                        if (!stackInSlot.func_190926_b() && !visited[slot]) {
                            final IItemStack stack = CraftTweakerMC.getIItemStack(stackInSlot);
                            if (ingredient.matches(stack)) {
                                marks.put(ingredient.getMark(), stack);
                                visited[slot] = true;
                                break;
                            }
                        }
                    }
                }
            }
        }
        IItemStack out = null;
        try {
            out = this.recipeFunction.process(this.output, marks, new CraftingInfo(new MCCraftingInventorySquared((IInventory)inv), null));
        }
        catch (final Exception exception) {
            CraftTweakerAPI.logError("Could not execute RecipeFunction: ", exception);
        }
        return CraftTweakerMC.getItemStack(out);
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width * height >= this.ingredients.length;
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        final NonNullList<ItemStack> out = (NonNullList<ItemStack>)NonNullList.func_191197_a(inv.func_70302_i_(), (Object)ItemStack.field_190927_a);
        final boolean[] visited = new boolean[inv.func_70302_i_()];
        for (int ingredientIndex = 0; ingredientIndex < this.ingredients.length; ++ingredientIndex) {
            for (int slot = 0; slot < inv.func_70302_i_(); ++slot) {
                final ItemStack stackInSlot = inv.func_70301_a(slot);
                if (!stackInSlot.func_190926_b() && !visited[slot]) {
                    final IItemStack stack = CraftTweakerMC.getIItemStack(stackInSlot);
                    final IIngredient ingredient = this.ingredients[ingredientIndex];
                    if (ingredient.matches(stack)) {
                        boolean needsContainerItem = true;
                        if (ingredient.hasNewTransformers()) {
                            IItemStack remainingItem = null;
                            try {
                                remainingItem = ingredient.applyNewTransform(stack);
                            }
                            catch (final Exception exception) {
                                CraftTweakerAPI.logError("Could not execute NewRecipeTransformer on " + ingredient.toCommandString() + ":", exception);
                            }
                            if (remainingItem != ItemStackUnknown.INSTANCE) {
                                out.set(slot, (Object)CraftTweakerMC.getItemStack(remainingItem));
                                needsContainerItem = false;
                            }
                        }
                        if (ingredient.hasTransformers()) {
                            stackInSlot.func_190920_e(stackInSlot.func_190916_E() + 1);
                            needsContainerItem = false;
                        }
                        if (needsContainerItem) {
                            out.set(slot, (Object)ForgeHooks.getContainerItem(stackInSlot));
                        }
                        visited[slot] = true;
                        break;
                    }
                }
            }
        }
        return out;
    }
    
    public String toCommandString() {
        final StringBuilder commandString = new StringBuilder("recipes.add");
        commandString.append(this.hidden ? "Hidden" : "");
        commandString.append("Shapeless(\"");
        commandString.append(this.getName()).append("\", ");
        commandString.append(this.output.toString()).append(", [");
        if (this.ingredients.length > 0) {
            for (final IIngredient ingredient : this.ingredients) {
                commandString.append(ingredient.toCommandString()).append(", ");
            }
            commandString.deleteCharAt(commandString.length() - 1);
            commandString.deleteCharAt(commandString.length() - 1);
        }
        commandString.append("]);");
        return commandString.toString();
    }
    
    public boolean hasTransformers() {
        for (final IIngredient ingredient : this.ingredients) {
            if (ingredient != null && ingredient.hasTransformers()) {
                return true;
            }
        }
        return false;
    }
    
    public IIngredient[] getIngredients1D() {
        return this.ingredients;
    }
    
    public IIngredient[][] getIngredients2D() {
        return new IIngredient[][] { this.ingredients };
    }
    
    public boolean isShaped() {
        return false;
    }
    
    @Override
    public void applyTransformers(final InventoryCrafting inventory, final IPlayer byPlayer) {
        final boolean[] visited = new boolean[inventory.func_70302_i_()];
        for (int ingredientIndex = 0; ingredientIndex < this.ingredients.length; ++ingredientIndex) {
            final IIngredient ingredient = this.ingredients[ingredientIndex];
            for (int slot = 0; slot < inventory.func_70302_i_(); ++slot) {
                final ItemStack stackInSlot = inventory.func_70301_a(slot);
                if (!stackInSlot.func_190926_b() && !visited[slot]) {
                    final IItemStack stack = CraftTweakerMC.getIItemStack(stackInSlot);
                    if (ingredient.matches(stack)) {
                        IItemStack out = null;
                        try {
                            out = ingredient.applyTransform(stack, byPlayer);
                        }
                        catch (final Exception exception) {
                            CraftTweakerAPI.logError("Could not execute RecipeTransformer on " + ingredient.toCommandString() + ":", exception);
                        }
                        inventory.func_70299_a(slot, CraftTweakerMC.getItemStack(out));
                        visited[slot] = true;
                        break;
                    }
                }
            }
        }
    }
    
    @Override
    public MCRecipeShapeless update() {
        this.ingredientList = createIngredientList(this.ingredients);
        return this;
    }
}
