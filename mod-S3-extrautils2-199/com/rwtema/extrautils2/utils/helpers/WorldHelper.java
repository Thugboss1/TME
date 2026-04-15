// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.helpers;

import net.minecraft.block.state.IBlockState;
import java.util.Map;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import com.rwtema.extrautils2.ExtraUtils2;
import com.rwtema.extrautils2.compatibility.CompatHelper;
import net.minecraft.world.World;
import com.rwtema.extrautils2.backend.ISidedFunction;

public class WorldHelper
{
    private static final ISidedFunction<World, Float> getSunBrightness;
    
    public static float getSunBrightness(final World world) {
        if (!CompatHelper.hasSky(world)) {
            return 0.0f;
        }
        return ExtraUtils2.proxy.apply(WorldHelper.getSunBrightness, world);
    }
    
    public static float getMoonBrightness(final World world) {
        final float f = world.func_72826_c(0.0f);
        final float f2 = -(MathHelper.func_76134_b(f * 3.1415927f * 2.0f) * 2.0f + 0.2f);
        return MathHelper.func_76131_a(f2, 0.0f, 1.0f);
    }
    
    public static boolean isFullMoon(final World world) {
        return world.func_130001_d() >= 0.9f;
    }
    
    public static TileEntity getTileEntityThreadSafe(final World world, final BlockPos pos) {
        final Chunk chunk = world.func_175726_f(pos);
        final Map<BlockPos, TileEntity> map = chunk.func_177434_r();
        final TileEntity tileEntity = map.get(pos);
        if (tileEntity == null || tileEntity.func_145837_r()) {
            return null;
        }
        return tileEntity;
    }
    
    public static void markBlockForUpdate(final World world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        world.func_184138_a(pos, state, state, 0);
    }
    
    static {
        getSunBrightness = new ISidedFunction<World, Float>() {
            @Override
            public Float applyServer(final World world) {
                final float f = world.func_72826_c(0.0f);
                float f2 = 1.0f - (MathHelper.func_76134_b(f * 3.1415927f * 2.0f) * 2.0f + 0.2f);
                f2 = MathHelper.func_76131_a(f2, 0.0f, 1.0f);
                f2 = 1.0f - f2;
                f2 *= (float)(1.0 - world.func_72867_j(0.0f) * 5.0f / 16.0);
                f2 *= (float)(1.0 - world.func_72819_i(0.0f) * 5.0f / 16.0);
                return f2 * 0.8f + 0.2f;
            }
            
            @Override
            public Float applyClient(final World world) {
                return world.func_72971_b(0.0f);
            }
        };
    }
}
