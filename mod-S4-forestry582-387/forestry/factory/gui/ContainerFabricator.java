// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.gui;

import java.util.Iterator;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.gui.slots.SlotCraftMatrix;
import forestry.core.gui.slots.SlotOutput;
import forestry.core.gui.slots.SlotFiltered;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.core.gui.IContainerCrafting;
import forestry.factory.tiles.TileFabricator;
import forestry.core.gui.ContainerLiquidTanks;

public class ContainerFabricator extends ContainerLiquidTanks<TileFabricator> implements IContainerCrafting
{
    public ContainerFabricator(final InventoryPlayer playerInventory, final TileFabricator tile) {
        super(tile, playerInventory, 8, 129);
        for (int i = 0; i < 2; ++i) {
            for (int k = 0; k < 9; ++k) {
                this.func_75146_a(new Slot((IInventory)tile, 3 + k + i * 9, 8 + k * 18, 84 + i * 18));
            }
        }
        this.func_75146_a(new SlotFiltered((T)tile, 0, 26, 21));
        this.func_75146_a(new SlotFiltered((T)tile, 1, 139, 17));
        this.func_75146_a(new SlotOutput((IInventory)tile, 2, 139, 53));
        for (int l = 0; l < 3; ++l) {
            for (int k = 0; k < 3; ++k) {
                this.func_75146_a(new SlotCraftMatrix(this, (IInventory)tile.getCraftingInventory(), 0 + k + l * 3, 67 + k * 18, 17 + l * 18));
            }
        }
    }
    
    @Override
    public void onCraftMatrixChanged(final IInventory iinventory, final int slot) {
    }
    
    @SideOnly(Side.CLIENT)
    public void func_75137_b(final int messageId, final int data) {
        super.func_75137_b(messageId, data);
        ((TileFabricator)this.tile).getGUINetworkData(messageId, data);
    }
    
    @Override
    public void func_75142_b() {
        super.func_75142_b();
        for (final IContainerListener crafter : this.field_75149_d) {
            ((TileFabricator)this.tile).sendGUINetworkData(this, crafter);
        }
    }
    
    public TileFabricator getFabricator() {
        return (TileFabricator)this.tile;
    }
}
