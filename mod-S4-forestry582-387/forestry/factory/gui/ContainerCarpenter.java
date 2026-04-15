// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.gui;

import forestry.core.network.IForestryPacketClient;
import forestry.core.network.packets.PacketItemStackDisplay;
import forestry.core.tiles.TileForestry;
import forestry.core.gui.slots.SlotCraftMatrix;
import forestry.core.gui.slots.SlotLocked;
import forestry.core.gui.slots.SlotOutput;
import forestry.core.gui.slots.SlotFiltered;
import forestry.core.gui.slots.SlotLiquidIn;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import forestry.core.gui.IContainerCrafting;
import forestry.factory.tiles.TileCarpenter;
import forestry.core.gui.ContainerLiquidTanks;

public class ContainerCarpenter extends ContainerLiquidTanks<TileCarpenter> implements IContainerCrafting
{
    private ItemStack oldCraftPreview;
    
    public ContainerCarpenter(final InventoryPlayer inventoryplayer, final TileCarpenter tile) {
        super(tile, inventoryplayer, 8, 136);
        this.oldCraftPreview = ItemStack.field_190927_a;
        for (int i = 0; i < 2; ++i) {
            for (int k = 0; k < 9; ++k) {
                this.func_75146_a(new Slot((IInventory)tile, 12 + k + i * 9, 8 + k * 18, 90 + i * 18));
            }
        }
        this.func_75146_a(new SlotLiquidIn((T)tile, 11, 120, 20));
        this.func_75146_a(new SlotFiltered((T)tile, 9, 83, 20));
        this.func_75146_a(new SlotOutput((IInventory)tile, 10, 120, 56));
        this.func_75146_a(new SlotLocked(tile.getCraftPreviewInventory(), 0, 80, 51));
        for (int l = 0; l < 3; ++l) {
            for (int k2 = 0; k2 < 3; ++k2) {
                this.func_75146_a(new SlotCraftMatrix(this, tile.getCraftingInventory(), k2 + l * 3, 10 + k2 * 18, 20 + l * 18));
            }
        }
    }
    
    @Override
    public void onCraftMatrixChanged(final IInventory iinventory, final int slot) {
        ((TileCarpenter)this.tile).checkRecipe();
    }
    
    @Override
    public void func_75142_b() {
        super.func_75142_b();
        final IInventory craftPreviewInventory = ((TileCarpenter)this.tile).getCraftPreviewInventory();
        final ItemStack newCraftPreview = craftPreviewInventory.func_70301_a(0);
        if (!ItemStack.func_77989_b(this.oldCraftPreview, newCraftPreview)) {
            this.oldCraftPreview = newCraftPreview;
            final PacketItemStackDisplay packet = new PacketItemStackDisplay((T)this.tile, newCraftPreview);
            this.sendPacketToListeners(packet);
        }
    }
    
    public TileCarpenter getCarpenter() {
        return (TileCarpenter)this.tile;
    }
}
