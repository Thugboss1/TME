// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.jei;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.ITooltipCallback;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.ItemStack;
import com.feed_the_beast.ftbquests.item.FTBQuestsItems;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import net.minecraft.client.Minecraft;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeCategory;

public class LootCrateCategory implements IRecipeCategory<LootCrateWrapper>
{
    public static final String UID = "ftbquests.lootcrates";
    public static final int ITEMSX = 10;
    public static final int ITEMSY = 5;
    public static final int ITEMS = 50;
    private final IDrawable background;
    private final IDrawable icon;
    
    public LootCrateCategory(final IGuiHelper guiHelper) {
        this.background = (IDrawable)guiHelper.createBlankDrawable(180, 126);
        this.icon = (IDrawable)new IDrawable() {
            public int getWidth() {
                return 16;
            }
            
            public int getHeight() {
                return 16;
            }
            
            public void draw(final Minecraft minecraft, final int xOffset, final int yOffset) {
                if (!LootCrateRegistry.INSTANCE.list.isEmpty()) {
                    GuiHelper.drawItem(LootCrateRegistry.INSTANCE.list.get((int)(System.currentTimeMillis() / 1000L % LootCrateRegistry.INSTANCE.list.size())).itemStack, (double)xOffset, (double)yOffset, true);
                }
                else {
                    GuiHelper.drawItem(new ItemStack(FTBQuestsItems.LOOTCRATE), (double)xOffset, (double)yOffset, true);
                }
            }
        };
    }
    
    public String getUid() {
        return "ftbquests.lootcrates";
    }
    
    public String getTitle() {
        return I18n.func_135052_a("jei.ftbquests.lootcrates", new Object[0]);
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
    
    public void setRecipe(final IRecipeLayout layout, final LootCrateWrapper entry, final IIngredients ingredients) {
        final IGuiItemStackGroup stacks = layout.getItemStacks();
        stacks.addTooltipCallback((ITooltipCallback)entry);
        for (int slot = 0; slot < Math.min(50, entry.items.size()); ++slot) {
            stacks.init(slot + 1, false, slot % 10 * 18, slot / 10 * 18 + 36);
        }
        stacks.set(ingredients);
    }
}
