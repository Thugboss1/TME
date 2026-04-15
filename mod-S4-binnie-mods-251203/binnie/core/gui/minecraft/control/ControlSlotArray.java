// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.minecraft.control;

import binnie.core.gui.minecraft.InventoryType;
import java.util.Iterator;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import binnie.core.api.gui.IWidget;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.gui.controls.core.Control;

@SideOnly(Side.CLIENT)
public class ControlSlotArray extends Control implements Iterable<ControlSlot>
{
    private List<ControlSlot> slots;
    
    private ControlSlotArray(final IWidget parent, final int x, final int y, final int columns, final int rows) {
        super(parent, x, y, columns * 18, rows * 18);
        this.slots = new ArrayList<ControlSlot>();
    }
    
    public void setItemStacks(final ItemStack[] array) {
        int i = 0;
        for (final ItemStack item : array) {
            if (i >= this.slots.size()) {
                return;
            }
            final ControlSlot controlSlot = this.slots.get(i);
            final Slot slot = controlSlot.slot;
            slot.func_75215_d(item);
            ++i;
        }
    }
    
    public ControlSlot getControlSlot(final int i) {
        return this.slots.get(i);
    }
    
    @Override
    public Iterator<ControlSlot> iterator() {
        return this.slots.iterator();
    }
    
    public static class Builder
    {
        private final IWidget parent;
        private final int x;
        private final int y;
        private final int columns;
        private final int rows;
        
        public Builder(final IWidget parent, final int x, final int y, final int columns, final int rows) {
            this.parent = parent;
            this.x = x;
            this.y = y;
            this.columns = columns;
            this.rows = rows;
        }
        
        public ControlSlotArray create(final int[] index) {
            return this.create(InventoryType.MACHINE, index);
        }
        
        public ControlSlotArray create(final InventoryType type, final int[] index) {
            final ControlSlotArray controlSlots = new ControlSlotArray(this.parent, this.x, this.y, this.columns, this.rows, null);
            int i = 0;
            for (int row = 0; row < this.rows; ++row) {
                for (int column = 0; column < this.columns; ++column) {
                    final ControlSlot.Builder slotBuilder = new ControlSlot.Builder(controlSlots, column * 18, row * 18);
                    final ControlSlot slot = slotBuilder.assign(type, index[i++]);
                    controlSlots.slots.add(slot);
                }
            }
            return controlSlots;
        }
    }
}
