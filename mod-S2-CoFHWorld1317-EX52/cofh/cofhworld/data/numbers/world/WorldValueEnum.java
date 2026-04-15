// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.data.numbers.world;

import cofh.cofhworld.util.Utils;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import cofh.cofhworld.data.numbers.INumberProvider;
import java.util.Random;
import net.minecraft.world.World;

public enum WorldValueEnum
{
    WORLD_HEIGHT {
        @Override
        public long getValue(final World world, final Random rand, final INumberProvider.DataHolder data) {
            return world.func_72940_L();
        }
    }, 
    SEA_LEVEL {
        @Override
        public long getValue(final World world, final Random rand, final INumberProvider.DataHolder data) {
            return world.func_181545_F();
        }
    }, 
    GROUND_LEVEL {
        @Override
        public long getValue(final World world, final Random rand, final INumberProvider.DataHolder data) {
            return world.field_73011_w.func_76557_i();
        }
    }, 
    RAIN_HEIGHT {
        @Override
        public long getValue(final World world, final Random rand, final INumberProvider.DataHolder data) {
            return world.func_175725_q(new BlockPos(data.getPos("position"))).func_177956_o();
        }
    }, 
    HEIGHT_MAP {
        @Override
        public long getValue(final World world, final Random rand, final INumberProvider.DataHolder data) {
            final Vec3i pos = data.getPos("position");
            return world.func_189649_b(pos.func_177958_n(), pos.func_177952_p());
        }
    }, 
    HIGHEST_BLOCK {
        @Override
        public long getValue(final World world, final Random rand, final INumberProvider.DataHolder data) {
            final Vec3i pos = data.getPos("position");
            return Utils.getTopBlockY(world, pos.func_177958_n(), pos.func_177956_o());
        }
    }, 
    SURFACE_BLOCK {
        @Override
        public long getValue(final World world, final Random rand, final INumberProvider.DataHolder data) {
            final Vec3i pos = data.getPos("position");
            return Utils.getSurfaceBlockY(world, pos.func_177958_n(), pos.func_177952_p());
        }
    }, 
    LOWEST_CHUNK_HORIZON {
        @Override
        public long getValue(final World world, final Random rand, final INumberProvider.DataHolder data) {
            final Vec3i pos = data.getPos("position");
            return world.func_82734_g(pos.func_177958_n(), pos.func_177952_p());
        }
    }, 
    SPAWN_X {
        @Override
        public long getValue(final World world, final Random rand, final INumberProvider.DataHolder data) {
            return world.func_175694_M().func_177958_n();
        }
    }, 
    SPAWN_Y {
        @Override
        public long getValue(final World world, final Random rand, final INumberProvider.DataHolder data) {
            return world.func_175694_M().func_177956_o();
        }
    }, 
    SPAWN_Z {
        @Override
        public long getValue(final World world, final Random rand, final INumberProvider.DataHolder data) {
            return world.func_175694_M().func_177952_p();
        }
    }, 
    CURRENT_X {
        @Override
        public long getValue(final World world, final Random rand, final INumberProvider.DataHolder data) {
            final Vec3i pos = data.getPos("position");
            return pos.func_177958_n();
        }
    }, 
    CURRENT_Y {
        @Override
        public long getValue(final World world, final Random rand, final INumberProvider.DataHolder data) {
            final Vec3i pos = data.getPos("position");
            return pos.func_177956_o();
        }
    }, 
    CURRENT_Z {
        @Override
        public long getValue(final World world, final Random rand, final INumberProvider.DataHolder data) {
            final Vec3i pos = data.getPos("position");
            return pos.func_177952_p();
        }
    };
    
    public abstract long getValue(final World p0, final Random p1, final INumberProvider.DataHolder p2);
}
