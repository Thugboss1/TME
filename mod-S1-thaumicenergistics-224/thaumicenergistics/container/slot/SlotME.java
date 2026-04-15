// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.container.slot;

import net.minecraft.inventory.InventoryBasic;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import thaumicenergistics.client.gui.helpers.MERepo;
import net.minecraft.inventory.IInventory;
import appeng.api.storage.data.IAEStack;

public class SlotME<T extends IAEStack<T>> extends ThESlot
{
    private static IInventory EMPTY;
    private MERepo<T> repo;
    
    public SlotME(final MERepo<T> repo, final int index, final int xPosition, final int yPosition) {
        super(null, index, xPosition, yPosition, false);
        this.repo = repo;
    }
    
    public T getAEStack() {
        return this.repo.getReferenceStack(this.getSlotIndex());
    }
    
    @Override
    public ItemStack func_75211_c() {
        if (this.getAEStack() == null || this.getAEStack().asItemStackRepresentation() == null) {
            return ItemStack.field_190927_a;
        }
        return this.getAEStack().asItemStackRepresentation();
    }
    
    public boolean func_75216_d() {
        return !this.func_75211_c().func_190926_b();
    }
    
    @Override
    public void func_75215_d(final ItemStack stack) {
    }
    
    @Override
    public boolean func_75214_a(final ItemStack stack) {
        return false;
    }
    
    static {
        SlotME.EMPTY = (IInventory)new InventoryBasic("[Null]", true, 0);
    }
}
