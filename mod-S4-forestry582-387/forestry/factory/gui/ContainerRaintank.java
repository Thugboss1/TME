// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.gui;

import java.util.Iterator;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.inventory.IInventory;
import forestry.core.gui.slots.SlotOutput;
import net.minecraft.inventory.Slot;
import forestry.core.gui.slots.SlotEmptyLiquidContainerIn;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.factory.tiles.TileRaintank;
import forestry.core.gui.ContainerLiquidTanks;

public class ContainerRaintank extends ContainerLiquidTanks<TileRaintank>
{
    public ContainerRaintank(final InventoryPlayer player, final TileRaintank tile) {
        super(tile, player, 8, 84);
        this.func_75146_a(new SlotEmptyLiquidContainerIn((T)tile, 0, 116, 19));
        this.func_75146_a(new SlotOutput((IInventory)tile, 1, 116, 55));
    }
    
    @SideOnly(Side.CLIENT)
    public void func_75137_b(final int messageId, final int data) {
        super.func_75137_b(messageId, data);
        ((TileRaintank)this.tile).getGUINetworkData(messageId, data);
    }
    
    @Override
    public void func_75142_b() {
        super.func_75142_b();
        for (final IContainerListener crafter : this.field_75149_d) {
            ((TileRaintank)this.tile).sendGUINetworkData(this, crafter);
        }
    }
}
