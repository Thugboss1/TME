// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.integration;

import net.minecraft.client.gui.GuiScreen;
import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import java.util.Collections;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import java.util.ArrayList;
import java.util.List;
import com.feed_the_beast.ftblib.lib.gui.GuiContainerWrapper;
import mezz.jei.api.gui.IGhostIngredientHandler;

public class JEIGhostItemHandler implements IGhostIngredientHandler<GuiContainerWrapper>
{
    public <I> List<IGhostIngredientHandler.Target<I>> getTargets(final GuiContainerWrapper gui, final I ingredient, final boolean doStart) {
        final List<IGhostIngredientHandler.Target<I>> list = new ArrayList<IGhostIngredientHandler.Target<I>>();
        this.getTargets(list, ingredient, gui.getGui());
        Collections.reverse(list);
        return list;
    }
    
    private <I> void getTargets(final List<IGhostIngredientHandler.Target<I>> list, final Object ingredient, final Panel panel) {
        for (final Widget widget : panel.widgets) {
            if (widget.isGhostIngredientTarget(ingredient)) {
                list.add((IGhostIngredientHandler.Target<I>)new WidgetTarget(widget));
            }
            if (widget instanceof Panel) {
                this.getTargets((List<IGhostIngredientHandler.Target<Object>>)list, ingredient, (Panel)widget);
            }
        }
    }
    
    public void onComplete() {
    }
}
