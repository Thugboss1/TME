// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.gui;

import java.util.List;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import java.awt.Color;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.gui.GuiScreen;

public class GuiBase extends GuiScreen
{
    public int guiLeft;
    public int guiTop;
    public int xSize;
    public int ySize;
    public EntityPlayer player;
    public ItemStack bookStack;
    public float publicZLevel;
    
    public GuiBase(final EntityPlayer player, final ItemStack bookStack) {
        this.xSize = 192;
        this.ySize = 192;
        this.player = player;
        this.bookStack = bookStack;
        this.publicZLevel = this.field_73735_i;
    }
    
    public boolean func_73868_f() {
        return false;
    }
    
    public void func_73869_a(final char typedChar, final int keyCode) {
        if (keyCode == 1 || keyCode == this.field_146297_k.field_71474_y.field_151445_Q.func_151463_i()) {
            this.field_146297_k.func_147108_a((GuiScreen)null);
            this.field_146297_k.func_71381_h();
        }
    }
    
    public void drawTexturedModalRectWithColor(final int x, final int y, final int textureX, final int textureY, final int width, final int height, final Color color) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        final float f = 0.00390625f;
        final float f2 = 0.00390625f;
        GlStateManager.func_179140_f();
        GlStateManager.func_179124_c(color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f);
        final Tessellator tessellator = Tessellator.func_178181_a();
        tessellator.func_178180_c().func_181668_a(7, DefaultVertexFormats.field_181707_g);
        tessellator.func_178180_c().func_181662_b((double)x, (double)(y + height), (double)this.field_73735_i).func_187315_a((double)(textureX * f), (double)((textureY + height) * f2)).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)(x + width), (double)(y + height), (double)this.field_73735_i).func_187315_a((double)((textureX + width) * f), (double)((textureY + height) * f2)).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)(x + width), (double)y, (double)this.field_73735_i).func_187315_a((double)((textureX + width) * f), (double)(textureY * f2)).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)x, (double)y, (double)this.field_73735_i).func_187315_a((double)(textureX * f), (double)(textureY * f2)).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179084_k();
        GlStateManager.func_179121_F();
    }
    
    public void func_73732_a(final FontRenderer fontRendererObj, final String string, final int x, final int y, final int color) {
        RenderHelper.func_74518_a();
        fontRendererObj.func_78276_b(string, x - fontRendererObj.func_78256_a(string) / 2, y, color);
        RenderHelper.func_74518_a();
    }
    
    public void drawCenteredStringWithShadow(final FontRenderer fontRendererObj, final String string, final int x, final int y, final int color) {
        super.func_73732_a(fontRendererObj, string, x, y, color);
    }
    
    public void func_73729_b(final int x, final int y, final int textureX, final int textureY, final int width, final int height) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        super.func_73729_b(x, y, textureX, textureY, width, height);
        GlStateManager.func_179121_F();
    }
    
    public void drawHoveringText(final List<String> list, final int x, final int y, final FontRenderer font) {
        GlStateManager.func_179140_f();
        RenderHelper.func_74518_a();
        super.drawHoveringText((List)list, x, y, font);
        RenderHelper.func_74519_b();
        GlStateManager.func_179145_e();
    }
    
    public void func_146283_a(final List<String> list, final int x, final int y) {
        GlStateManager.func_179140_f();
        RenderHelper.func_74518_a();
        super.func_146283_a((List)list, x, y);
        RenderHelper.func_74519_b();
        GlStateManager.func_179145_e();
    }
    
    public void func_146285_a(final ItemStack stack, final int x, final int y) {
        super.func_146285_a(stack, x, y);
    }
    
    public void func_146281_b() {
        super.func_146281_b();
    }
}
