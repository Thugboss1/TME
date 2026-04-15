// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import net.minecraft.inventory.Slot;
import appeng.container.slot.SlotRestrictedInput;
import appeng.api.parts.IPart;
import net.minecraft.tileentity.TileEntity;
import appeng.tile.storage.TileDrive;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.container.AEBaseContainer;

public class ContainerDrive extends AEBaseContainer
{
    public ContainerDrive(final InventoryPlayer ip, final TileDrive drive) {
        super(ip, drive, null);
        for (int y = 0; y < 5; ++y) {
            for (int x = 0; x < 2; ++x) {
                this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.STORAGE_CELLS, drive.getInternalInventory(), x + y * 2, 71 + x * 18, 14 + y * 18, this.getInventoryPlayer()));
            }
        }
        this.bindPlayerInventory(ip, 0, 117);
    }
}
