// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.tcomplement;

import crafttweaker.api.item.IIngredient;
import com.blamejared.mtlib.helpers.LogHelper;
import knightminer.tcomplement.library.TCompRegistry;
import slimeknights.mantle.util.RecipeMatch;
import net.minecraft.item.ItemStack;
import com.blamejared.mtlib.utils.BaseAction;
import java.util.LinkedHashMap;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fluids.FluidStack;
import slimeknights.tconstruct.library.smeltery.MeltingRecipe;
import com.blamejared.compat.tconstruct.recipes.MeltingRecipeTweaker;
import knightminer.tcomplement.library.events.TCompRegisterEvent;
import crafttweaker.CraftTweakerAPI;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import stanhebben.zenscript.annotations.Optional;
import net.minecraftforge.common.MinecraftForge;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.liquid.ILiquidStack;
import java.util.Map;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.tcomplement.Overrides")
@ZenRegister
@ModOnly("tcomplement")
public class Overrides
{
    public static final Map<ILiquidStack, IItemStack> REMOVED_RECIPES;
    private static boolean init;
    
    private static void init() {
        if (!Overrides.init) {
            MinecraftForge.EVENT_BUS.register((Object)new Overrides());
            Overrides.init = true;
        }
    }
    
    @ZenMethod
    public static void addRecipe(final ILiquidStack output, final IItemStack input, @Optional final int temp) {
        init();
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toFluid(output), InputHelper.toStack(input), temp));
    }
    
    @ZenMethod
    public static void removeRecipe(final ILiquidStack output, @Optional final IItemStack input) {
        init();
        CraftTweakerAPI.apply((IAction)new Remove(output, input));
    }
    
    @SubscribeEvent
    public void onTinkerRegister(final TCompRegisterEvent.MelterOverrideRegisterEvent event) {
        if (event.getRecipe() instanceof MeltingRecipeTweaker) {
            return;
        }
        for (final Map.Entry<ILiquidStack, IItemStack> ent : Overrides.REMOVED_RECIPES.entrySet()) {
            if (((MeltingRecipe)event.getRecipe()).getResult().isFluidEqual((FluidStack)ent.getKey().getInternal())) {
                if (ent.getValue() != null) {
                    if (!((MeltingRecipe)event.getRecipe()).input.matches(NonNullList.func_191197_a(1, (Object)ent.getValue().getInternal())).isPresent()) {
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
        REMOVED_RECIPES = new LinkedHashMap<ILiquidStack, IItemStack>();
        Overrides.init = false;
    }
    
    private static class Add extends BaseAction
    {
        private FluidStack output;
        private ItemStack input;
        private int temp;
        
        public Add(final FluidStack output, final ItemStack input, final int temp) {
            super("Overrides");
            this.output = output;
            this.input = input;
            this.temp = temp;
        }
        
        public void apply() {
            if (this.temp != 0) {
                TCompRegistry.registerMelterOverride((MeltingRecipe)new MeltingRecipeTweaker(RecipeMatch.of(this.input, this.output.amount), this.output, this.temp));
            }
            else {
                TCompRegistry.registerMelterOverride((MeltingRecipe)new MeltingRecipeTweaker(RecipeMatch.of(this.input, this.output.amount), this.output));
            }
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription(this.output);
        }
    }
    
    private static class Remove extends BaseAction
    {
        private ILiquidStack output;
        private IItemStack input;
        
        protected Remove(final ILiquidStack output, final IItemStack input) {
            super("Overrides");
            this.output = output;
            this.input = input;
        }
        
        public void apply() {
            Overrides.REMOVED_RECIPES.put(this.output, this.input);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((IIngredient)this.output);
        }
    }
}
