// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.gui.elements;

import net.minecraft.client.gui.FontRenderer;
import org.lwjgl.input.Mouse;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import blusunrize.immersiveengineering.client.ClientUtils;
import java.util.function.Function;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiButton;

public class GuiReactiveList extends GuiButton
{
    private final GuiScreen gui;
    private String[] entries;
    private int[] padding;
    private boolean needsSlider;
    private int perPage;
    private Function<String, String> translationFunction;
    private int scrollMode;
    private float textScale;
    private boolean unicode;
    private int offset;
    private int maxOffset;
    private long prevWheelNano;
    private int targetEntry;
    private int hoverTimer;
    public int selectedOption;
    
    public GuiReactiveList(final GuiScreen gui, final int id, final int x, final int y, final int w, final int h, final String... entries) {
        super(id, x, y, w, h, "");
        this.padding = new int[] { 0, 0, 0, 0 };
        this.needsSlider = false;
        this.scrollMode = 0;
        this.textScale = 1.0f;
        this.unicode = false;
        this.prevWheelNano = 0L;
        this.targetEntry = -1;
        this.hoverTimer = 0;
        this.selectedOption = -1;
        this.gui = gui;
        this.entries = entries;
        this.recalculateEntries();
    }
    
    private void recalculateEntries() {
        this.perPage = (int)((this.field_146121_g - this.padding[0] - this.padding[1]) / (ClientUtils.mc().field_71466_p.field_78288_b * this.textScale));
        if (this.perPage < this.entries.length) {
            this.needsSlider = true;
            this.maxOffset = this.entries.length - this.perPage;
        }
        else {
            this.needsSlider = false;
        }
    }
    
    public GuiReactiveList setPadding(final int up, final int down, final int left, final int right) {
        this.padding[0] = up;
        this.padding[1] = down;
        this.padding[2] = left;
        this.padding[3] = right;
        this.recalculateEntries();
        return this;
    }
    
    public GuiReactiveList setTranslationFunc(final Function<String, String> func) {
        this.translationFunction = func;
        return this;
    }
    
    public GuiReactiveList setScrollMode(final int mode) {
        this.scrollMode = mode;
        return this;
    }
    
    public GuiReactiveList setFormatting(final float textScale, final boolean unicode) {
        this.textScale = textScale;
        this.unicode = unicode;
        this.recalculateEntries();
        return this;
    }
    
    public int getOffset() {
        return this.offset;
    }
    
    public void setOffset(final int offset) {
        this.offset = offset;
    }
    
    public int getMaxOffset() {
        return this.maxOffset;
    }
    
    public void func_191745_a(final Minecraft mc, final int mx, final int my, final float partialTicks) {
        final FontRenderer fr = ClientUtils.mc().field_71466_p;
        final boolean uni = fr.func_82883_a();
        fr.func_78264_a(this.unicode);
        final int mmY = my - this.field_146129_i;
        final int strWidth = this.field_146120_f - this.padding[2] - this.padding[3] - (this.needsSlider ? 6 : 0);
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        if (this.needsSlider) {
            ClientUtils.bindTexture("immersiveengineering:textures/gui/hud_elements.png");
            this.func_73729_b(this.field_146128_h + this.field_146120_f - 6, this.field_146129_i, 16, 136, 6, 4);
            this.func_73729_b(this.field_146128_h + this.field_146120_f - 6, this.field_146129_i + this.field_146121_g - 4, 16, 144, 6, 4);
            for (int i = 0; i < this.field_146121_g - 8; i += 2) {
                this.func_73729_b(this.field_146128_h + this.field_146120_f - 6, this.field_146129_i + 4 + i, 16, 141, 6, 2);
            }
            final int sliderSize = Math.max(6, this.field_146121_g - this.maxOffset * fr.field_78288_b);
            final float silderShift = (this.field_146121_g - sliderSize) / (float)this.maxOffset * this.offset;
            this.func_175174_a((float)(this.field_146128_h + this.field_146120_f - 5), this.field_146129_i + silderShift + 1.0f, 20, 129, 4, 2);
            this.func_175174_a((float)(this.field_146128_h + this.field_146120_f - 5), this.field_146129_i + silderShift + sliderSize - 4.0f, 20, 132, 4, 3);
            for (int j = 0; j < sliderSize - 7; ++j) {
                this.func_175174_a((float)(this.field_146128_h + this.field_146120_f - 5), this.field_146129_i + silderShift + 3.0f + j, 20, 131, 4, 1);
            }
        }
        GlStateManager.func_179152_a(this.textScale, this.textScale, 1.0f);
        this.field_146123_n = (mx >= this.field_146128_h && mx < this.field_146128_h + this.field_146120_f && my >= this.field_146129_i && my < this.field_146129_i + this.field_146121_g);
        boolean hasTarget = false;
        for (int k = 0; k < Math.min(this.perPage, this.entries.length); ++k) {
            int l = this.offset + k;
            int col = 14737632;
            final boolean selectionHover = this.field_146123_n && mmY >= k * fr.field_78288_b && mmY < (k + 1) * fr.field_78288_b;
            if (selectionHover) {
                hasTarget = true;
                if (this.targetEntry != l) {
                    this.targetEntry = l;
                    this.hoverTimer = 0;
                }
                else {
                    ++this.hoverTimer;
                }
                col = -557004;
            }
            if (l > this.entries.length - 1) {
                l = this.entries.length - 1;
            }
            String s = (this.translationFunction != null) ? this.translationFunction.apply(this.entries[l]) : this.entries[l];
            final int overLength = s.length() - fr.func_78259_e(s, strWidth);
            if (overLength > 0) {
                if (selectionHover && this.hoverTimer > 20) {
                    final int textOffset = this.hoverTimer / 10 % s.length();
                    s = s.substring(textOffset) + " " + s.substring(0, textOffset);
                }
                s = fr.func_78269_a(s, strWidth);
            }
            final float tx = (this.field_146128_h + this.padding[2]) / this.textScale;
            final float ty = (this.field_146129_i + this.padding[0] + fr.field_78288_b * k) / this.textScale;
            GlStateManager.func_179109_b(tx, ty, 0.0f);
            fr.func_175065_a(s, 0.0f, 0.0f, col, false);
            GlStateManager.func_179109_b(-tx, -ty, 0.0f);
        }
        GlStateManager.func_179152_a(1.0f / this.textScale, 1.0f / this.textScale, 1.0f);
        if (!hasTarget) {
            this.targetEntry = -1;
            this.hoverTimer = 0;
        }
        fr.func_78264_a(uni);
        final int mouseWheel = Mouse.getEventDWheel();
        if (mouseWheel != 0 && this.maxOffset > 0 && Mouse.getEventNanoseconds() != this.prevWheelNano) {
            this.prevWheelNano = Mouse.getEventNanoseconds();
            if (mouseWheel < 0 && this.offset < this.maxOffset) {
                ++this.offset;
            }
            if (mouseWheel > 0 && this.offset > 0) {
                --this.offset;
            }
        }
    }
    
    public boolean func_146116_c(final Minecraft mc, final int mx, final int my) {
        final boolean b = super.func_146116_c(mc, mx, my);
        final FontRenderer fr = ClientUtils.mc().field_71466_p;
        this.selectedOption = -1;
        if (b) {
            final int mmY = my - this.field_146129_i;
            for (int i = 0; i < Math.min(this.perPage, this.entries.length); ++i) {
                if (mmY >= i * fr.field_78288_b && mmY < (i + 1) * fr.field_78288_b) {
                    this.selectedOption = this.offset + i;
                }
            }
        }
        return this.selectedOption != -1;
    }
}
