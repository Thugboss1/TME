// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.inspirations;

import net.minecraft.util.SoundEvent;
import net.minecraft.init.SoundEvents;
import crafttweaker.api.item.IngredientAny;
import net.minecraftforge.fluids.FluidStack;
import com.blamejared.mtlib.helpers.LogHelper;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.init.PotionTypes;
import net.minecraft.potion.PotionType;
import com.blamejared.mtlib.utils.BaseAction;
import java.util.LinkedList;
import java.util.HashSet;
import net.minecraft.item.ItemStack;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import crafttweaker.api.minecraft.CraftTweakerMC;
import slimeknights.mantle.util.RecipeMatch;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import knightminer.inspirations.library.recipe.cauldron.CauldronPotionRecipe;
import knightminer.inspirations.library.recipe.cauldron.CauldronFluidRecipe;
import knightminer.inspirations.library.recipe.cauldron.FillCauldronRecipe;
import knightminer.inspirations.library.recipe.cauldron.CauldronFluidTransformRecipe;
import knightminer.inspirations.library.recipe.cauldron.CauldronDyeRecipe;
import knightminer.inspirations.library.recipe.cauldron.ISimpleCauldronRecipe;
import knightminer.inspirations.library.recipe.cauldron.CauldronBrewingRecipe;
import knightminer.inspirations.library.event.RegisterEvent;
import crafttweaker.api.liquid.ILiquidStack;
import com.blamejared.mtlib.helpers.InputHelper;
import knightminer.inspirations.library.InspirationsRegistry;
import crafttweaker.api.item.IItemStack;
import crafttweaker.CraftTweakerAPI;
import stanhebben.zenscript.annotations.Optional;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.ModTweaker;
import net.minecraftforge.common.MinecraftForge;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.item.EnumDyeColor;
import crafttweaker.api.item.IIngredient;
import org.apache.commons.lang3.tuple.Triple;
import java.util.List;
import knightminer.inspirations.library.recipe.cauldron.ICauldronRecipe;
import java.util.Set;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.inspirations.Cauldron")
@ZenRegister
@ModOnly("inspirations")
public class Cauldron
{
    private static final Set<ICauldronRecipe> ADDED_RECIPES;
    public static final List<Triple<Object, Object, IIngredient>> REMOVED_BREWING;
    public static final List<Triple<IIngredient, IIngredient, Object>> REMOVED_POTION;
    public static final List<Triple<IIngredient, IIngredient, EnumDyeColor>> REMOVED_DYE;
    public static final List<Triple<IIngredient, IIngredient, Fluid>> REMOVED_FLUID;
    public static final List<Triple<Fluid, IIngredient, Fluid>> REMOVED_FLUID_TRANSFORM;
    public static final List<Pair<IIngredient, Fluid>> REMOVED_FILL;
    private static boolean init;
    
    private static void init() {
        if (!Cauldron.init) {
            MinecraftForge.EVENT_BUS.register((Object)Cauldron.class);
            Cauldron.init = true;
        }
    }
    
