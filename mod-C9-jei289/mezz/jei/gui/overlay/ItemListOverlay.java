// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.overlay;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import com.google.common.collect.ImmutableList;
import mezz.jei.config.Config;
import mezz.jei.util.ErrorUtil;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import mezz.jei.api.IIngredientFilter;
import mezz.jei.api.IItemListOverlay;

@Deprecated
public class ItemListOverlay implements IItemListOverlay
{
    private final IngredientListOverlay ingredientListOverlay;
    private final IIngredientFilter ingredientFilter;
    
    public ItemListOverlay(final IngredientListOverlay ingredientListOverlay, final IIngredientFilter ingredientFilter) {
        this.ingredientListOverlay = ingredientListOverlay;
        this.ingredientFilter = ingredientFilter;
    }
    
    @Override
    public boolean hasKeyboardFocus() {
        return this.ingredientListOverlay.hasKeyboardFocus();
    }
    
    @Nullable
    @Override
    public ItemStack getStackUnderMouse() {
        final Object ingredient = this.ingredientListOverlay.getIngredientUnderMouse();
        if (ingredient instanceof ItemStack) {
            return (ItemStack)ingredient;
        }
        return null;
    }
    
    @Override
    public void setFilterText(final String filterText) {
        ErrorUtil.checkNotNull(filterText, "filterText");
        if (Config.setFilterText(filterText)) {
            this.ingredientListOverlay.onSetFilterText(filterText);
        }
    }
    
    @Override
    public String getFilterText() {
        return Config.getFilterText();
    }
    
    @Override
    public ImmutableList<ItemStack> getFilteredStacks() {
        final List<Object> ingredients = (List<Object>)this.ingredientFilter.getFilteredIngredients();
        final ImmutableList.Builder<ItemStack> builder = (ImmutableList.Builder<ItemStack>)ImmutableList.builder();
        for (final Object ingredient : ingredients) {
            if (ingredient instanceof ItemStack) {
                builder.add((Object)ingredient);
            }
        }
        return (ImmutableList<ItemStack>)builder.build();
    }
    
    @Override
    public ImmutableList<ItemStack> getVisibleStacks() {
        if (this.ingredientListOverlay.isListDisplayed()) {
            final ImmutableList.Builder<ItemStack> visibleStacks = (ImmutableList.Builder<ItemStack>)ImmutableList.builder();
            final List<Object> visibleIngredients = (List<Object>)this.ingredientListOverlay.getVisibleIngredients();
            for (final Object ingredient : visibleIngredients) {
                if (ingredient instanceof ItemStack) {
                    visibleStacks.add((Object)ingredient);
                }
            }
            return (ImmutableList<ItemStack>)visibleStacks.build();
        }
        return (ImmutableList<ItemStack>)ImmutableList.of();
    }
    
    @Override
    public void highlightStacks(final Collection<ItemStack> stacks) {
    }
}
