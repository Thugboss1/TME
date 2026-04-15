// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.lexicon.page;

import java.util.Iterator;
import net.minecraft.client.gui.FontRenderer;
import com.google.common.base.Joiner;
import vazkii.botania.common.core.handler.ConfigHandler;
import java.util.List;
import java.util.ArrayList;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.api.internal.IGuiLexiconEntry;
import vazkii.botania.api.lexicon.LexiconPage;

public class PageText extends LexiconPage
{
    public PageText(final String unlocalizedName) {
        super(unlocalizedName);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderScreen(final IGuiLexiconEntry gui, final int mx, final int my) {
        final int width = gui.getWidth() - 30;
        final int x = gui.getLeft() + 16;
        final int y = gui.getTop() + 2;
        renderText(x, y, width, gui.getHeight(), this.getUnlocalizedName());
    }
    
    public static void renderText(final int x, final int y, final int width, final int height, final String unlocalizedText) {
        renderText(x, y, width, height, 10, true, 0, unlocalizedText);
    }
    
    @SideOnly(Side.CLIENT)
    public static void renderText(int x, int y, int width, final int height, final int paragraphSize, final boolean useUnicode, final int color, final String unlocalizedText) {
        x += 2;
        y += 10;
        width -= 4;
        final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
        final boolean unicode = font.func_82883_a();
        if (useUnicode) {
            font.func_78264_a(true);
        }
        final String text = I18n.func_135052_a(unlocalizedText, new Object[0]).replaceAll("&", "§");
        final String[] textEntries = text.split("<br>");
        final List<List<String>> lines = new ArrayList<List<String>>();
        for (final String s : textEntries) {
            List<String> words = new ArrayList<String>();
            String lineStr = "";
            final String[] split;
            final String[] tokens = split = s.split(" ");
            for (final String token : split) {
                final String prev = lineStr;
                final String spaced = token + " ";
                lineStr += spaced;
                final String controlCodes = toControlCodes(getControlCodes(prev));
                if (font.func_78256_a(lineStr) > width) {
                    lines.add(words);
                    lineStr = controlCodes + spaced;
                    words = new ArrayList<String>();
                }
                words.add(controlCodes + token);
            }
            if (!lineStr.isEmpty()) {
                lines.add(words);
            }
            lines.add(new ArrayList<String>());
        }
        int i = 0;
        for (final List<String> words2 : lines) {
            words2.size();
            int xi = x;
            int spacing = 4;
            final int wcount = words2.size();
            int compensationSpaces = 0;
            final boolean justify = ConfigHandler.lexiconJustifiedText && wcount > 0 && lines.size() > i && !lines.get(i + 1).isEmpty();
            if (justify) {
                final String s2 = Joiner.on("").join((Iterable)words2);
                final int swidth = font.func_78256_a(s2);
                final int space = width - swidth;
                spacing = ((wcount == 1) ? 0 : (space / (wcount - 1)));
                compensationSpaces = ((wcount == 1) ? 0 : (space % (wcount - 1)));
            }
            for (final String s3 : words2) {
                int extra = 0;
                if (compensationSpaces > 0) {
                    --compensationSpaces;
                    ++extra;
                }
                font.func_78276_b(s3, xi, y, color);
                xi += font.func_78256_a(s3) + spacing + extra;
            }
            y += (words2.isEmpty() ? paragraphSize : 10);
            ++i;
        }
        font.func_78264_a(unicode);
    }
    
    private static String getControlCodes(final String s) {
        final String controls = s.replaceAll("(?<!§)(.)", "");
        return controls.replaceAll(".*r", "r");
    }
    
    private static String toControlCodes(final String s) {
        return s.replaceAll(".", "§$0");
    }
}
