// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.gui.book;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraftforge.fml.client.config.GuiUtils;
import slimeknights.mantle.Mantle;
import net.minecraft.client.resources.I18n;
import java.util.Collection;
import java.util.Arrays;
import net.minecraft.util.text.TextFormatting;
import javax.annotation.Nonnull;
import java.util.List;
import java.util.ArrayList;
import net.minecraft.client.gui.FontRenderer;
import slimeknights.mantle.client.book.data.element.TextData;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class TextDataRenderer
{
    @Deprecated
    public static String drawText(final int x, final int y, final int boxWidth, final int boxHeight, final TextData[] data, final int mouseX, final int mouseY, final FontRenderer fr) {
        final List<String> tooltip = new ArrayList<String>();
        final String action = drawText(x, y, boxWidth, boxHeight, data, mouseX, mouseY, fr, tooltip);
        if (tooltip.size() > 0) {
            drawTooltip(tooltip, mouseX, mouseY, fr);
        }
        return action;
    }
    
    public static String drawText(final int x, int y, final int boxWidth, final int boxHeight, final TextData[] data, final int mouseX, final int mouseY, final FontRenderer fr, @Nonnull final List<String> tooltip) {
        String action = "";
        int atX = x;
        int atY = y;
        float prevScale = 1.0f;
        for (final TextData item : data) {
            int box1W = 9999;
            final int box1H = y + fr.field_78288_b;
            int box2Y = 9999;
            int box3X = 9999;
            int box3Y = 9999;
            if (item != null && item.text != null) {
                if (!item.text.isEmpty()) {
                    if (item.text.equals("\n")) {
                        atX = x;
                        atY += fr.field_78288_b;
                    }
                    else {
                        if (item.paragraph) {
                            atX = x;
                            atY += (int)(fr.field_78288_b * 2 * prevScale);
                        }
                        prevScale = item.scale;
                        String modifiers = "";
                        modifiers += TextFormatting.func_96300_b(item.color);
                        if (item.bold) {
                            modifiers += TextFormatting.BOLD;
                        }
                        if (item.italic) {
                            modifiers += TextFormatting.ITALIC;
                        }
                        if (item.underlined) {
                            modifiers += TextFormatting.UNDERLINE;
                        }
                        if (item.strikethrough) {
                            modifiers += TextFormatting.STRIKETHROUGH;
                        }
                        if (item.obfuscated) {
                            modifiers += TextFormatting.OBFUSCATED;
                        }
                        final String text = translateString(item.text);
                        final String[] split = cropStringBySize(text, modifiers, boxWidth, boxHeight - (atY - y), boxWidth - (atX - x), fr, item.scale);
                        final int box1X = atX;
                        final int box1Y = atY;
                        final int box2X = x;
                        final int box2W = x + boxWidth;
                        for (int i = 0; i < split.length; ++i) {
                            if (i == split.length - 1) {
                                box3X = atX;
                                box3Y = atY;
                            }
                            final String s = split[i];
                            drawScaledString(fr, modifiers + s, (float)atX, (float)atY, 0, item.dropshadow, item.scale);
                            if (i < split.length - 1) {
                                atY += fr.field_78288_b;
                                atX = x;
                            }
                            if (i == 0) {
                                box2Y = atY;
                                if (atX == x) {
                                    box1W = x + boxWidth;
                                }
                                else {
                                    box1W = atX;
                                }
                            }
                        }
                        final int box2H = atY;
                        atX += (int)(fr.func_78256_a(split[split.length - 1]) * item.scale);
                        if (atX - x >= boxWidth) {
                            atX = x;
                            atY += (int)(fr.field_78288_b * item.scale);
                        }
                        final int box3W = atX;
                        final int box3H = (int)(atY + fr.field_78288_b * item.scale);
                        if (item.tooltip != null && item.tooltip.length > 0 && ((mouseX >= box1X && mouseX <= box1W && mouseY >= box1Y && mouseY <= box1H && box1X != box1W && box1Y != box1H) || (mouseX >= box2X && mouseX <= box2W && mouseY >= box2Y && mouseY <= box2H && box2X != box2W && box2Y != box2H) || (mouseX >= box3X && mouseX <= box3W && mouseY >= box3Y && mouseY <= box3H && box3X != box3W && box1Y != box3H))) {
                            tooltip.addAll(Arrays.asList(item.tooltip));
                        }
                        if (item.action != null && !item.action.isEmpty() && ((mouseX >= box1X && mouseX <= box1W && mouseY >= box1Y && mouseY <= box1H && box1X != box1W && box1Y != box1H) || (mouseX >= box2X && mouseX <= box2W && mouseY >= box2Y && mouseY <= box2H && box2X != box2W && box2Y != box2H) || (mouseX >= box3X && mouseX <= box3W && mouseY >= box3Y && mouseY <= box3H && box3X != box3W && box1Y != box3H))) {
                            action = item.action;
                        }
                        if (atY >= y + boxHeight) {
                            fr.func_175065_a("...", (float)atX, (float)atY, 0, item.dropshadow);
                            break;
                        }
                        y = atY;
                    }
                }
            }
        }
        if (GuiBook.debug && action != null && !action.isEmpty()) {
            tooltip.add("");
            tooltip.add(TextFormatting.GRAY + "Action: " + action);
        }
        return action;
    }
    
    public static String translateString(String s) {
        String loc;
        for (s = s.replace("$$(", "$\u0000(").replace(")$$", ")\u0000$"); s.contains("$(") && s.contains(")$") && s.indexOf("$(") < s.indexOf(")$"); s = s.replace("$(" + loc + ")$", I18n.func_135052_a(loc, new Object[0]))) {
            loc = s.substring(s.indexOf("$(") + 2, s.indexOf(")$"));
        }
        if (s.indexOf("$(") > s.indexOf(")$") || s.contains(")$")) {
            Mantle.logger.error("[Books] [TextDataRenderer] Detected unbalanced localization symbols \"$(\" and \")$\" in string: \"" + s + "\".");
        }
        return s.replace("$\u0000(", "$(").replace(")\u0000$", ")$");
    }
    
    public static String[] cropStringBySize(final String s, final String modifiers, final int width, final int height, final FontRenderer fr, final float scale) {
        return cropStringBySize(s, modifiers, width, height, width, fr, scale);
    }
    
    public static String[] cropStringBySize(String s, final String modifiers, final int width, final int height, final int firstWidth, final FontRenderer fr, final float scale) {
        int curWidth = 0;
        int curHeight = (int)(fr.field_78288_b * scale);
        for (int i = 0; i < s.length(); ++i) {
            curWidth += (int)(fr.func_78256_a(modifiers + Character.toString(s.charAt(i))) * scale);
            if (s.charAt(i) == '\n' || (curHeight == (int)(fr.field_78288_b * scale) && curWidth > firstWidth) || (curHeight != (int)(fr.field_78288_b * scale) && curWidth > width)) {
                final int oldI = i;
                while (i >= 0 && s.charAt(i) != ' ') {
                    --i;
                }
                if (i <= 0) {
                    i = oldI;
                }
                s = s.substring(0, i).trim() + "\r" + s.substring(i + ((i != oldI) ? 1 : 0)).trim();
                ++i;
                curWidth = 0;
                curHeight += (int)(fr.field_78288_b * scale);
                if (curHeight >= height) {
                    return s.substring(0, i).trim().split("\r");
                }
            }
        }
        return s.split("\r");
    }
    
    public static void drawTooltip(final List<String> textLines, final int mouseX, final int mouseY, final FontRenderer font) {
        GuiUtils.drawHoveringText((List)textLines, mouseX, mouseY, GuiBook.PAGE_WIDTH, GuiBook.PAGE_HEIGHT, GuiBook.PAGE_WIDTH, font);
        RenderHelper.func_74518_a();
    }
    
    public static void drawScaledString(final FontRenderer font, final String text, final float x, final float y, final int color, final boolean dropShadow, final float scale) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(x, y, 0.0f);
        GlStateManager.func_179152_a(scale, scale, 1.0f);
        font.func_175065_a(text, 0.0f, 0.0f, color, dropShadow);
        GlStateManager.func_179121_F();
    }
    
    private static void drawGradientRect(final int left, final int top, final int right, final int bottom, final int startColor, final int endColor) {
        final float f = (startColor >> 24 & 0xFF) / 255.0f;
        final float f2 = (startColor >> 16 & 0xFF) / 255.0f;
        final float f3 = (startColor >> 8 & 0xFF) / 255.0f;
        final float f4 = (startColor & 0xFF) / 255.0f;
        final float f5 = (endColor >> 24 & 0xFF) / 255.0f;
        final float f6 = (endColor >> 16 & 0xFF) / 255.0f;
        final float f7 = (endColor >> 8 & 0xFF) / 255.0f;
        final float f8 = (endColor & 0xFF) / 255.0f;
        GlStateManager.func_179090_x();
        GlStateManager.func_179118_c();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        GlStateManager.func_179103_j(7425);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexBuffer = tessellator.func_178180_c();
        vertexBuffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        vertexBuffer.func_181662_b((double)right, (double)top, 0.0).func_181666_a(f2, f3, f4, f).func_181675_d();
        vertexBuffer.func_181662_b((double)left, (double)top, 0.0).func_181666_a(f2, f3, f4, f).func_181675_d();
        vertexBuffer.func_181662_b((double)left, (double)bottom, 0.0).func_181666_a(f6, f7, f8, f5).func_181675_d();
        vertexBuffer.func_181662_b((double)right, (double)bottom, 0.0).func_181666_a(f6, f7, f8, f5).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179141_d();
        GlStateManager.func_179098_w();
    }
}
