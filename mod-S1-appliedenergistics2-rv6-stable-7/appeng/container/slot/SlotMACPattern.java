// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.slot;

import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import appeng.container.implementations.ContainerMAC;

public class SlotMACPattern extends AppEngSlot
{
    private final ContainerMAC mac;
    
    public SlotMACPattern(final ContainerMAC mac, final IItemHandler i, final int slotIdx, final int x, final int y) {
        super(i, slotIdx, x, y);
        this.mac = mac;
    }
    
    @Override
    public boolean func_75214_a(final ItemStack i) {
        return this.mac.isValidItemForSlot(this.getSlotIndex(), i);
    }
}
