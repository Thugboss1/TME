// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.slot;

import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.items.IItemHandler;

public class OptionalSlotRestrictedInput extends SlotRestrictedInput
{
    private final int groupNum;
    private final IOptionalSlotHost host;
    
    public OptionalSlotRestrictedInput(final PlacableItemType valid, final IItemHandler i, final IOptionalSlotHost host, final int slotIndex, final int x, final int y, final int grpNum, final InventoryPlayer invPlayer) {
        super(valid, i, slotIndex, x, y, invPlayer);
        this.groupNum = grpNum;
        this.host = host;
    }
    
    @Override
    public boolean isSlotEnabled() {
        return this.host != null && this.host.isSlotEnabled(this.groupNum);
    }
}
