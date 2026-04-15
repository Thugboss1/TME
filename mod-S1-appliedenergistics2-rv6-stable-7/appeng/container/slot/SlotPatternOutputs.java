// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.slot;

import net.minecraftforge.items.IItemHandler;

public class SlotPatternOutputs extends OptionalSlotFake
{
    public SlotPatternOutputs(final IItemHandler inv, final IOptionalSlotHost containerBus, final int idx, final int x, final int y, final int offX, final int offY, final int groupNum) {
        super(inv, containerBus, idx, x, y, offX, offY, groupNum);
    }
    
    @Override
    public boolean isSlotEnabled() {
        return true;
    }
    
    @Override
    public boolean shouldDisplay() {
        return super.isSlotEnabled();
    }
}
