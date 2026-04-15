// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.me;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import appeng.api.storage.data.IAEFluidStack;
import net.minecraftforge.items.IItemHandler;
import appeng.fluids.container.slots.IMEFluidSlot;
import net.minecraftforge.items.SlotItemHandler;

public class SlotFluidME extends SlotItemHandler implements IMEFluidSlot
{
    private InternalFluidSlotME slot;
    
    public SlotFluidME(final InternalFluidSlotME slot) {
        super((IItemHandler)null, 0, slot.getxPosition(), slot.getyPosition());
        this.slot = slot;
    }
    
    public IAEFluidStack getAEFluidStack() {
        if (this.slot.hasPower()) {
            return this.slot.getAEStack();
        }
        return null;
    }
    
    public boolean func_75214_a(final ItemStack par1ItemStack) {
        return false;
    }
    
    @Nonnull
    public ItemStack func_75211_c() {
        return ItemStack.field_190927_a;
    }
    
    public boolean func_75216_d() {
        return this.slot.hasPower() && this.getAEFluidStack() != null;
    }
    
    public void func_75215_d(final ItemStack par1ItemStack) {
    }
    
    public int func_75219_a() {
        return 0;
    }
    
    @Nonnull
    public ItemStack func_75209_a(final int par1) {
        return ItemStack.field_190927_a;
    }
    
    public boolean func_75217_a(final IInventory inv, final int slotIn) {
        return false;
    }
    
    public boolean func_82869_a(final EntityPlayer par1EntityPlayer) {
        return false;
    }
}
