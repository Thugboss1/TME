// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.containers;

import noppes.npcs.NoppesUtilServer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.inventory.SlotCrafting;

public class SlotNpcCrafting extends SlotCrafting
{
    private final InventoryCrafting craftMatrix;
    
    public SlotNpcCrafting(final EntityPlayer player, final InventoryCrafting craftingInventory, final IInventory inventory, final int slotIndex, final int x, final int y) {
        super(player, craftingInventory, inventory, slotIndex, x, y);
        this.craftMatrix = craftingInventory;
    }
    
    public ItemStack func_190901_a(final EntityPlayer player, final ItemStack itemStack) {
        FMLCommonHandler.instance().firePlayerCraftingEvent(player, itemStack, (IInventory)this.craftMatrix);
        this.func_75208_c(itemStack);
        for (int i = 0; i < this.craftMatrix.func_70302_i_(); ++i) {
            final ItemStack itemstack1 = this.craftMatrix.func_70301_a(i);
            if (!NoppesUtilServer.IsItemStackNull(itemstack1)) {
                this.craftMatrix.func_70298_a(i, 1);
                if (itemstack1.func_77973_b().hasContainerItem(itemstack1)) {
                    final ItemStack itemstack2 = itemstack1.func_77973_b().getContainerItem(itemstack1);
                    if (NoppesUtilServer.IsItemStackNull(itemstack2) || !itemstack2.func_77984_f() || itemstack2.func_77952_i() <= itemstack2.func_77958_k()) {
                        if (!player.field_71071_by.func_70441_a(itemstack2)) {
                            if (NoppesUtilServer.IsItemStackNull(this.craftMatrix.func_70301_a(i))) {
                                this.craftMatrix.func_70299_a(i, itemstack2);
                            }
                            else {
                                player.func_71019_a(itemstack2, false);
                            }
                        }
                    }
                }
            }
        }
        return itemStack;
    }
}
