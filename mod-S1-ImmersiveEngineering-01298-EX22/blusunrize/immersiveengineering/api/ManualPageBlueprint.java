// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api;

import net.minecraftforge.oredict.OreDictionary;
import java.util.Locale;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import blusunrize.lib.manual.gui.GuiButtonManualNavigation;
import net.minecraft.client.gui.GuiButton;
import blusunrize.lib.manual.gui.GuiManual;
import java.util.Iterator;
import com.google.common.collect.ArrayListMultimap;
import java.util.List;
import blusunrize.lib.manual.ManualUtils;
import blusunrize.immersiveengineering.api.crafting.BlueprintCraftingRecipe;
import blusunrize.lib.manual.ManualInstance;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import blusunrize.lib.manual.ManualPages;

public class ManualPageBlueprint extends ManualPages
{
    ItemStack[] stacks;
    ArrayList<PositionedItemStack[]> recipes;
    int recipePage;
    int yOff;
    
    public ManualPageBlueprint(final ManualInstance manual, final String text, final ItemStack... stacks) {
        super(manual, text);
        this.recipes = new ArrayList<PositionedItemStack[]>();
        this.stacks = stacks;
        this.recalculateCraftingRecipes();
    }
    
    @Override
    public void recalculateCraftingRecipes() {
        this.recipes.clear();
        final List<String> cmCategories = BlueprintCraftingRecipe.blueprintCategories;
        final ArrayListMultimap<String, BlueprintCraftingRecipe> cmRecipes = BlueprintCraftingRecipe.recipeList;
        for (final String category : cmCategories) {
            for (final BlueprintCraftingRecipe recipe : cmRecipes.get((Object)category)) {
                for (int iStack = 0; iStack < this.stacks.length; ++iStack) {
                    final ItemStack output = this.stacks[iStack];
                    if (!recipe.output.func_190926_b() && ManualUtils.stackMatchesObject(recipe.output, output) && recipe.inputs != null && recipe.inputs.length > 0) {
                        final int h = (int)Math.ceil(recipe.inputs.length / 2.0f);
                        final PositionedItemStack[] pIngredients = new PositionedItemStack[recipe.inputs.length + 2];
                        for (int i = 0; i < recipe.inputs.length; ++i) {
                            pIngredients[i] = new PositionedItemStack(recipe.inputs[i].getSizedStackList(), 32 + i % 2 * 18, i / 2 * 18);
                        }
                        final int middle = (int)(h / 2.0f * 18.0f) - 8;
                        pIngredients[pIngredients.length - 2] = new PositionedItemStack(recipe.output, 86, middle);
                        pIngredients[pIngredients.length - 1] = new PositionedItemStack(BlueprintCraftingRecipe.getTypedBlueprint(category), 8, middle);
                        if (iStack < this.recipes.size()) {
                            this.recipes.add(iStack, pIngredients);
                        }
                        else {
                            this.recipes.add(pIngredients);
                        }
                        if (h * 18 > this.yOff) {
                            this.yOff = h * 18;
                        }
                    }
                }
            }
        }
        if (this.providedItems != null) {
            this.providedItems.clear();
        }
        for (final ItemStack stack : this.stacks) {
            this.addProvidedItem(stack);
        }
    }
    
    @Override
    public void initPage(final GuiManual gui, final int x, final int y, final List<GuiButton> pageButtons) {
        if (this.recipes.size() > 1) {
            pageButtons.add(new GuiButtonManualNavigation(gui, 100, x - 2, y + this.yOff / 2 - 3, 8, 10, 0));
            pageButtons.add(new GuiButtonManualNavigation(gui, 101, x + 122 - 16, y + this.yOff / 2 - 3, 8, 10, 1));
        }
        super.initPage(gui, x, y + this.yOff + 2, pageButtons);
    }
    
