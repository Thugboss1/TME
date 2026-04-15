// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.world.feature;

import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public final class FeatureRange extends WorldGenerator
{
    private final WorldGenerator feature;
    private final int count;
    private final int minHeight;
    private final int maxHeight;
    
    public FeatureRange(final WorldGenerator feature, final int count, final int minHeight, final int maxHeight) {
        this.feature = feature;
        this.count = count;
        this.minHeight = minHeight;
        this.maxHeight = maxHeight;
    }
    
    public boolean func_180709_b(final World world, final Random rng, final BlockPos pos) {
        boolean result = false;
        int n = this.count;
        while (n-- > 0) {
            result |= this.feature.func_180709_b(world, rng, pos.func_177982_a(rng.nextInt(16), rng.nextInt(this.maxHeight - this.minHeight) + this.minHeight, rng.nextInt(16)));
        }
        return result;
    }
}
