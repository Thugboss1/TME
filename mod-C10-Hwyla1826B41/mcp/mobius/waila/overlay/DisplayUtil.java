// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.overlay;

import net.minecraft.client.gui.Gui;
import mcp.mobius.waila.config.FormattingConfig;
import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import java.text.DecimalFormat;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.text.TextFormatting;
import java.util.List;
import mcp.mobius.waila.utils.WailaExceptionHandler;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaTooltipRenderer;
import java.util.regex.Matcher;
import mcp.mobius.waila.api.IWailaCommonAccessor;
import mcp.mobius.waila.api.impl.DataAccessorCommon;
import mcp.mobius.waila.api.impl.ModuleRegistrar;
import mcp.mobius.waila.api.SpecialChars;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.RenderItem;

public class DisplayUtil
{
    private static final String[] NUM_SUFFIXES;
    private static final int MAX_LENGTH = 4;
    protected static RenderItem renderItem;
    private static FontRenderer fontRendererObj;
    
    public static int getDisplayWidth(String s) {
        if (s == null || s.equals("")) {
            return 0;
        }
        int width = 0;
        final String[] split;
        final String[] renderSplit = split = s.split(SpecialChars.WailaSplitter);
        for (final String render : split) {
            final Matcher renderMatcher = SpecialChars.patternRender.matcher(render);
            while (renderMatcher.find()) {
                final IWailaTooltipRenderer renderer = ModuleRegistrar.instance().getTooltipRenderer(renderMatcher.group("name"));
                if (renderer != null) {
                    width += renderer.getSize(renderMatcher.group("args").split("\\+,"), DataAccessorCommon.instance).width;
                    s = s.replace(render, "");
                }
            }
        }
        final Matcher iconMatcher = SpecialChars.patternIcon.matcher(s);
        while (iconMatcher.find()) {
            width += 8;
        }
        final String stripped = stripWailaSymbols(s);
        width += DisplayUtil.fontRendererObj.func_78256_a(stripped);
        return width;
    }
    
    public static String stripSymbols(final String s) {
        return s.replaceAll(SpecialChars.patternRender.pattern(), "").replaceAll(SpecialChars.patternMinecraft.pattern(), "").replaceAll(SpecialChars.patternWaila.pattern(), "");
    }
    
    public static String stripWailaSymbols(final String s) {
        return s.replaceAll(SpecialChars.patternWaila.pattern(), "").replaceAll(SpecialChars.patternRender.pattern(), "");
    }
    
    public static void renderStack(final int x, final int y, final ItemStack stack) {
        enable3DRender();
        try {
            DisplayUtil.renderItem.func_180450_b(stack, x, y);
            final ItemStack overlayRender = stack.func_77946_l();
            overlayRender.func_190920_e(1);
            DisplayUtil.renderItem.func_180453_a(DisplayUtil.fontRendererObj, overlayRender, x, y, (String)null);
            renderStackSize(DisplayUtil.fontRendererObj, stack, x, y);
        }
        catch (final Exception e) {
            final String stackStr = (stack != null) ? stack.toString() : "NullStack";
            WailaExceptionHandler.handleErr(e, "renderStack | " + stackStr, null);
        }
        enable2DRender();
    }
    
    public static void renderStackSize(final FontRenderer fr, final ItemStack stack, final int xPosition, final int yPosition) {
        if (!stack.func_190926_b() && stack.func_190916_E() != 1) {
            String s = shortHandNumber(stack.func_190916_E());
            if (stack.func_190916_E() < 1) {
                s = TextFormatting.RED + String.valueOf(stack.func_190916_E());
            }
            GlStateManager.func_179140_f();
            GlStateManager.func_179097_i();
            GlStateManager.func_179084_k();
            fr.func_175063_a(s, (float)(xPosition + 19 - 2 - fr.func_78256_a(s)), (float)(yPosition + 6 + 3), 16777215);
            GlStateManager.func_179145_e();
            GlStateManager.func_179126_j();
            GlStateManager.func_179147_l();
        }
    }
    
    private static String shortHandNumber(final Number number) {
        String shorthand;
        for (shorthand = new DecimalFormat("##0E0").format(number), shorthand = shorthand.replaceAll("E[0-9]", DisplayUtil.NUM_SUFFIXES[Character.getNumericValue(shorthand.charAt(shorthand.length() - 1)) / 3]); shorthand.length() > 4 || shorthand.matches("[0-9]+\\.[a-z]"); shorthand = shorthand.substring(0, shorthand.length() - 2) + shorthand.substring(shorthand.length() - 1)) {}
        return shorthand;
    }
    
    public static void enable3DRender() {
        GlStateManager.func_179145_e();
        GlStateManager.func_179126_j();
    }
    
