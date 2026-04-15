// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans.screen;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Slot;
import net.minecraftforge.items.SlotItemHandler;
import com.supermartijn642.trashcans.TrashCanTile;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;

public class EnergyTrashCanContainer extends TrashCanContainer
{
    public EnergyTrashCanContainer(final EntityPlayer player, final BlockPos pos) {
        super(player, pos, 202, 187);
    }
    
    protected void addSlots(final EntityPlayer player, final TrashCanTile tile) {
        this.func_75146_a((Slot)new SlotItemHandler(tile.ENERGY_ITEM_HANDLER, 0, 93, 25));
    }
    
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        if (index == 0) {
            if (this.func_75135_a(this.func_75139_a(index).func_75211_c(), 1, this.field_75151_b.size(), true)) {
                this.func_75139_a(index).func_75215_d(ItemStack.field_190927_a);
            }
        }
        else if (!this.func_75139_a(index).func_75211_c().func_190926_b() && this.func_75139_a(0).func_75211_c().func_190926_b() && this.func_75139_a(0).func_75214_a(this.func_75139_a(index).func_75211_c())) {
            final TrashCanTile tile = this.getObjectOrClose();
            if (tile != null) {
                this.func_75139_a(0).func_75215_d(this.func_75139_a(index).func_75211_c());
                this.func_75139_a(index).func_75215_d(ItemStack.field_190927_a);
                tile.dataChanged();
            }
        }
        return ItemStack.field_190927_a;
    }
}
