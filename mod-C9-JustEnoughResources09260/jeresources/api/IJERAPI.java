// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.api;

import net.minecraft.world.World;

public interface IJERAPI
{
    IMobRegistry getMobRegistry();
    
    IWorldGenRegistry getWorldGenRegistry();
    
    IPlantRegistry getPlantRegistry();
    
    IDungeonRegistry getDungeonRegistry();
    
    World getWorld();
}
