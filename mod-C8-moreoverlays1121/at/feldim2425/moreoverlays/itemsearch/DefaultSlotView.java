// 
// Decompiled by Procyon v0.6.0
// 

package at.feldim2425.moreoverlays.itemsearch;

import net.minecraft.inventory.Slot;
import at.feldim2425.moreoverlays.api.itemsearch.IViewSlot;

public class DefaultSlotView implements IViewSlot
{
    private Slot slot;
    
    public DefaultSlotView(final Slot slot) {
        this.slot = slot;
    }
    
    @Override
    public Slot getSlot() {
        return this.slot;
    }
    
    @Override
    public int getRenderPosX(final int guiLeft, final int guiTop) {
        return this.slot.field_75223_e;
    }
    
    @Override
    public int getRenderPosY(final int guiLeft, final int guiTop) {
        return this.slot.field_75221_f;
    }
    
    @Override
    public boolean canSearch() {
        return true;
    }
}
