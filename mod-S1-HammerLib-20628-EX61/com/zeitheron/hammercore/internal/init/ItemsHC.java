// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.init;

import java.util.Objects;
import java.util.HashSet;
import com.zeitheron.hammercore.internal.items.ItemWrench;
import com.zeitheron.hammercore.internal.items.ItemHammerCoreManual;
import net.minecraft.item.Item;
import java.util.Set;

public class ItemsHC
{
    public static final Set<Item> items;
    public static final Set<Item> rendered_items;
    public static final ItemHammerCoreManual MANUAL;
    public static final ItemWrench WRENCH;
    
    static {
        items = new HashSet<Item>();
        rendered_items = new HashSet<Item>();
        MANUAL = new ItemHammerCoreManual();
        WRENCH = (Objects.equals(System.getProperty("hammercore.enableWrench"), "true") ? new ItemWrench() : null);
    }
}
