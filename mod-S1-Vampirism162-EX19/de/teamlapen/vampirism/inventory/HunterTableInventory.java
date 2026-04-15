// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.inventory;

import de.teamlapen.vampirism.core.ModBlocks;
import de.teamlapen.lib.lib.inventory.InventorySlot;
import net.minecraft.item.Item;
import de.teamlapen.lib.lib.inventory.SimpleInventory;

public class HunterTableInventory extends SimpleInventory
{
    public HunterTableInventory(final Item[] items) {
        super(new InventorySlot[] { new InventorySlot(items[0], 15, 28), new InventorySlot(items[1], 42, 28), new InventorySlot(items[2], 69, 28), new InventorySlot(items[3], 96, 28) });
    }
    
    public String func_70005_c_() {
        return ModBlocks.hunter_table.func_149739_a() + ".name";
    }
}
