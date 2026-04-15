// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.gravisuite.items;

import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemStack;

public class ItemAdvancedLappack extends ItemGeneralLappack
{
    public ItemAdvancedLappack() {
        super("advancedLappack", 3000000.0, 30000.0, 3);
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.UNCOMMON;
    }
}
