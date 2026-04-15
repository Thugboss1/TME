// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.page.reciperenderer;

import amerifrance.guideapi.api.util.TextHelper;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import amerifrance.guideapi.api.util.GuiHelper;
import com.google.common.base.Strings;
import amerifrance.guideapi.api.SubTexture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.impl.Book;
import java.util.Random;
import amerifrance.guideapi.api.IRecipeRenderer;
import net.minecraft.item.crafting.IRecipe;

public class BasicRecipeRenderer<T extends IRecipe> extends IRecipeRenderer.RecipeRendererBase<T>
{
    private long lastCycle;
    private int cycleIdx;
    private Random rand;
    private String customDisplay;
    
    public BasicRecipeRenderer(final T recipe) {
        super(recipe);
        this.lastCycle = -1L;
        this.cycleIdx = 0;
        this.rand = new Random();
    }
    
    @Override
    public void draw(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int guiLeft, final int guiTop, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRendererObj) {
        final Minecraft mc = Minecraft.func_71410_x();
        final long time = mc.field_71441_e.func_82737_E();
        if (this.lastCycle < 0L || this.lastCycle < time - 20L) {
            if (this.lastCycle > 0L) {
                ++this.cycleIdx;
                this.cycleIdx = Math.max(0, this.cycleIdx);
            }
            this.lastCycle = mc.field_71441_e.func_82737_E();
        }
        SubTexture.CRAFTING_GRID.draw(guiLeft + 42, guiTop + 53);
        final String recipeName = Strings.isNullOrEmpty(this.customDisplay) ? this.getRecipeName() : this.customDisplay;
        guiBase.func_73732_a(fontRendererObj, recipeName, guiLeft + guiBase.xSize / 2, guiTop + 12, 0);
        final int outputX = 90 + (guiLeft + guiBase.xSize / 7) + 5;
        final int outputY = 36 + (guiTop + guiBase.xSize / 5);
        ItemStack stack = this.recipe.func_77571_b();
        if (!stack.func_190926_b() && stack.func_77952_i() == 32767) {
            stack = this.getNextItem(stack, 0);
        }
        GuiHelper.drawItemStack(stack, outputX, outputY);
        if (GuiHelper.isMouseBetween(mouseX, mouseY, outputX, outputY, 15, 15)) {
            this.tooltips = GuiHelper.getTooltip(this.recipe.func_77571_b());
        }
    }
    
    protected ItemStack getNextItem(final ItemStack stack, final int position) {
        final NonNullList<ItemStack> subItems = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        stack.func_77973_b().func_150895_a(CreativeTabs.field_78027_g, (NonNullList)subItems);
        return (ItemStack)subItems.get(this.getRandomizedCycle(position, subItems.size()));
    }
    
    protected int getRandomizedCycle(final int index, final int max) {
        this.rand.setSeed(index);
        return (index + this.rand.nextInt(max) + this.cycleIdx) % max;
    }
    
    protected String getRecipeName() {
        return TextHelper.localizeEffect("text.shaped.crafting", new Object[0]);
    }
    
    public void setCustomTitle(final String customDisplay) {
        this.customDisplay = customDisplay;
    }
}
