// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.page;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.item.Item;
import net.minecraft.init.Blocks;
import amerifrance.guideapi.api.util.GuiHelper;
import amerifrance.guideapi.api.util.TextHelper;
import java.util.ArrayList;
import amerifrance.guideapi.api.SubTexture;
import net.minecraft.client.gui.FontRenderer;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.impl.Book;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.brewing.BrewingRecipe;
import amerifrance.guideapi.api.impl.Page;

public class PageBrewingRecipe extends Page
{
    public BrewingRecipe recipe;
    public ItemStack ingredient;
    public ItemStack input;
    public ItemStack output;
    
    public PageBrewingRecipe(final BrewingRecipe recipe) {
        this.recipe = recipe;
        this.ingredient = (ItemStack)recipe.getIngredient();
        this.input = recipe.getInput();
        this.output = recipe.getOutput();
    }
    
    public PageBrewingRecipe(final ItemStack input, final ItemStack ingredient, final ItemStack output) {
        this.input = input;
        this.output = ingredient;
        this.ingredient = output;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int guiLeft, final int guiTop, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRendererObj) {
        final int xStart = guiLeft + 62;
        final int yStart = guiTop + 52;
        SubTexture.POTION_GRID.draw(xStart, yStart);
        final List<String> badTip = new ArrayList<String>();
        badTip.add(TextHelper.localizeEffect("text.brewing.error", new Object[0]));
        guiBase.func_73732_a(fontRendererObj, TextHelper.localizeEffect("text.brewing.brew", new Object[0]), guiLeft + guiBase.xSize / 2, guiTop + 12, 0);
        int x = xStart + 25;
        int y = yStart + 1;
        GuiHelper.drawItemStack(this.ingredient, x, y);
        List<String> tooltip = null;
        if (GuiHelper.isMouseBetween(mouseX, mouseY, x, y, 15, 15)) {
            tooltip = GuiHelper.getTooltip(this.ingredient);
        }
        y += 39;
        GuiHelper.drawItemStack(this.input, x, y);
        if (GuiHelper.isMouseBetween(mouseX, mouseY, x, y, 15, 15)) {
            tooltip = GuiHelper.getTooltip(this.input);
        }
        final int hSpacing = 24;
        x -= hSpacing;
        y -= 8;
        GuiHelper.drawItemStack(this.input, x, y);
        if (GuiHelper.isMouseBetween(mouseX, mouseY, x, y, 15, 15)) {
            tooltip = GuiHelper.getTooltip(this.input);
        }
        x += hSpacing * 2;
        GuiHelper.drawItemStack(this.input, x, y);
        if (GuiHelper.isMouseBetween(mouseX, mouseY, x, y, 15, 15)) {
            tooltip = GuiHelper.getTooltip(this.input);
        }
        if (this.output.func_190926_b()) {
            this.output = new ItemStack(Blocks.field_180401_cv);
        }
        x = xStart + 25;
        y += 31;
        GuiHelper.drawItemStack(this.output, x, y);
        if (GuiHelper.isMouseBetween(mouseX, mouseY, x, y, 15, 15)) {
            tooltip = ((this.output.func_77973_b() == Item.func_150898_a(Blocks.field_180401_cv)) ? badTip : GuiHelper.getTooltip(this.output));
        }
        if (this.output.func_77973_b() == Item.func_150898_a(Blocks.field_180401_cv)) {
            guiBase.func_73732_a(fontRendererObj, TextHelper.localizeEffect("text.brewing.error", new Object[0]), guiLeft + guiBase.xSize / 2, guiTop + 4 * guiBase.ySize / 6, 15533885);
        }
        if (tooltip != null) {
            guiBase.func_146283_a(tooltip, mouseX, mouseY);
        }
    }
}
