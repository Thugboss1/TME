// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.slot;

import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;

public class SlotFakeTypeOnly extends SlotFake
{
    public SlotFakeTypeOnly(final IItemHandler inv, final int idx, final int x, final int y) {
        super(inv, idx, x, y);
    }
    
    @Override
    public void func_75215_d(ItemStack is) {
        if (!is.func_190926_b()) {
            is = is.func_77946_l();
            if (is.func_190916_E() > 1) {
                is.func_190920_e(1);
            }
            else if (is.func_190916_E() < -1) {
                is.func_190920_e(-1);
            }
        }
        super.func_75215_d(is);
    }
}
