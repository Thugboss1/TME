// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.container.device;

import cofh.thermalexpansion.init.TEItems;
import net.minecraft.item.ItemStack;
import cofh.core.gui.slot.SlotRemoveOnly;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import cofh.core.gui.slot.SlotValidated;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.thermalexpansion.block.device.TileMobCatcher;
import cofh.core.gui.slot.ISlotValidator;
import cofh.core.gui.container.ContainerTileAugmentable;

public class ContainerMobCatcher extends ContainerTileAugmentable implements ISlotValidator
{
    TileMobCatcher myTile;
    
    public ContainerMobCatcher(final InventoryPlayer inventory, final TileEntity tile) {
        super(inventory, tile);
        this.myTile = (TileMobCatcher)tile;
        this.func_75146_a((Slot)new SlotValidated((ISlotValidator)this, (IInventory)this.myTile, 0, 35, 35));
        this.func_75146_a((Slot)new SlotRemoveOnly((IInventory)this.myTile, 1, 107, 26));
        this.func_75146_a((Slot)new SlotRemoveOnly((IInventory)this.myTile, 2, 125, 26));
        this.func_75146_a((Slot)new SlotRemoveOnly((IInventory)this.myTile, 3, 107, 44));
        this.func_75146_a((Slot)new SlotRemoveOnly((IInventory)this.myTile, 4, 125, 44));
    }
    
    public boolean isItemValid(final ItemStack stack) {
        return stack.func_77973_b().equals(TEItems.itemMorb);
    }
}
