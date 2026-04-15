// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.client.gui;

import net.minecraft.client.resources.I18n;
import io.github.phantamanta44.threng.constant.ResConst;
import io.github.phantamanta44.threng.inventory.ContainerAggregator;
import io.github.phantamanta44.threng.client.gui.base.GuiSimpleProcessor;

public class GuiAggregator extends GuiSimpleProcessor<ContainerAggregator>
{
    public GuiAggregator(final ContainerAggregator cont) {
        super(cont, ResConst.GUI_AGGREGATOR.getTexture());
    }
    
    public void drawForeground(final float partialTicks, final int mX, final int mY) {
        super.drawForeground(partialTicks, mX, mY);
        this.drawContainerName(I18n.func_135052_a("threng.container.aggregator", new Object[0]));
        drawProgressBar(92, 36, ((ContainerAggregator)this.cont).getWorkFraction());
    }
    
    public static void drawProgressBar(final int x, final int y, final float frac) {
        ResConst.GUI_AGGREGATOR_PROGRESS.drawPartial(x, y, 0.0f, 0.0f, frac, 1.0f);
    }
}
