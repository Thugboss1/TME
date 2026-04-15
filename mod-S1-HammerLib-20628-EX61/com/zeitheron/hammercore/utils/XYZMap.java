// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import it.unimi.dsi.fastutil.longs.LongIterator;
import java.util.List;
import java.util.ArrayList;
import net.minecraft.util.math.BlockPos;
import it.unimi.dsi.fastutil.longs.Long2ObjectArrayMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;

public class XYZMap<T>
{
    public final Long2ObjectMap<T> VALUES;
    
    public XYZMap() {
        this.VALUES = (Long2ObjectMap<T>)new Long2ObjectArrayMap();
    }
    
    public T getOnPos(final int x, final int y, final int z) {
        return (T)this.VALUES.get(new BlockPos(x, y, z).func_177986_g());
    }
    
    public T getOnPos(final BlockPos pos) {
        return this.getOnPos(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }
    
    public T setOnPos(final int x, final int y, final int z, final T v) {
        return (T)this.VALUES.put(new BlockPos(x, y, z).func_177986_g(), (Object)v);
    }
    
    public void setOnPos(final BlockPos pos, final T v) {
        this.setOnPos(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), v);
    }
    
    public BlockPos[] toKeyArray() {
        while (true) {
            try {
                final List<BlockPos> decoded = new ArrayList<BlockPos>();
                for (final long l : this.VALUES.keySet()) {
                    decoded.add(BlockPos.func_177969_a(l));
                }
                return decoded.toArray(new BlockPos[0]);
            }
            catch (final Throwable err) {
                err.printStackTrace();
                continue;
            }
            break;
        }
    }
    
    public void clear() {
        this.VALUES.clear();
    }
}
