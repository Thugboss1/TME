// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.slot;

import cofh.thermalfoundation.util.LexiconManager;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import cofh.thermalexpansion.block.device.TileLexicon;
import cofh.core.gui.slot.SlotFalseCopy;

public class SlotLexicon extends SlotFalseCopy
{
    protected TileLexicon myTile;
    
    public SlotLexicon(final TileLexicon tile, final int slotIndex, final int x, final int y) {
        super((IInventory)tile, slotIndex, x, y);
        this.myTile = tile;
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return stack == ItemStack.field_190927_a || (LexiconManager.validOre(stack) && !this.myTile.hasPreferredStack(stack));
    }
    
    public void func_75218_e() {
        this.myTile.updatePreferredStacks();
        this.myTile.markChunkDirty();
    }
}
