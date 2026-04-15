// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.api.fusioncrafting;

import java.util.Iterator;
import com.brandon3055.draconicevolution.api.OreDictHelper;
import java.util.ArrayList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import com.brandon3055.draconicevolution.lib.WTFException;
import com.brandon3055.draconicevolution.utils.LogHelper;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.item.ItemStack;

public class SimpleFusionRecipe implements IFusionRecipe
{
    protected ItemStack result;
    protected ItemStack catalyst;
    protected List<Object> ingredients;
    protected long energyCost;
    protected int craftingTier;
    
    public SimpleFusionRecipe(final ItemStack result, final ItemStack catalyst, final long energyCost, final int craftingTier, final Object... ingredients) {
        this.result = result;
        this.catalyst = catalyst;
        Collections.addAll(this.ingredients = new LinkedList<Object>(), ingredients);
        this.energyCost = energyCost;
        this.craftingTier = craftingTier;
        final long maxCost = Long.MAX_VALUE / ingredients.length;
        if (energyCost > maxCost) {
            String r = "Result: " + result + "\nCatalyst: " + catalyst + "\nTier: " + craftingTier + "\nEnergy: (per ingredient) " + energyCost + ", (total) " + BigInteger.valueOf(energyCost).multiply(BigInteger.valueOf(ingredients.length));
            for (final Object i : ingredients) {
                r = r + "\n" + i;
            }
            LogHelper.error((Object)("An error occurred while registering the following recipe. \n" + r));
            throw new WTFException("Invalid Recipe: The combined energy cost of your recipe exceeds Long.MAX_VALUE (9223372036854775807) WTF are you doing?");
        }
    }
    
    @Deprecated
    public SimpleFusionRecipe(final ItemStack result, final ItemStack catalyst, final int energyCost, final int craftingTier, final Object... ingredients) {
        this(result, catalyst, (long)energyCost, craftingTier, ingredients);
    }
    
    @Override
    public ItemStack getRecipeOutput(@Nullable final ItemStack catalyst) {
        return this.result;
    }
    
    @Override
    public boolean isRecipeCatalyst(final ItemStack catalyst) {
        return catalyst != null && this.catalyst.func_77969_a(catalyst);
    }
    
    @Override
    public ItemStack getRecipeCatalyst() {
        return this.catalyst;
    }
    
    @Override
    public int getRecipeTier() {
        return this.craftingTier;
    }
    
    @Override
    public List<Object> getRecipeIngredients() {
        return this.ingredients;
    }
    
    @Override
    public boolean matches(final IFusionCraftingInventory inventory, final World world, final BlockPos pos) {
        final List<ICraftingInjector> pedestals = new ArrayList<ICraftingInjector>();
        pedestals.addAll(inventory.getInjectors());
        if (inventory.getStackInCore(0).func_190926_b() || !inventory.getStackInCore(0).func_77969_a(this.catalyst) || inventory.getStackInCore(0).func_190916_E() < this.catalyst.func_190916_E()) {
            return false;
        }
        if (this.catalyst.func_77942_o() && !ItemStack.func_77970_a(this.catalyst, inventory.getStackInCore(0))) {
            return false;
        }
        for (final Object ingredient : this.ingredients) {
            boolean foundIngredient = false;
            for (final ICraftingInjector pedestal : pedestals) {
                if (!pedestal.getStackInPedestal().func_190926_b() && OreDictHelper.areStacksEqual(ingredient, pedestal.getStackInPedestal())) {
                    final ItemStack i = OreDictHelper.resolveObject(ingredient);
                    if (i.func_77942_o() && !ItemStack.func_77970_a(i, pedestal.getStackInPedestal())) {
                        continue;
                    }
                    foundIngredient = true;
                    pedestals.remove(pedestal);
                    break;
                }
            }
            if (!foundIngredient) {
                return false;
            }
        }
        for (final ICraftingInjector pedestal2 : pedestals) {
            if (!pedestal2.getStackInPedestal().func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public void craft(final IFusionCraftingInventory inventory, final World world, final BlockPos pos) {
        if (!this.matches(inventory, world, pos)) {
            return;
        }
        final List<ICraftingInjector> pedestals = new ArrayList<ICraftingInjector>();
        pedestals.addAll(inventory.getInjectors());
        for (final Object ingredient : this.ingredients) {
            for (final ICraftingInjector pedestal : pedestals) {
                if (!pedestal.getStackInPedestal().func_190926_b() && OreDictHelper.areStacksEqual(ingredient, pedestal.getStackInPedestal()) && pedestal.getPedestalTier() >= this.craftingTier) {
                    ItemStack stack = pedestal.getStackInPedestal();
                    if (stack.func_77973_b().hasContainerItem(stack)) {
                        stack = stack.func_77973_b().getContainerItem(stack);
                    }
                    else {
                        stack.func_190918_g(1);
                        if (stack.func_190916_E() <= 0) {
                            stack = ItemStack.field_190927_a;
                        }
                    }
                    pedestal.setStackInPedestal(stack);
                    pedestals.remove(pedestal);
                    break;
                }
            }
        }
        ItemStack catalyst = inventory.getStackInCore(0);
        final ItemStack result = this.getRecipeOutput(catalyst);
        catalyst.func_190918_g(this.catalyst.func_190916_E());
        if (catalyst.func_190916_E() <= 0) {
            catalyst = ItemStack.field_190927_a;
        }
        inventory.setStackInCore(0, catalyst);
        inventory.setStackInCore(1, result.func_77946_l());
    }
    
    @Override
    public long getIngredientEnergyCost() {
        return this.energyCost;
    }
    
    @Override
    public void onCraftingTick(final IFusionCraftingInventory inventory, final World world, final BlockPos pos) {
    }
    
    @Override
    public String canCraft(final IFusionCraftingInventory inventory, final World world, final BlockPos pos) {
        if (!inventory.getStackInCore(1).func_190926_b()) {
            return "outputObstructed";
        }
        final List<ICraftingInjector> pedestals = new ArrayList<ICraftingInjector>();
        pedestals.addAll(inventory.getInjectors());
        for (final ICraftingInjector pedestal : pedestals) {
            if (!pedestal.getStackInPedestal().func_190926_b() && pedestal.getPedestalTier() < this.craftingTier) {
                return "tierLow";
            }
        }
        return "true";
    }
    
    @Override
    public String toString() {
        return String.format("SimpleFusionRecipe: {Result: %s, Catalyst: %s}", this.result, this.catalyst);
    }
}
