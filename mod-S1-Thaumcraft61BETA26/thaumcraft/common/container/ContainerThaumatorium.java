// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.container;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.entity.player.EntityPlayer;
import thaumcraft.common.tiles.crafting.TileThaumatorium;
import net.minecraft.inventory.Container;

public class ContainerThaumatorium extends Container
{
    private TileThaumatorium thaumatorium;
    private EntityPlayer player;
    
    public ContainerThaumatorium(final InventoryPlayer par1InventoryPlayer, final TileThaumatorium tileEntity) {
        this.player = null;
        this.player = par1InventoryPlayer.field_70458_d;
        this.thaumatorium = tileEntity;
        ((ContainerThaumatorium)(this.thaumatorium.eventHandler = this)).func_75146_a(new Slot((IInventory)tileEntity, 0, 55, 24));
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)par1InventoryPlayer, j + i * 9 + 9, 8 + j * 18, 135 + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)par1InventoryPlayer, i, 8 + i * 18, 193));
        }
        this.thaumatorium.updateRecipes(this.player);
    }
    
    public void func_75142_b() {
        super.func_75142_b();
        this.thaumatorium.updateRecipes(this.player);
    }
    
    public void func_75134_a(final EntityPlayer par1EntityPlayer) {
        super.func_75134_a(par1EntityPlayer);
        if (!this.thaumatorium.func_145831_w().field_72995_K) {
            this.thaumatorium.eventHandler = null;
        }
    }
    
    public boolean func_75145_c(final EntityPlayer par1EntityPlayer) {
        return this.thaumatorium.func_70300_a(par1EntityPlayer);
    }
    
    public ItemStack func_82846_b(final EntityPlayer par1EntityPlayer, final int par2) {
        ItemStack itemstack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(par2);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack itemstack2 = slot.func_75211_c();
            itemstack = itemstack2.func_77946_l();
            if (par2 != 0) {
                if (!this.func_75135_a(itemstack2, 0, 1, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (par2 >= 1 && par2 < 28) {
                if (!this.func_75135_a(itemstack2, 28, 37, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else {
                if (par2 >= 28 && par2 < 37 && !this.func_75135_a(itemstack2, 1, 28, false)) {
                    return ItemStack.field_190927_a;
                }
                if (!this.func_75135_a(itemstack2, 1, 37, false)) {
                    return ItemStack.field_190927_a;
                }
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
            slot.func_190901_a(par1EntityPlayer, itemstack2);
        }
        return itemstack;
    }
}
