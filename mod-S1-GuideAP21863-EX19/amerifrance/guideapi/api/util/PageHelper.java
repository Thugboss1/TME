// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.api.util;

import net.minecraft.item.crafting.IRecipe;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.client.gui.FontRenderer;
import org.apache.commons.lang3.StringEscapeUtils;
import net.minecraft.client.Minecraft;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.page.PageItemStack;
import net.minecraft.item.ItemStack;
import amerifrance.guideapi.page.PageText;
import org.apache.commons.lang3.text.WordUtils;
import java.util.ArrayList;
import java.util.Iterator;
import amerifrance.guideapi.api.impl.Page;
import amerifrance.guideapi.api.IPage;
import java.util.List;

public class PageHelper
{
    public static List<IPage> setPagesToUnicode(final List<IPage> pages) {
        for (final IPage page : pages) {
            if (page instanceof Page) {
                ((Page)page).setUnicodeFlag(true);
            }
        }
        return pages;
    }
    
    public static List<IPage> pagesForLongText(final String locText, final int maxLength) {
        final List<IPage> pageList = new ArrayList<IPage>();
        for (final String s : WordUtils.wrap(locText, maxLength, "/cut", false).split("/cut")) {
            pageList.add(new PageText(s));
        }
        return pageList;
    }
    
    public static List<IPage> pagesForLongText(final String locText) {
        return pagesForLongText(locText, 450);
    }
    
    public static List<IPage> pagesForLongText(final String locText, final ItemStack stack) {
        final List<IPage> pageList = new ArrayList<IPage>();
        final String[] strings = WordUtils.wrap(locText, 450, "/cut", false).split("/cut");
        for (int i = 0; i < strings.length; ++i) {
            if (i == 0) {
                pageList.add(new PageItemStack(strings[i], stack));
            }
            else {
                pageList.add(new PageText(strings[i]));
            }
        }
        return pageList;
    }
    
    public static void drawFormattedText(final int x, int y, final GuiBase guiBase, String toDraw) {
        final FontRenderer fontRenderer = Minecraft.func_71410_x().field_71466_p;
        toDraw = StringEscapeUtils.unescapeJava(toDraw).replaceAll("\\t", "     ");
        final String[] split;
        final String[] lines = split = toDraw.split("\n");
        for (final String line : split) {
            final List<String> cutLines = fontRenderer.func_78271_c(line, 3 * guiBase.xSize / 5);
            for (final String cut : cutLines) {
                fontRenderer.func_78276_b(cut, x, y, 0);
                y += 10;
            }
        }
    }
    
    public static List<IPage> pagesForLongText(final String locText, final Item item) {
        return pagesForLongText(locText, new ItemStack(item));
    }
    
    public static List<IPage> pagesForLongText(final String locText, final Block block) {
        return pagesForLongText(locText, new ItemStack(block));
    }
    
    public static boolean areIRecipesEqual(final IRecipe recipe1, final IRecipe recipe2) {
        return recipe1 == recipe2 || (recipe1 != null && recipe2 != null && recipe1.getClass() == recipe2.getClass() && (recipe1.equals(recipe2) || recipe1.func_77571_b().func_77969_a(recipe2.func_77571_b())));
    }
}
