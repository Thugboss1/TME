// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.integration.jei;

import net.minecraft.client.Minecraft;
import java.util.Iterator;
import mezz.jei.api.gui.IGuiItemStackGroup;
import com.brandon3055.draconicevolution.api.fusioncrafting.IFusionRecipe;
import java.util.List;
import com.brandon3055.draconicevolution.api.itemupgrade.UpgradeHelper;
import com.brandon3055.draconicevolution.api.itemupgrade.IUpgradableItem;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.api.itemupgrade.FusionUpgradeRecipe;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiListEntry;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiStackIcon;
import com.brandon3055.brandonscore.lib.StackReference;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiListEntryWrapper;
import com.brandon3055.draconicevolution.api.OreDictHelper;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiBorderedRect;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiList;
import java.util.LinkedList;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IRecipeLayout;
import javax.annotation.Nonnull;
import net.minecraft.client.resources.I18n;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.BlankRecipeCategory;

public class FusionRecipeCategory extends BlankRecipeCategory
{
    private final IDrawable background;
    private final String localizedName;
    private int xSize;
    private int ySize;
    
    public FusionRecipeCategory(final IGuiHelper guiHelper) {
        this.xSize = 164;
        this.ySize = 111;
        this.background = (IDrawable)guiHelper.createDrawable(ResourceHelperDE.getResource("textures/gui/jei_fusion_background.png"), 0, 0, this.xSize, this.ySize);
        this.localizedName = I18n.func_135052_a("gui.de.fusionCraftingCore.name", new Object[0]);
    }
    
    @Nonnull
    public String getUid() {
        return "DraconicEvolution.Fusion";
    }
    
    @Nonnull
    public String getTitle() {
        return this.localizedName;
    }
    
    public String getModName() {
        return "draconicevolution";
    }
    
    @Nonnull
    public IDrawable getBackground() {
        return this.background;
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final IRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        try {
            final IFusionRecipe recipe = ((FusionRecipeWrapper)recipeWrapper).recipe;
            final IGuiItemStackGroup stackGroup = recipeLayout.getItemStacks();
            stackGroup.init(0, true, this.xSize / 2 - 9, this.ySize / 2 - 9 - 23);
            stackGroup.init(1, false, this.xSize / 2 - 9, this.ySize / 2 - 9 + 23);
            final List ingreds = recipe.getRecipeIngredients();
            final int nColumns = (ingreds.size() > 16) ? 4 : 2;
            final LinkedList<MGuiList> iColumns = new LinkedList<MGuiList>();
            for (int i = 0; i < nColumns; ++i) {
                final int x = (nColumns == 2) ? (15 + i * 128) : (7 + i % 2 * 17 + i / 2 * 126);
                final MGuiList list = new MGuiList((IModularGui)null, x, 8, 20, 98).setScrollingEnabled(false);
                list.addChild((MGuiElementBase)new MGuiBorderedRect((IModularGui)null, list.xPos, list.yPos - 1, list.xSize, list.ySize + 2).setBorderColour(-5635841));
                final MGuiList list2 = list;
                final MGuiList list3 = list;
                final int n = 0;
                list3.bottomPadding = n;
                list2.topPadding = n;
                iColumns.add(list);
            }
            int i = 0;
            for (final Object ingredient : ingreds) {
                final ItemStack ingredStack = OreDictHelper.resolveObject(ingredient);
                final MGuiList column = iColumns.get((iColumns.size() == 4) ? (i % 4) : (i % 2));
                column.addEntry((MGuiListEntry)new MGuiListEntryWrapper((IModularGui)null, (MGuiElementBase)new MGuiStackIcon((IModularGui)null, 0, 0, 16, 16, new StackReference(ingredStack)).setDrawHoverHighlight(true)).setLinkedObject((Object)i));
                column.sortEvenSpacing(true);
                ++i;
            }
            final Iterator<Object> iterator2 = iColumns.iterator();
            while (iterator2.hasNext()) {
                final MGuiList list = iterator2.next();
                for (final MGuiListEntry entry : list.listEntries) {
                    stackGroup.init((int)entry.linkedObject + 2, true, entry.xPos - 8, entry.yPos);
                }
            }
            stackGroup.set(ingredients);
            if (recipe instanceof FusionUpgradeRecipe) {
                final FusionUpgradeRecipe fRecipe = (FusionUpgradeRecipe)recipe;
                final List<ItemStack> inputs = new LinkedList<ItemStack>();
                final List<ItemStack> outputs = new LinkedList<ItemStack>();
                for (final ItemStack stack : DEJEIPlugin.iUpgradables) {
                    if (stack.func_77973_b() instanceof IUpgradableItem) {
                        final IUpgradableItem item = (IUpgradableItem)stack.func_77973_b();
                        if (!item.getValidUpgrades(stack).contains(fRecipe.upgrade) || item.getMaxUpgradeLevel(stack, fRecipe.upgrade) < fRecipe.upgradeLevel) {
                            continue;
                        }
                        final ItemStack input = stack.func_77946_l();
                        final ItemStack output = stack.func_77946_l();
                        UpgradeHelper.setUpgradeLevel(input, fRecipe.upgrade, fRecipe.upgradeLevel - 1);
                        UpgradeHelper.setUpgradeLevel(output, fRecipe.upgrade, fRecipe.upgradeLevel);
                        inputs.add(input);
                        outputs.add(output);
                    }
                }
                stackGroup.set(0, (List)inputs);
                stackGroup.set(1, (List)outputs);
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    public void drawExtras(@Nonnull final Minecraft minecraft) {
    }
}
