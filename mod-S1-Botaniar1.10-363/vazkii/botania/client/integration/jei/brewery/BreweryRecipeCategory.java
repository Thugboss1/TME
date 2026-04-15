// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.integration.jei.brewery;

import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.Collections;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.IFocus;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.api.gui.IDrawable;
import javax.annotation.Nonnull;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawableStatic;
import mezz.jei.api.recipe.IRecipeCategory;

public class BreweryRecipeCategory implements IRecipeCategory<BreweryRecipeWrapper>
{
    public static final String UID = "botania.brewery";
    private final IDrawableStatic background;
    private final String localizedName;
    
    public BreweryRecipeCategory(final IGuiHelper guiHelper) {
        final ResourceLocation location = new ResourceLocation("botania", "textures/gui/neiBrewery.png");
        this.background = guiHelper.createDrawable(location, 0, 0, 166, 65);
        this.localizedName = I18n.func_135052_a("botania.nei.brewery", new Object[0]);
    }
    
    @Nonnull
    public String getUid() {
        return "botania.brewery";
    }
    
    @Nonnull
    public String getTitle() {
        return this.localizedName;
    }
    
    @Nonnull
    public String getModName() {
        return "Botania";
    }
    
    @Nonnull
    public IDrawable getBackground() {
        return (IDrawable)this.background;
    }
    
    public void setRecipe(@Nonnull final IRecipeLayout recipeLayout, @Nonnull final BreweryRecipeWrapper recipeWrapper, @Nonnull final IIngredients ingredients) {
        final List<List<ItemStack>> inputs = ingredients.getInputs(VanillaTypes.ITEM);
        final List<List<ItemStack>> outputs = ingredients.getOutputs(VanillaTypes.ITEM);
        final IFocus<?> focus = (IFocus<?>)recipeLayout.getFocus();
        recipeLayout.getItemStacks().init(0, true, 39, 41);
        recipeLayout.getItemStacks().set(0, (List)this.getItemMatchingFocus(focus, IFocus.Mode.OUTPUT, outputs.get(0), inputs.get(0)));
        int index = 1;
        int posX = 60;
        for (int i = 1; i < inputs.size(); ++i) {
            final List<ItemStack> o = inputs.get(i);
            recipeLayout.getItemStacks().init(index, true, posX, 6);
            recipeLayout.getItemStacks().set(index, (List)o);
            ++index;
            posX += 18;
        }
        recipeLayout.getItemStacks().init(7, false, 87, 41);
        recipeLayout.getItemStacks().set(7, (List)this.getItemMatchingFocus(focus, IFocus.Mode.INPUT, inputs.get(0), outputs.get(0)));
    }
    
    private List<ItemStack> getItemMatchingFocus(final IFocus<?> focus, final IFocus.Mode mode, final List<ItemStack> focused, final List<ItemStack> other) {
        if (focus != null && focus.getMode() == mode) {
            final ItemStack focusStack = (ItemStack)focus.getValue();
            for (int i = 0; i < focused.size(); ++i) {
                if (focusStack.func_77969_a((ItemStack)focused.get(i))) {
                    return Collections.singletonList(other.get(i));
                }
            }
        }
        return other;
    }
}
