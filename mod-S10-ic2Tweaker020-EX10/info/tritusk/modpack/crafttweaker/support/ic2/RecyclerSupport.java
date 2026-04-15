// 
// Decompiled by Procyon v0.6.0
// 

package info.tritusk.modpack.crafttweaker.support.ic2;

import java.util.Locale;
import ic2.api.recipe.Recipes;
import ic2.api.recipe.IRecipeInput;
import crafttweaker.api.item.IIngredient;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ModOnly;

@ModOnly("ic2")
@ZenClass("mods.ic2.Recycler")
@ZenRegister
public final class RecyclerSupport
{
    @ZenMethod
    public static void addBlacklist(final IItemStack item) {
        CraftTweakerActions.apply((IAction)new RecyclingBlacklistAction(IC2RecipeInputs.of(item)));
    }
    
    @ZenMethod
    public static void addBlacklist(final IIngredient ingredient) {
        CraftTweakerActions.apply((IAction)new RecyclingBlacklistAction(IC2RecipeInputs.of(ingredient)));
    }
    
    private static final class RecyclingBlacklistAction implements IAction
    {
        private final IRecipeInput in;
        
        RecyclingBlacklistAction(final IRecipeInput in) {
            this.in = in;
        }
        
        public void apply() {
            Recipes.recyclerBlacklist.add(this.in);
        }
        
        public String describe() {
            return String.format(Locale.ENGLISH, "Blacklist %s from recycling", this.in);
        }
    }
}
