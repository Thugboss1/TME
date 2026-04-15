// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.me;

import net.minecraft.inventory.IInventory;
import appeng.items.misc.ItemEncodedPattern;
import appeng.util.Platform;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import appeng.container.slot.AppEngSlot;

public class SlotDisconnected extends AppEngSlot
{
    private final ClientDCInternalInv mySlot;
    
    public SlotDisconnected(final ClientDCInternalInv me, final int which, final int x, final int y) {
        super((IItemHandler)me.getInventory(), which, x, y);
        this.mySlot = me;
    }
    
    @Override
    public boolean func_75214_a(final ItemStack par1ItemStack) {
        return false;
    }
    
    @Override
    public void func_75215_d(final ItemStack par1ItemStack) {
    }
    
    @Override
    public boolean func_82869_a(final EntityPlayer par1EntityPlayer) {
        return false;
    }
    
    @Override
    public ItemStack getDisplayStack() {
        if (Platform.isClient()) {
            final ItemStack is = super.func_75211_c();
            if (!is.func_190926_b() && is.func_77973_b() instanceof ItemEncodedPattern) {
                final ItemEncodedPattern iep = (ItemEncodedPattern)is.func_77973_b();
                final ItemStack out = iep.getOutput(is);
                if (!out.func_190926_b()) {
                    return out;
                }
            }
        }
        return super.func_75211_c();
    }
    
    public boolean func_75216_d() {
        return !this.func_75211_c().func_190926_b();
    }
    
    @Override
    public int func_75219_a() {
        return 0;
    }
    
    @Override
    public ItemStack func_75209_a(final int par1) {
        return ItemStack.field_190927_a;
    }
    
    public boolean func_75217_a(final IInventory inv, final int slotIn) {
        return false;
    }
    
    public ClientDCInternalInv getSlot() {
        return this.mySlot;
    }
}
