// 
// Decompiled by Procyon v0.6.0
// 

package at.feldim2425.moreoverlays.api.itemsearch;

import java.util.Iterator;
import at.feldim2425.moreoverlays.itemsearch.DefaultSlotView;
import net.minecraft.inventory.Slot;
import net.minecraft.client.gui.inventory.GuiContainer;
import java.util.ArrayList;

public class SlotHandler
{
    public static final SlotHandler INSTANCE;
    private ArrayList<IOverrideSlotPos> overrides;
    
    public SlotHandler() {
        this.overrides = new ArrayList<IOverrideSlotPos>();
    }
    
    public void addPositionOverride(final IOverrideSlotPos slotPos) {
        if (this.overrides.contains(slotPos) || slotPos instanceof GuiContainer) {
            return;
        }
        this.overrides.add(slotPos);
    }
    
    public IViewSlot getViewSlot(final GuiContainer container, final Slot slot) {
        if (container instanceof IOverrideSlotPos) {
            final IViewSlot slot2 = ((IOverrideSlotPos)container).getSlot(container, slot);
            if (slot2 != null) {
                return slot2;
            }
        }
        else if (!this.overrides.isEmpty()) {
            for (final IOverrideSlotPos override : this.overrides) {
                final IViewSlot slot3 = override.getSlot(container, slot);
                if (slot3 != null) {
                    return slot3;
                }
            }
        }
        return new DefaultSlotView(slot);
    }
    
    static {
        INSTANCE = new SlotHandler();
    }
}
