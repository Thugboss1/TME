// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.gui.book;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import slimeknights.mantle.client.book.data.BookmarkData;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.GuiButton;

public class GuiBookmark extends GuiButton
{
    private static final ResourceLocation TEX_BOOK;
    public static final int WIDTH = 31;
    public static final int HEIGHT = 9;
    public static final int TEX_X = 0;
    public static final int TEX_Y = 400;
    public static final int ADD_W = 5;
    public static final int ADD_H = 5;
    public static final int ADD_X = 32;
    public static final int ADD_Y = 402;
    public static final float TEXT_SCALE = 0.5f;
    public int type;
    public final BookmarkData data;
    
    public GuiBookmark(final BookmarkData data) {
        super(-1337, -500, -500, 31, 9, "");
        this.type = 0;
        this.data = data;
    }
    
    public void func_191745_a(@Nonnull final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m) {
            final int tex_y = 400 + 9 * this.type;
            mc.field_71446_o.func_110577_a(GuiBookmark.TEX_BOOK);
            final float r = (this.data.color >> 16 & 0xFF) / 255.0f;
            final float g = (this.data.color >> 8 & 0xFF) / 255.0f;
            final float b = (this.data.color & 0xFF) / 255.0f;
            GlStateManager.func_179124_c(r, g, b);
            Gui.func_152125_a(this.field_146128_h, this.field_146129_i, 0.0f, (float)tex_y, 31, 9, this.field_146120_f, this.field_146121_g, 512.0f, 512.0f);
            if (this.data.text != null && !this.data.text.isEmpty()) {
                TextDataRenderer.drawScaledString(mc.field_71466_p, this.data.text, (float)(this.field_146128_h + 1), this.field_146129_i + this.field_146121_g / 2 - mc.field_71466_p.field_78288_b * 0.5f / 2.0f + 1.0f, -1, true, 0.5f);
            }
            GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
            if (this.data.page.equals("ADD")) {
                Gui.func_146110_a(this.field_146128_h + this.field_146120_f / 2 - 2, this.field_146129_i + this.field_146121_g / 2 - 2, 32.0f, 402.0f, 5, 5, 512.0f, 512.0f);
            }
        }
    }
    
    static {
        TEX_BOOK = new ResourceLocation("mantle:textures/gui/book.png");
    }
}
