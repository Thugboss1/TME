// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.widgets;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiTextField;

public class MEGuiTextField extends GuiTextField
{
    private static final int PADDING = 2;
    private final int _xPos;
    private final int _yPos;
    private final int _width;
    private final int _height;
    private final int _fontPad;
    private int selectionColor;
    
    public MEGuiTextField(final FontRenderer fontRenderer, final int xPos, final int yPos, final int width, final int height) {
        super(0, fontRenderer, xPos + 2, yPos + 2, width - 4 - fontRenderer.func_78263_a('_'), height - 4);
        this.selectionColor = -16711936;
        this._fontPad = fontRenderer.func_78263_a('_');
        this._xPos = xPos;
        this._yPos = yPos;
        this._width = width;
        this._height = height;
    }
    
    public boolean func_146192_a(final int xPos, final int yPos, final int button) {
        super.func_146192_a(xPos, yPos, button);
        final boolean requiresFocus = this.isMouseIn(xPos, yPos);
        if (!this.func_146206_l()) {
            this.func_146195_b(requiresFocus);
        }
        return true;
    }
    
    public boolean isMouseIn(final int xCoord, final int yCoord) {
        final boolean withinXRange = this._xPos <= xCoord && xCoord < this._xPos + this._width;
        final boolean withinYRange = this._yPos <= yCoord && yCoord < this._yPos + this._height;
        return withinXRange && withinYRange;
    }
    
    public void selectAll() {
        this.func_146190_e(0);
        this.func_146199_i(this.func_146208_g());
    }
    
    public void setSelectionColor(final int color) {
        this.selectionColor = color;
    }
    
    public void func_146194_f() {
        if (this.func_146176_q()) {
            if (this.func_146206_l()) {
                func_73734_a(this.field_146209_f - 2 + 1, this.field_146210_g - 2 + 1, this.field_146209_f + this.field_146218_h + this._fontPad + 2 - 1, this.field_146210_g + this.field_146219_i + 2 - 1, -10461088);
            }
            else {
                func_73734_a(this.field_146209_f - 2 + 1, this.field_146210_g - 2 + 1, this.field_146209_f + this.field_146218_h + this._fontPad + 2 - 1, this.field_146210_g + this.field_146219_i + 2 - 1, -5723992);
            }
            super.func_146194_f();
        }
    }
    
    public void func_146188_c(int startX, int startY, int endX, int endY) {
        if (!this.func_146206_l()) {
            return;
        }
        if (startX < endX) {
            final int i = startX;
            startX = endX;
            endX = i;
        }
        ++startX;
        --endX;
        if (startY < endY) {
            final int j = startY;
            startY = endY;
            endY = j;
        }
        startY -= 2;
        if (endX > this.field_146209_f + this.field_146218_h) {
            endX = this.field_146209_f + this.field_146218_h;
        }
        if (startX > this.field_146209_f + this.field_146218_h) {
            startX = this.field_146209_f + this.field_146218_h;
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tessellator.func_178180_c();
        final float red = (this.selectionColor >> 16 & 0xFF) / 255.0f;
        final float blue = (this.selectionColor >> 8 & 0xFF) / 255.0f;
        final float green = (this.selectionColor & 0xFF) / 255.0f;
        final float alpha = (this.selectionColor >> 24 & 0xFF) / 255.0f;
        GlStateManager.func_179131_c(red, green, blue, alpha);
        GlStateManager.func_179090_x();
        GlStateManager.func_179115_u();
        GlStateManager.func_187422_a(GlStateManager.LogicOp.OR_REVERSE);
        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        bufferbuilder.func_181662_b((double)startX, (double)endY, 0.0).func_181675_d();
        bufferbuilder.func_181662_b((double)endX, (double)endY, 0.0).func_181675_d();
        bufferbuilder.func_181662_b((double)endX, (double)startY, 0.0).func_181675_d();
        bufferbuilder.func_181662_b((double)startX, (double)startY, 0.0).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179134_v();
        GlStateManager.func_179098_w();
    }
}