    public static void enable2DRender() {
        GlStateManager.func_179140_f();
        GlStateManager.func_179097_i();
    }
    
    public static void drawGradientRect(final int left, final int top, final int right, final int bottom, final int startColor, final int endColor) {
        final float zLevel = 0.0f;
        final float f = (startColor >> 24 & 0xFF) / 255.0f;
        final float f2 = (startColor >> 16 & 0xFF) / 255.0f;
        final float f3 = (startColor >> 8 & 0xFF) / 255.0f;
        final float f4 = (startColor & 0xFF) / 255.0f;
        final float f5 = (endColor >> 24 & 0xFF) / 255.0f;
        final float f6 = (endColor >> 16 & 0xFF) / 255.0f;
        final float f7 = (endColor >> 8 & 0xFF) / 255.0f;
        final float f8 = (endColor & 0xFF) / 255.0f;
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        GlStateManager.func_179103_j(7425);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        buffer.func_181662_b((double)(left + right), (double)top, (double)zLevel).func_181666_a(f2, f3, f4, f).func_181675_d();
        buffer.func_181662_b((double)left, (double)top, (double)zLevel).func_181666_a(f2, f3, f4, f).func_181675_d();
        buffer.func_181662_b((double)left, (double)(top + bottom), (double)zLevel).func_181666_a(f6, f7, f8, f5).func_181675_d();
        buffer.func_181662_b((double)(left + right), (double)(top + bottom), (double)zLevel).func_181666_a(f6, f7, f8, f5).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179098_w();
    }
    
    public static void drawTexturedModalRect(final int x, final int y, final int textureX, final int textureY, final int width, final int height, final int tw, final int th) {
        final float f = 0.00390625f;
        final float f2 = 0.00390625f;
        final float zLevel = 0.0f;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b((double)x, (double)(y + height), (double)zLevel).func_187315_a((double)(textureX * f), (double)((textureY + th) * f2)).func_181675_d();
        buffer.func_181662_b((double)(x + width), (double)(y + height), (double)zLevel).func_187315_a((double)((textureX + tw) * f), (double)((textureY + th) * f2)).func_181675_d();
        buffer.func_181662_b((double)(x + width), (double)y, (double)zLevel).func_187315_a((double)((textureX + tw) * f), (double)(textureY * f2)).func_181675_d();
        buffer.func_181662_b((double)x, (double)y, (double)zLevel).func_187315_a((double)(textureX * f), (double)(textureY * f2)).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public static void drawString(final String text, final int x, final int y, final int colour, final boolean shadow) {
        if (shadow) {
            DisplayUtil.fontRendererObj.func_175063_a(text, (float)x, (float)y, colour);
        }
        else {
            DisplayUtil.fontRendererObj.func_78276_b(text, x, y, colour);
        }
    }
    
    public static List<String> itemDisplayNameMultiline(final ItemStack itemstack) {
        List<String> namelist = null;
        try {
            namelist = itemstack.func_82840_a((EntityPlayer)Minecraft.func_71410_x().field_71439_g, (ITooltipFlag)ITooltipFlag.TooltipFlags.NORMAL);
        }
        catch (final Throwable t) {}
        if (namelist == null) {
            namelist = new ArrayList<String>();
        }
        if (namelist.size() == 0) {
            namelist.add("Unnamed");
        }
        if (namelist.get(0) == null || namelist.get(0).equals("")) {
            namelist.set(0, "Unnamed");
        }
        namelist.set(0, itemstack.func_77953_t().field_77937_e.toString() + namelist.get(0));
        for (int i = 1; i < namelist.size(); ++i) {
            namelist.set(i, namelist.get(i));
        }
        return namelist;
    }
    
    public static String itemDisplayNameShort(final ItemStack itemstack) {
        final List<String> list = itemDisplayNameMultiline(itemstack);
        return String.format(FormattingConfig.blockFormat, list.get(0));
    }
    
    public static void renderIcon(final int x, final int y, final int sx, final int sy, final IconUI icon) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(Gui.field_110324_m);
        if (icon == null) {
            return;
        }
        if (icon.bu != -1) {
            drawTexturedModalRect(x, y, icon.bu, icon.bv, sx, sy, icon.bsu, icon.bsv);
        }
        drawTexturedModalRect(x, y, icon.u, icon.v, sx, sy, icon.su, icon.sv);
    }
    
    static {
        NUM_SUFFIXES = new String[] { "", "k", "m", "b", "t" };
        DisplayUtil.renderItem = Minecraft.func_71410_x().func_175599_af();
        DisplayUtil.fontRendererObj = Minecraft.func_71410_x().field_71466_p;
    }
}
