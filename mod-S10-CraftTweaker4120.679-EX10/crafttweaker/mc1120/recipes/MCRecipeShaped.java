// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.recipes;

import net.minecraftforge.common.ForgeHooks;
import crafttweaker.api.item.ItemStackUnknown;
import crafttweaker.api.player.IPlayer;
import java.util.Map;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.recipes.ICraftingInfo;
import crafttweaker.api.world.IWorld;
import crafttweaker.api.recipes.ICraftingInventory;
import crafttweaker.api.recipes.CraftingInfo;
import net.minecraft.inventory.IInventory;
import java.util.HashMap;
import stanhebben.zenscript.util.ArrayUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import java.util.Arrays;
import crafttweaker.api.recipes.IRecipeAction;
import crafttweaker.api.recipes.IRecipeFunction;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.item.IIngredient;
import stanhebben.zenscript.util.Pair;
import net.minecraftforge.common.crafting.IShapedRecipe;

public class MCRecipeShaped extends MCRecipeBase implements IShapedRecipe
{
    private static final Pair<Integer, Integer> offsetInvalid;
    private final IIngredient[][] ingredients;
    private final int width;
    private final int height;
    private final boolean isMirrored;
    
    public MCRecipeShaped(final IIngredient[][] ingredients, final IItemStack output, final IRecipeFunction recipeFunction, final IRecipeAction recipeAction, final boolean isMirrored, final boolean isHidden) {
        super(output, createIngredientList(ingredients), recipeFunction, recipeAction, isHidden);
        this.height = ingredients.length;
        this.isMirrored = isMirrored;
        int width = 0;
        for (final IIngredient[] ingredientLine : ingredients) {
            width = Math.max(width, ingredientLine.length);
        }
        this.ingredients = ingredients;
        for (int index = 0; index < this.ingredients.length; ++index) {
            if (this.ingredients[index].length < width) {
                this.ingredients[index] = Arrays.copyOf(this.ingredients[index], width);
            }
        }
        this.width = width;
    }
    
    private static NonNullList<Ingredient> createIngredientList(final IIngredient[][] ingredients) {
        final int height = ingredients.length;
        int width = 0;
        for (final IIngredient[] ingredientLine : ingredients) {
            width = Math.max(width, ingredientLine.length);
        }
        final NonNullList<Ingredient> ingredientList = (NonNullList<Ingredient>)NonNullList.func_191197_a(width * height, (Object)Ingredient.field_193370_a);
        for (int row = 0; row < ingredients.length; ++row) {
            for (int column = 0; column < ingredients[row].length; ++column) {
                if (ingredients[row][column] != null) {
                    ingredientList.set(row * width + column, (Object)CraftTweakerMC.getIngredient(ingredients[row][column]));
                }
            }
        }
        return ingredientList;
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World worldIn) {
        return this.calculateOffset(inv) != MCRecipeShaped.offsetInvalid;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        Pair<Integer, Integer> offsetPair = this.checkRecipe(this.ingredients, inv);
        if (offsetPair != MCRecipeShaped.offsetInvalid || !this.isMirrored) {
            return this.getCraftingResult(inv, offsetPair, this.ingredients);
        }
        IIngredient[][] ingredients = ArrayUtil.inverse(this.ingredients, this.height);
        offsetPair = this.checkRecipe(ingredients, inv);
        if (offsetPair != MCRecipeShaped.offsetInvalid) {
            return this.getCraftingResult(inv, offsetPair, ingredients);
        }
        for (int i = 0; i < ingredients.length; ++i) {
            ingredients[i] = ArrayUtil.inverse(this.ingredients[i], this.width);
        }
        offsetPair = this.checkRecipe(ingredients, inv);
        if (offsetPair != MCRecipeShaped.offsetInvalid) {
            return this.getCraftingResult(inv, offsetPair, ingredients);
        }
        ingredients = ArrayUtil.inverse(ingredients, this.height);
        offsetPair = this.checkRecipe(ingredients, inv);
        return this.getCraftingResult(inv, offsetPair, ingredients);
    }
    
