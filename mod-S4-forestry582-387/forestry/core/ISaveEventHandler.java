// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core;

import net.minecraft.world.World;

public interface ISaveEventHandler
{
    void onWorldLoad(final World p0);
    
    void onWorldUnload(final World p0);
    
    void onWorldSave(final World p0);
}
