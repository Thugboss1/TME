// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.forestry;

import forestry.api.arboriculture.TreeManager;
import forestry.api.arboriculture.ICharcoalManager;
import com.blamejared.mtlib.utils.BaseAction;
import com.blamejared.mtlib.helpers.InputHelper;
import javax.annotation.Nullable;
import crafttweaker.CraftTweakerAPI;
import net.minecraft.block.Block;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.block.IBlockState;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.ModTweaker;
import crafttweaker.api.block.IBlock;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.forestry.CharcoalWall")
@ModOnly("forestry")
@ZenRegister
public class CharcoalPile
{
    public static final String NAME = "Forestry Charcoal Wall";
    
    @ZenMethod
    public static void addWall(final IBlock block, final int amount) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(asBlock(block), amount));
    }
    
    @ZenMethod
    public static void addWallState(final IBlockState state, final int amount) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(asBlockState(state), amount));
    }
    
    @ZenMethod
    public static void addWallStack(final IItemStack stack, final int amount) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(asBlock(stack), amount));
    }
    
    @ZenMethod
    public static void removeWall(final IBlock block) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(asBlock(block)));
    }
    
    @ZenMethod
    public static void removeWallState(final IBlockState state) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(asBlockState(state)));
    }
    
    @ZenMethod
    public static void removeWallStack(final IItemStack stack) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(asBlock(stack)));
    }
    
    @Nullable
    private static Block asBlock(final IBlock block) {
        final Object internal = block.getDefinition().getInternal();
        if (!(internal instanceof Block)) {
            CraftTweakerAPI.logError("Not a valid block: " + block);
            return null;
        }
        return (Block)internal;
    }
    
    @Nullable
    private static net.minecraft.block.state.IBlockState asBlockState(final IBlockState blockstate) {
        final Object internal = blockstate.getInternal();
        if (!(internal instanceof net.minecraft.block.state.IBlockState)) {
            CraftTweakerAPI.logError("Not a valid blockstate: " + blockstate);
            return null;
        }
        return (net.minecraft.block.state.IBlockState)internal;
    }
    
    @Nullable
    private static Block asBlock(final IItemStack stack) {
        if (!InputHelper.isABlock(stack)) {
            CraftTweakerAPI.logError("Not a valid block: " + stack.getDisplayName());
            return null;
        }
        return asBlock(stack.asBlock());
    }
    
    private static class Add extends BaseCharcoal
    {
        private final int amount;
        
        protected Add(final Block block, final int amount) {
            super(block);
            this.amount = amount;
        }
        
        protected Add(final net.minecraft.block.state.IBlockState state, final int amount) {
            super(state);
            this.amount = amount;
        }
        
        @Override
        public void apply() {
            if (Add.manager == null) {
                CraftTweakerAPI.logError("Charcoal manager is null, probably the charcoal module is not enabled");
                return;
            }
            if (this.block != null) {
                Add.manager.registerWall(this.block, this.amount);
            }
            else if (this.state != null) {
                Add.manager.registerWall(this.state, this.amount);
            }
            else {
                CraftTweakerAPI.logError("Both block and blockstate were null, no wall registered");
            }
        }
    }
    
    private static class Remove extends BaseCharcoal
    {
        protected Remove(final Block block) {
            super(block);
        }
        
        protected Remove(final net.minecraft.block.state.IBlockState state) {
            super(state);
        }
        
        @Override
        public void apply() {
            if (Remove.manager == null) {
                CraftTweakerAPI.logError("Charcoal manager is null, probably the charcoal module is not enabled");
                return;
            }
            boolean success = false;
            if (this.block != null) {
                success = Remove.manager.removeWall(this.block);
            }
            else if (this.state != null) {
                success = Remove.manager.removeWall(this.state);
            }
            else {
                CraftTweakerAPI.logError("Both block and blockstate were null, no wall removed");
            }
            if (!success) {
                CraftTweakerAPI.logError("Removing wall was not successful");
            }
        }
    }
    
    private static class BaseCharcoal extends BaseAction
    {
        protected static final ICharcoalManager manager;
        protected final Block block;
        protected final net.minecraft.block.state.IBlockState state;
        
        protected BaseCharcoal(final Block block) {
            super("Forestry Charcoal Wall");
            this.block = block;
            this.state = null;
        }
        
        protected BaseCharcoal(final net.minecraft.block.state.IBlockState state) {
            super("Forestry Charcoal Wall");
            this.state = state;
            this.block = null;
        }
        
        public void apply() {
            CraftTweakerAPI.logError("BaseCharcoal.apply() is not implemented");
        }
        
        static {
            manager = TreeManager.charcoalManager;
        }
    }
}
