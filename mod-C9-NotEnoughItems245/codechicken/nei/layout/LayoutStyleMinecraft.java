// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.layout;

import codechicken.lib.gui.GuiDraw;
import net.minecraft.client.renderer.GlStateManager;
import codechicken.nei.widget.Button;
import codechicken.lib.vec.Rectangle4i;
import codechicken.nei.LayoutManager;

public class LayoutStyleMinecraft extends LayoutStyleDefault
{
    int stateButtonCount;
    int clickButtonCount;
    
    @Override
    public String getName() {
        return "minecraft";
    }
    
    @Override
    public void init() {
        LayoutManager.delete.icon = new Rectangle4i(144, 12, 12, 12);
        LayoutManager.gamemode.icons[0] = new Rectangle4i(132, 12, 12, 12);
        LayoutManager.gamemode.icons[1] = new Rectangle4i(156, 12, 12, 12);
        LayoutManager.gamemode.icons[2] = new Rectangle4i(168, 12, 12, 12);
        LayoutManager.rain.icon = new Rectangle4i(120, 12, 12, 12);
        LayoutManager.magnet.icon = new Rectangle4i(180, 24, 12, 12);
        LayoutManager.timeButtons[0].icon = new Rectangle4i(132, 24, 12, 12);
        LayoutManager.timeButtons[1].icon = new Rectangle4i(120, 24, 12, 12);
        LayoutManager.timeButtons[2].icon = new Rectangle4i(144, 24, 12, 12);
        LayoutManager.timeButtons[3].icon = new Rectangle4i(156, 24, 12, 12);
        LayoutManager.heal.icon = new Rectangle4i(168, 24, 12, 12);
        LayoutManager.dropDown.x = 90;
    }
    
    @Override
    public void reset() {
        final int n = 0;
        this.clickButtonCount = n;
        this.stateButtonCount = n;
    }
    
    @Override
    public void layoutButton(final Button button) {
        if ((button.state & 0x4) != 0x0) {
            button.x = 6 + this.stateButtonCount * 20;
            button.y = 3;
            ++this.stateButtonCount;
        }
        else {
            button.x = 6 + this.clickButtonCount % 4 * 20;
            button.y = 3 + (1 + this.clickButtonCount / 4) * 18;
            ++this.clickButtonCount;
        }
        button.h = 17;
        button.w = button.contentWidth() + 6;
    }
    
    @Override
    public void drawButton(final Button b, final int mousex, final int mousey) {
        GlStateManager.func_179140_f();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        int tex;
        if ((b.state & 0x3) == 0x2) {
            tex = 0;
        }
        else if (((b.state & 0x4) == 0x0 && b.contains(mousex, mousey)) || (b.state & 0x3) == 0x1) {
            tex = 2;
        }
        else {
            tex = 1;
        }
        LayoutManager.drawButtonBackground(b.x, b.y, b.w, b.h, true, tex);
        final Rectangle4i icon = b.getRenderIcon();
        if (icon == null) {
            final int colour = (tex == 2) ? 16777120 : ((tex == 0) ? 6295568 : 14737632);
            GuiDraw.drawStringC(b.getRenderLabel(), b.x + b.w / 2, b.y + (b.h - 8) / 2, colour);
        }
        else {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            final int iconx = b.x + (b.w - icon.w) / 2;
            final int icony = b.y + (b.h - icon.h) / 2;
            LayoutManager.drawIcon(iconx, icony, icon);
        }
    }
    
    @Override
    public void drawSubsetTag(final String text, final int x, final int y, final int w, final int h, final int state, final boolean mouseover) {
        if (state == 1) {
            GlStateManager.func_179131_c(0.65f, 0.65f, 0.65f, 1.0f);
        }
        else {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
        LayoutManager.drawButtonBackground(x, y, w, h, false, (state != 0) ? 1 : 0);
        if (text != null) {
            GuiDraw.drawStringC(text, x, y, w, h, (state == 2) ? -2039584 : -6250336);
        }
    }
}
