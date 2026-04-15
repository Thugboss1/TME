// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import forestry.core.gui.slots.SlotOutput;
import forestry.core.gui.slots.SlotLiquidIn;
import net.minecraft.inventory.IInventory;
import forestry.core.gui.slots.SlotWorking;
import net.minecraft.inventory.Slot;
import forestry.core.gui.slots.SlotFiltered;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.core.tiles.TileAnalyzer;

public class ContainerAnalyzer extends ContainerLiquidTanks<TileAnalyzer>
{
    public ContainerAnalyzer(final InventoryPlayer player, final TileAnalyzer tile) {
        super(tile, player, 8, 94);
        for (int i = 0; i < 3; ++i) {
            for (int k = 0; k < 2; ++k) {
                this.func_75146_a(new SlotFiltered((T)tile, 2 + i * 2 + k, 8 + k * 18, 28 + i * 18));
            }
        }
        this.func_75146_a(new SlotWorking((IInventory)tile, 0, 73, 59));
        this.func_75146_a(new SlotLiquidIn((T)tile, 1, 143, 24));
        for (int i = 0; i < 2; ++i) {
            for (int k = 0; k < 2; ++k) {
                this.func_75146_a(new SlotOutput((IInventory)tile, 8 + i * 2 + k, 134 + k * 18, 48 + i * 18));
            }
        }
    }
}
