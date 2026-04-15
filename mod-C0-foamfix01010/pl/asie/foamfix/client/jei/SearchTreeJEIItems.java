// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.client.jei;

import mezz.jei.gui.ingredients.IIngredientListElement;
import java.util.Collections;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import mezz.jei.ingredients.IngredientFilter;
import pl.asie.foamfix.coremod.patches.jei.SearchTreeJEIPatchGlue;
import java.util.List;
import java.util.function.Function;
import net.minecraft.item.ItemStack;
import net.minecraft.client.util.SearchTree;

public class SearchTreeJEIItems extends SearchTree<ItemStack>
{
    public SearchTreeJEIItems() {
        super((Function)null, (Function)null);
    }
    
    public void func_194040_a() {
    }
    
    public void add(final ItemStack element) {
    }
    
    public List<ItemStack> func_194038_a(final String searchText) {
        try {
            return (List)SearchTreeJEIPatchGlue.GET_INGREDIENT_LIST_UNCACHED.invokeExact((IngredientFilter)SearchTreeJEIPatchGlue.src, searchText).stream().filter(a -> a != null && a.getIngredient() instanceof ItemStack).map(a -> a.getIngredient()).collect(Collectors.toList());
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }
}
