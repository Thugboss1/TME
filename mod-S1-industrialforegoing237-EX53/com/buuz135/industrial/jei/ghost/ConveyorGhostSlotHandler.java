// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.jei.ghost;

import net.minecraft.client.gui.GuiScreen;
import java.util.Iterator;
import com.buuz135.industrial.proxy.block.filter.IFilter;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import java.util.List;
import com.buuz135.industrial.gui.conveyor.GuiConveyor;
import mezz.jei.api.gui.IGhostIngredientHandler;

public class ConveyorGhostSlotHandler implements IGhostIngredientHandler<GuiConveyor>
{
    public <I> List<IGhostIngredientHandler.Target<I>> getTargets(final GuiConveyor gui, final I ingredient, final boolean doStart) {
        final List<IGhostIngredientHandler.Target<I>> list = new ArrayList<IGhostIngredientHandler.Target<I>>();
        if (ingredient instanceof ItemStack) {
            for (final IFilter.GhostSlot ghostSlot : gui.getGhostSlots()) {
                list.add((IGhostIngredientHandler.Target<I>)ghostSlot);
            }
        }
        return list;
    }
    
    public void onComplete() {
    }
    
    public boolean shouldHighlightTargets() {
        return true;
    }
}
