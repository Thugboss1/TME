// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.gui;

import java.util.Iterator;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.gui.slots.SlotLiquidIn;
import forestry.core.gui.slots.SlotEmptyLiquidContainerIn;
import net.minecraft.inventory.IInventory;
import forestry.core.gui.slots.SlotOutput;
import net.minecraft.inventory.Slot;
import forestry.core.gui.slots.SlotFiltered;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.factory.tiles.TileFermenter;
import forestry.core.gui.ContainerLiquidTanks;

public class ContainerFermenter extends ContainerLiquidTanks<TileFermenter>
{
    public ContainerFermenter(final InventoryPlayer player, final TileFermenter fermenter) {
        super(fermenter, player, 8, 84);
        this.func_75146_a(new SlotFiltered((T)fermenter, 0, 85, 23));
        this.func_75146_a(new SlotFiltered((T)fermenter, 1, 75, 57));
        this.func_75146_a(new SlotOutput((IInventory)fermenter, 2, 150, 58));
        this.func_75146_a(new SlotEmptyLiquidContainerIn((T)fermenter, 3, 150, 22));
        this.func_75146_a(new SlotLiquidIn((T)fermenter, 4, 10, 40));
    }
    
    @SideOnly(Side.CLIENT)
    public void func_75137_b(final int messageId, final int data) {
        super.func_75137_b(messageId, data);
        ((TileFermenter)this.tile).getGUINetworkData(messageId, data);
    }
    
    @Override
    public void func_75142_b() {
        super.func_75142_b();
        for (final IContainerListener crafter : this.field_75149_d) {
            ((TileFermenter)this.tile).sendGUINetworkData(this, crafter);
        }
    }
}
