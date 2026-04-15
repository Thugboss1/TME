// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.gui.book.element;

import java.util.Iterator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import java.util.List;
import net.minecraftforge.fml.client.config.GuiUtils;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.Minecraft;
import slimeknights.mantle.client.gui.book.GuiBook;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.Gui;

@SideOnly(Side.CLIENT)
public abstract class BookElement extends Gui
{
    public GuiBook parent;
    protected Minecraft mc;
    protected TextureManager renderEngine;
    public int x;
    public int y;
    
    public BookElement(final int x, final int y) {
        this.mc = Minecraft.func_71410_x();
        this.renderEngine = this.mc.field_71446_o;
        this.x = x;
        this.y = y;
    }
    
    public abstract void draw(final int p0, final int p1, final float p2, final FontRenderer p3);
    
    public void drawOverlay(final int mouseX, final int mouseY, final float partialTicks, final FontRenderer fontRenderer) {
    }
    
    public void mouseClicked(final int mouseX, final int mouseY, final int mouseButton) {
    }
    
    public void mouseClickMove(final int mouseX, final int mouseY, final int clickedMouseButton) {
    }
    
    public void mouseReleased(final int mouseX, final int mouseY, final int clickedMouseButton) {
    }
    
    public void mouseDragged(final int clickX, final int clickY, final int mx, final int my, final int lastX, final int lastY, final int button) {
    }
    
    public void renderToolTip(final FontRenderer fontRenderer, final ItemStack stack, final int x, final int y) {
        if (stack != null) {
            final List<String> list = stack.func_82840_a((EntityPlayer)this.mc.field_71439_g, (ITooltipFlag)(this.mc.field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL));
            for (int i = 0; i < list.size(); ++i) {
                if (i == 0) {
                    list.set(i, stack.func_77953_t().field_77937_e + list.get(i));
                }
                else {
                    list.set(i, TextFormatting.GRAY + list.get(i));
                }
            }
            FontRenderer font = stack.func_77973_b().getFontRenderer(stack);
            if (font == null) {
                font = fontRenderer;
            }
            GuiUtils.drawHoveringText((List)list, x, y, GuiBook.PAGE_WIDTH, GuiBook.PAGE_HEIGHT, -1, font);
            RenderHelper.func_74518_a();
        }
    }
    
    @Deprecated
    public void drawHoveringText(final List<String> textLines, final int x, final int y, final FontRenderer font) {
        if (!textLines.isEmpty()) {
            GlStateManager.func_179097_i();
            int i = 0;
            for (final String s : textLines) {
                final int j = font.func_78256_a(s);
                if (j > i) {
                    i = j;
                }
            }
            int l1 = x + 12;
            int i2 = y - 12;
            int k = 8;
            if (textLines.size() > 1) {
                k += 2 + (textLines.size() - 1) * 10;
            }
            if (l1 + i > GuiBook.PAGE_WIDTH) {
                l1 -= 28 + i;
            }
            if (i2 + k + 6 > GuiBook.PAGE_HEIGHT) {
                i2 = GuiBook.PAGE_HEIGHT - k - 6;
            }
            final int m = -267386864;
            this.func_73733_a(l1 - 3, i2 - 4, l1 + i + 3, i2 - 3, m, m);
            this.func_73733_a(l1 - 3, i2 + k + 3, l1 + i + 3, i2 + k + 4, m, m);
            this.func_73733_a(l1 - 3, i2 - 3, l1 + i + 3, i2 + k + 3, m, m);
            this.func_73733_a(l1 - 4, i2 - 3, l1 - 3, i2 + k + 3, m, m);
            this.func_73733_a(l1 + i + 3, i2 - 3, l1 + i + 4, i2 + k + 3, m, m);
            final int i3 = 1347420415;
            final int j2 = (i3 & 0xFEFEFE) >> 1 | (i3 & 0xFF000000);
            this.func_73733_a(l1 - 3, i2 - 3 + 1, l1 - 3 + 1, i2 + k + 3 - 1, i3, j2);
            this.func_73733_a(l1 + i + 2, i2 - 3 + 1, l1 + i + 3, i2 + k + 3 - 1, i3, j2);
            this.func_73733_a(l1 - 3, i2 - 3, l1 + i + 3, i2 - 3 + 1, i3, i3);
            this.func_73733_a(l1 - 3, i2 + k + 2, l1 + i + 3, i2 + k + 3, j2, j2);
            for (int k2 = 0; k2 < textLines.size(); ++k2) {
                final String s2 = textLines.get(k2);
                font.func_175063_a(s2, (float)l1, (float)i2, -1);
                if (k2 == 0) {
                    i2 += 2;
                }
                i2 += 10;
            }
            GlStateManager.func_179126_j();
        }
    }
}
