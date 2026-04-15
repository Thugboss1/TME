// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.world.feature;

import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockStone;
import net.minecraft.init.Blocks;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import java.util.function.Supplier;
import java.util.function.Predicate;
import net.minecraft.block.state.IBlockState;
import java.util.function.UnaryOperator;
import net.minecraft.world.gen.feature.WorldGenerator;

public final class FeatureVein extends WorldGenerator
{
    private final UnaryOperator<IBlockState> block;
    private final int size;
    private final Predicate<IBlockState> canReplace;
    
    public FeatureVein(final Supplier<IBlockState> block, final int size) {
        this(b -> block.get(), size);
    }
    
    public FeatureVein(final UnaryOperator<IBlockState> block, final int size) {
        this(block, size, StonePredicate.create());
    }
    
    public FeatureVein(final UnaryOperator<IBlockState> block, final int size, final Predicate<IBlockState> canReplace) {
        this.block = block;
        this.size = size;
        this.canReplace = canReplace;
    }
    
    public boolean func_180709_b(final World world, final Random rng, final BlockPos pos) {
        final float yaw = rng.nextFloat() * 3.1415927f;
        final double xExtent = MathHelper.func_76126_a(yaw) * this.size / 8.0f;
        final double zExtent = MathHelper.func_76134_b(yaw) * this.size / 8.0f;
        final double startX = pos.func_177958_n() + xExtent;
        final double endX = pos.func_177958_n() - xExtent;
        final double startZ = pos.func_177952_p() + zExtent;
        final double endZ = pos.func_177952_p() - zExtent;
        final double startY = pos.func_177956_o() + rng.nextInt(3) - 2;
        final double endY = pos.func_177956_o() + rng.nextInt(3) - 2;
        for (int n = 0; n < this.size; ++n) {
            final float delta = n / (float)this.size;
            final double x = startX + (endX - startX) * delta;
            final double y = startY + (endY - startY) * delta;
            final double z = startZ + (endZ - startZ) * delta;
            final double girth = rng.nextDouble() * this.size / 16.0;
            final double xzRadius = ((MathHelper.func_76126_a(3.1415927f * delta) + 1.0f) * girth + 1.0) / 2.0;
            final double yRadius = ((MathHelper.func_76126_a(3.1415927f * delta) + 1.0f) * girth + 1.0) / 2.0;
            final int minX = MathHelper.func_76128_c(x - xzRadius);
            final int minY = MathHelper.func_76128_c(y - yRadius);
            final int minZ = MathHelper.func_76128_c(z - xzRadius);
            final int maxX = MathHelper.func_76128_c(x + xzRadius);
            final int maxY = MathHelper.func_76128_c(y + yRadius);
            final int maxZ = MathHelper.func_76128_c(z + xzRadius);
            for (int dx = minX; dx <= maxX; ++dx) {
                final double xDist = (dx + 0.5 - x) / xzRadius;
                if (xDist * xDist < 1.0) {
                    for (int dy = minY; dy <= maxY; ++dy) {
                        final double yDist = (dy + 0.5 - y) / yRadius;
                        if (xDist * xDist + yDist * yDist < 1.0) {
                            for (int dz = minZ; dz <= maxZ; ++dz) {
                                final double zDist = (dz + 0.5 - z) / xzRadius;
                                if (xDist * xDist + yDist * yDist + zDist * zDist < 1.0) {
                                    final BlockPos setPos = new BlockPos(dx, dy, dz);
                                    final IBlockState state = world.func_180495_p(setPos);
                                    if (state.func_177230_c().isReplaceableOreGen(state, (IBlockAccess)world, setPos, this.canReplace::test)) {
                                        world.func_180501_a(setPos, (IBlockState)this.block.apply(state), 2);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
    
    public static final class StonePredicate implements Predicate<IBlockState>
    {
        private StonePredicate() {
        }
        
        @Override
        public boolean test(final IBlockState state) {
            return state != null && state.func_177230_c() == Blocks.field_150348_b && ((BlockStone.EnumType)state.func_177229_b((IProperty)BlockStone.field_176247_a)).func_190912_e();
        }
        
        public static StonePredicate create() {
            return new StonePredicate();
        }
    }
}
