// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.betterwithmods;

import betterwithmods.common.registry.heat.BWMHeatRegistry;
import betterwithmods.common.registry.block.recipe.BlockIngredient;
import net.minecraft.item.ItemStack;
import com.blamejared.mtlib.utils.BaseAction;
import net.minecraft.block.Block;
import com.blamejared.mtlib.helpers.LogHelper;
import com.blamejared.mtlib.helpers.InputHelper;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.block.IBlockState;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.betterwithmods.HeatRegistry")
@ModOnly("betterwithmods")
@ZenRegister
public class HeatRegistry
{
    @ZenMethod
    public static void addHeatSource(final IBlockState state, final int heat) {
        CraftTweakerAPI.apply((IAction)new AddHeatSource(CraftTweakerMC.getBlockState(state), heat));
    }
    
    @ZenMethod
    public static void addHeatSource(final IItemStack stack, final int heat) {
        if (InputHelper.isABlock(stack)) {
            final Block block = CraftTweakerMC.getBlock(stack);
            final net.minecraft.block.state.IBlockState state = block.func_176203_a(stack.getMetadata());
            CraftTweakerAPI.apply((IAction)new AddHeatSource(state, heat));
        }
        else {
            LogHelper.logError(String.format("%s input must create a valid BlockState", stack.getDisplayName()), (Throwable)new IllegalArgumentException(String.format("%s input must create a valid BlockState", stack.getDisplayName())));
        }
    }
    
    public static class AddHeatSource extends BaseAction
    {
        private net.minecraft.block.state.IBlockState state;
        private int heat;
        
        AddHeatSource(final net.minecraft.block.state.IBlockState state, final int heat) {
            super("Add Heat");
            this.state = state;
            this.heat = heat;
        }
        
        public void apply() {
            BWMHeatRegistry.addHeatSource(new BlockIngredient(new ItemStack[] { new ItemStack(this.state.func_177230_c()) }), this.heat);
        }
    }
}
