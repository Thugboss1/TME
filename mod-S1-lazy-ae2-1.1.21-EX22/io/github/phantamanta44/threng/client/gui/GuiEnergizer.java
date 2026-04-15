// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.client.gui;

import net.minecraft.client.resources.I18n;
import io.github.phantamanta44.threng.constant.ResConst;
import io.github.phantamanta44.threng.inventory.ContainerEnergizer;
import io.github.phantamanta44.threng.client.gui.base.GuiSimpleProcessor;

public class GuiEnergizer extends GuiSimpleProcessor<ContainerEnergizer>
{
    public GuiEnergizer(final ContainerEnergizer cont) {
        super(cont, ResConst.GUI_ENERGIZER.getTexture());
    }
    
    public void drawForeground(final float partialTicks, final int mX, final int mY) {
        super.drawForeground(partialTicks, mX, mY);
        this.drawContainerName(I18n.func_135052_a("threng.container.energizer", new Object[0]));
        drawProgressBar(81, 29, ((ContainerEnergizer)this.cont).getWorkFraction());
    }
    
    public static void drawProgressBar(final int x, final int y, final float frac) {
        ResConst.GUI_ENERGIZER_PROGRESS.drawPartial(x, y, 0.0f, 0.0f, frac, 1.0f);
    }
}
