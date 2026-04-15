// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.guideapi;

import amerifrance.guideapi.page.PageIRecipe;
import net.minecraft.item.crafting.IRecipe;
import java.util.List;
import WayofTime.bloodmagic.alchemyArray.AlchemyCircleRenderer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import java.util.ArrayList;
import WayofTime.bloodmagic.client.render.alchemyArray.DualAlchemyCircleRenderer;
import WayofTime.bloodmagic.core.registry.AlchemyArrayRecipeRegistry;
import WayofTime.bloodmagic.compat.guideapi.page.PageAlchemyArray;

public class BookUtils
{
    public static PageAlchemyArray getAlchemyPage(final String key) {
        final ItemStack[] recipe = AlchemyArrayRecipeRegistry.getRecipeForArrayEffect(key);
        if (recipe[0] == null) {
            return null;
        }
        final ItemStack inputStack = recipe[0];
        final ItemStack catalystStack = recipe[1];
        final AlchemyCircleRenderer renderer = AlchemyArrayRecipeRegistry.getAlchemyCircleRenderer(inputStack, catalystStack);
        if (renderer instanceof DualAlchemyCircleRenderer) {
            final List<ResourceLocation> resources = new ArrayList<ResourceLocation>();
            resources.add(((DualAlchemyCircleRenderer)renderer).arrayResource);
            resources.add(((DualAlchemyCircleRenderer)renderer).secondaryArrayResource);
            return new PageAlchemyArray(resources, inputStack, catalystStack);
        }
        return new PageAlchemyArray(renderer.arrayResource, inputStack, catalystStack);
    }
    
    public static PageAlchemyArray getAlchemyPage(final ItemStack outputStack) {
        final ItemStack[] recipe = AlchemyArrayRecipeRegistry.getRecipeForOutputStack(outputStack);
        if (recipe[0] != null) {
            final ItemStack inputStack = recipe[0];
            final ItemStack catalystStack = recipe[1];
            final AlchemyCircleRenderer renderer = AlchemyArrayRecipeRegistry.getAlchemyCircleRenderer(inputStack, catalystStack);
            if (renderer != null) {
                if (renderer instanceof DualAlchemyCircleRenderer) {
                    final List<ResourceLocation> resources = new ArrayList<ResourceLocation>();
                    resources.add(((DualAlchemyCircleRenderer)renderer).arrayResource);
                    resources.add(((DualAlchemyCircleRenderer)renderer).secondaryArrayResource);
                    return new PageAlchemyArray(resources, inputStack, catalystStack, outputStack);
                }
                return new PageAlchemyArray(renderer.arrayResource, inputStack, catalystStack, outputStack);
            }
        }
        return null;
    }
    
    public static PageIRecipe getPageForRecipe(final IRecipe recipe) {
        return new PageIRecipe(recipe);
    }
}
