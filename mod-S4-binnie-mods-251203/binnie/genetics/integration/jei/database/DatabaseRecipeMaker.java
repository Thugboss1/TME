// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.integration.jei.database;

import java.util.Iterator;
import mezz.jei.api.recipe.IStackHelper;
import binnie.genetics.integration.jei.GeneticsJeiPlugin;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import binnie.genetics.modules.ModuleCore;
import binnie.genetics.item.GeneticsItems;
import java.util.ArrayList;
import java.util.List;

public class DatabaseRecipeMaker
{
    public static List<DatabaseRecipeWrapper> create() {
        final List<DatabaseRecipeWrapper> recipes = new ArrayList<DatabaseRecipeWrapper>();
        final ItemStack emptySerum = GeneticsItems.EMPTY_SERUM.get(1);
        final ItemStack resultSerum = new ItemStack((Item)ModuleCore.itemSerum, 1, 32767);
        IStackHelper stackHelper = GeneticsJeiPlugin.jeiHelpers.getStackHelper();
        List<ItemStack> subtypes = stackHelper.toItemStackList((Object)resultSerum);
        final List<ItemStack> resultSerums = new ArrayList<ItemStack>();
        for (ItemStack subtype : subtypes) {
            subtype = subtype.func_77946_l();
            subtype.func_77964_b(subtype.func_77958_k());
            resultSerums.add(subtype);
        }
        recipes.add(new DatabaseRecipeWrapper(emptySerum, resultSerums));
        final ItemStack emptySerumArray = GeneticsItems.EMPTY_GENOME.get(1);
        final ItemStack resultSerumArray = new ItemStack((Item)ModuleCore.itemSerumArray, 1, 32767);
        stackHelper = GeneticsJeiPlugin.jeiHelpers.getStackHelper();
        subtypes = stackHelper.toItemStackList((Object)resultSerumArray);
        final List<ItemStack> resultSerumArrays = new ArrayList<ItemStack>();
        for (ItemStack subtype : subtypes) {
            subtype = subtype.func_77946_l();
            subtype.func_77964_b(subtype.func_77958_k());
            resultSerumArrays.add(subtype);
        }
        recipes.add(new DatabaseRecipeWrapper(emptySerumArray, resultSerumArrays));
        return recipes;
    }
}
