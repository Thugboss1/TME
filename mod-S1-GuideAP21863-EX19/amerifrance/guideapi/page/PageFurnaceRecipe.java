// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.page;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;
import amerifrance.guideapi.api.util.GuiHelper;
import amerifrance.guideapi.api.util.TextHelper;
import java.util.ArrayList;
import amerifrance.guideapi.api.SubTexture;
import net.minecraft.client.gui.FontRenderer;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.impl.Book;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.item.ItemStack;
import amerifrance.guideapi.api.impl.Page;

public class PageFurnaceRecipe extends Page
{
    public ItemStack input;
    public ItemStack output;
    
    public PageFurnaceRecipe(final ItemStack input) {
        this.input = input;
        this.output = FurnaceRecipes.func_77602_a().func_151395_a(input);
    }
    
    public PageFurnaceRecipe(final Item input) {
        this.input = new ItemStack(input);
        this.output = FurnaceRecipes.func_77602_a().func_151395_a(new ItemStack(input));
    }
    
    public PageFurnaceRecipe(final Block input) {
        this.input = new ItemStack(input);
        this.output = FurnaceRecipes.func_77602_a().func_151395_a(new ItemStack(input));
    }
    
    public PageFurnaceRecipe(final String input) {
        this.input = new ItemStack((Block)Blocks.field_150480_ab);
        if (!OreDictionary.getOres(input).isEmpty()) {
            for (int i = 0; i < OreDictionary.getOres(input).size(); ++i) {
                final ItemStack stack = (ItemStack)OreDictionary.getOres(input).get(i);
                this.input = stack;
                this.output = FurnaceRecipes.func_77602_a().func_151395_a(stack);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int guiLeft, final int guiTop, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRendererObj) {
        SubTexture.FURNACE_GRID.draw(guiLeft + 64, guiTop + 71);
        final List badTip = new ArrayList();
        badTip.add(TextHelper.localizeEffect("text.furnace.error", new Object[0]));
        guiBase.func_73732_a(fontRendererObj, TextHelper.localizeEffect("text.furnace.smelting", new Object[0]), guiLeft + guiBase.xSize / 2, guiTop + 12, 0);
        int x = guiLeft + 66;
        final int y = guiTop + 77;
        GuiHelper.drawItemStack(this.input, x, y);
        List<String> tooltip = null;
        if (GuiHelper.isMouseBetween(mouseX, mouseY, x, y, 15, 15)) {
            tooltip = GuiHelper.getTooltip(this.input);
        }
        if (this.output.func_190926_b()) {
            this.output = new ItemStack(Blocks.field_180401_cv);
        }
        x = guiLeft + 109;
        GuiHelper.drawItemStack(this.output, x, y);
        if (GuiHelper.isMouseBetween(mouseX, mouseY, x, y, 15, 15)) {
            tooltip = ((this.output.func_77973_b() == Item.func_150898_a(Blocks.field_180401_cv)) ? badTip : GuiHelper.getTooltip(this.output));
        }
        if (this.output.func_77973_b() == Item.func_150898_a(Blocks.field_180401_cv)) {
            guiBase.func_73732_a(fontRendererObj, TextHelper.localizeEffect("text.furnace.error", new Object[0]), guiLeft + guiBase.xSize / 2, guiTop + 4 * guiBase.ySize / 6, 15533885);
        }
        if (tooltip != null) {
            guiBase.func_146283_a(tooltip, mouseX, mouseY);
        }
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PageFurnaceRecipe)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final PageFurnaceRecipe that = (PageFurnaceRecipe)o;
        if (this.input != null) {
            if (this.input.equals(that.input)) {
                return (this.output != null) ? this.output.equals(that.output) : (that.output == null);
            }
        }
        else if (that.input == null) {
            return (this.output != null) ? this.output.equals(that.output) : (that.output == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.input != null) ? this.input.hashCode() : 0;
        result = 31 * result + ((this.output != null) ? this.output.hashCode() : 0);
        return result;
    }
}
