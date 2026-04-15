// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.centrifuge;

import forestry.core.render.ForestryResource;
import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.Queue;
import java.util.Set;
import java.util.Collection;
import java.util.PriorityQueue;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.ITooltipCallback;
import forestry.api.recipes.ICentrifugeRecipe;
import forestry.core.recipes.jei.ForestryTooltipCallback;
import java.util.List;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import mezz.jei.api.gui.IDrawableStatic;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawableAnimated;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import java.util.Map;
import java.util.Comparator;
import forestry.core.recipes.jei.ForestryRecipeCategory;

public class CentrifugeRecipeCategory extends ForestryRecipeCategory<CentrifugeRecipeWrapper>
{
    private static final int[][] OUTPUTS;
    private static final Comparator<Map.Entry<ItemStack, Float>> highestChanceComparator;
    private static final int inputSlot = 0;
    private static final int outputSlot = 1;
    private static final ResourceLocation guiTexture;
    private final IDrawableAnimated arrow;
    
    public CentrifugeRecipeCategory(final IGuiHelper guiHelper) {
        super((IDrawable)guiHelper.createDrawable(CentrifugeRecipeCategory.guiTexture, 11, 18, 154, 54), "tile.for.centrifuge.name");
        final IDrawableStatic arrowDrawable = guiHelper.createDrawable(CentrifugeRecipeCategory.guiTexture, 176, 0, 4, 17);
        this.arrow = guiHelper.createAnimatedDrawable(arrowDrawable, 80, IDrawableAnimated.StartDirection.BOTTOM, false);
    }
    
    public String getUid() {
        return "forestry.centrifuge";
    }
    
    public void drawExtras(final Minecraft minecraft) {
        this.arrow.draw(minecraft, 32, 18);
        this.arrow.draw(minecraft, 56, 18);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final CentrifugeRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        guiItemStacks.init(0, true, 4, 18);
        final List<List<ItemStack>> inputs = ingredients.getInputs(VanillaTypes.ITEM);
        guiItemStacks.set(0, (List)inputs.get(0));
        final ForestryTooltipCallback tooltip = new ForestryTooltipCallback();
        final Map<ItemStack, Float> products = recipeWrapper.getRecipe().getAllProducts();
        setResults(tooltip, products, guiItemStacks);
        guiItemStacks.addTooltipCallback((ITooltipCallback)tooltip);
    }
    
    private static void setResults(final ForestryTooltipCallback tooltip, final Map<ItemStack, Float> outputs, final IGuiItemStackGroup guiItemStacks) {
        final Set<Map.Entry<ItemStack, Float>> entrySet = outputs.entrySet();
        if (entrySet.isEmpty()) {
            return;
        }
        final Queue<Map.Entry<ItemStack, Float>> sortByChance = new PriorityQueue<Map.Entry<ItemStack, Float>>(entrySet.size(), CentrifugeRecipeCategory.highestChanceComparator);
        sortByChance.addAll((Collection<?>)entrySet);
        int i = 0;
        while (!sortByChance.isEmpty()) {
            final Map.Entry<ItemStack, Float> stack = sortByChance.poll();
            if (i >= CentrifugeRecipeCategory.OUTPUTS.length) {
                return;
            }
            final int x = 100 + CentrifugeRecipeCategory.OUTPUTS[i][0] * 18;
            final int y = CentrifugeRecipeCategory.OUTPUTS[i][1] * 18;
            final int slotIndex = 1 + i;
            guiItemStacks.init(slotIndex, false, x, y);
            guiItemStacks.set(slotIndex, (ItemStack)stack.getKey());
            tooltip.addChanceTooltip(slotIndex, stack.getValue());
            ++i;
        }
    }
    
    static {
        OUTPUTS = new int[][] { { 0, 0 }, { 1, 0 }, { 2, 0 }, { 0, 1 }, { 1, 1 }, { 2, 1 }, { 0, 2 }, { 1, 2 }, { 2, 2 } };
        highestChanceComparator = ((o1, o2) -> o2.getValue().compareTo(o1.getValue()));
        guiTexture = new ForestryResource("textures/gui/centrifugesocket2.png");
    }
}
