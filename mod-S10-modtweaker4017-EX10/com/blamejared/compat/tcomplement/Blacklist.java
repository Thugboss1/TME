// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.tcomplement;

import crafttweaker.api.item.IIngredient;
import com.blamejared.mtlib.helpers.LogHelper;
import knightminer.tcomplement.library.TCompRegistry;
import slimeknights.mantle.util.RecipeMatch;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import com.blamejared.mtlib.utils.BaseAction;
import java.util.LinkedList;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import knightminer.tcomplement.library.IBlacklist;
import com.blamejared.compat.tconstruct.recipes.MeltingRecipeTweaker;
import knightminer.tcomplement.library.events.TCompRegisterEvent;
import crafttweaker.CraftTweakerAPI;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import crafttweaker.api.liquid.ILiquidStack;
import net.minecraftforge.common.MinecraftForge;
import crafttweaker.api.item.IItemStack;
import java.util.List;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.tcomplement.Blacklist")
@ZenRegister
@ModOnly("tcomplement")
public class Blacklist
{
    public static final List<IItemStack> REMOVED_RECIPES;
    private static boolean init;
    
    private static void init() {
        if (!Blacklist.init) {
            MinecraftForge.EVENT_BUS.register((Object)new Blacklist());
            Blacklist.init = true;
        }
    }
    
    @ZenMethod
    public static void addRecipe(final ILiquidStack output, final IItemStack input) {
        init();
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toFluid(output), InputHelper.toStack(input)));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack input) {
        init();
        CraftTweakerAPI.apply((IAction)new Remove(input));
    }
    
    @SubscribeEvent
    public void onTinkerRegister(final TCompRegisterEvent.MelterBlackListRegisterEvent event) {
        if (event.getRecipe() instanceof MeltingRecipeTweaker) {
            return;
        }
        for (final IItemStack ent : Blacklist.REMOVED_RECIPES) {
            if (((IBlacklist)event.getRecipe()).matches(InputHelper.toStack(ent))) {
                event.setCanceled(true);
            }
        }
    }
    
    static {
        REMOVED_RECIPES = new LinkedList<IItemStack>();
        Blacklist.init = false;
    }
    
    private static class Add extends BaseAction
    {
        private FluidStack output;
        private ItemStack input;
        
        public Add(final FluidStack output, final ItemStack input) {
            super("Blacklist");
            this.output = output;
            this.input = input;
        }
        
        public void apply() {
            TCompRegistry.registerMelterBlacklist(RecipeMatch.of(this.input, this.output.amount));
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription(this.output);
        }
    }
    
    private static class Remove extends BaseAction
    {
        private IItemStack input;
        
        protected Remove(final IItemStack input) {
            super("Blacklist");
            this.input = input;
        }
        
        public void apply() {
            Blacklist.REMOVED_RECIPES.add(this.input);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((IIngredient)this.input);
        }
    }
}