    private ItemStack getCraftingResult(final InventoryCrafting inv, final Pair<Integer, Integer> offsetPair, final IIngredient[][] ingredients) {
        if (offsetPair == MCRecipeShaped.offsetInvalid) {
            return ItemStack.field_190927_a;
        }
        final int rowOffset = offsetPair.getKey();
        final int columnOffset = offsetPair.getValue();
        if (this.recipeFunction != null) {
            final Map<String, IItemStack> marks = new HashMap<String, IItemStack>();
            for (int row = 0; row < ingredients.length; ++row) {
                for (int column = 0; column < ingredients[row].length; ++column) {
                    final IIngredient ingredient = ingredients[row][column];
                    if (ingredient != null && ingredient.getMark() != null) {
                        marks.put(ingredient.getMark(), CraftTweakerMC.getIItemStack(inv.func_70463_b(column + columnOffset, row + rowOffset)));
                    }
                }
            }
            IItemStack out = null;
            try {
                out = this.recipeFunction.process(this.output, marks, new CraftingInfo(MCCraftingInventorySquared.get((IInventory)inv), null));
            }
            catch (final Exception exception) {
                CraftTweakerAPI.logError("Could not execute RecipeFunction: ", exception);
            }
            return CraftTweakerMC.getItemStack(out);
        }
        return CraftTweakerMC.getItemStack(this.output);
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return this.width <= width && this.height <= height;
    }
    
    @Override
    public ItemStack func_77571_b() {
        return CraftTweakerMC.getItemStack(this.output);
    }
    
    @Override
    public void applyTransformers(final InventoryCrafting inventory, final IPlayer byPlayer) {
        Pair<Integer, Integer> offsetPair = this.checkRecipe(this.ingredients, inventory);
        if (offsetPair != MCRecipeShaped.offsetInvalid || !this.isMirrored) {
            this.applyTransformers(inventory, byPlayer, offsetPair, this.ingredients);
            return;
        }
        IIngredient[][] ingredients = ArrayUtil.inverse(this.ingredients, this.height);
        offsetPair = this.checkRecipe(ingredients, inventory);
        if (offsetPair != MCRecipeShaped.offsetInvalid) {
            this.applyTransformers(inventory, byPlayer, offsetPair, ingredients);
            return;
        }
        for (int i = 0; i < ingredients.length; ++i) {
            ingredients[i] = ArrayUtil.inverse(this.ingredients[i], this.width);
        }
        offsetPair = this.checkRecipe(ingredients, inventory);
        if (offsetPair != MCRecipeShaped.offsetInvalid) {
            this.applyTransformers(inventory, byPlayer, offsetPair, ingredients);
            return;
        }
        ingredients = ArrayUtil.inverse(ingredients, this.height);
        offsetPair = this.checkRecipe(ingredients, inventory);
        this.applyTransformers(inventory, byPlayer, offsetPair, ingredients);
    }
    
    private void applyTransformers(final InventoryCrafting inventory, final IPlayer byPlayer, final Pair<Integer, Integer> offsetPair, final IIngredient[][] ingredients) {
        if (offsetPair == MCRecipeShaped.offsetInvalid) {
            return;
        }
        final int rowOffset = offsetPair.getKey();
        final int columnOffset = offsetPair.getValue();
        for (int column = 0; column < this.height; ++column) {
            for (int row = 0; row < this.width; ++row) {
                final ItemStack itemStack = inventory.func_70301_a(column + columnOffset + (row + rowOffset) * inventory.func_174922_i());
                if (ingredients.length > row && ingredients[row].length > column) {
                    final IIngredient ingredient = ingredients[row][column];
                    if (ingredient != null && ingredient.hasTransformers()) {
                        IItemStack out = null;
                        try {
                            out = ingredient.applyTransform(CraftTweakerMC.getIItemStack(itemStack), byPlayer);
                        }
                        catch (final Exception exception) {
                            CraftTweakerAPI.logError("Could not execute RecipeTransformer on : " + ingredient.toCommandString(), exception);
                        }
                        inventory.func_70299_a(column + columnOffset + (row + rowOffset) * inventory.func_174922_i(), CraftTweakerMC.getItemStack(out));
                    }
                }
            }
        }
    }
    
