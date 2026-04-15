// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import net.minecraft.client.gui.GuiScreen;
import java.io.IOException;
import xaero.common.gui.widget.GuiWidgetButton;
import net.minecraft.client.gui.GuiButton;
import org.lwjgl.input.Mouse;
import net.minecraft.client.gui.ScaledResolution;
import xaero.common.IXaeroMinimap;
import xaero.common.gui.widget.WidgetScreen;
import xaero.common.patreon.GuiUpdateAll;

public class GuiWidgetUpdateAll extends GuiUpdateAll implements WidgetScreen
{
    private IXaeroMinimap modMain;
    private int guiScaleFactor;
    
    public GuiWidgetUpdateAll(final IXaeroMinimap modMain) {
        this.modMain = modMain;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        final ScaledResolution var3 = new ScaledResolution(this.field_146297_k);
        this.guiScaleFactor = var3.func_78325_e();
        this.modMain.getWidgetScreenHandler().initialize(this, this.field_146294_l, this.field_146295_m);
    }
    
    public void func_146276_q_() {
        super.func_146276_q_();
        final int mouseX = (int)(Mouse.getX() * (double)this.field_146294_l / this.field_146297_k.field_71443_c);
        final int mouseY = (int)(Mouse.getY() * (double)this.field_146295_m / this.field_146297_k.field_71440_d);
        this.modMain.getWidgetScreenHandler().render(this, this.field_146294_l, this.field_146295_m, mouseX, mouseY, this.guiScaleFactor);
    }
    
    @Override
    protected void func_146284_a(final GuiButton button) throws IOException {
        super.func_146284_a(button);
        if (button instanceof GuiWidgetButton) {
            this.modMain.getWidgetScreenHandler().handleButton(this, (GuiWidgetButton)button);
        }
    }
    
    public void func_73863_a(final int p_render_1_, final int p_render_2_, final float p_render_3_) {
        super.func_73863_a(p_render_1_, p_render_2_, p_render_3_);
        this.modMain.getWidgetScreenHandler().renderTooltips((GuiScreen)this, this.field_146294_l, this.field_146295_m, p_render_1_, p_render_2_, this.guiScaleFactor);
    }
    
    @Override
    public void addButtonVisible(final GuiButton button) {
        this.func_189646_b(button);
    }
    
    @Override
    public <S extends GuiScreen & WidgetScreen> S getScreen() {
        return (S)this;
    }
    
    public void func_73864_a(final int p_mouseClicked_1_, final int p_mouseClicked_3_, final int p_mouseClicked_5_) throws IOException {
        this.modMain.getWidgetScreenHandler().handleClick((GuiScreen)this, this.field_146294_l, this.field_146295_m, p_mouseClicked_1_, p_mouseClicked_3_, this.guiScaleFactor);
        super.func_73864_a(p_mouseClicked_1_, p_mouseClicked_3_, p_mouseClicked_5_);
    }
}
