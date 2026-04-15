// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.config;

import java.awt.Point;
import java.util.List;
import java.util.LinkedList;
import codechicken.lib.gui.GuiDraw;
import net.minecraft.client.gui.GuiScreen;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.translation.I18n;
import codechicken.lib.gui.GuiWidget;
import java.awt.Rectangle;
import codechicken.lib.gui.GuiCCButton;
import codechicken.lib.gui.GuiScreenWidget;

public abstract class GuiOptionPane extends GuiScreenWidget
{
    public ScrollPane pane;
    public GuiCCButton backButton;
    
    public abstract int contentHeight();
    
    public abstract void drawContent(final int p0, final int p1, final float p2);
    
    public Rectangle drawBounds() {
        final Rectangle windowBounds;
        final Rectangle w = windowBounds = this.pane.windowBounds();
        windowBounds.y -= this.pane.scrolledPixels();
        return w;
    }
    
    public void func_73866_w_() {
        this.xSize = this.field_146294_l;
        this.ySize = this.field_146295_m;
        super.func_73866_w_();
        if (this.pane != null) {
            this.pane.resize();
            this.backButton.width = Math.min(200, this.field_146294_l - 40);
            this.backButton.x = (this.field_146294_l - this.backButton.width) / 2;
            this.backButton.y = this.field_146295_m - 25;
        }
    }
    
    public void addWidgets() {
        this.add((GuiWidget)(this.pane = new ScrollPane()));
        this.add((GuiWidget)(this.backButton = new GuiCCButton(0, 0, 0, 20, I18n.func_74838_a("nei.options.back")).setActionCommand("back")));
        this.func_73866_w_();
    }
    
    public void actionPerformed(final String ident, final Object... params) {
        if (ident.equals("back")) {
            Minecraft.func_71410_x().func_147108_a(this.getParentScreen());
        }
    }
    
    public void func_73869_a(final char c, final int keycode) throws IOException {
        if (keycode == 1 || keycode == 14) {
            Minecraft.func_71410_x().func_147108_a(this.getParentScreen());
            return;
        }
        super.func_73869_a(c, keycode);
    }
    
    public abstract GuiScreen getParentScreen();
    
    public void drawBackground() {
        this.func_146276_q_();
    }
    
    public void drawForeground() {
        this.func_73732_a(this.field_146289_q, this.getTitle(), this.field_146294_l / 2, 6, -1);
        this.drawTooltip();
    }
    
    public void drawTooltip() {
        final Point mouse = GuiDraw.getMousePosition();
        GuiDraw.drawMultiLineTip(mouse.x + 12, mouse.y - 12, (List)this.handleTooltip(mouse.x, mouse.y, new LinkedList<String>()));
    }
    
    public List<String> handleTooltip(final int mx, final int my, final List<String> tooltip) {
        return tooltip;
    }
    
    public abstract String getTitle();
    
    public boolean func_73868_f() {
        return false;
    }
    
    public class ScrollPane extends OptionScrollPane
    {
        public int contentHeight() {
            return GuiOptionPane.this.contentHeight();
        }
        
        public void drawContent(final int mx, final int my, final float frame) {
            GuiOptionPane.this.drawContent(mx, my, frame);
        }
    }
}
