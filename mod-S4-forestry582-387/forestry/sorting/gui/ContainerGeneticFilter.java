// 
// Decompiled by Procyon v0.6.0
// 

package forestry.sorting.gui;

import forestry.core.network.IForestryPacketClient;
import forestry.sorting.network.packets.PacketGuiFilterUpdate;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.sorting.tiles.IFilterContainer;
import net.minecraft.tileentity.TileEntity;
import forestry.core.gui.ContainerTile;

public class ContainerGeneticFilter extends ContainerTile<TileEntity>
{
    private final IFilterContainer container;
    private boolean guiNeedsUpdate;
    
    public ContainerGeneticFilter(final IFilterContainer container, final InventoryPlayer playerInventory) {
        super(container.getTileEntity());
        this.guiNeedsUpdate = true;
        this.container = container;
        this.addInventory(playerInventory, 26, 140);
    }
    
    protected void addInventory(final InventoryPlayer playerInventory, final int xInv, final int yInv) {
        for (int row = 0; row < 3; ++row) {
            for (int column = 0; column < 9; ++column) {
                this.func_75146_a(new SlotGeneticFilter((IInventory)playerInventory, column + row * 9 + 9, xInv + column * 18, yInv + row * 18));
            }
        }
        for (int column2 = 0; column2 < 9; ++column2) {
            this.func_75146_a(new SlotGeneticFilter((IInventory)playerInventory, column2, xInv + column2 * 18, yInv + 58));
        }
        final IInventory buffer = this.container.getBuffer();
        if (buffer != null) {
            for (int x = 0; x < 6; ++x) {
                this.func_75146_a(new SlotFilterFacing(buffer, x, 8, 18 + x * 18));
            }
        }
    }
    
    public void setGuiNeedsUpdate(final boolean guiNeedsUpdate) {
        this.guiNeedsUpdate = guiNeedsUpdate;
    }
    
    @Override
    public void func_75142_b() {
        super.func_75142_b();
        if (this.guiNeedsUpdate) {
            final PacketGuiFilterUpdate packet = new PacketGuiFilterUpdate(this.container);
            this.sendPacketToListeners(packet);
            this.guiNeedsUpdate = false;
        }
    }
    
    public boolean hasSameTile(final ContainerGeneticFilter openContainer) {
        return this.tile == openContainer.tile;
    }
}
