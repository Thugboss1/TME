// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.betterwithmods;

import betterwithmods.common.registry.KilnStructureManager;
import net.minecraft.block.state.IBlockState;
import com.blamejared.mtlib.utils.BaseAction;
import betterwithmods.common.BWRegistry;
import betterwithmods.common.registry.block.managers.CraftingManagerBlock;
import crafttweaker.IAction;
import betterwithmods.common.BWMRecipes;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import stanhebben.zenscript.annotations.NotNull;
import crafttweaker.api.item.IItemStack;
import javax.annotation.Nonnull;
import crafttweaker.api.item.IIngredient;
import stanhebben.zenscript.annotations.ZenMethod;
import com.blamejared.compat.betterwithmods.base.blockrecipes.KilnBuilder;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.betterwithmods.Kiln")
@ModOnly("betterwithmods")
@ZenRegister
public class Kiln
{
    public static KilnBuilder INSTANCE;
    
    @ZenMethod
    public static KilnBuilder builder() {
        return Kiln.INSTANCE;
    }
    
    @ZenMethod
    public static void add(@Nonnull final IIngredient input, final IItemStack[] output) {
        builder().buildRecipe(input, output).build();
    }
    
    @ZenMethod
    public static void add(final IItemStack[] output, @NotNull final IIngredient input) {
        add(input, output);
    }
    
    @ZenMethod
    public static void remove(final IItemStack input) {
        Kiln.INSTANCE.removeRecipe(input);
    }
    
    @ZenMethod
    public static void remove(final IItemStack[] outputs) {
        Kiln.INSTANCE.removeRecipe(outputs);
    }
    
    @ZenMethod
    public static void removeAll() {
        builder().removeAll();
    }
    
    @ZenMethod
    public static void registerBlock(final IItemStack block) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new KilnBlock(BWMRecipes.getStateFromStack(InputHelper.toStack(block))));
    }
    
    static {
        Kiln.INSTANCE = new KilnBuilder(() -> BWRegistry.KILN, "Kiln");
    }
    
    public static class KilnBlock extends BaseAction
    {
        private IBlockState state;
        
        KilnBlock(final IBlockState state) {
            super("Set Kiln Structure Block");
            this.state = state;
        }
        
        public void apply() {
            KilnStructureManager.registerKilnBlock(this.state);
        }
    }
}
