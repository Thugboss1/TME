// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.container;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraftforge.items.SlotItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.entity.player.InventoryPlayer;
import thecodex6824.thaumicaugmentation.common.tile.TileArcaneTerraformer;
import net.minecraft.inventory.Container;

public class ContainerArcaneTerraformer extends Container
{
    protected TileArcaneTerraformer tile;
    
    public ContainerArcaneTerraformer(final InventoryPlayer inv, final TileArcaneTerraformer t) {
        this.tile = t;
        final IItemHandler inventory = this.tile.getCapability((net.minecraftforge.common.capabilities.Capability<IItemHandler>)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null);
        this.func_75146_a((Slot)new SlotItemHandler(inventory, 0, 74, 33) {
            public void func_75218_e() {
                ContainerArcaneTerraformer.this.tile.func_70296_d();
            }
        });
        for (int y = 0; y < 3; ++y) {
            for (int x = 0; x < 9; ++x) {
                this.func_75146_a(new Slot((IInventory)inv, x + y * 9 + 9, 8 + x * 18, 94 + y * 18));
            }
        }
        for (int x2 = 0; x2 < 9; ++x2) {
            this.func_75146_a(new Slot((IInventory)inv, x2, 8 + x2 * 18, 152));
        }
    }
    
    public TileArcaneTerraformer getTile() {
        return this.tile;
    }
    
    public boolean func_75145_c(final EntityPlayer playerIn) {
        return true;
    }
    
    public ItemStack func_82846_b(final EntityPlayer player, final int index) {
        ItemStack stack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(index);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack otherStack = slot.func_75211_c();
            stack = otherStack.func_77946_l();
            final int containerSlots = this.field_75151_b.size() - player.field_71071_by.field_70462_a.size();
            if (index < containerSlots) {
                if (!this.func_75135_a(otherStack, containerSlots, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(otherStack, 0, containerSlots, false)) {
                return ItemStack.field_190927_a;
            }
            if (otherStack.func_190916_E() == 0) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
            if (otherStack.func_190916_E() == stack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            slot.func_190901_a(player, otherStack);
        }
        return stack;
    }
}
