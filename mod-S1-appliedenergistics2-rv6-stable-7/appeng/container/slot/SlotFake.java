// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.slot;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.items.IItemHandler;

public class SlotFake extends AppEngSlot
{
    public SlotFake(final IItemHandler inv, final int idx, final int x, final int y) {
        super(inv, idx, x, y);
    }
    
    public ItemStack func_190901_a(final EntityPlayer par1EntityPlayer, final ItemStack par2ItemStack) {
        return par2ItemStack;
    }
    
    @Override
    public ItemStack func_75209_a(final int par1) {
        return ItemStack.field_190927_a;
    }
    
    @Override
    public boolean func_75214_a(final ItemStack par1ItemStack) {
        return false;
    }
    
    @Override
    public void func_75215_d(ItemStack is) {
        if (!is.func_190926_b()) {
            is = is.func_77946_l();
        }
        super.func_75215_d(is);
    }
    
    @Override
    public boolean func_82869_a(final EntityPlayer par1EntityPlayer) {
        return false;
    }
}