    @Override
    public MCRecipeShaped update() {
        this.ingredientList = createIngredientList(this.ingredients);
        return this;
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        Pair<Integer, Integer> offsetPair = this.checkRecipe(this.ingredients, inv);
        if (offsetPair != MCRecipeShaped.offsetInvalid || !this.isMirrored) {
            return this.getRemainingItems(inv, offsetPair, this.ingredients);
        }
        IIngredient[][] ingredients = ArrayUtil.inverse(this.ingredients, this.height);
        offsetPair = this.checkRecipe(ingredients, inv);
        if (offsetPair != MCRecipeShaped.offsetInvalid) {
            return this.getRemainingItems(inv, offsetPair, ingredients);
        }
        for (int i = 0; i < ingredients.length; ++i) {
            ingredients[i] = ArrayUtil.inverse(this.ingredients[i], this.width);
        }
        offsetPair = this.checkRecipe(ingredients, inv);
        if (offsetPair != MCRecipeShaped.offsetInvalid) {
            return this.getRemainingItems(inv, offsetPair, ingredients);
        }
        ingredients = ArrayUtil.inverse(ingredients, this.height);
        offsetPair = this.checkRecipe(ingredients, inv);
        return this.getRemainingItems(inv, offsetPair, ingredients);
    }
    
    private NonNullList<ItemStack> getRemainingItems(final InventoryCrafting inv, final Pair<Integer, Integer> offsetPair, final IIngredient[][] ingredients) {
        final NonNullList<ItemStack> out = (NonNullList<ItemStack>)NonNullList.func_191197_a(inv.func_70302_i_(), (Object)ItemStack.field_190927_a);
        if (offsetPair == MCRecipeShaped.offsetInvalid) {
            return out;
        }
        final int rowOffset = offsetPair.getKey();
        final int columnOffset = offsetPair.getValue();
        for (int column = 0; column < this.width; ++column) {
            for (int row = 0; row < this.height; ++row) {
                final ItemStack itemStack = inv.func_70301_a(column + columnOffset + (row + rowOffset) * inv.func_174922_i());
                if (ingredients.length > row && ingredients[row].length > column) {
                    final IIngredient ingredient = ingredients[row][column];
                    boolean needsContainerItem = true;
                    if (ingredient != null) {
                        if (ingredient.hasNewTransformers()) {
                            IItemStack remainingItem = null;
                            try {
                                remainingItem = ingredient.applyNewTransform(CraftTweakerMC.getIItemStack(itemStack));
                            }
                            catch (final Exception exception) {
                                CraftTweakerAPI.logError("Could not execute NewRecipeTransformer on " + ingredient.toCommandString() + ":", exception);
                            }
                            if (remainingItem != ItemStackUnknown.INSTANCE) {
                                out.set(column + columnOffset + (row + rowOffset) * inv.func_174922_i(), (Object)CraftTweakerMC.getItemStack(remainingItem));
                                needsContainerItem = false;
                            }
                        }
                        if (ingredient.hasTransformers()) {
                            itemStack.func_190920_e(itemStack.func_190916_E() + 1);
                            needsContainerItem = false;
                        }
                        if (needsContainerItem) {
                            out.set(column + columnOffset + (row + rowOffset) * inv.func_174922_i(), (Object)ForgeHooks.getContainerItem(itemStack));
                        }
                    }
                }
            }
        }
        return out;
    }
    
    public IIngredient[][] getIIngredients() {
        return this.ingredients;
    }
    
    private Pair<Integer, Integer> calculateOffset(final InventoryCrafting inv) {
        Pair<Integer, Integer> offset = this.checkRecipe(this.ingredients, inv);
        if (offset != MCRecipeShaped.offsetInvalid || !this.isMirrored) {
            return offset;
        }
        offset = this.checkRecipe(ArrayUtil.inverse(this.ingredients, this.height), inv);
        if (offset != MCRecipeShaped.offsetInvalid) {
            return offset;
        }
        final IIngredient[][] ingredients = new IIngredient[this.ingredients.length][];
        for (int i = 0; i < ingredients.length; ++i) {
            ingredients[i] = ArrayUtil.inverse(this.ingredients[i], this.width);
        }
        offset = this.checkRecipe(ingredients, inv);
        if (offset != MCRecipeShaped.offsetInvalid) {
            return offset;
        }
        return this.checkRecipe(ArrayUtil.inverse(ingredients, this.height), inv);
    }
    
