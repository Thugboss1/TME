// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.tconstruct;

import com.blamejared.mtlib.helpers.LogHelper;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.mantle.util.RecipeMatch;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import crafttweaker.api.minecraft.CraftTweakerMC;
import java.util.List;
import net.minecraft.item.ItemStack;
import com.blamejared.mtlib.utils.BaseAction;
import java.util.LinkedHashMap;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.util.NonNullList;
import slimeknights.tconstruct.library.DryingRecipe;
import com.blamejared.compat.tconstruct.recipes.DryingRecipeTweaker;
import slimeknights.tconstruct.library.events.TinkerRegisterEvent;
import crafttweaker.CraftTweakerAPI;
import stanhebben.zenscript.annotations.Optional;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import crafttweaker.api.item.IIngredient;
import net.minecraftforge.common.MinecraftForge;
import crafttweaker.api.item.IItemStack;
import java.util.Map;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.tconstruct.Drying")
@ZenRegister
@ModOnly("tconstruct")
public class Drying
{
    public static final Map<IItemStack, IItemStack> DRYING_RECIPES;
    private static boolean init;
    
    private static void init() {
        if (!Drying.init) {
            MinecraftForge.EVENT_BUS.register((Object)new Drying());
            Drying.init = true;
        }
    }
    
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IIngredient input, final int time) {
        init();
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toStack(output), input, time));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack output, @Optional final IItemStack input) {
        init();
        CraftTweakerAPI.apply((IAction)new Remove(output, input));
    }
    
    @SubscribeEvent
    public void onTinkerRegister(final TinkerRegisterEvent.DryingRackRegisterEvent event) {
        if (event.getRecipe() instanceof DryingRecipeTweaker) {
            return;
        }
        for (final Map.Entry<IItemStack, IItemStack> ent : Drying.DRYING_RECIPES.entrySet()) {
            if (ent.getKey().matches(InputHelper.toIItemStack(((DryingRecipe)event.getRecipe()).getResult()))) {
                if (ent.getValue() != null) {
                    if (!((DryingRecipe)event.getRecipe()).input.matches(NonNullList.func_191197_a(1, (Object)ent.getValue().getInternal())).isPresent()) {
                        continue;
                    }
                    event.setCanceled(true);
                }
                else {
                    event.setCanceled(true);
                }
            }
        }
    }
    
    static {
        DRYING_RECIPES = new LinkedHashMap<IItemStack, IItemStack>();
        Drying.init = false;
    }
    
    private static class Add extends BaseAction
    {
        private final ItemStack output;
        private final IIngredient ingredient;
        private final int time;
        
        public Add(final ItemStack output, final IIngredient input, final int time) {
            super("Drying");
            this.output = output;
            this.ingredient = input;
            this.time = time;
        }
        
        public void apply() {
            final List<ItemStack> validIngredients = (List<ItemStack>)this.ingredient.getItems().stream().map(CraftTweakerMC::getItemStack).collect(Collectors.toList());
            if (validIngredients.isEmpty()) {
                CraftTweakerAPI.logInfo("Could not find matching items for " + this.ingredient.toString() + ". Ignoring " + this.name + " recipe for " + this.output.func_82833_r());
            }
            else {
                TinkerRegistry.addDryingRecipe((DryingRecipe)new DryingRecipeTweaker(RecipeMatch.of((List)validIngredients), this.output, this.time));
            }
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.output);
        }
    }
    
    private static class Remove extends BaseAction
    {
        private IItemStack output;
        private IItemStack input;
        
        protected Remove(final IItemStack output, final IItemStack input) {
            super("Drying");
            this.output = output;
            this.input = input;
        }
        
        public void apply() {
            Drying.DRYING_RECIPES.put(this.output, this.input);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((IIngredient)this.output);
        }
    }
}
