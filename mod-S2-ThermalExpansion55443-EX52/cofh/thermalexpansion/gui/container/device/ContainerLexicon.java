// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.container.device;

import cofh.core.util.helpers.ItemHelper;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.gui.slot.SlotLexicon;
import cofh.core.gui.slot.SlotRemoveOnly;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import cofh.core.gui.slot.SlotValidated;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.thermalexpansion.block.device.TileLexicon;
import cofh.core.gui.slot.ISlotValidator;
import cofh.core.gui.container.ContainerTileAugmentable;

public class ContainerLexicon extends ContainerTileAugmentable implements ISlotValidator
{
    TileLexicon myTile;
    
    public ContainerLexicon(final InventoryPlayer inventory, final TileEntity tile) {
        super(inventory, tile);
        this.myTile = (TileLexicon)tile;
        this.func_75146_a((Slot)new SlotValidated((ISlotValidator)this, (IInventory)this.myTile, 0, 26, 35));
        this.func_75146_a((Slot)new SlotRemoveOnly((IInventory)this.myTile, 1, 134, 35));
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                this.func_75146_a((Slot)new SlotLexicon(this.myTile, 2 + j + i * 3, 62 + j * 18, 17 + i * 18));
            }
        }
    }
    
    public boolean isItemValid(final ItemStack stack) {
        return this.myTile.hasPreferredStack(stack) && !ItemHelper.itemsIdentical(stack, this.myTile.getPreferredStack(stack));
    }
}
