// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.gui;

import forestry.core.gui.slots.SlotLiquidIn;
import net.minecraft.inventory.IInventory;
import forestry.core.gui.slots.SlotOutput;
import net.minecraft.inventory.Slot;
import forestry.core.gui.slots.SlotFiltered;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.factory.tiles.TileSqueezer;
import forestry.core.gui.ContainerLiquidTanksSocketed;

public class ContainerSqueezer extends ContainerLiquidTanksSocketed<TileSqueezer>
{
    public ContainerSqueezer(final InventoryPlayer player, final TileSqueezer tile) {
        super(tile, player, 8, 84);
        for (int row = 0; row < 3; ++row) {
            for (int column = 0; column < 3; ++column) {
                this.func_75146_a(new SlotFiltered((T)tile, column + row * 3, 17 + column * 18, 21 + row * 18));
            }
        }
        this.func_75146_a(new SlotOutput((IInventory)tile, 9, 97, 60));
        this.func_75146_a(new SlotLiquidIn((T)tile, 10, 147, 24));
        this.func_75146_a(new SlotOutput((IInventory)tile, 11, 147, 60));
    }
}
