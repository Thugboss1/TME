// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.jei;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.ItemStack;
import com.feed_the_beast.ftbquests.item.FTBQuestsItems;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.recipe.IRecipeCategory;

public class QuestCategory implements IRecipeCategory<QuestWrapper>
{
    public static final String UID = "ftbquests.quests";
    public static final ResourceLocation TEXTURE;
    private final IDrawable background;
    private final IDrawable icon;
    
    public QuestCategory(final IGuiHelper guiHelper) {
        this.background = (IDrawable)guiHelper.createDrawable(QuestCategory.TEXTURE, 0, 0, 144, 74);
        this.icon = guiHelper.createDrawableIngredient((Object)new ItemStack(FTBQuestsItems.BOOK));
    }
    
    public String getUid() {
        return "ftbquests.quests";
    }
    
    public String getTitle() {
        return I18n.func_135052_a("ftbquests.quests", new Object[0]);
    }
    
    public String getModName() {
        return "FTB Quests";
    }
    
    public IDrawable getBackground() {
        return this.background;
    }
    
    public IDrawable getIcon() {
        return this.icon;
    }
    
    public void setRecipe(final IRecipeLayout layout, final QuestWrapper entry, final IIngredients ingredients) {
        final IGuiItemStackGroup stacks = layout.getItemStacks();
        final int is = Math.min(9, entry.input.size());
        for (int i = 0; i < is; ++i) {
            stacks.init(i, true, i % 3 * 18, i / 3 * 18 + 20);
        }
        for (int i = 0; i < Math.min(9, entry.output.size()); ++i) {
            stacks.init(i + is, false, i % 3 * 18 + 90, i / 3 * 18 + 20);
        }
        stacks.set(ingredients);
    }
    
    static {
        TEXTURE = new ResourceLocation("ftbquests:textures/gui/jei/quest.png");
    }
}