    @ZenMethod
    public static void addBrewingRecipe(final String output, final String input, final IIngredient reagent) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new AddBrewing(output, input, reagent));
    }
    
    @ZenMethod
    public static void removeBrewingRecipe(final String output, @Optional final String input, @Optional final IIngredient reagent) {
        init();
        CraftTweakerAPI.apply((IAction)new RemoveBrewing(output, input, reagent));
    }
    
    @ZenMethod
    public static void addPotionRecipe(final IItemStack output, final IIngredient input, final String potion) {
        addPotionRecipe(output, input, potion, 1, null);
    }
    
    @ZenMethod
    public static void addPotionRecipe(final IItemStack output, final IIngredient input, final String potion, final int levels, @Optional final Boolean boiling) {
        if (levels < 0 || levels > InspirationsRegistry.getCauldronMax()) {
            CraftTweakerAPI.logError(String.format("Ignoring Cauldron Potion recipe for %s: Invalid levels %d given, must be between 0 and %d", output.getDisplayName(), levels, InspirationsRegistry.getCauldronMax()));
            return;
        }
        ModTweaker.LATE_ADDITIONS.add((IAction)new AddPotion(InputHelper.toStack(output), input, potion, levels, boiling));
    }
    
    @ZenMethod
    public static void removePotionRecipe(final IIngredient output, @Optional final IIngredient input, @Optional final String potion) {
        init();
        CraftTweakerAPI.apply((IAction)new RemovePotion(output, input, potion));
    }
    
    @ZenMethod
    public static void addDyeRecipe(final IItemStack output, final IIngredient input, final String stringDye) {
        addDyeRecipe(output, input, stringDye, 1);
    }
    
    @ZenMethod
    public static void addDyeRecipe(final IItemStack output, final IIngredient input, final String stringDye, final int levels) {
        if (levels < 0 || levels > InspirationsRegistry.getCauldronMax()) {
            CraftTweakerAPI.logError(String.format("Ignoring Cauldron Dyeing recipe for %s: Invalid levels %d given, must be between 0 and %d", output.getDisplayName(), levels, InspirationsRegistry.getCauldronMax()));
            return;
        }
        final EnumDyeColor dye = EnumDyeColor.valueOf(stringDye.toUpperCase());
        if (dye == null) {
            CraftTweakerAPI.logError("Ignoring Cauldron Dyeing recipe for " + output.getDisplayName() + ": Could not find matching dye color for " + stringDye);
            return;
        }
        ModTweaker.LATE_ADDITIONS.add((IAction)new AddDye(InputHelper.toStack(output), input, dye, levels));
    }
    
    @ZenMethod
    public static void removeDyeRecipe(final IIngredient output, @Optional final IIngredient input, @Optional final String stringDye) {
        init();
        EnumDyeColor dye = null;
        if (stringDye != null) {
            dye = EnumDyeColor.valueOf(stringDye.toUpperCase());
            if (dye == null) {
                CraftTweakerAPI.logError("Ignoring Cauldron Dyeing recipe removalS: Could not find matching dye color for " + stringDye);
                return;
            }
        }
        CraftTweakerAPI.apply((IAction)new RemoveDye(output, input, dye));
    }
    
    @ZenMethod
    public static void addFluidRecipe(final IItemStack output, final IIngredient input, final ILiquidStack fluid) {
        addFluidRecipe(output, input, fluid, 1, null);
    }
    
    @ZenMethod
    public static void addFluidRecipe(final IItemStack output, final IIngredient input, final ILiquidStack fluid, final int levels, @Optional final Boolean boiling) {
        if (levels < 0 || levels > InspirationsRegistry.getCauldronMax()) {
            CraftTweakerAPI.logError(String.format("Ignoring Cauldron Fluid recipe for %s: Invalid levels %d given, must be between 0 and %d", output.getDisplayName(), levels, InspirationsRegistry.getCauldronMax()));
            return;
        }
        ModTweaker.LATE_ADDITIONS.add((IAction)new AddFluid(InputHelper.toStack(output), input, InputHelper.toFluid(fluid), levels, boiling));
    }
    
    @ZenMethod
    public static void addFluidTransform(final ILiquidStack output, final IIngredient input, final ILiquidStack fluid) {
        addFluidTransform(output, input, fluid, InspirationsRegistry.getCauldronMax(), null);
    }
    
    @ZenMethod
    public static void addFluidTransform(final ILiquidStack output, final IIngredient input, final ILiquidStack fluid, final int maxLevel, @Optional final Boolean boiling) {
        if (maxLevel < 1 || maxLevel > InspirationsRegistry.getCauldronMax()) {
            CraftTweakerAPI.logError(String.format("Ignoring Cauldron Fluid recipe for %s: Invalid max level %d given, must be between 1 and %d", output.getDisplayName(), maxLevel, InspirationsRegistry.getCauldronMax()));
            return;
        }
        ModTweaker.LATE_ADDITIONS.add((IAction)new AddFluidTransform(InputHelper.toFluid(output), input, InputHelper.toFluid(fluid), maxLevel, boiling));
    }
    
    @ZenMethod
    public static void removeFluidRecipe(final IIngredient output, @Optional final IIngredient input, @Optional final ILiquidStack fluid) {
        init();
        CraftTweakerAPI.apply((IAction)new RemoveFluid(output, input, fluid));
    }
    
    @ZenMethod
    public static void removeFluidTransform(final IIngredient output, @Optional final IIngredient input, @Optional final ILiquidStack fluid) {
        init();
        CraftTweakerAPI.apply((IAction)new RemoveFluidTransform(output, input, fluid));
    }
    
    @ZenMethod
    public static void addFillRecipe(final IIngredient input, final ILiquidStack fluid) {
        addFillRecipe(input, fluid, 1, null, null);
    }
    
    @ZenMethod
    public static void addFillRecipe(final IIngredient input, final ILiquidStack fluid, final int amount, @Optional final IItemStack container, @Optional final Boolean boiling) {
        if (amount < 1 || amount > InspirationsRegistry.getCauldronMax()) {
            CraftTweakerAPI.logError(String.format("Ignoring Cauldron Fill recipe for %s: Invalid amount %d given, must be between 1 and %d", fluid.getDisplayName(), amount, InspirationsRegistry.getCauldronMax()));
            return;
        }
        ModTweaker.LATE_ADDITIONS.add((IAction)new AddFill(input, InputHelper.toFluid(fluid), amount, InputHelper.toStack(container), boiling));
    }
    
    @ZenMethod
    public static void removeFillRecipe(final IIngredient input, @Optional final ILiquidStack fluid) {
        init();
        CraftTweakerAPI.apply((IAction)new RemoveFill(input, fluid));
    }
    
    @SubscribeEvent
    public static void onCauldronRegister(final RegisterEvent.RegisterCauldronRecipe event) {
        final ICauldronRecipe irecipe = (ICauldronRecipe)event.getRecipe();
        if (Cauldron.ADDED_RECIPES.contains(irecipe)) {
            return;
        }
        if (irecipe instanceof CauldronBrewingRecipe) {
            for (final Triple<Object, Object, IIngredient> remove : Cauldron.REMOVED_BREWING) {
                if (checkRecipeMatches((ISimpleCauldronRecipe)irecipe, (IIngredient)remove.getRight(), null, remove.getMiddle(), remove.getLeft())) {
                    event.setCanceled(true);
                }
            }
        }
        else if (irecipe instanceof CauldronDyeRecipe) {
            for (final Triple<IIngredient, IIngredient, EnumDyeColor> remove2 : Cauldron.REMOVED_DYE) {
                if (checkRecipeMatches((ISimpleCauldronRecipe)irecipe, (IIngredient)remove2.getMiddle(), (IIngredient)remove2.getLeft(), remove2.getRight(), null)) {
                    event.setCanceled(true);
                }
            }
        }
        else if (irecipe instanceof CauldronFluidTransformRecipe) {
            for (final Triple<Fluid, IIngredient, Fluid> remove3 : Cauldron.REMOVED_FLUID_TRANSFORM) {
                if (checkRecipeMatches((ISimpleCauldronRecipe)irecipe, (IIngredient)remove3.getMiddle(), null, remove3.getRight(), remove3.getLeft())) {
                    event.setCanceled(true);
                }
            }
        }
        else if (irecipe instanceof FillCauldronRecipe) {
            for (final Pair<IIngredient, Fluid> remove4 : Cauldron.REMOVED_FILL) {
                if (checkRecipeMatches((ISimpleCauldronRecipe)irecipe, (IIngredient)remove4.getLeft(), null, null, remove4.getRight())) {
                    event.setCanceled(true);
                }
            }
        }
        else if (irecipe instanceof CauldronFluidRecipe) {
            for (final Triple<IIngredient, IIngredient, Fluid> remove5 : Cauldron.REMOVED_FLUID) {
                if (checkRecipeMatches((ISimpleCauldronRecipe)irecipe, (IIngredient)remove5.getMiddle(), (IIngredient)remove5.getLeft(), remove5.getRight(), null)) {
                    event.setCanceled(true);
                }
            }
        }
        else if (irecipe instanceof CauldronPotionRecipe) {
            for (final Triple<IIngredient, IIngredient, Object> remove6 : Cauldron.REMOVED_POTION) {
                if (checkRecipeMatches((ISimpleCauldronRecipe)irecipe, (IIngredient)remove6.getMiddle(), (IIngredient)remove6.getLeft(), remove6.getRight(), null)) {
                    event.setCanceled(true);
                }
            }
        }
    }
    
    private static void addRecipe(final ICauldronRecipe recipe) {
        Cauldron.ADDED_RECIPES.add(recipe);
        InspirationsRegistry.addCauldronRecipe(recipe);
    }
    
    private static RecipeMatch fromIIngredient(final IIngredient ingredient) {
        final List<ItemStack> ingredients = (List<ItemStack>)ingredient.getItems().stream().map(CraftTweakerMC::getItemStack).collect(Collectors.toList());
        if (ingredients.isEmpty()) {
            return null;
        }
        final int amount = ingredient.getAmount();
        return RecipeMatch.of((List)ingredients, amount, amount);
    }
    
    private static boolean checkRecipeMatches(final ISimpleCauldronRecipe recipe, final IIngredient input, final IIngredient output, final Object inputState, final Object outputState) {
        if ((outputState == null || compareFluids(outputState, recipe.getState())) && (inputState == null || compareFluids(inputState, recipe.getInputState())) && (output == null || output.matches(CraftTweakerMC.getIItemStack(recipe.getResult())))) {
            if (input == null) {
                return true;
            }
            for (final ItemStack stack : recipe.getInput()) {
                if (input.matches(CraftTweakerMC.getIItemStack(stack))) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private static boolean compareFluids(final Object first, final Object second) {
        return first == second || (first instanceof Fluid && second instanceof Fluid && ((Fluid)first).getName().equals(((Fluid)second).getName()));
    }
    
    static {
        ADDED_RECIPES = new HashSet<ICauldronRecipe>();
        REMOVED_BREWING = new LinkedList<Triple<Object, Object, IIngredient>>();
        REMOVED_POTION = new LinkedList<Triple<IIngredient, IIngredient, Object>>();
        REMOVED_DYE = new LinkedList<Triple<IIngredient, IIngredient, EnumDyeColor>>();
        REMOVED_FLUID = new LinkedList<Triple<IIngredient, IIngredient, Fluid>>();
        REMOVED_FLUID_TRANSFORM = new LinkedList<Triple<Fluid, IIngredient, Fluid>>();
        REMOVED_FILL = new LinkedList<Pair<IIngredient, Fluid>>();
        Cauldron.init = false;
    }
    
    private static class AddBrewing extends BaseAction
    {
        private String output;
        private String input;
        private IIngredient reagent;
        
        public AddBrewing(final String output, final String input, final IIngredient reagent) {
            super("Cauldron Brewing");
            this.output = output;
            this.input = input;
            this.reagent = reagent;
        }
        
        public void apply() {
            final PotionType input = PotionType.func_185168_a(this.input);
            if (input == null || input == PotionTypes.field_185229_a) {
                CraftTweakerAPI.logError("Could not find potion type for " + this.input + ". Ignoring Cauldron Brewing recipe for " + this.output);
                return;
            }
            final PotionType output = PotionType.func_185168_a(this.output);
            if (output == null || output == PotionTypes.field_185229_a) {
                CraftTweakerAPI.logError("Could not find potion type for " + this.output + ". Ignoring Cauldron Brewing recipe.");
                return;
            }
            final Ingredient reagent = Ingredient.func_193369_a(CraftTweakerMC.getItemStacks(this.reagent.getItems()));
            addRecipe((ICauldronRecipe)new CauldronBrewingRecipe(input, reagent, output));
        }
        
        protected String getRecipeInfo() {
            return '\"' + this.output + '\"';
        }
    }
    
    private static class RemoveBrewing extends BaseAction
    {
        private String output;
        private String input;
        private IIngredient reagent;
        
        public RemoveBrewing(final String output, final String input, final IIngredient reagent) {
            super("Cauldron Brewing");
            this.output = output;
            this.input = input;
            this.reagent = reagent;
        }
        
        public void apply() {
            Object input = null;
            if (this.input != null) {
                input = PotionType.func_185168_a(this.input);
                if (input == null || input == PotionTypes.field_185229_a) {
                    CraftTweakerAPI.logError("Could not find potion type for " + this.input + ". Ignoring Cauldron Brewing recipe removal " + this.output);
                    return;
                }
                if (input == PotionTypes.field_185230_b) {
                    input = FluidRegistry.WATER;
                }
            }
            Object output = null;
            if (this.output != null) {
                output = PotionType.func_185168_a(this.output);
                if (output == null || output == PotionTypes.field_185229_a) {
                    CraftTweakerAPI.logError("Could not find potion type for " + this.output + ". Ignoring Cauldron Brewing recipe removal.");
                    return;
                }
                if (output == PotionTypes.field_185230_b) {
                    output = FluidRegistry.WATER;
                }
            }
            Cauldron.REMOVED_BREWING.add((Triple<Object, Object, IIngredient>)Triple.of(output, input, (Object)this.reagent));
        }
        
        protected String getRecipeInfo() {
            return '\"' + this.output + '\"';
        }
    }
    
    private static class AddPotion extends BaseAction
    {
        private ItemStack output;
        private IIngredient input;
        private String potion;
        private int levels;
        private Boolean boiling;
        
        public AddPotion(final ItemStack output, final IIngredient input, final String potion, final int levels, final Boolean boiling) {
            super("Cauldron Potion");
            this.output = output;
            this.input = input;
            this.potion = potion;
            this.levels = levels;
            this.boiling = boiling;
        }
        
        public void apply() {
            final RecipeMatch input = fromIIngredient(this.input);
            if (input == null) {
                CraftTweakerAPI.logInfo("Could not find matching items for " + this.input.toString() + ". Ignoring Cauldron Dyeing recipe for " + this.output.func_82833_r());
                return;
            }
            final PotionType potion = PotionType.func_185168_a(this.potion);
            if (potion == null || potion == PotionTypes.field_185229_a) {
                CraftTweakerAPI.logError("Could not find potion type for " + this.potion + ". Ignoring Cauldron Brewing recipe for " + this.output);
                return;
            }
            addRecipe((ICauldronRecipe)new CauldronPotionRecipe(input, potion, this.output, this.levels, this.boiling));
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.output);
        }
    }
    
    private static class RemovePotion extends BaseAction
    {
        private IIngredient output;
        private IIngredient input;
        private String potion;
        
        public RemovePotion(final IIngredient output, final IIngredient input, final String potion) {
            super("Cauldron Potion");
            this.output = output;
            this.input = input;
            this.potion = potion;
        }
        
        public void apply() {
            Object potion = null;
            if (this.potion != null) {
                potion = PotionType.func_185168_a(this.potion);
                if (potion == null || potion == PotionTypes.field_185229_a) {
                    CraftTweakerAPI.logError("Could not find potion type for " + this.potion + ". Ignoring Cauldron Brewing recipe removal.");
                    return;
                }
                if (potion == PotionTypes.field_185230_b) {
                    potion = FluidRegistry.WATER;
                }
            }
            Cauldron.REMOVED_POTION.add((Triple<IIngredient, IIngredient, Object>)Triple.of((Object)this.output, (Object)this.input, potion));
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription(this.output);
        }
    }
    
    private static class AddDye extends BaseAction
    {
        private ItemStack output;
        private IIngredient input;
        private EnumDyeColor dye;
        private int levels;
        
        public AddDye(final ItemStack output, final IIngredient input, final EnumDyeColor dye, final int levels) {
            super("Cauldron Dyeing");
            this.output = output;
            this.input = input;
            this.dye = dye;
            this.levels = levels;
        }
        
        public void apply() {
            final RecipeMatch input = fromIIngredient(this.input);
            if (input == null) {
                CraftTweakerAPI.logInfo("Could not find matching items for " + this.input.toString() + ". Ignoring Cauldron Dyeing recipe for " + this.output.func_82833_r());
                return;
            }
            addRecipe((ICauldronRecipe)new CauldronDyeRecipe(input, this.dye, this.output, this.levels));
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.output);
        }
    }
    
    private static class RemoveDye extends BaseAction
    {
        private IIngredient output;
        private IIngredient input;
        private EnumDyeColor dye;
        
        public RemoveDye(final IIngredient output, final IIngredient input, final EnumDyeColor dye) {
            super("Cauldron Dyeing");
            this.output = output;
            this.input = input;
            this.dye = dye;
        }
        
        public void apply() {
            Cauldron.REMOVED_DYE.add((Triple<IIngredient, IIngredient, EnumDyeColor>)Triple.of((Object)this.output, (Object)this.input, (Object)this.dye));
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription(this.output);
        }
    }
    
    private static class AddFluid extends BaseAction
    {
        private ItemStack output;
        private IIngredient input;
        private FluidStack fluid;
        private Boolean boiling;
        private int levels;
        
        public AddFluid(final ItemStack output, final IIngredient input, final FluidStack fluid, final int levels, final Boolean boiling) {
            super("Cauldron Fluid");
            this.output = output;
            this.input = input;
            this.fluid = fluid;
            this.boiling = boiling;
            this.levels = levels;
        }
        
        public void apply() {
            final RecipeMatch input = fromIIngredient(this.input);
            if (input == null) {
                CraftTweakerAPI.logInfo("Could not find matching items for " + this.input.toString() + ". Ignoring Cauldron Fluid recipe for " + this.output.func_82833_r());
                return;
            }
            addRecipe((ICauldronRecipe)new CauldronFluidRecipe(input, this.fluid.getFluid(), this.output, this.boiling, this.levels));
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.output);
        }
    }
    
    private static class AddFluidTransform extends BaseAction
    {
        private FluidStack output;
        private IIngredient input;
        private FluidStack fluid;
        private Boolean boiling;
        private int maxLevels;
        
        public AddFluidTransform(final FluidStack output, final IIngredient input, final FluidStack fluid, final int maxLevels, final Boolean boiling) {
            super("Cauldron Fluid");
            this.output = output;
            this.input = input;
            this.fluid = fluid;
            this.maxLevels = maxLevels;
            this.boiling = boiling;
        }
        
        public void apply() {
            final RecipeMatch input = fromIIngredient(this.input);
            if (input == null) {
                CraftTweakerAPI.logInfo("Could not find matching items for " + this.input.toString() + ". Ignoring Cauldron Fluid recipe for " + this.output.getLocalizedName());
                return;
            }
            addRecipe((ICauldronRecipe)new CauldronFluidTransformRecipe(input, this.fluid.getFluid(), this.output.getFluid(), this.boiling, this.maxLevels));
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription(this.output);
        }
    }
    
    private static class RemoveFluid extends BaseAction
    {
        private IIngredient output;
        private IIngredient input;
        private ILiquidStack fluid;
        
        public RemoveFluid(final IIngredient output, final IIngredient input, final ILiquidStack fluid) {
            super("Cauldron Fluid");
            this.output = output;
            this.input = input;
            this.fluid = fluid;
        }
        
        public void apply() {
            Cauldron.REMOVED_FLUID.add((Triple<IIngredient, IIngredient, Fluid>)Triple.of((Object)this.output, (Object)this.input, (Object)InputHelper.getFluid(this.fluid)));
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription(this.output);
        }
    }
    
    private static class RemoveFluidTransform extends BaseAction
    {
        private IIngredient output;
        private IIngredient input;
        private ILiquidStack fluid;
        
        public RemoveFluidTransform(final IIngredient output, final IIngredient input, final ILiquidStack fluid) {
            super("Cauldron Fluid");
            this.output = output;
            this.input = input;
            this.fluid = fluid;
        }
        
        public void apply() {
            Fluid output;
            if (this.output instanceof IngredientAny) {
                output = null;
            }
            else {
                if (!(this.output instanceof ILiquidStack)) {
                    CraftTweakerAPI.logError("Ignoring Cauldron Fluid recipe removal: Output must be fluid or wildcard");
                    return;
                }
                output = InputHelper.getFluid((ILiquidStack)this.output);
            }
            Cauldron.REMOVED_FLUID_TRANSFORM.add((Triple<Fluid, IIngredient, Fluid>)Triple.of((Object)output, (Object)this.input, (Object)InputHelper.getFluid(this.fluid)));
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription(this.output);
        }
    }
    
    private static class AddFill extends BaseAction
    {
        private IIngredient input;
        private FluidStack fluid;
        private int amount;
        private ItemStack container;
        private Boolean boiling;
        
        public AddFill(final IIngredient input, final FluidStack fluid, final int amount, final ItemStack container, final Boolean boiling) {
            super("Cauldron Fill");
            this.fluid = fluid;
            this.input = input;
            this.amount = amount;
            this.container = container;
            this.boiling = boiling;
        }
        
        public void apply() {
            final RecipeMatch input = fromIIngredient(this.input);
            if (input == null) {
                CraftTweakerAPI.logInfo("Could not find matching items for " + this.input.toString() + ". Ignoring Cauldron Fill recipe for " + this.fluid.getLocalizedName());
                return;
            }
            final SoundEvent sound = (this.boiling == Boolean.TRUE) ? SoundEvents.field_187627_L : SoundEvents.field_191241_J;
            addRecipe((ICauldronRecipe)new FillCauldronRecipe(input, this.fluid.getFluid(), this.amount, this.container, this.boiling, sound));
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription(this.input);
        }
    }
    
    private static class RemoveFill extends BaseAction
    {
        private IIngredient input;
        private ILiquidStack fluid;
        
        public RemoveFill(final IIngredient input, final ILiquidStack fluid) {
            super("Cauldron Fill");
            this.fluid = fluid;
            this.input = input;
        }
        
        public void apply() {
            Cauldron.REMOVED_FILL.add((Pair<IIngredient, Fluid>)Pair.of((Object)this.input, (Object)InputHelper.getFluid(this.fluid)));
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription(this.input);
        }
    }
}
