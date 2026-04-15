// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import java.util.Map;

public interface IBCoreBlock
{
    boolean hasSubItemTypes();
    
    Map<Integer, String> getNameOverrides();
    
    default boolean overrideShareTag() {
        return false;
    }
    
    default NBTTagCompound getNBTShareTag(final ItemStack stack) {
        return stack.func_77978_p();
    }
}
