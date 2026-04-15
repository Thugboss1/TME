// 
// Decompiled by Procyon v0.6.0
// 

package at.feldim2425.moreoverlays.api.itemsearch;

import net.minecraft.inventory.Slot;
import net.minecraft.client.gui.inventory.GuiContainer;

public interface IOverrideSlotPos
{
    IViewSlot getSlot(final GuiContainer p0, final Slot p1);
}
