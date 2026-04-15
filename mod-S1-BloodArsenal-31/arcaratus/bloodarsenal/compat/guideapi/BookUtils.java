// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.compat.guideapi;

import WayofTime.bloodmagic.core.registry.AltarRecipeRegistry;
import WayofTime.bloodmagic.compat.guideapi.page.PageAltarRecipe;
import net.minecraft.item.crafting.IRecipe;
import amerifrance.guideapi.page.PageIRecipe;
import WayofTime.bloodmagic.util.helper.RecipeHelper;
import net.minecraft.item.ItemStack;
import arcaratus.bloodarsenal.compat.guideapi.book.EntryText;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import amerifrance.guideapi.api.util.PageHelper;
import WayofTime.bloodmagic.util.helper.TextHelper;
import amerifrance.guideapi.api.IPage;
import java.util.List;

public class BookUtils
{
    private static final int MAX_LENGTH = 270;
    
    public static List<IPage> textPages(final String heading, final int number) {
        return PageHelper.pagesForLongText(TextHelper.localizeEffect(heading + ".info." + number, new Object[0]), 270);
    }
    
    public static List<IPage> textPages(final String heading) {
        return textPages(heading, 1);
    }
    
    public static Map<ResourceLocation, EntryAbstract> putPagesToEntry(final Map<ResourceLocation, EntryAbstract> entry, final String heading, final List<IPage> pages) {
        entry.put(new ResourceLocation(heading), (EntryAbstract)new EntryText(pages, TextHelper.localize(heading, new Object[0])));
        return entry;
    }
    
    public static List<IPage> addRecipeToPage(final List<IPage> pages, final ItemStack recipeStack) {
        final IRecipe recipe = RecipeHelper.getRecipeForOutput(recipeStack);
        if (recipe != null) {
            pages.add((IPage)new PageIRecipe(recipe));
        }
        return pages;
    }
    
    public static List<IPage> addAltarRecipeToPage(final List<IPage> pages, final ItemStack recipeStack) {
        final AltarRecipeRegistry.AltarRecipe altarRecipe = RecipeHelper.getAltarRecipeForOutput(recipeStack);
        if (altarRecipe != null) {
            pages.add((IPage)new PageAltarRecipe(altarRecipe));
        }
        return pages;
    }
}
