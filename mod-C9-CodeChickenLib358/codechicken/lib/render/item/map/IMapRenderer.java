// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render.item.map;

import net.minecraft.item.ItemStack;

public interface IMapRenderer
{
    boolean shouldHandle(final ItemStack p0, final boolean p1);
    
    void renderMap(final ItemStack p0, final boolean p1);
}