    private Pair<Integer, Integer> checkRecipe(final IIngredient[][] ingredients, final InventoryCrafting inv) {
        final boolean[] visited = new boolean[inv.func_70302_i_()];
        for (int rowOffset = 0; rowOffset <= inv.func_174923_h() - this.height; ++rowOffset) {
            int columnOffset = 0;
        Label_0027:
            while (columnOffset <= inv.func_174922_i() - this.width) {
                for (int row = 0; row < ingredients.length; ++row) {
                    for (int column = 0; column < ingredients[row].length; ++column) {
                        final ItemStack itemStack = inv.func_70463_b(column + columnOffset, row + rowOffset);
                        if (ingredients[row][column] == null) {
                            if (!itemStack.func_190926_b()) {
                                return MCRecipeShaped.offsetInvalid;
                            }
                        }
                        else {
                            if (itemStack.func_190926_b() || !ingredients[row][column].matches(CraftTweakerMC.getIItemStackForMatching(itemStack))) {
                                ++columnOffset;
                                continue Label_0027;
                            }
                            visited[column + columnOffset + (row + rowOffset) * inv.func_174922_i()] = true;
                        }
                    }
                }
                for (int slot = 0; slot < visited.length; ++slot) {
                    if (!visited[slot]) {
                        if (!inv.func_70301_a(slot).func_190926_b()) {
                            return MCRecipeShaped.offsetInvalid;
                        }
                    }
                }
                for (int slot = 0; slot < inv.func_70302_i_(); ++slot) {
                    final int row2 = slot / inv.func_174922_i() - rowOffset;
                    final int column2 = slot % inv.func_174922_i() - columnOffset;
                    if ((row2 < 0 || column2 < 0) && !inv.func_70301_a(slot).func_190926_b()) {
                        return MCRecipeShaped.offsetInvalid;
                    }
                }
                return new Pair<Integer, Integer>(rowOffset, columnOffset);
            }
        }
        return MCRecipeShaped.offsetInvalid;
    }
    
    public String toCommandString() {
        final StringBuilder commandString = new StringBuilder("recipes.add");
        commandString.append(this.hidden ? "Hidden" : "");
        commandString.append("Shaped(\"");
        commandString.append(this.getName()).append("\", ");
        commandString.append(this.output.toString()).append(", [");
        if (this.height > 0 && this.width > 0) {
            for (int row = 0; row < this.height; ++row) {
                commandString.append("[");
                for (int column = 0; column < this.width; ++column) {
                    final IIngredient ingredient = this.ingredients[row][column];
                    commandString.append((ingredient == null) ? "null" : ingredient.toCommandString()).append(", ");
                }
                commandString.deleteCharAt(commandString.length() - 1);
                commandString.deleteCharAt(commandString.length() - 1);
                commandString.append("], ");
            }
            commandString.deleteCharAt(commandString.length() - 1);
            commandString.deleteCharAt(commandString.length() - 1);
        }
        return commandString.append("]);").toString();
    }
    
    public boolean hasTransformers() {
        for (final IIngredient[] array : this.ingredients) {
            final IIngredient[] row = array;
            for (final IIngredient ingredient : array) {
                if (ingredient != null && ingredient.hasTransformers()) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public IIngredient[] getIngredients1D() {
        final IIngredient[] out = new IIngredient[this.ingredientList.size()];
        int index = 0;
        for (final IIngredient[] array : this.ingredients) {
            final IIngredient[] row = array;
            for (final IIngredient ingredient : array) {
                out[index++] = ingredient;
            }
        }
        return out;
    }
    
    public IIngredient[][] getIngredients2D() {
        return this.ingredients;
    }
    
    public boolean isShaped() {
        return true;
    }
    
    public int getRecipeWidth() {
        return this.width;
    }
    
    public int getRecipeHeight() {
        return this.height;
    }
    
    static {
        offsetInvalid = new Pair<Integer, Integer>(-1, -1);
    }
}
