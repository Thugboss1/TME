// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.tconstruct;

import crafttweaker.api.item.IIngredient;
import com.blamejared.mtlib.helpers.LogHelper;
import slimeknights.tconstruct.library.TinkerRegistry;
import com.blamejared.mtlib.utils.BaseAction;
import java.util.LinkedHashMap;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraftforge.fluids.FluidStack;
import slimeknights.tconstruct.library.smeltery.AlloyRecipe;
import com.blamejared.compat.tconstruct.recipes.AlloyRecipeTweaker;
import slimeknights.tconstruct.library.events.TinkerRegisterEvent;
import crafttweaker.CraftTweakerAPI;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import stanhebben.zenscript.annotations.Optional;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import net.minecraftforge.common.MinecraftForge;
import java.util.List;
import crafttweaker.api.liquid.ILiquidStack;
import java.util.Map;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.tconstruct.Alloy")
@ZenRegister
@ModOnly("tconstruct")
public class Alloy
{
    public static final Map<ILiquidStack, List<ILiquidStack>> REMOVED_RECIPES;
    private static boolean init;
    
    private static void init() {
        if (!Alloy.init) {
            MinecraftForge.EVENT_BUS.register((Object)new Alloy());
            Alloy.init = true;
        }
    }
    
    @ZenMethod
    public static void addRecipe(final ILiquidStack output, final ILiquidStack[] inputs) {
        init();
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toFluid(output), InputHelper.toFluids(inputs)));
    }
    
    @ZenMethod
    public static void removeRecipe(final ILiquidStack output, @Optional final ILiquidStack[] input) {
        init();
        List<ILiquidStack> in = new ArrayList<ILiquidStack>();
        if (input == null || input.length == 0) {
            in = null;
        }
        else {
            Collections.addAll(in, input);
        }
        CraftTweakerAPI.apply((IAction)new Remove(output, in));
    }
    
    @SubscribeEvent
    public void onTinkerRegister(final TinkerRegisterEvent.AlloyRegisterEvent event) {
        if (event.getRecipe() instanceof AlloyRecipeTweaker) {
            return;
        }
        for (final Map.Entry<ILiquidStack, List<ILiquidStack>> entry : Alloy.REMOVED_RECIPES.entrySet()) {
            if (((AlloyRecipe)event.getRecipe()).getResult().isFluidEqual((FluidStack)entry.getKey().getInternal())) {
                if (entry.getValue() != null) {
                    final List<ILiquidStack> in = entry.getValue();
                    final List<FluidStack> rin = ((AlloyRecipe)event.getRecipe()).getFluids();
                    if (rin.size() != in.size()) {
                        continue;
                    }
                    boolean valid = true;
                    for (int i = 0; i < in.size(); ++i) {
                        final ILiquidStack stack = in.get(i);
                        final FluidStack lStack = rin.get(i);
                        if (!lStack.isFluidEqual((FluidStack)stack.getInternal())) {
                            valid = false;
                        }
                    }
                    if (!valid) {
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
        REMOVED_RECIPES = new LinkedHashMap<ILiquidStack, List<ILiquidStack>>();
        Alloy.init = false;
    }
    
    private static class Add extends BaseAction
    {
        private FluidStack output;
        private FluidStack[] input;
        
        public Add(final FluidStack output, final FluidStack[] input) {
            super("Alloy");
            this.output = output;
            this.input = input;
        }
        
        public void apply() {
            TinkerRegistry.registerAlloy((AlloyRecipe)new AlloyRecipeTweaker(this.output, this.input));
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription(this.output);
        }
    }
    
    private static class Remove extends BaseAction
    {
        private ILiquidStack output;
        private List<ILiquidStack> inputs;
        
        protected Remove(final ILiquidStack output) {
            super("Alloy");
            this.output = output;
        }
        
        protected Remove(final ILiquidStack output, final List<ILiquidStack> inputs) {
            super("Alloy");
            this.output = output;
            this.inputs = inputs;
        }
        
        public void apply() {
            Alloy.REMOVED_RECIPES.put(this.output, this.inputs);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((IIngredient)this.output);
        }
    }
}
