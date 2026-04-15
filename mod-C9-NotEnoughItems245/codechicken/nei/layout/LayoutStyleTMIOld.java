// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.layout;

import codechicken.lib.gui.GuiDraw;
import net.minecraft.client.gui.inventory.GuiContainer;
import codechicken.nei.widget.Button;
import codechicken.nei.LayoutManager;
import codechicken.lib.vec.Rectangle4i;

public class LayoutStyleTMIOld extends LayoutStyleDefault
{
    public static final Rectangle4i stateOff;
    public static final Rectangle4i stateOn;
    public static final Rectangle4i stateDisabled;
    int stateButtonCount;
    int clickButtonCount;
    
    @Override
    public String getName() {
        return "oldtmi";
    }
    
    @Override
    public void init() {
        LayoutManager.delete.icon = new Rectangle4i(24, 12, 12, 12);
        LayoutManager.gamemode.icons[0] = new Rectangle4i(12, 12, 12, 12);
        LayoutManager.gamemode.icons[1] = new Rectangle4i(36, 12, 12, 12);
        LayoutManager.gamemode.icons[2] = new Rectangle4i(48, 12, 12, 12);
        LayoutManager.rain.icon = new Rectangle4i(0, 12, 12, 12);
        LayoutManager.magnet.icon = new Rectangle4i(60, 24, 12, 12);
        LayoutManager.timeButtons[0].icon = new Rectangle4i(12, 24, 12, 12);
        LayoutManager.timeButtons[1].icon = new Rectangle4i(0, 24, 12, 12);
        LayoutManager.timeButtons[2].icon = new Rectangle4i(24, 24, 12, 12);
        LayoutManager.timeButtons[3].icon = new Rectangle4i(36, 24, 12, 12);
        LayoutManager.heal.icon = new Rectangle4i(48, 24, 12, 12);
        LayoutManager.dropDown.x = 93;
    }
    
    @Override
    public void reset() {
        final int n = 0;
        this.clickButtonCount = n;
        this.stateButtonCount = n;
    }
    
    @Override
    public void layoutButton(final Button button) {
        final int offsetx = 2;
        final int offsety = 2;
        if ((button.state & 0x4) != 0x0) {
            button.x = offsetx + this.stateButtonCount * 22;
            button.y = offsety;
            ++this.stateButtonCount;
        }
        else {
            button.x = offsetx + this.clickButtonCount % 4 * 22;
            button.y = offsety + (1 + this.clickButtonCount / 4) * 17;
            ++this.clickButtonCount;
        }
        button.h = 14;
        button.w = button.contentWidth() + 2;
        if ((button.state & 0x4) != 0x0) {
            button.w += LayoutStyleTMIOld.stateOff.w;
        }
    }
    
    @Override
    public void drawBackground(final GuiContainer gui) {
        if (this.clickButtonCount == 0 && this.stateButtonCount == 0) {
            return;
        }
        int maxx = Math.max(this.stateButtonCount, this.clickButtonCount);
        if (maxx > 4) {
            maxx = 4;
        }
        final int maxy = (this.clickButtonCount == 0) ? 1 : (this.clickButtonCount / 4 + 2);
        GuiDraw.drawRect(0, 0, 2 + 22 * maxx, 1 + maxy * 17, -16777216);
    }
    
    @Override
    public void drawButton(final Button b, final int mousex, final int mousey) {
        int cwidth = b.contentWidth();
        if ((b.state & 0x4) != 0x0) {
            cwidth += LayoutStyleTMIOld.stateOff.w;
        }
        final int textx = b.x + (b.w - cwidth) / 2;
        final int texty = b.y + (b.h - 8) / 2;
        GuiDraw.drawRect(b.x, b.y, b.w, b.h, b.contains(mousex, mousey) ? -297791480 : -301989888);
        final Rectangle4i icon = b.getRenderIcon();
        if (icon == null) {
            GuiDraw.drawString(b.getRenderLabel(), textx, texty, -1);
        }
        else {
            final int icony = b.y + (b.h - icon.h) / 2;
            LayoutManager.drawIcon(textx, icony, icon);
            if ((b.state & 0x3) == 0x2) {
                GuiDraw.drawRect(textx, icony, icon.w, icon.h, Integer.MIN_VALUE);
            }
            if ((b.state & 0x4) != 0x0) {
                Rectangle4i stateimage;
                if ((b.state & 0x3) == 0x1) {
                    stateimage = LayoutStyleTMIOld.stateOn;
                }
                else if ((b.state & 0x3) == 0x2) {
                    stateimage = LayoutStyleTMIOld.stateDisabled;
                }
                else {
                    stateimage = LayoutStyleTMIOld.stateOff;
                }
                LayoutManager.drawIcon(textx + icon.w, icony, stateimage);
            }
        }
    }
    
    @Override
    public void drawSubsetTag(final String text, final int x, final int y, final int w, final int h, final int state, final boolean mouseover) {
        GuiDraw.drawRect(x, y, w, h, mouseover ? -12578808 : -16777216);
        if (text != null) {
            int colour = -1;
            if (state == 0) {
                colour = -10481648;
            }
            else if (state == 1) {
                colour = -8359824;
            }
            GuiDraw.drawStringC(text, x, y, w, h, colour, state == 0);
        }
    }
    
    static {
        stateOff = new Rectangle4i(48, 0, 8, 12);
        stateOn = new Rectangle4i(56, 0, 8, 12);
        stateDisabled = new Rectangle4i(64, 0, 8, 12);
    }
}
