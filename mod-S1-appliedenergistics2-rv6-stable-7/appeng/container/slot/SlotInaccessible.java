// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.slot;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.item.ItemStack;

public class SlotInaccessible extends AppEngSlot
{
    private ItemStack dspStack;
    
    public SlotInaccessible(final IItemHandler i, final int slotIdx, final int x, final int y) {
        super(i, slotIdx, x, y);
        this.dspStack = ItemStack.field_190927_a;
    }
    
    @Override
    public boolean func_75214_a(final ItemStack i) {
        return false;
    }
    
    @Override
    public void func_75218_e() {
        super.func_75218_e();
        this.dspStack = ItemStack.field_190927_a;
    }
    
    @Override
    public boolean func_82869_a(final EntityPlayer par1EntityPlayer) {
        return false;
    }
    
    @Override
    public ItemStack getDisplayStack() {
        if (this.dspStack.func_190926_b()) {
            final ItemStack dsp = super.getDisplayStack();
            if (!dsp.func_190926_b()) {
                this.dspStack = dsp.func_77946_l();
            }
        }
        return this.dspStack;
    }
}
