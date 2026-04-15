// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.integration.jei.multifence;

import java.util.Iterator;
import binnie.extratrees.blocks.decor.FenceType;
import binnie.extratrees.blocks.decor.MultiFenceRecipePattern;
import mezz.jei.api.recipe.IRecipeCategory;
import binnie.extratrees.wood.planks.IPlankType;
import binnie.extratrees.blocks.decor.FenceDescription;
import binnie.extratrees.wood.WoodManager;
import java.util.Collections;
import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.IFocus;
import java.util.ArrayList;
import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.List;
import mezz.jei.api.recipe.IRecipeRegistryPlugin;

public class MultiFenceRecipeRegistryPlugin implements IRecipeRegistryPlugin
{
    private final List<IRecipeWrapper> recipes;
    
    public MultiFenceRecipeRegistryPlugin() {
        this.recipes = new ArrayList<IRecipeWrapper>();
    }
    
    public <V> List<String> getRecipeCategoryUids(final IFocus<V> focus) {
        final V ingredient = (V)focus.getValue();
        if (!(ingredient instanceof ItemStack)) {
            return Collections.emptyList();
        }
        final ItemStack itemStack = (ItemStack)ingredient;
        switch (focus.getMode()) {
            case INPUT: {
                final FenceDescription desc = WoodManager.getFenceDescription(itemStack);
                final IPlankType plankType = WoodManager.getPlankType(itemStack);
                if (plankType != null || (desc != null && (!desc.getFenceType().isEmbossed() || !desc.getFenceType().isEmbossed()))) {
                    return Collections.singletonList("minecraft.crafting");
                }
                return Collections.emptyList();
            }
            case OUTPUT: {
                final FenceDescription desc = WoodManager.getFenceDescription(itemStack);
                if (desc != null) {
                    return Collections.singletonList("minecraft.crafting");
                }
                return Collections.emptyList();
            }
            default: {
                return Collections.singletonList("minecraft.crafting");
            }
        }
    }
    
    public <T extends IRecipeWrapper, V> List<T> getRecipeWrappers(final IRecipeCategory<T> recipeCategory, final IFocus<V> focus) {
        final V ingredient = (V)focus.getValue();
        if (!recipeCategory.getUid().equals("minecraft.crafting") || !(ingredient instanceof ItemStack)) {
            return Collections.emptyList();
        }
        return (List<T>)this.getRecipes((IFocus<ItemStack>)focus);
    }
    
    public <T extends IRecipeWrapper> List<T> getRecipeWrappers(final IRecipeCategory<T> recipeCategory) {
        if (!recipeCategory.getUid().equals("minecraft.crafting")) {
            return Collections.emptyList();
        }
        if (this.recipes.isEmpty()) {
            for (final MultiFenceRecipePattern pattern : MultiFenceRecipePattern.VALUES) {
                this.recipes.add((IRecipeWrapper)new MultiFenceRecipeSizeWrapper(pattern));
            }
            for (final FenceType fenceType : FenceType.getValues()) {
                this.recipes.add((IRecipeWrapper)new MultiFenceRecipeEmbeddedWrapper(fenceType));
                this.recipes.add((IRecipeWrapper)new MultiFenceRecipeSolidWrapper(fenceType));
            }
        }
        return (List<T>)this.recipes;
    }
    
    private List<IRecipeWrapper> getRecipes(final IFocus<ItemStack> focus) {
        final ItemStack ingredient = (ItemStack)focus.getValue();
        final List<IRecipeWrapper> recipes = new ArrayList<IRecipeWrapper>();
        if (focus.getMode() == IFocus.Mode.INPUT) {
            final IPlankType plankType = WoodManager.getPlankType(ingredient);
            if (plankType != null) {
                for (final MultiFenceRecipePattern pattern : MultiFenceRecipePattern.VALUES) {
                    recipes.add((IRecipeWrapper)new MultiFenceRecipeSizeWrapper(pattern, plankType));
                }
                for (int size = 0; size < 3; ++size) {
                    for (final boolean solid : new boolean[] { false, true }) {
                        recipes.add((IRecipeWrapper)new MultiFenceRecipeEmbeddedWrapper(plankType, new FenceType(size, solid, false)));
                    }
                }
            }
            else {
                final FenceDescription desc = WoodManager.getFenceDescription(ingredient);
                if (desc != null) {
                    if (!desc.getFenceType().isEmbossed()) {
                        recipes.add((IRecipeWrapper)new MultiFenceRecipeEmbeddedWrapper(desc));
                    }
                    if (!desc.getFenceType().isSolid()) {
                        recipes.add((IRecipeWrapper)new MultiFenceRecipeSolidWrapper(desc));
                    }
                }
            }
        }
        else {
            final FenceDescription desc2 = WoodManager.getFenceDescription(ingredient);
            if (desc2 != null) {
                final int size = desc2.getFenceType().getSize();
                if (!desc2.getFenceType().isEmbossed() && !desc2.getFenceType().isSolid()) {
                    if (desc2.getPlankType() == desc2.getSecondaryPlankType()) {
                        recipes.add((IRecipeWrapper)new MultiFenceRecipeSizeWrapper(MultiFenceRecipePattern.VALUES[size * 2 + 1], desc2.getPlankType(), desc2.getSecondaryPlankType()));
                    }
                    else {
                        recipes.add((IRecipeWrapper)new MultiFenceRecipeSizeWrapper(MultiFenceRecipePattern.VALUES[size * 2], desc2.getPlankType(), desc2.getSecondaryPlankType()));
                    }
                }
                else {
                    if (desc2.getFenceType().isEmbossed()) {
                        recipes.add((IRecipeWrapper)new MultiFenceRecipeEmbeddedWrapper(desc2));
                    }
                    if (desc2.getFenceType().isSolid()) {
                        recipes.add((IRecipeWrapper)new MultiFenceRecipeSolidWrapper(desc2));
                    }
                }
            }
        }
        return recipes;
    }
}
