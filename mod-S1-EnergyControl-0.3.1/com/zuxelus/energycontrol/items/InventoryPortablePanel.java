// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items;

import com.zuxelus.energycontrol.items.cards.ItemCardMain;
import net.minecraft.item.ItemStack;
import com.zuxelus.zlib.items.ItemInventory;

public class InventoryPortablePanel extends ItemInventory
{
    public static final byte SLOT_CARD = 0;
    public static final byte SLOT_UPGRADE_RANGE = 1;
    
    public InventoryPortablePanel(final ItemStack parent, final String name) {
        super(parent, name);
    }
    
    public int func_70302_i_() {
        return 2;
    }
    
    public boolean isItemValid(final int index, final ItemStack stack) {
        switch (index) {
            case 0: {
                return ItemCardMain.isCard(stack);
            }
            case 1: {
                return stack.func_77973_b() instanceof ItemUpgrade && stack.func_77952_i() == 0;
            }
            default: {
                return false;
            }
        }
    }
}
