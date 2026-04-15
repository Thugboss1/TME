// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.multiblock;

import net.minecraft.world.World;

public interface ISingleTick
{
    boolean existsYet();
    
    void singleTick();
    
    World world();
    
    boolean isOutdated();
}
