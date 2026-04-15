// 
// Decompiled by Procyon v0.6.0
// 

package info.tritusk.modpack.crafttweaker.support.ic2;

import ic2.api.recipe.Recipes;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.item.ItemStack;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import crafttweaker.api.item.WeightedItemStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ModOnly;

@ModOnly("ic2")
@ZenClass("mods.ic2.ScrapBox")
@ZenRegister
public final class ScrapBoxSupport
{
    @ZenMethod
    public static void addDrop(final WeightedItemStack weightedItem) {
        CraftTweakerActions.apply((IAction)new AddScrapBoxDropAction(weightedItem));
    }
    
    @ZenMethod
    public static void addDrop(final IItemStack item, final float chance) {
        CraftTweakerActions.apply((IAction)new AddScrapBoxDropAction(item, chance));
    }
    
    private static final class AddScrapBoxDropAction implements IAction
    {
        private final float weight;
        private final ItemStack item;
        
        AddScrapBoxDropAction(final WeightedItemStack weightedItem) {
            this(weightedItem.getStack(), weightedItem.getChance());
        }
        
        AddScrapBoxDropAction(final IItemStack item, final float weight) {
            this.item = CraftTweakerMC.getItemStack(item);
            this.weight = weight;
        }
        
        public void apply() {
            Recipes.scrapboxDrops.addDrop(this.item, this.weight);
        }
        
        public String describe() {
            return null;
        }
    }
}
