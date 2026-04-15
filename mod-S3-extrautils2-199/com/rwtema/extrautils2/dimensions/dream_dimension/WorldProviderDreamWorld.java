// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.dimensions.dream_dimension;

import net.minecraft.world.gen.IChunkGenerator;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.dimensions.DimensionEntry;
import com.rwtema.extrautils2.dimensions.XUWorldProvider;

public class WorldProviderDreamWorld extends XUWorldProvider
{
    public WorldProviderDreamWorld() {
        super(null);
    }
    
    public int func_76557_i() {
        return 16;
    }
    
    @Nonnull
    public ChunkProviderDream createChunkGenerator() {
        return new ChunkProviderDream(this.field_76579_a);
    }
}
