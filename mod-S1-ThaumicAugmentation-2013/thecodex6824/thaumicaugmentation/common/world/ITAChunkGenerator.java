// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.world;

import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.gen.IChunkGenerator;

public interface ITAChunkGenerator extends IChunkGenerator
{
    void populatePrimerWithHeightmap(final int p0, final int p1, final ChunkPrimer p2);
}
