// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.recipes;

import mezz.jei.startup.ForgeModIdHelper;
import mezz.jei.util.LegacyUtil;
import java.util.ArrayList;
import mezz.jei.api.ingredients.IIngredientRenderer;
import mezz.jei.ingredients.IngredientRegistry;
import mezz.jei.Internal;
import net.minecraft.client.gui.FontRenderer;
import java.util.List;
import mezz.jei.api.gui.IDrawable;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import net.minecraft.client.Minecraft;
import mezz.jei.api.recipe.IRecipeCategory;

public class RecipeCategoryTab extends RecipeGuiTab
{
    private final IRecipeGuiLogic logic;
    private final IRecipeCategory category;
    
    public RecipeCategoryTab(final IRecipeGuiLogic logic, final IRecipeCategory category, final int x, final int y) {
        super(x, y);
        this.logic = logic;
        this.category = category;
    }
    
    @Override
    public boolean handleMouseClicked(final int mouseX, final int mouseY, final int mouseButton) {
        this.logic.setRecipeCategory(this.category);
        final SoundHandler soundHandler = Minecraft.func_71410_x().func_147118_V();
        soundHandler.func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
        return true;
    }
    
    @Override
    public void draw(final Minecraft minecraft, final boolean selected, final int mouseX, final int mouseY) {
        super.draw(minecraft, selected, mouseX, mouseY);
        int iconX = this.x + 4;
        int iconY = this.y + 4;
        final IDrawable icon = this.category.getIcon();
        if (icon != null) {
            iconX += (16 - icon.getWidth()) / 2;
            iconY += (16 - icon.getHeight()) / 2;
            icon.draw(minecraft, iconX, iconY);
        }
        else {
            final List<Object> recipeCatalysts = this.logic.getRecipeCatalysts(this.category);
            if (!recipeCatalysts.isEmpty()) {
                final Object ingredient = recipeCatalysts.get(0);
                renderIngredient(minecraft, iconX, iconY, ingredient);
            }
            else {
                final String text = this.category.getTitle().substring(0, 2);
                final FontRenderer fontRenderer = minecraft.field_71466_p;
                final float textCenterX = this.x + 12.0f;
                final float textCenterY = this.y + 12.0f - 3.0f;
                final int color = this.isMouseOver(mouseX, mouseY) ? 16777120 : 14737632;
                fontRenderer.func_175063_a(text, textCenterX - fontRenderer.func_78256_a(text) / 2.0f, textCenterY, color);
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            }
        }
    }
    
    private static <T> void renderIngredient(final Minecraft minecraft, final int iconX, final int iconY, final T ingredient) {
        final IngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
        final IIngredientRenderer<T> ingredientRenderer = ingredientRegistry.getIngredientRenderer(ingredient);
        GlStateManager.func_179126_j();
        ingredientRenderer.render(minecraft, iconX, iconY, ingredient);
        GlStateManager.func_179141_d();
        GlStateManager.func_179097_i();
    }
    
    @Override
    public boolean isSelected(final IRecipeCategory selectedCategory) {
        return this.category.getUid().equals(selectedCategory.getUid());
    }
    
    @Override
    public List<String> getTooltip() {
        final List<String> tooltip = new ArrayList<String>();
        final String title = this.category.getTitle();
        if (title != null) {
            tooltip.add(title);
        }
        String modName = LegacyUtil.getModName(this.category);
        if (modName != null) {
            modName = ForgeModIdHelper.getInstance().getFormattedModNameForModId(modName);
            if (modName != null) {
                tooltip.add(modName);
            }
        }
        return tooltip;
    }
}
