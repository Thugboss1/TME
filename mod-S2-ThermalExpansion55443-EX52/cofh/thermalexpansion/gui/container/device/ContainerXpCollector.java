// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.container.device;

import cofh.thermalexpansion.util.managers.device.XpCollectorManager;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import cofh.core.gui.slot.SlotValidated;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.thermalexpansion.block.device.TileXpCollector;
import cofh.core.gui.slot.ISlotValidator;
import cofh.core.gui.container.ContainerTileAugmentable;

public class ContainerXpCollector extends ContainerTileAugmentable implements ISlotValidator
{
    TileXpCollector myTile;
    
    public ContainerXpCollector(final InventoryPlayer inventory, final TileEntity tile) {
        super(inventory, tile);
        this.myTile = (TileXpCollector)tile;
        this.func_75146_a((Slot)new SlotValidated((ISlotValidator)this, (IInventory)this.myTile, 0, 35, 35));
    }
    
    public boolean isItemValid(final ItemStack stack) {
        return XpCollectorManager.getCatalystFactor(stack) > 0;
    }
}
