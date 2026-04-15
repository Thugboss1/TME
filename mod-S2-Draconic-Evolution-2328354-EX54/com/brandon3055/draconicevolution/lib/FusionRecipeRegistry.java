// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.lib;

import com.brandon3055.draconicevolution.utils.LogHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.brandon3055.draconicevolution.api.fusioncrafting.IFusionCraftingInventory;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import java.util.ArrayList;
import com.brandon3055.draconicevolution.api.fusioncrafting.IFusionRecipe;
import java.util.List;
import com.brandon3055.draconicevolution.api.fusioncrafting.FusionRegistry;

public class FusionRecipeRegistry implements FusionRegistry
{
    private final List<IFusionRecipe> REGISTRY;
    
    public FusionRecipeRegistry() {
        this.REGISTRY = new ArrayList<IFusionRecipe>();
    }
    
    @Override
    public void add(final IFusionRecipe recipe) {
        this.REGISTRY.add(recipe);
    }
    
    @Override
    public void remove(final IFusionRecipe recipe) {
        if (this.REGISTRY.contains(recipe)) {
            this.REGISTRY.remove(recipe);
        }
    }
    
    @Override
    public List<IFusionRecipe> getRecipes() {
        return new ArrayList<IFusionRecipe>(this.REGISTRY);
    }
    
    public IFusionRecipe findRecipeForCatalyst(final ItemStack catalyst) {
        if (catalyst.func_190926_b()) {
            return null;
        }
        for (final IFusionRecipe recipe : this.REGISTRY) {
            if (recipe.isRecipeCatalyst(catalyst)) {
                return recipe;
            }
        }
        return null;
    }
    
    public IFusionRecipe findRecipe(final IFusionCraftingInventory inventory, final World world, final BlockPos corePos) {
        if (inventory == null || inventory.getStackInCore(0).func_190926_b()) {
            return null;
        }
        for (final IFusionRecipe recipe : this.REGISTRY) {
            if (this.REGISTRY.indexOf(recipe) == 74) {
                LogHelper.dev((Object)"Here!");
            }
            if (recipe.matches(inventory, world, corePos)) {
                return recipe;
            }
        }
        return null;
    }
}
