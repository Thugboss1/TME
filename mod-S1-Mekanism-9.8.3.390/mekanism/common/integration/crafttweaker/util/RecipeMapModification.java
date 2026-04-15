// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.crafttweaker.util;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.Iterator;
import crafttweaker.CraftTweakerAPI;
import mekanism.common.integration.crafttweaker.helpers.RecipeInfoHelper;
import java.util.AbstractMap;
import java.util.HashMap;
import mekanism.common.recipe.RecipeHandler;
import java.util.Map;
import crafttweaker.IAction;
import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.recipe.inputs.MachineInput;

public abstract class RecipeMapModification<INPUT extends MachineInput<INPUT>, RECIPE extends MachineRecipe<INPUT, ?, RECIPE>> implements IAction
{
    protected final Map<INPUT, RECIPE> recipes;
    protected final Map<INPUT, RECIPE> map;
    protected final String name;
    protected boolean add;
    
    protected RecipeMapModification(final String name, final boolean add, final RecipeHandler.Recipe<INPUT, ?, RECIPE> recipeType) {
        this.name = name;
        this.map = recipeType.get();
        this.add = add;
        this.recipes = new HashMap<INPUT, RECIPE>();
    }
    
    public void apply() {
        if (!this.recipes.isEmpty()) {
            if (this.add) {
                for (final Map.Entry<INPUT, RECIPE> entry : this.recipes.entrySet()) {
                    final INPUT key = entry.getKey();
                    final RECIPE value = entry.getValue();
                    if (this.map.put(key, value) != null) {
                        CraftTweakerAPI.logInfo(String.format("Overwritten %s Recipe for %s", this.name, RecipeInfoHelper.getRecipeInfo(new AbstractMap.SimpleEntry<MachineInput, MachineRecipe>((MachineInput)entry.getKey(), (MachineRecipe)value))));
                    }
                }
            }
            else {
                for (final INPUT key2 : this.recipes.keySet()) {
                    if (this.map.remove(key2) == null) {
                        CraftTweakerAPI.logError(String.format("Error removing %s Recipe : null object", this.name));
                    }
                }
            }
        }
    }
    
    private String getRecipeInfo() {
        if (!this.recipes.isEmpty()) {
            return this.recipes.entrySet().stream().filter(Objects::nonNull).map((Function<? super Object, ?>)RecipeInfoHelper::getRecipeInfo).collect((Collector<? super Object, ?, String>)Collectors.joining(", "));
        }
        return "Unknown item";
    }
    
    public String describe() {
        return String.format("%s %d %s Recipe(s) for %s", this.add ? "Adding" : "Removing", this.recipes.size(), this.name, this.getRecipeInfo());
    }
}
