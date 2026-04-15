// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.item;

import thaumicenergistics.init.ModGlobals;
import net.minecraft.item.Item;

public abstract class ItemBase extends Item
{
    public ItemBase(final String id) {
        this(id, true);
    }
    
    public ItemBase(final String id, final boolean setCreativeTab) {
        this.setRegistryName(id);
        this.func_77655_b("thaumicenergistics." + id);
        if (setCreativeTab) {
            this.func_77637_a(ModGlobals.CREATIVE_TAB);
        }
    }
}
