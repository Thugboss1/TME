// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.gui;

import forestry.core.gui.slots.SlotLiquidIn;
import forestry.core.gui.slots.SlotEmptyLiquidContainerIn;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import forestry.core.gui.slots.SlotOutput;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.factory.tiles.TileStill;
import forestry.core.gui.ContainerLiquidTanks;

public class ContainerStill extends ContainerLiquidTanks<TileStill>
{
    public ContainerStill(final InventoryPlayer player, final TileStill tile) {
        super(tile, player, 8, 84);
        this.func_75146_a(new SlotOutput((IInventory)tile, 0, 150, 54));
        this.func_75146_a(new SlotEmptyLiquidContainerIn((T)tile, 1, 150, 18));
        this.func_75146_a(new SlotLiquidIn((T)tile, 2, 10, 36));
    }
}
