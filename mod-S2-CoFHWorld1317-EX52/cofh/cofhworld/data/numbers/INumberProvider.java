// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.data.numbers;

import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.Random;
import net.minecraft.world.World;

public interface INumberProvider
{
    default int intValue(final World world, final Random rand, final DataHolder data) {
        return (int)this.longValue(world, rand, data);
    }
    
    long longValue(final World p0, final Random p1, final DataHolder p2);
    
    default float floatValue(final World world, final Random rand, final DataHolder data) {
        return (float)this.doubleValue(world, rand, data);
    }
    
    default double doubleValue(final World world, final Random rand, final DataHolder data) {
        return (double)this.longValue(world, rand, data);
    }
    
    public static class DataHolder
    {
        private final Object2ObjectOpenHashMap<String, Object> data;
        
        public DataHolder(final BlockPos start) {
            this.data = (Object2ObjectOpenHashMap<String, Object>)new Object2ObjectOpenHashMap(16);
            this.setValue("start", start).setPosition((Vec3i)start);
            this.setValue("chunk", new Vec3i(start.func_177958_n() >> 4, 0, start.func_177952_p() >> 4));
        }
        
        public Vec3i getPos(final String key) {
            return (Vec3i)this.data.get((Object)key);
        }
        
        public DataHolder setValue(final String key, final Object value) {
            this.data.put((Object)key, value);
            return this;
        }
        
        public DataHolder setPosition(final Vec3i pos) {
            this.setValue("position", pos);
            return this;
        }
    }
}