    @Override
    public void renderPage(final GuiManual gui, final int x, final int y, final int mx, final int my) {
        GlStateManager.func_179091_B();
        RenderHelper.func_74520_c();
        this.highlighted = ItemStack.field_190927_a;
        if (!this.recipes.isEmpty() && this.recipePage >= 0 && this.recipePage < this.recipes.size()) {
            int maxX = 0;
            for (final PositionedItemStack pstack : this.recipes.get(this.recipePage)) {
                if (pstack != null) {
                    if (pstack.x > maxX) {
                        maxX = pstack.x;
                    }
                    gui.func_73733_a(x + pstack.x, y + pstack.y, x + pstack.x + 16, y + pstack.y + 16, 862348902, 862348902);
                }
            }
            ManualUtils.bindTexture(this.manual.texture);
            ManualUtils.drawTexturedRect(x + maxX - 17, y + this.yOff / 2 - 5, 16, 10, 0.0, 0.0625, 0.8828125, 0.921875);
        }
        GlStateManager.func_179109_b(0.0f, 0.0f, 300.0f);
        final boolean uni = this.manual.fontRenderer.func_82883_a();
        this.manual.fontRenderer.func_78264_a(false);
        if (!this.recipes.isEmpty() && this.recipePage >= 0 && this.recipePage < this.recipes.size()) {
            for (final PositionedItemStack pstack : this.recipes.get(this.recipePage)) {
                if (pstack != null && !pstack.getStack().func_190926_b()) {
                    ManualUtils.renderItem().func_180450_b(pstack.getStack(), x + pstack.x, y + pstack.y);
                    ManualUtils.renderItem().func_180453_a(this.manual.fontRenderer, pstack.getStack(), x + pstack.x, y + pstack.y, (String)null);
                    if (mx >= x + pstack.x && mx < x + pstack.x + 16 && my >= y + pstack.y && my < y + pstack.y + 16) {
                        this.highlighted = pstack.getStack();
                    }
                }
            }
        }
        GlStateManager.func_179109_b(0.0f, 0.0f, -300.0f);
        GlStateManager.func_179101_C();
        GlStateManager.func_179147_l();
        RenderHelper.func_74518_a();
        this.manual.fontRenderer.func_78264_a(uni);
        if (this.localizedText != null && !this.localizedText.isEmpty()) {
            ManualUtils.drawSplitString(this.manual.fontRenderer, this.localizedText, x, y + this.yOff + 2, 120, this.manual.getTextColour());
        }
        this.manual.fontRenderer.func_78264_a(false);
        if (!this.highlighted.func_190926_b()) {
            gui.func_146285_a(this.highlighted, mx, my);
        }
        GlStateManager.func_179147_l();
        RenderHelper.func_74518_a();
    }
    
    @Override
    public void buttonPressed(final GuiManual gui, final GuiButton button) {
        super.buttonPressed(gui, button);
        if (button.field_146127_k % 100 == 0) {
            --this.recipePage;
        }
        else {
            ++this.recipePage;
        }
        if (this.recipePage >= this.recipes.size()) {
            this.recipePage = 0;
        }
        if (this.recipePage < 0) {
            this.recipePage = this.recipes.size() - 1;
        }
    }
    
    @Override
    public boolean listForSearch(final String searchTag) {
        for (final PositionedItemStack[] array : this.recipes) {
            final PositionedItemStack[] recipe = array;
            for (final PositionedItemStack stack : array) {
                if (stack.stack instanceof ItemStack[]) {
                    for (final ItemStack subStack : (ItemStack[])stack.stack) {
                        if (subStack.func_82833_r().toLowerCase(Locale.ENGLISH).contains(searchTag)) {
                            return true;
                        }
                    }
                }
                else if (stack.stack instanceof List) {
                    for (final ItemStack subStack2 : (List)stack.stack) {
                        if (subStack2.func_82833_r().toLowerCase(Locale.ENGLISH).contains(searchTag)) {
                            return true;
                        }
                    }
                }
                else if (stack.stack instanceof ItemStack) {
                    if (((ItemStack)stack.stack).func_82833_r().toLowerCase(Locale.ENGLISH).contains(searchTag)) {
                        return true;
                    }
                }
                else if (stack.stack instanceof String && ManualUtils.isExistingOreName((String)stack.stack)) {
                    for (final ItemStack subStack2 : OreDictionary.getOres((String)stack.stack)) {
                        if (subStack2.func_82833_r().toLowerCase(Locale.ENGLISH).contains(searchTag)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
