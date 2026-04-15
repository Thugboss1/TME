// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.common;

import net.minecraft.item.Item;

public interface IProxy
{
    void preInit();
    
    void init();
    
    void postInit();
    
    void registerItemRenderer(final Item p0, final int p1, final String p2);
}
