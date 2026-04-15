// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.inventory.container;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.world.IBlockAccess;
import mekanism.common.util.MekanismUtils;
import javax.annotation.Nonnull;
import mekanism.generators.common.item.ItemHohlraum;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import net.minecraft.entity.player.InventoryPlayer;
import mekanism.generators.common.tile.reactor.TileEntityReactorController;
import mekanism.common.inventory.container.ContainerMekanism;

public class ContainerReactorController extends ContainerMekanism<TileEntityReactorController>
{
    public ContainerReactorController(final InventoryPlayer inventory, final TileEntityReactorController tile) {
        super((TileEntityContainerBlock)tile, inventory);
    }
    
    protected void addSlots() {
        this.func_75146_a((Slot)new SlotReactor((IInventory)this.tileEntity, 0, 80, 39));
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer player, final int slotID) {
        ItemStack stack = ItemStack.field_190927_a;
        final Slot currentSlot = this.field_75151_b.get(slotID);
        if (currentSlot != null && currentSlot.func_75216_d()) {
            final ItemStack slotStack = currentSlot.func_75211_c();
            stack = slotStack.func_77946_l();
            if (slotStack.func_77973_b() instanceof ItemHohlraum) {
                if (slotID != 0) {
                    if (!this.func_75135_a(slotStack, 0, 1, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (!this.func_75135_a(slotStack, 1, this.field_75151_b.size(), false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotID >= 1 && slotID <= 27) {
                if (!this.func_75135_a(slotStack, 28, this.field_75151_b.size(), false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotID > 27) {
                if (!this.func_75135_a(slotStack, 1, 27, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(slotStack, 1, this.field_75151_b.size(), true)) {
                return ItemStack.field_190927_a;
            }
            if (slotStack.func_190916_E() == 0) {
                currentSlot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                currentSlot.func_75218_e();
            }
            if (slotStack.func_190916_E() == stack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            currentSlot.func_190901_a(player, slotStack);
        }
        return stack;
    }
    
    public class SlotReactor extends Slot
    {
        public SlotReactor(final IInventory inventory, final int index, final int x, final int y) {
            super(inventory, index, x, y);
        }
        
        @SideOnly(Side.CLIENT)
        public boolean func_111238_b() {
            return ContainerReactorController.this.tileEntity != null && MekanismUtils.isActive((IBlockAccess)((TileEntityReactorController)ContainerReactorController.this.tileEntity).func_145831_w(), ((TileEntityReactorController)ContainerReactorController.this.tileEntity).func_174877_v());
        }
    }
}
