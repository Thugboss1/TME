// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.world;

import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.World;

public abstract class WorldExtensionInstantiator
{
    public int instantiatorID;
    
    public abstract WorldExtension createWorldExtension(final World p0);
    
    public abstract ChunkExtension createChunkExtension(final Chunk p0, final WorldExtension p1);
    
    public WorldExtension getExtension(final World world) {
        return WorldExtensionManager.getWorldExtension(world, this.instantiatorID);
    }
}
