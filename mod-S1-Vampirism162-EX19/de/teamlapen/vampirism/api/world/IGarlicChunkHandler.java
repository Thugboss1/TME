// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.world;

import net.minecraft.world.World;
import javax.annotation.Nonnull;
import de.teamlapen.vampirism.api.EnumStrength;
import net.minecraft.util.math.ChunkPos;

public interface IGarlicChunkHandler
{
    void clear();
    
    @Nonnull
    EnumStrength getStrengthAtChunk(final ChunkPos p0);
    
    int registerGarlicBlock(final EnumStrength p0, final ChunkPos... p1);
    
    void removeGarlicBlock(final int p0);
    
    @Deprecated
    public interface Provider
    {
        void clear();
        
        @Nonnull
        IGarlicChunkHandler getHandler(final World p0);
    }
}
