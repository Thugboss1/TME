// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.gui;

import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.InventoryPlayer;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntitySorter;

public class ContainerSorter extends ContainerIEBase<TileEntitySorter>
{
    int slotCount;
    
    public ContainerSorter(final InventoryPlayer inventoryPlayer, final TileEntitySorter tile) {
        super(inventoryPlayer, tile);
        this.tile = (T)tile;
        for (int side = 0; side < 6; ++side) {
            for (int i = 0; i < 8; ++i) {
                final int x = 4 + side / 2 * 58 + ((i < 3) ? (i * 18) : ((i > 4) ? ((i - 5) * 18) : ((i == 3) ? 0 : 36)));
                final int y = 22 + side % 2 * 76 + ((i < 3) ? 0 : ((i > 4) ? 36 : 18));
                final int id = side * 8 + i;
                this.func_75146_a((Slot)new IESlot.Ghost(this, (IInventory)tile.filter, id, x, y));
            }
        }
        this.slotCount = 48;
        for (int j = 0; j < 3; ++j) {
            for (int k = 0; k < 9; ++k) {
                this.func_75146_a(new Slot((IInventory)inventoryPlayer, k + j * 9 + 9, 8 + k * 18, 163 + j * 18));
            }
        }
        for (int j = 0; j < 9; ++j) {
            this.func_75146_a(new Slot((IInventory)inventoryPlayer, j, 8 + j * 18, 221));
        }
    }
    
    @Override
    public boolean func_75145_c(@Nonnull final EntityPlayer player) {
        return this.tile != null && ((TileEntitySorter)this.tile).func_145831_w().func_175625_s(((TileEntitySorter)this.tile).func_174877_v()) == this.tile && player.func_70092_e(((TileEntitySorter)this.tile).func_174877_v().func_177958_n() + 0.5, ((TileEntitySorter)this.tile).func_174877_v().func_177956_o() + 0.5, ((TileEntitySorter)this.tile).func_174877_v().func_177952_p() + 0.5) <= 64.0;
    }
    
    @Nonnull
    @Override
    public ItemStack func_82846_b(final EntityPlayer player, final int slot) {
        return ItemStack.field_190927_a;
    }
}
