// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.container.device;

import cofh.core.network.PacketCore;
import cofh.core.util.CoreUtils;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import cofh.core.gui.slot.SlotFalseCopy;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.util.filter.ItemFilterWrapperTile;
import cofh.thermalexpansion.block.device.TileItemCollector;
import cofh.api.core.IFilterable;
import cofh.core.gui.container.ContainerTileAugmentable;

public class ContainerItemCollectorFilter extends ContainerTileAugmentable implements IFilterable
{
    final TileItemCollector myTile;
    final ItemFilterWrapperTile filterWrapper;
    
    public ContainerItemCollectorFilter(final InventoryPlayer inventory, final TileEntity tile) {
        super(inventory, tile);
        this.myTile = (TileItemCollector)tile;
        this.filterWrapper = new ItemFilterWrapperTile((TileEntity)this.myTile, this.myTile.getFilter());
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                this.func_75146_a((Slot)new SlotFalseCopy((IInventory)this.filterWrapper, j + i * 3, 35 + j * 18, 17 + i * 18));
            }
        }
    }
    
    public void setFlag(final int flag, final boolean value) {
        this.filterWrapper.getFilter().setFlag(flag, value);
        if (CoreUtils.isClient()) {
            PacketCore.sendFilterPacketToServer(flag, value);
        }
        this.filterWrapper.func_70296_d();
    }
}
