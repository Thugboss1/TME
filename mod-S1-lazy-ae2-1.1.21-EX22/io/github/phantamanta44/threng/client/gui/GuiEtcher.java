// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.client.gui;

import net.minecraft.client.resources.I18n;
import io.github.phantamanta44.threng.constant.ResConst;
import io.github.phantamanta44.threng.inventory.ContainerEtcher;
import io.github.phantamanta44.threng.client.gui.base.GuiSimpleProcessor;

public class GuiEtcher extends GuiSimpleProcessor<ContainerEtcher>
{
    public GuiEtcher(final ContainerEtcher cont) {
        super(cont, ResConst.GUI_ETCHER.getTexture());
    }
    
    public void drawForeground(final float partialTicks, final int mX, final int mY) {
        super.drawForeground(partialTicks, mX, mY);
        this.drawContainerName(I18n.func_135052_a("threng.container.etcher", new Object[0]));
        drawProgressBar(55, 22, ((ContainerEtcher)this.cont).getWorkFraction());
    }
    
    public static void drawProgressBar(final int x, final int y, final float frac) {
        if (frac < 0.5f) {
            final float progress = frac * 2.0f;
            ResConst.GUI_ETCHER_PRESS_TOP.drawPartial(x, y, 0.0f, 0.0f, 1.0f, progress);
            ResConst.GUI_ETCHER_PRESS_BOTTOM.drawPartial(x, y + 32, 0.0f, 1.0f - progress, 1.0f, 1.0f);
        }
        else {
            ResConst.GUI_ETCHER_PRESS_TOP.draw(x, y);
            ResConst.GUI_ETCHER_PRESS_BOTTOM.draw(x, y + 32);
            ResConst.GUI_ETCHER_PROGRESS.drawPartial(x + 29, y + 14, 0.0f, 0.0f, (frac - 0.5f) * 2.0f, 1.0f);
        }
    }
}
