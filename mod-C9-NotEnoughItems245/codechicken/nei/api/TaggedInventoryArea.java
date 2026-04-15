// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.api;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import java.util.HashSet;

public class TaggedInventoryArea
{
    public HashSet<Integer> slots;
    public String tagName;
    private IInventory inventory;
    private Container container;
    
    public TaggedInventoryArea(final InventoryPlayer invPlayer) {
        this("InventoryPlayer", 0, 39, null);
        this.inventory = (IInventory)invPlayer;
    }
    
    public TaggedInventoryArea(final String name, final int first, final int last, final Container container) {
        this.slots = new HashSet<Integer>();
        this.container = container;
        this.tagName = name;
        for (int i = first; i <= last; ++i) {
            this.slots.add(i);
        }
    }
    
    public ItemStack getStackInSlot(final int i) {
        if (this.inventory != null) {
            return this.inventory.func_70301_a(i);
        }
        return this.container.func_75139_a(i).func_75211_c();
    }
    
    public boolean isContainer() {
        return this.inventory == null;
    }
}
