// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.client.gui.component;

import io.github.phantamanta44.threng.constant.ResConst;
import io.github.phantamanta44.threng.util.ButtonRender;
import io.github.phantamanta44.threng.util.IPaginated;
import io.github.phantamanta44.libnine.client.gui.component.GuiComponent;

public class GuiComponentPageNav extends GuiComponent
{
    private final IPaginated pageHost;
    
    public GuiComponentPageNav(final int x, final int y, final IPaginated pageHost) {
        super(x, y, 61, 11);
        this.pageHost = pageHost;
    }
    
    public void render(final float partialTicks, final int mX, final int mY, final boolean mouseOver) {
        final int pageNum = this.pageHost.getCurrentPage();
        ButtonRender.State sFirst = ButtonRender.State.NORMAL;
        ButtonRender.State sPrev = ButtonRender.State.NORMAL;
        ButtonRender.State sNext = ButtonRender.State.NORMAL;
        ButtonRender.State sLast = ButtonRender.State.NORMAL;
        if (pageNum == 0) {
            sPrev = (sFirst = ButtonRender.State.DISABLED);
        }
        else if (mouseOver) {
            if (mX < this.x + 11) {
                sFirst = ButtonRender.State.HOVERED;
            }
            else if (mX > this.x + 12 && mX < this.x + 30) {
                sPrev = ButtonRender.State.HOVERED;
            }
        }
        if (pageNum == this.pageHost.getPageCount() - 1) {
            sLast = (sNext = ButtonRender.State.DISABLED);
        }
        else if (mouseOver) {
            if (mX > this.x + 50) {
                sLast = ButtonRender.State.HOVERED;
            }
            else if (mX > this.x + 31 && mX < this.x + 49) {
                sNext = ButtonRender.State.HOVERED;
            }
        }
        ResConst.GUI_COMP_NEXT_PREV_FIRST.getSprite(sFirst).draw(this.x, this.y);
        ResConst.GUI_COMP_NEXT_PREV_PREV.getSprite(sPrev).draw(this.x + 12, this.y);
        ResConst.GUI_COMP_NEXT_PREV_NEXT.getSprite(sNext).draw(this.x + 31, this.y);
        ResConst.GUI_COMP_NEXT_PREV_LAST.getSprite(sLast).draw(this.x + 50, this.y);
    }
    
    public boolean onClick(final int mX, final int mY, final int button, final boolean mouseOver) {
        if (mouseOver) {
            if (mX < this.x + 11) {
                if (this.pageHost.getCurrentPage() > 0) {
                    this.pageHost.setPage(0);
                    playClickSound();
                    return true;
                }
            }
            else if (mX > this.x + 12 && mX < this.x + 30) {
                final int pageNum = this.pageHost.getCurrentPage();
                if (pageNum > 0) {
                    this.pageHost.setPage(pageNum - 1);
                    playClickSound();
                    return true;
                }
            }
            else if (mX > this.x + 31 && mX < this.x + 49) {
                final int pageNum = this.pageHost.getCurrentPage();
                if (pageNum < this.pageHost.getPageCount() - 1) {
                    this.pageHost.setPage(pageNum + 1);
                    playClickSound();
                    return true;
                }
            }
            else if (mX > this.x + 50) {
                final int maxPage = this.pageHost.getPageCount() - 1;
                if (this.pageHost.getCurrentPage() < maxPage) {
                    this.pageHost.setPage(maxPage);
                    playClickSound();
                    return true;
                }
            }
        }
        return false;
    }
}
