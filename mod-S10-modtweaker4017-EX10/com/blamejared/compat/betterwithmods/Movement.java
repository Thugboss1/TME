// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.betterwithmods;

import betterwithmods.module.hardcore.needs.HCMovement;
import com.blamejared.mtlib.utils.BaseAction;
import stanhebben.zenscript.annotations.ZenMethod;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import crafttweaker.IAction;
import com.blamejared.ModTweaker;
import net.minecraft.item.ItemBlock;
import com.blamejared.mtlib.helpers.InputHelper;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.betterwithmods.Movement")
@ModOnly("betterwithmods")
@ZenRegister
public class Movement
{
    @ZenMethod
    public static void set(final IItemStack input, final float speed) {
        final ItemStack stack = InputHelper.toStack(input);
        if (InputHelper.isABlock(stack)) {
            final Block block = ((ItemBlock)stack.func_77973_b()).func_179223_d();
            final IBlockState state = block.func_176203_a(stack.func_77960_j());
            ModTweaker.LATE_ADDITIONS.add((IAction)new Set(state, speed));
        }
    }
    
    public static class Set extends BaseAction
    {
        private IBlockState state;
        private float speed;
        
        protected Set(final IBlockState state, final float speed) {
            super("Set Block HCMovement");
            this.state = state;
            this.speed = speed;
        }
        
        protected String getRecipeInfo() {
            return this.state.toString() + "->" + this.speed;
        }
        
        public void apply() {
            HCMovement.BLOCK_OVERRIDE_MOVEMENT.put(this.state, this.speed);
        }
    }
}
