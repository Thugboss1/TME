// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.compatibility;

import net.minecraft.world.World;
import net.minecraft.world.gen.ChunkGeneratorFlat;

public class ChunkProviderFlatCompat extends ChunkGeneratorFlat
{
    public ChunkProviderFlatCompat(final World worldIn, final long seed, final boolean generateStructures, final String flatGeneratorSettings) {
        super(worldIn, seed, generateStructures, flatGeneratorSettings);
    }
}
