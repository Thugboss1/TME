// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.gui;

import net.minecraft.inventory.Slot;
import forestry.core.gui.slots.SlotLiquidIn;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.apiculture.multiblock.TileAlvearyHygroregulator;
import forestry.core.gui.ContainerLiquidTanks;

public class ContainerAlvearyHygroregulator extends ContainerLiquidTanks<TileAlvearyHygroregulator>
{
    public ContainerAlvearyHygroregulator(final InventoryPlayer playerInventory, final TileAlvearyHygroregulator tile) {
        super(tile, playerInventory, 8, 84);
        this.func_75146_a(new SlotLiquidIn((T)tile, 0, 56, 38));
    }
}
