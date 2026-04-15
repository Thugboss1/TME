// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.containers;

import java.util.Iterator;
import noppes.npcs.controllers.data.PlayerMailData;
import noppes.npcs.controllers.data.PlayerMail;
import noppes.npcs.controllers.data.PlayerData;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.EntityPlayer;

public class ContainerCustom extends ContainerNpcInterface
{
    private InventoryNPC inventory;
    public final int columns;
    public final int rows;
    
    public ContainerCustom(final EntityPlayer player, final int columns, final int rows) {
        super(player);
        this.columns = columns;
        this.rows = rows;
        this.inventory = new InventoryNPC("currency", columns * rows, this);
        for (int j = 0; j < rows; ++j) {
            for (int k = 0; k < columns; ++k) {
                this.func_75146_a((Slot)new SlotApi((IInventory)this.inventory, k + j * 9, 179 + k * 24, 138));
            }
        }
        for (int j = 0; j < 3; ++j) {
            for (int k = 0; k < 9; ++k) {
                this.func_75146_a(new Slot((IInventory)player.field_71071_by, k + j * 9 + 9, 28 + k * 18, 175 + j * 18));
            }
        }
        for (int j = 0; j < 9; ++j) {
            this.func_75146_a(new Slot((IInventory)player.field_71071_by, j, 28 + j * 18, 230));
        }
    }
    
    public ItemStack func_82846_b(final EntityPlayer par1EntityPlayer, final int par2) {
        ItemStack itemstack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(par2);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack itemstack2 = slot.func_75211_c();
            itemstack = itemstack2.func_77946_l();
            if (par2 < 4) {
                if (!this.func_75135_a(itemstack2, 4, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(itemstack2, 0, 4, false)) {
                return null;
            }
            if (itemstack2.func_190916_E() == 0) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
        }
        return itemstack;
    }
    
    public void func_75134_a(final EntityPlayer player) {
        super.func_75134_a(player);
        if (!player.field_70170_p.field_72995_K) {
            final PlayerMailData data = PlayerData.get(player).mailData;
            for (PlayerMail playerMail : data.playermail) {}
        }
    }
}
