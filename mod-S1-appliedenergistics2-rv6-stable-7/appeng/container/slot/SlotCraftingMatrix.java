// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.slot;

import net.minecraft.item.ItemStack;
import appeng.util.inv.WrapperInvItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.inventory.IInventory;
import appeng.container.AEBaseContainer;

public class SlotCraftingMatrix extends AppEngSlot
{
    private final AEBaseContainer c;
    private final IInventory wrappedInventory;
    
    public SlotCraftingMatrix(final AEBaseContainer c, final IItemHandler par1iInventory, final int par2, final int par3, final int par4) {
        super(par1iInventory, par2, par3, par4);
        this.c = c;
        this.wrappedInventory = (IInventory)new WrapperInvItemHandler(par1iInventory);
    }
    
    @Override
    public void clearStack() {
        super.clearStack();
        this.c.func_75130_a(this.wrappedInventory);
    }
    
    @Override
    public void func_75215_d(final ItemStack par1ItemStack) {
        super.func_75215_d(par1ItemStack);
        this.c.func_75130_a(this.wrappedInventory);
    }
    
    @Override
    public boolean isPlayerSide() {
        return true;
    }
    
    @Override
    public ItemStack func_75209_a(final int par1) {
        final ItemStack is = super.func_75209_a(par1);
        this.c.func_75130_a(this.wrappedInventory);
        return is;
    }
}
