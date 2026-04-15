// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.gui.book;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiButton;

@SideOnly(Side.CLIENT)
public class GuiArrow extends GuiButton
{
    private static final int X = 412;
    public static final int WIDTH = 18;
    public static final int HEIGHT = 10;
    public ArrowType arrowType;
    public int color;
    public int hoverColor;
    
    public GuiArrow(final int buttonId, final int x, final int y, final ArrowType arrowType, final int color, final int hoverColor) {
        super(buttonId, x, y, arrowType.w, arrowType.h, "");
        this.arrowType = arrowType;
        this.color = color;
        this.hoverColor = hoverColor;
    }
    
    public void func_191745_a(@Nonnull final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m) {
            mc.func_110434_K().func_110577_a(Textures.TEX_BOOK);
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
            final int color = this.field_146123_n ? this.hoverColor : this.color;
            final float r = (color >> 16 & 0xFF) / 255.0f;
            final float g = (color >> 8 & 0xFF) / 255.0f;
            final float b = (color & 0xFF) / 255.0f;
            GlStateManager.func_179124_c(r, g, b);
            Gui.func_152125_a(this.field_146128_h, this.field_146129_i, (float)this.arrowType.x, (float)this.arrowType.y, this.field_146120_f, this.field_146121_g, this.field_146120_f, this.field_146121_g, 512.0f, 512.0f);
            this.func_146119_b(mc, mouseX, mouseY);
        }
    }
    
    public enum ArrowType
    {
        NEXT(412, 0), 
        PREV(412, 10), 
        RIGHT(412, 20), 
        LEFT(412, 30), 
        BACK_UP(412, 40, 18, 18), 
        UP(412, 58, 10, 18), 
        DOWN(422, 58, 10, 18), 
        REFRESH(412, 76, 18, 18);
        
        public final int x;
        public final int y;
        public final int w;
        public final int h;
        
        private ArrowType(final int x, final int y) {
            this(x, y, 18, 10);
        }
        
        private ArrowType(final int x, final int y, final int w, final int h) {
            this.x = x;
            this.y = y;
            this.w = w;
            this.h = h;
        }
    }
}
