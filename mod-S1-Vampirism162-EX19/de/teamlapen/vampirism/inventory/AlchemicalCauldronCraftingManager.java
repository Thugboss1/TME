// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.inventory;

import de.teamlapen.lib.lib.util.ItemStackUtil;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import java.util.Iterator;
import com.google.common.collect.Maps;
import com.google.common.collect.Lists;
import java.util.Map;
import de.teamlapen.vampirism.api.items.IAlchemicalCauldronRecipe;
import java.util.List;
import de.teamlapen.vampirism.api.items.IAlchemicalCauldronCraftingManager;

public class AlchemicalCauldronCraftingManager implements IAlchemicalCauldronCraftingManager
{
    private static final String TAG = "ACCraftingManager";
    private static final AlchemicalCauldronCraftingManager ourInstance;
    private final List<IAlchemicalCauldronRecipe> recipes;
    private final Map<Object, Integer> liquidColors;
    
    public static AlchemicalCauldronCraftingManager getInstance() {
        return AlchemicalCauldronCraftingManager.ourInstance;
    }
    
    private AlchemicalCauldronCraftingManager() {
        this.recipes = Lists.newLinkedList();
        this.liquidColors = Maps.newHashMap();
    }
    
    @Override
    public void addRecipe(final IAlchemicalCauldronRecipe recipe) {
        for (final IAlchemicalCauldronRecipe r : this.recipes) {
            if (r.areSameIngredients(recipe)) {
                throw new IllegalArgumentException("ACCraftingManager: Duplicate recipe " + r + " and " + recipe);
            }
        }
        this.recipes.add(recipe);
    }
    
    @Override
    public IAlchemicalCauldronRecipe addRecipe(@Nonnull final Object output, @Nonnull Object liquid, @Nullable final Object ingredient) {
        if (liquid instanceof Item) {
            liquid = new ItemStack((Item)liquid);
        }
        else if (liquid instanceof Block) {
            liquid = new ItemStack((Block)liquid);
        }
        IAlchemicalCauldronRecipe recipe;
        if (liquid instanceof ItemStack && !((ItemStack)liquid).func_190926_b()) {
            recipe = new AlchemicalCauldronRecipe(this.getItemStackCopy(output), ((ItemStack)liquid).func_77946_l(), this.getItemStackCopy(ingredient));
        }
        else {
            if (!(liquid instanceof FluidStack)) {
                throw new IllegalArgumentException("ACCraftingManager: Liquid has to be either a ItemStack or a FluidStack");
            }
            recipe = new AlchemicalCauldronRecipe(this.getItemStackCopy(output), ((FluidStack)liquid).copy(), this.getItemStackCopy(ingredient));
        }
        this.addRecipe(recipe);
        return recipe;
    }
    
    @Override
    public IAlchemicalCauldronRecipe addRecipe(@Nonnull final Object output, @Nonnull final Object liquid, @Nullable final Object ingredient, final int ticks, final int exp, final int reqLevel, final ISkill... reqSkills) {
        final IAlchemicalCauldronRecipe recipe = this.addRecipe(output, liquid, ingredient);
        recipe.configure(ticks, (float)exp, reqLevel, reqSkills);
        return recipe;
    }
    
    @Nullable
    @Override
    public IAlchemicalCauldronRecipe findRecipe(@Nonnull final ItemStack liquid, @Nonnull final ItemStack ingredient) {
        assert !liquid.func_190926_b();
        for (final IAlchemicalCauldronRecipe r : this.recipes) {
            if ((r.isValidLiquidItem(liquid) || r.isValidFluidItem(liquid) != null) && ItemStackUtil.doesStackContain(ingredient, r.getIngredient())) {
                return r;
            }
        }
        return null;
    }
    
    @Nullable
    @Override
    public IAlchemicalCauldronRecipe findRecipe(final FluidStack liquid, @Nonnull final ItemStack ingredient) {
        for (final IAlchemicalCauldronRecipe r : this.recipes) {
            if (r.isValidFluidStack(liquid) != null && ItemStackUtil.doesStackContain(ingredient, r.getIngredient())) {
                return r;
            }
        }
        return null;
    }
    
    @Override
    public int getLiquidColor(@Nonnull final ItemStack stack) {
        if (!stack.func_190926_b()) {
            if (this.liquidColors.containsKey(stack)) {
                return this.liquidColors.get(stack);
            }
            if (this.liquidColors.containsKey(stack.func_77973_b())) {
                return this.liquidColors.get(stack.func_77973_b());
            }
        }
        return -1;
    }
    
    public List<IAlchemicalCauldronRecipe> getRecipes() {
        return this.recipes;
    }
    
    @Override
    public void registerLiquidColor(@Nonnull final ItemStack stack, final int color) {
        assert !stack.func_190926_b();
        this.liquidColors.put(stack, color);
    }
    
    @Override
    public void registerLiquidColor(final Item item, final int color) {
        this.liquidColors.put(item, color);
    }
    
    @Nonnull
    private ItemStack getItemStackCopy(@Nullable final Object o) {
        if (o == null) {
            return ItemStack.field_190927_a;
        }
        if (o instanceof ItemStack) {
            return ((ItemStack)o).func_77946_l();
        }
        if (o instanceof Item) {
            return new ItemStack((Item)o);
        }
        if (o instanceof Block) {
            return new ItemStack((Block)o);
        }
        throw new IllegalArgumentException("ACCraftingManager: Argument has to be one of the following: ItemStack, Item or Block");
    }
    
    static {
        ourInstance = new AlchemicalCauldronCraftingManager();
    }
}
