// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.tconstruct;

import slimeknights.tconstruct.library.smeltery.ICastingRecipe;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.mantle.util.RecipeMatch;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import crafttweaker.api.minecraft.CraftTweakerMC;
import java.util.List;
import net.minecraft.item.ItemStack;
import com.blamejared.mtlib.helpers.LogHelper;
import com.blamejared.mtlib.utils.BaseAction;
import java.util.LinkedHashMap;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraftforge.fluids.FluidStack;
import slimeknights.tconstruct.library.smeltery.CastingRecipe;
import com.blamejared.compat.tconstruct.recipes.CastingRecipeTweaker;
import slimeknights.tconstruct.library.events.TinkerRegisterEvent;
import crafttweaker.CraftTweakerAPI;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.IIngredient;
import net.minecraftforge.common.MinecraftForge;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.api.item.IItemStack;
import java.util.Map;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.tconstruct.Casting")
@ZenRegister
@ModOnly("tconstruct")
public class Casting
{
    public static final Map<IItemStack, ILiquidStack> REMOVED_RECIPES_TABLE;
    public static final Map<IItemStack, ILiquidStack> REMOVED_RECIPES_BASIN;
    private static boolean init;
    
    private static void init() {
        if (!Casting.init) {
            MinecraftForge.EVENT_BUS.register((Object)new Casting());
            Casting.init = true;
        }
    }
    
    @ZenMethod
    public static void addTableRecipe(final IItemStack output, final IIngredient cast, final ILiquidStack fluid, final int amount, @Optional final boolean consumeCast, @Optional final int time) {
        init();
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toStack(output), cast, InputHelper.toFluid(fluid), amount, true, consumeCast, time));
    }
    
    @ZenMethod
    public static void addBasinRecipe(final IItemStack output, final IIngredient cast, final ILiquidStack fluid, final int amount, @Optional final boolean consumeCast, @Optional final int time) {
        init();
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toStack(output), cast, InputHelper.toFluid(fluid), amount, false, consumeCast, time));
    }
    
    @ZenMethod
    public static void removeTableRecipe(final IItemStack output, @Optional final ILiquidStack input) {
        init();
        CraftTweakerAPI.apply((IAction)new Remove(output, input, true));
    }
    
    @ZenMethod
    public static void removeBasinRecipe(final IItemStack output, @Optional final ILiquidStack input) {
        init();
        CraftTweakerAPI.apply((IAction)new Remove(output, input, false));
    }
    
    @SubscribeEvent
    public void onTinkerRegister(final TinkerRegisterEvent.TableCastingRegisterEvent event) {
        if (event.getRecipe() instanceof CastingRecipeTweaker || !(event.getRecipe() instanceof CastingRecipe)) {
            return;
        }
        for (final Map.Entry<IItemStack, ILiquidStack> ent : Casting.REMOVED_RECIPES_TABLE.entrySet()) {
            final IItemStack stack = ent.getKey();
            if (stack != null) {
                if (((CastingRecipe)event.getRecipe()).getResult() == null) {
                    continue;
                }
                if (ent.getValue() == null) {
                    if (!stack.matches(InputHelper.toIItemStack(((CastingRecipe)event.getRecipe()).getResult()))) {
                        continue;
                    }
                    event.setCanceled(true);
                }
                else {
                    if (!stack.matches(InputHelper.toIItemStack(((CastingRecipe)event.getRecipe()).getResult())) || !((CastingRecipe)event.getRecipe()).getFluid().isFluidEqual((FluidStack)ent.getValue().getInternal())) {
                        continue;
                    }
                    event.setCanceled(true);
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onTinkerRegister(final TinkerRegisterEvent.BasinCastingRegisterEvent event) {
        if (event.getRecipe() instanceof CastingRecipeTweaker || !(event.getRecipe() instanceof CastingRecipe)) {
            return;
        }
        for (final Map.Entry<IItemStack, ILiquidStack> ent : Casting.REMOVED_RECIPES_BASIN.entrySet()) {
            final IItemStack stack = ent.getKey();
            if (stack != null) {
                if (((CastingRecipe)event.getRecipe()).getResult() == null) {
                    continue;
                }
                if (!stack.matches(InputHelper.toIItemStack(((CastingRecipe)event.getRecipe()).getResult()))) {
                    continue;
                }
                if (ent.getValue() != null) {
                    if (!((CastingRecipe)event.getRecipe()).getFluid().isFluidEqual((FluidStack)ent.getValue().getInternal())) {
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
        REMOVED_RECIPES_TABLE = new LinkedHashMap<IItemStack, ILiquidStack>();
        REMOVED_RECIPES_BASIN = new LinkedHashMap<IItemStack, ILiquidStack>();
        Casting.init = false;
    }
    
    private static class Remove extends BaseAction
    {
        private IItemStack output;
        private ILiquidStack input;
        private boolean table;
        
        protected Remove(final IItemStack output, final ILiquidStack input, final boolean table) {
            super("Casting");
            this.output = output;
            this.input = input;
            this.table = table;
        }
        
        public void apply() {
            if (this.table) {
                Casting.REMOVED_RECIPES_TABLE.put(this.output, this.input);
            }
            else {
                Casting.REMOVED_RECIPES_BASIN.put(this.output, this.input);
            }
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((IIngredient)this.output);
        }
    }
    
    private static class Add extends BaseAction
    {
        private ItemStack output;
        IIngredient cast;
        private FluidStack fluid;
        private int amount;
        private boolean table;
        private boolean consumeCast;
        private int time;
        
        public Add(final ItemStack output, final IIngredient cast, final FluidStack fluid, final int amount, final boolean table, final boolean consumeCast, final int time) {
            super("Casting");
            this.output = output;
            this.cast = cast;
            this.fluid = fluid;
            this.amount = amount;
            this.table = table;
            this.consumeCast = consumeCast;
            this.time = ((time != 0) ? time : CastingRecipe.calcCooldownTime(fluid.getFluid(), amount));
        }
        
        public void apply() {
            RecipeMatch rm = null;
            if (this.cast != null) {
                final List<ItemStack> validCasts = (List<ItemStack>)this.cast.getItems().stream().map(CraftTweakerMC::getItemStack).collect(Collectors.toList());
                if (validCasts.isEmpty()) {
                    CraftTweakerAPI.logInfo("Could not find matching items for " + this.cast.toString() + ". Substituting empty cast for recipe with output " + this.output.func_82833_r());
                }
                else if (validCasts.size() == 1) {
                    if (validCasts.get(0).func_77960_j() == 32767) {
                        rm = RecipeMatch.of((List)validCasts, this.output.func_190916_E());
                    }
                    else {
                        rm = RecipeMatch.ofNBT((ItemStack)validCasts.get(0), this.output.func_190916_E());
                    }
                }
                else {
                    rm = RecipeMatch.of((List)validCasts, this.output.func_190916_E());
                }
            }
            if (this.table) {
                TinkerRegistry.registerTableCasting((ICastingRecipe)new CastingRecipeTweaker(this.output, rm, new FluidStack(this.fluid, this.amount), this.time, this.consumeCast, false));
            }
            else {
                TinkerRegistry.registerBasinCasting((ICastingRecipe)new CastingRecipeTweaker(this.output, rm, new FluidStack(this.fluid, this.amount), this.time, this.consumeCast, false));
            }
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.output);
        }
    }
}
