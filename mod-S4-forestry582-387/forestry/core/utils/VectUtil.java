// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import javax.annotation.Nullable;
import com.google.common.collect.AbstractIterator;
import java.util.Iterator;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import java.util.Random;

public final class VectUtil
{
    public static BlockPos getRandomPositionInArea(final Random random, final Vec3i area) {
        final int x = random.nextInt(area.func_177958_n());
        final int y = random.nextInt(area.func_177956_o());
        final int z = random.nextInt(area.func_177952_p());
        return new BlockPos(x, y, z);
    }
    
    public static BlockPos add(final Vec3i... vects) {
        int x = 0;
        int y = 0;
        int z = 0;
        for (final Vec3i vect : vects) {
            x += vect.func_177958_n();
            y += vect.func_177956_o();
            z += vect.func_177952_p();
        }
        return new BlockPos(x, y, z);
    }
    
    public static BlockPos scale(final Vec3i vect, final float factor) {
        return new BlockPos((double)(vect.func_177958_n() * factor), (double)(vect.func_177956_o() * factor), (double)(vect.func_177952_p() * factor));
    }
    
    public static EnumFacing direction(final Vec3i a, final Vec3i b) {
        final int x = Math.abs(a.func_177958_n() - b.func_177958_n());
        final int y = Math.abs(a.func_177956_o() - b.func_177956_o());
        final int z = Math.abs(a.func_177952_p() - b.func_177952_p());
        final int max = Math.max(x, Math.max(y, z));
        if (max == x) {
            return EnumFacing.EAST;
        }
        if (max == z) {
            return EnumFacing.SOUTH;
        }
        return EnumFacing.UP;
    }
    
    public static Iterator<BlockPos.MutableBlockPos> getAllInBoxFromCenterMutable(final World world, final BlockPos from, final BlockPos center, final BlockPos to) {
        final BlockPos minPos = new BlockPos(Math.min(from.func_177958_n(), to.func_177958_n()), Math.min(from.func_177956_o(), to.func_177956_o()), Math.min(from.func_177952_p(), to.func_177952_p()));
        final BlockPos maxPos = new BlockPos(Math.max(from.func_177958_n(), to.func_177958_n()), Math.max(from.func_177956_o(), to.func_177956_o()), Math.max(from.func_177952_p(), to.func_177952_p()));
        return (Iterator<BlockPos.MutableBlockPos>)new MutableBlockPosSpiralIterator(world, center, maxPos, minPos);
    }
    
    private static class MutableBlockPosSpiralIterator extends AbstractIterator<BlockPos.MutableBlockPos>
    {
        private final World world;
        private final BlockPos center;
        private final BlockPos maxPos;
        private final BlockPos minPos;
        private int spiralLayer;
        private final int maxSpiralLayers;
        private int direction;
        @Nullable
        private BlockPos.MutableBlockPos theBlockPos;
        
        public MutableBlockPosSpiralIterator(final World world, final BlockPos center, final BlockPos maxPos, final BlockPos minPos) {
            this.world = world;
            this.center = center;
            this.maxPos = maxPos;
            this.minPos = minPos;
            final int xDiameter = maxPos.func_177958_n() - minPos.func_177958_n();
            final int zDiameter = maxPos.func_177952_p() - minPos.func_177952_p();
            this.maxSpiralLayers = Math.max(xDiameter, zDiameter) / 2;
            this.spiralLayer = 1;
        }
        
        @Nullable
        protected BlockPos.MutableBlockPos computeNext() {
            BlockPos.MutableBlockPos pos;
            do {
                pos = this.nextPos();
            } while (pos != null && (pos.func_177958_n() > this.maxPos.func_177958_n() || pos.func_177956_o() > this.maxPos.func_177956_o() || pos.func_177952_p() > this.maxPos.func_177952_p() || pos.func_177958_n() < this.minPos.func_177958_n() || pos.func_177956_o() < this.minPos.func_177956_o() || pos.func_177952_p() < this.minPos.func_177952_p()));
            return pos;
        }
        
        @Nullable
        protected BlockPos.MutableBlockPos nextPos() {
            if (this.theBlockPos == null) {
                this.theBlockPos = new BlockPos.MutableBlockPos(this.center.func_177958_n(), this.maxPos.func_177956_o(), this.center.func_177952_p());
                final int y = Math.min(this.maxPos.func_177956_o(), this.world.func_175645_m((BlockPos)this.theBlockPos).func_177956_o());
                this.theBlockPos.func_185336_p(y);
                return this.theBlockPos;
            }
            if (this.spiralLayer > this.maxSpiralLayers) {
                return (BlockPos.MutableBlockPos)this.endOfData();
            }
            int x = this.theBlockPos.func_177958_n();
            int y2 = this.theBlockPos.func_177956_o();
            int z = this.theBlockPos.func_177952_p();
            if (y2 > this.minPos.func_177956_o() && y2 > 0) {
                --y2;
            }
            else {
                switch (this.direction) {
                    case 0: {
                        if (++x == this.center.func_177958_n() + this.spiralLayer) {
                            ++this.direction;
                            break;
                        }
                        break;
                    }
                    case 1: {
                        if (++z == this.center.func_177952_p() + this.spiralLayer) {
                            ++this.direction;
                            break;
                        }
                        break;
                    }
                    case 2: {
                        if (--x == this.center.func_177958_n() - this.spiralLayer) {
                            ++this.direction;
                            break;
                        }
                        break;
                    }
                    case 3: {
                        if (--z == this.center.func_177952_p() - this.spiralLayer) {
                            this.direction = 0;
                            ++this.spiralLayer;
                            break;
                        }
                        break;
                    }
                }
                this.theBlockPos.func_181079_c(x, y2, z);
                y2 = Math.min(this.maxPos.func_177956_o(), this.world.func_175645_m((BlockPos)this.theBlockPos).func_177956_o());
            }
            return this.theBlockPos.func_181079_c(x, y2, z);
        }
    }
}
