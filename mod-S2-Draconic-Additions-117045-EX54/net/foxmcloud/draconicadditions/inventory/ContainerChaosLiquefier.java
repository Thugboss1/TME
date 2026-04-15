// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.inventory;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import com.brandon3055.brandonscore.inventory.SlotCheckValid;
import net.minecraft.inventory.Slot;
import com.brandon3055.brandonscore.blocks.TileBCBase;
import net.minecraft.entity.player.EntityPlayer;
import net.foxmcloud.draconicadditions.blocks.tileentity.TileChaosLiquefier;
import com.brandon3055.brandonscore.inventory.ContainerBCBase;

public class ContainerChaosLiquefier extends ContainerBCBase<TileChaosLiquefier>
{
    public ContainerChaosLiquefier(final EntityPlayer player, final TileChaosLiquefier tile) {
        super(player, (TileBCBase)tile);
        final IInventory invPlayer = (IInventory)player.field_71071_by;
        for (int x = 0; x < 9; ++x) {
            this.func_75146_a(new Slot(invPlayer, x, 8 + 18 * x, 138));
        }
        for (int y = 0; y < 3; ++y) {
            for (int x2 = 0; x2 < 9; ++x2) {
                this.func_75146_a(new Slot(invPlayer, x2 + y * 9 + 9, 8 + 18 * x2, 80 + y * 18));
            }
        }
        this.func_75146_a((Slot)new SlotCheckValid((IInventory)tile, 0, 64, 35));
    }
    
    public boolean func_75145_c(final EntityPlayer playerIn) {
        return ((TileChaosLiquefier)this.tile).func_70300_a(playerIn);
    }
    
    public ItemStack func_82846_b(final EntityPlayer player, final int i) {
        final Slot slot = this.func_75139_a(i);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack stack = slot.func_75211_c();
            final ItemStack result = stack.func_77946_l();
            if (i >= 36) {
                if (!this.func_75135_a(stack, 0, 36, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (stack.func_77973_b() == Item.func_111206_d("draconicevolution:chaos_shard") || !this.func_75135_a(stack, 36, 36 + ((TileChaosLiquefier)this.tile).func_70302_i_(), false)) {
                return ItemStack.field_190927_a;
            }
            if (stack.func_190916_E() == 0) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
            slot.func_190901_a(player, stack);
            return result;
        }
        return ItemStack.field_190927_a;
    }
}
