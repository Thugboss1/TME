// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.container;

import javax.annotation.Nonnull;
import net.minecraftforge.items.SlotItemHandler;
import hellfirepvp.modularmachinery.common.item.ItemBlueprint;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Slot;
import hellfirepvp.modularmachinery.common.tiles.TileMachineController;

public class ContainerController extends ContainerBase<TileMachineController>
{
    private final Slot slotBlueprint;
    
    public ContainerController(final TileMachineController owner, final EntityPlayer opening) {
        super(owner, opening);
        this.slotBlueprint = this.func_75146_a((Slot)new SlotBlueprint((IItemHandler)owner.getInventory().asGUIAccess(), 0, 151, 8));
    }
    
    @Override
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        ItemStack itemstack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(index);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack itemstack2 = slot.func_75211_c();
            itemstack = itemstack2.func_77946_l();
            if (index >= 0 && index < 36 && !itemstack2.func_190926_b() && itemstack2.func_77973_b() instanceof ItemBlueprint) {
                final Slot sb = this.field_75151_b.get(this.slotBlueprint.field_75222_d);
                if (!sb.func_75216_d() && !this.func_75135_a(itemstack2, sb.field_75222_d, sb.field_75222_d + 1, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            if (index >= 0 && index < 27) {
                if (!this.func_75135_a(itemstack2, 27, 36, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (index >= 27 && index < 36) {
                if (!this.func_75135_a(itemstack2, 0, 27, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(itemstack2, 0, 36, false)) {
                return ItemStack.field_190927_a;
            }
            if (itemstack2.func_190916_E() == 0) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
            if (itemstack2.func_190916_E() == itemstack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            slot.func_190901_a(playerIn, itemstack2);
        }
        return itemstack;
    }
    
    public static class SlotBlueprint extends SlotItemHandler
    {
        public SlotBlueprint(final IItemHandler itemHandler, final int index, final int xPosition, final int yPosition) {
            super(itemHandler, index, xPosition, yPosition);
        }
        
        public boolean func_75214_a(@Nonnull final ItemStack stack) {
            return stack.func_77973_b() instanceof ItemBlueprint && super.func_75214_a(stack);
        }
    }
}
