// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.api.util;

import net.minecraft.util.text.TextFormatting;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import java.awt.Color;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.RenderItem;

public class GuiHelper
{
    private static final RenderItem render;
    
    public static boolean isMouseBetween(final int mouseX, final int mouseY, final int x, final int y, final int width, final int height) {
        final int xSize = x + width;
        final int ySize = y + height;
        return mouseX >= x && mouseX <= xSize && mouseY >= y && mouseY <= ySize;
    }
    
    public static void drawItemStack(final ItemStack stack, final int x, final int y) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        RenderHelper.func_74520_c();
        GlStateManager.func_179091_B();
        GlStateManager.func_179126_j();
        GuiHelper.render.func_180450_b(stack, x, y);
        GuiHelper.render.func_180453_a(Minecraft.func_71410_x().field_71466_p, stack, x, y, (String)null);
        RenderHelper.func_74518_a();
        GlStateManager.func_179121_F();
        GlStateManager.func_179140_f();
    }
    
    public static void drawScaledItemStack(final ItemStack stack, final int x, final int y, final float scale) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179152_a(scale, scale, 1.0f);
        RenderHelper.func_74520_c();
        GlStateManager.func_179091_B();
        GlStateManager.func_179126_j();
        GuiHelper.render.func_180450_b(stack, (int)(x / scale), (int)(y / scale));
        RenderHelper.func_74518_a();
        GlStateManager.func_179121_F();
    }
    
    public static void drawIconWithoutColor(final int x, final int y, final int width, final int height, final float zLevel) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        RenderHelper.func_74520_c();
        GlStateManager.func_179140_f();
        GlStateManager.func_179091_B();
        GlStateManager.func_179126_j();
        final Tessellator tessellator = Tessellator.func_178181_a();
        tessellator.func_178180_c().func_181668_a(7, DefaultVertexFormats.field_181707_g);
        tessellator.func_178180_c().func_181662_b((double)x, (double)(y + height), (double)zLevel).func_187315_a(0.0, 1.0).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)(x + width), (double)(y + height), (double)zLevel).func_187315_a(1.0, 1.0).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)(x + width), (double)y, (double)zLevel).func_187315_a(1.0, 0.0).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)x, (double)y, (double)zLevel).func_187315_a(0.0, 0.0).func_181675_d();
        tessellator.func_78381_a();
        RenderHelper.func_74518_a();
        GlStateManager.func_179121_F();
    }
    
    public static void drawIconWithColor(final int x, final int y, final int width, final int height, final float zLevel, final Color color) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        RenderHelper.func_74520_c();
        GlStateManager.func_179140_f();
        GlStateManager.func_179091_B();
        GlStateManager.func_179126_j();
        GlStateManager.func_179131_c(color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, color.getAlpha() / 255.0f);
        final Tessellator tessellator = Tessellator.func_178181_a();
        tessellator.func_178180_c().func_181668_a(7, DefaultVertexFormats.field_181707_g);
        tessellator.func_178180_c().func_181662_b((double)x, (double)(y + height), (double)zLevel).func_187315_a(0.0, 1.0).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)(x + width), (double)(y + height), (double)zLevel).func_187315_a(1.0, 1.0).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)(x + width), (double)y, (double)zLevel).func_187315_a(1.0, 0.0).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)x, (double)y, (double)zLevel).func_187315_a(0.0, 0.0).func_181675_d();
        tessellator.func_78381_a();
        RenderHelper.func_74518_a();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179121_F();
    }
    
    public static void drawSizedIconWithoutColor(final int x, final int y, final int width, final int height, final float zLevel) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179139_a(0.5, 0.5, 0.5);
        GlStateManager.func_179109_b((float)x, (float)y, zLevel);
        RenderHelper.func_74520_c();
        GlStateManager.func_179140_f();
        GlStateManager.func_179091_B();
        GlStateManager.func_179126_j();
        final Tessellator tessellator = Tessellator.func_178181_a();
        tessellator.func_178180_c().func_181668_a(7, DefaultVertexFormats.field_181707_g);
        tessellator.func_178180_c().func_181662_b((double)x, (double)(y + height), (double)zLevel).func_187315_a(0.0, 1.0).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)(x + width), (double)(y + height), (double)zLevel).func_187315_a(1.0, 1.0).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)(x + width), (double)y, (double)zLevel).func_187315_a(1.0, 0.0).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)x, (double)y, (double)zLevel).func_187315_a(0.0, 0.0).func_181675_d();
        tessellator.func_78381_a();
        RenderHelper.func_74518_a();
        GlStateManager.func_179121_F();
    }
    
    public static void drawSizedIconWithColor(final int x, final int y, final int width, final int height, final float zLevel, final Color color) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179139_a(0.5, 0.5, 0.5);
        GlStateManager.func_179131_c(color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, color.getAlpha() / 255.0f);
        GlStateManager.func_179109_b((float)x, (float)y, zLevel);
        RenderHelper.func_74520_c();
        GlStateManager.func_179140_f();
        GlStateManager.func_179091_B();
        GlStateManager.func_179126_j();
        final Tessellator tessellator = Tessellator.func_178181_a();
        tessellator.func_178180_c().func_181668_a(7, DefaultVertexFormats.field_181707_g);
        tessellator.func_178180_c().func_181662_b((double)x, (double)(y + height), (double)zLevel).func_187315_a(0.0, 1.0).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)(x + width), (double)(y + height), (double)zLevel).func_187315_a(1.0, 1.0).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)(x + width), (double)y, (double)zLevel).func_187315_a(1.0, 0.0).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)x, (double)y, (double)zLevel).func_187315_a(0.0, 0.0).func_181675_d();
        tessellator.func_78381_a();
        RenderHelper.func_74518_a();
        GlStateManager.func_179121_F();
    }
    
    public static List<String> getTooltip(final ItemStack stack) {
        final Minecraft mc = Minecraft.func_71410_x();
        final List<String> list = stack.func_82840_a((EntityPlayer)mc.field_71439_g, (ITooltipFlag)(mc.field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL));
        for (int k = 0; k < list.size(); ++k) {
            if (k == 0) {
                list.set(k, stack.func_77953_t().field_77937_e + list.get(k));
            }
            else {
                list.set(k, TextFormatting.GRAY + list.get(k));
            }
        }
        return list;
    }
    
    static {
        render = Minecraft.func_71410_x().func_175599_af();
    }
}
