// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.container;

import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import thelm.packagedauto.slot.SlotPreview;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.InventoryPlayer;
import thelm.packagedauto.tile.TileBase;

public class ContainerAmountSpecifying extends ContainerTileBase<TileBase>
{
    public ContainerAmountSpecifying(final InventoryPlayer playerInventory, final ItemStack stack) {
        super(playerInventory, null);
        final InventoryBasic itemInventory = new InventoryBasic("[Null]", true, 1);
        itemInventory.func_70299_a(0, ItemHandlerHelper.copyStackWithSize(stack, 1));
        this.func_75146_a((Slot)new SlotPreview((IInventory)itemInventory, 0, 89, 48));
    }
    
    @Override
    public int getPlayerInvX() {
        return 0;
    }
    
    @Override
    public int getPlayerInvY() {
        return 0;
    }
    
    @Override
    public int getSizeInventory() {
        return 0;
    }
}
