// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.thaumcraft.handlers.handlers;

import com.blamejared.mtlib.helpers.LogHelper;
import thaumcraft.api.ThaumcraftApi;
import net.minecraft.item.ItemStack;
import com.blamejared.mtlib.utils.BaseAction;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.thaumcraft.Warp")
@ZenRegister
@ModOnly("thaumcraft")
public class Warp
{
    @ZenMethod
    public static void setWarp(final IItemStack stack, final int amount) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Set(InputHelper.toStack(stack), amount));
    }
    
    private static class Set extends BaseAction
    {
        private ItemStack stack;
        private int amount;
        
        public Set(final ItemStack stack, final int amount) {
            super("Warp");
            this.stack = stack;
            this.amount = amount;
        }
        
        public void apply() {
            ThaumcraftApi.addWarpToItem(this.stack, this.amount);
        }
        
        public String describe() {
            return "Adding " + this.amount + " warp to item: " + this.getRecipeInfo();
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.stack);
        }
    }
}
