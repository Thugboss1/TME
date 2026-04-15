// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import xaero.common.graphics.CursorBox;
import org.lwjgl.input.Mouse;
import net.minecraft.client.gui.GuiButton;
import xaero.common.misc.Misc;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import java.io.IOException;
import net.minecraft.client.gui.ScaledResolution;
import xaero.common.IXaeroMinimap;
import net.minecraft.client.gui.GuiScreen;

public class ScreenBase extends GuiScreen implements IScreenBase
{
    protected IXaeroMinimap modMain;
    public GuiScreen parent;
    public GuiScreen escape;
    protected boolean canSkipWorldRender;
    protected int guiScaleFactor;
    
    protected ScreenBase(final IXaeroMinimap modMain, final GuiScreen parent, final GuiScreen escape) {
        this.modMain = modMain;
        this.parent = parent;
        this.escape = escape;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        final ScaledResolution var3 = new ScaledResolution(this.field_146297_k);
        this.guiScaleFactor = var3.func_78325_e();
    }
    
    protected void onExit(final GuiScreen screen) {
        this.field_146297_k.func_147108_a(screen);
    }
    
    protected void goBack() {
        this.onExit(this.parent);
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        if (keyCode == 1) {
            this.onClose();
            if (this.field_146297_k.field_71462_r == null) {
                this.field_146297_k.func_71381_h();
            }
        }
    }
    
    public void onClose() {
        this.onExit(this.escape);
    }
    
    public void renderEscapeScreen(final int p_230430_2_, final int p_230430_3_, final float p_230430_4_) {
        if (this.escape != null) {
            this.escape.func_73863_a(p_230430_2_, p_230430_3_, p_230430_4_);
        }
        GlStateManager.func_179086_m(256);
    }
    
    public void func_146280_a(final Minecraft p_231158_1_, final int p_231158_2_, final int p_231158_3_) {
        super.func_146280_a(p_231158_1_, p_231158_2_, p_231158_3_);
        if (this.escape != null) {
            this.escape.func_146280_a(p_231158_1_, p_231158_2_, p_231158_3_);
        }
    }
    
    public boolean shouldSkipWorldRender() {
        return this.canSkipWorldRender && Misc.screenShouldSkipWorldRender(this.modMain, this.escape, true);
    }
    
    protected void renderTooltips(final int par1, final int par2, final float par3) {
        this.modMain.getWidgetScreenHandler().renderTooltips(this, this.field_146294_l, this.field_146295_m, par1, par2, this.guiScaleFactor);
        for (int k = 0; k < this.field_146292_n.size(); ++k) {
            final GuiButton b = this.field_146292_n.get(k);
            final boolean mousePressed = Mouse.isButtonDown(0);
            if (b instanceof ICanTooltip && (!(b instanceof MyOptionSlider) || !mousePressed)) {
                final ICanTooltip optionWidget = (ICanTooltip)b;
                if (par1 >= b.field_146128_h && par2 >= b.field_146129_i && par1 < b.field_146128_h + b.field_146120_f && par2 < b.field_146129_i + b.field_146121_g && optionWidget.getXaero_tooltip() != null) {
                    final CursorBox tooltip = optionWidget.getXaero_tooltip().apply(this.modMain);
                    if (tooltip != null) {
                        tooltip.drawBox(par1, par2, this.field_146294_l, this.field_146295_m);
                    }
                }
            }
        }
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        if (button instanceof GuiActionButton) {
            ((GuiActionButton)button).press();
            return;
        }
        super.func_146284_a(button);
    }
}
