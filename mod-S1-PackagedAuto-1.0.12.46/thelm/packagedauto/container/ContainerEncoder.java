// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.container;

import thelm.packagedauto.slot.SlotPreview;
import thelm.packagedauto.slot.SlotFalseCopy;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import thelm.packagedauto.slot.SlotBase;
import net.minecraft.entity.player.InventoryPlayer;
import thelm.packagedauto.inventory.InventoryEncoderPattern;
import thelm.packagedauto.tile.TileEncoder;

public class ContainerEncoder extends ContainerTileBase<TileEncoder>
{
    public InventoryEncoderPattern patternInventory;
    
    public ContainerEncoder(final InventoryPlayer playerInventory, final TileEncoder tile) {
        super(playerInventory, tile);
        this.setupSlots();
    }
    
    public void setupSlots() {
        this.field_75151_b.clear();
        this.patternInventory = ((TileEncoder)this.tile).patternInventories[((TileEncoder)this.tile).patternIndex];
        this.func_75146_a((Slot)new SlotBase((IInventory)this.inventory, 0, 8, 26));
        for (int i = 0; i < 9; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.addSlot(this.patternInventory, i * 9 + j, 8 + j * 18, 57 + i * 18);
            }
        }
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                this.addSlot(this.patternInventory, 81 + i * 3 + j, 198 + j * 18, 111 + i * 18);
            }
        }
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                this.addSlot(this.patternInventory, 90 + i * 3 + j, 198 + j * 18, 165 + i * 18);
            }
        }
        this.setupPlayerInventory();
    }
    
    public void addSlot(final InventoryEncoderPattern patternInventory, final int index, final int x, final int y) {
        if ((index < 81 || (index < 90 && patternInventory.recipeType.canSetOutput())) && patternInventory.recipeType.getEnabledSlots().contains(index)) {
            this.func_75146_a((Slot)new SlotFalseCopy((IInventory)patternInventory, index, x, y));
        }
        else {
            this.func_75146_a((Slot)new SlotPreview((IInventory)patternInventory, index, x, y));
        }
    }
    
    @Override
    public int getPlayerInvX() {
        return 49;
    }
    
    @Override
    public int getPlayerInvY() {
        return 232;
    }
    
    @Override
    public int getSizeInventory() {
        return 91;
    }
}
