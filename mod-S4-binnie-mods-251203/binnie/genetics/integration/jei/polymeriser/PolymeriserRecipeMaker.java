// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.integration.jei.polymeriser;

import java.util.Iterator;
import mezz.jei.api.recipe.IStackHelper;
import binnie.genetics.integration.jei.GeneticsJeiPlugin;
import java.util.Arrays;
import net.minecraft.item.Item;
import binnie.genetics.modules.ModuleCore;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import java.util.List;

public class PolymeriserRecipeMaker
{
    public static List<PolymeriserRecipeWrapper> create() {
        final List<PolymeriserRecipeWrapper> recipes = new ArrayList<PolymeriserRecipeWrapper>();
        final List<ItemStack> inputs = Arrays.asList(new ItemStack((Item)ModuleCore.itemSequencer, 1, 32767), new ItemStack((Item)ModuleCore.itemSerum, 1, 32767), new ItemStack((Item)ModuleCore.itemSerumArray, 1, 32767));
        final IStackHelper stackHelper = GeneticsJeiPlugin.jeiHelpers.getStackHelper();
        for (final ItemStack input : inputs) {
            final List<ItemStack> subtypes = stackHelper.toItemStackList((Object)input);
            for (ItemStack subtype : subtypes) {
                subtype = subtype.func_77946_l();
                subtype.func_77964_b(subtype.func_77958_k());
                recipes.add(new PolymeriserRecipeWrapper(subtype));
            }
        }
        return recipes;
    }
}
