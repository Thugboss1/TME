// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.betterwithmods.base.blockrecipes;

import betterwithmods.common.BWRegistry;
import com.blamejared.mtlib.utils.BaseAction;
import crafttweaker.IAction;
import com.blamejared.ModTweaker;
import java.util.List;
import crafttweaker.api.item.IIngredient;
import net.minecraft.block.Block;
import com.blamejared.mtlib.helpers.LogHelper;
import crafttweaker.api.minecraft.CraftTweakerMC;
import com.blamejared.mtlib.helpers.InputHelper;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenMethod;
import net.minecraft.init.Blocks;
import betterwithmods.common.registry.block.managers.CraftingManagerBlock;
import java.util.function.Supplier;
import net.minecraft.block.state.IBlockState;
import betterwithmods.common.registry.block.recipe.TurntableRecipe;

public class TurntableBuilder extends BlockRecipeBuilder<TurntableRecipe>
{
    private int rotations;
    private IBlockState productState;
    
    public TurntableBuilder(final Supplier<CraftingManagerBlock<TurntableRecipe>> registry, final String name) {
        super(registry, name);
        this.rotations = 8;
        this.productState = Blocks.field_150350_a.func_176223_P();
    }
    
    @ZenMethod
    public TurntableBuilder setRotations(final int rotations) {
        this.rotations = rotations;
        return this;
    }
    
    @ZenMethod
    public TurntableBuilder setProductState(final IItemStack productState) {
        if (InputHelper.isABlock(productState)) {
            final Block block = CraftTweakerMC.getBlock(productState);
            this.productState = block.func_176203_a(productState.getMetadata());
        }
        else {
            LogHelper.logError(String.format("%s Product State must create a valid BlockState", productState.getDisplayName()), (Throwable)new IllegalArgumentException(String.format("%s Product State must create a valid BlockState", productState.getDisplayName())));
        }
        return this;
    }
    
    @ZenMethod
    public TurntableBuilder buildRecipe(final IIngredient input, final IItemStack[] outputs) {
        this._buildRecipe(input, outputs);
        return this;
    }
    
    @Override
    public void build() {
        this.addRecipe(new TurntableRecipe(this.input, (List)this.outputs, this.productState, this.rotations));
    }
    
    public void removeRecipe(final IBlockState productState) {
        ModTweaker.LATE_REMOVALS.add((IAction)new TurntableRemoveProduct(this.name, productState));
    }
    
    public class TurntableRemoveProduct extends BaseAction
    {
        private final IBlockState productState;
        
        private TurntableRemoveProduct(final String name, final IBlockState productState) {
            super(name);
            this.productState = productState;
        }
        
        public void apply() {
            if (!BWRegistry.TURNTABLE.remove(this.productState)) {
                LogHelper.logWarning(String.format("No recipes were removed for input %s", this.getRecipeInfo(this.productState)));
            }
            else {
                LogHelper.logInfo(String.format("Succesfully removed all recipes with %s as input", this.getRecipeInfo(this.productState)));
            }
        }
        
        private String getRecipeInfo(final IBlockState productState) {
            return String.format("%s - %s", this.name, productState.func_177230_c().toString() + "@" + productState.func_177230_c().func_176201_c(productState));
        }
    }
}
