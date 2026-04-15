// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.gui;

import net.minecraft.inventory.Slot;
import forestry.core.gui.slots.SlotFiltered;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.apiculture.multiblock.TileAlvearySwarmer;
import forestry.core.gui.ContainerTile;

public class ContainerAlvearySwarmer extends ContainerTile<TileAlvearySwarmer>
{
    public ContainerAlvearySwarmer(final InventoryPlayer player, final TileAlvearySwarmer tile) {
        super(tile, player, 8, 87);
        this.func_75146_a(new SlotFiltered((T)tile, 0, 79, 52));
        this.func_75146_a(new SlotFiltered((T)tile, 1, 100, 39));
        this.func_75146_a(new SlotFiltered((T)tile, 2, 58, 39));
        this.func_75146_a(new SlotFiltered((T)tile, 3, 79, 26));
    }
}
