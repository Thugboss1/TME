// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.slot;

import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;

public class SlotOutput extends AppEngSlot
{
    public SlotOutput(final IItemHandler a, final int b, final int c, final int d, final int i) {
        super(a, b, c, d);
        this.setIIcon(i);
    }
    
    @Override
    public boolean func_75214_a(final ItemStack i) {
        return false;
    }
}
