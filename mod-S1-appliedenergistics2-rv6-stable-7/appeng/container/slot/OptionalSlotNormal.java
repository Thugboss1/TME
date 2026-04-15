// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.slot;

import net.minecraftforge.items.IItemHandler;

public class OptionalSlotNormal extends AppEngSlot implements IOptionalSlot
{
    private final int groupNum;
    private final IOptionalSlotHost host;
    
    public OptionalSlotNormal(final IItemHandler inv, final IOptionalSlotHost containerBus, final int slot, final int xPos, final int yPos, final int groupNum) {
        super(inv, slot, xPos, yPos);
        this.groupNum = groupNum;
        this.host = containerBus;
    }
    
    @Override
    public boolean isSlotEnabled() {
        return this.host != null && this.host.isSlotEnabled(this.groupNum);
    }
    
    @Override
    public int getSourceX() {
        return this.field_75223_e;
    }
    
    @Override
    public int getSourceY() {
        return this.field_75221_f;
    }
}
