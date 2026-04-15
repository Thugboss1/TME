// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.world;

import net.minecraft.nbt.NBTTagCompound;
import io.github.phantamanta44.libnine.util.data.ByteUtils;
import java.util.Iterator;
import java.util.Arrays;
import io.github.phantamanta44.libnine.util.data.ISerializable;
import net.minecraft.util.EnumFacing;

public class DirectionToggle implements Iterable<EnumFacing>, ISerializable
{
    private final boolean[] dirs;
    
    public DirectionToggle() {
        this.dirs = new boolean[EnumFacing.field_82609_l.length];
    }
    
    public boolean get(final EnumFacing dir) {
        return this.dirs[dir.ordinal()];
    }
    
    public void set(final EnumFacing dir, final boolean value) {
        this.dirs[dir.ordinal()] = value;
    }
    
    public boolean toggle(final EnumFacing dir) {
        return this.dirs[dir.ordinal()] = !this.dirs[dir.ordinal()];
    }
    
    public void clear() {
        Arrays.fill(this.dirs, false);
    }
    
    @Override
    public Iterator<EnumFacing> iterator() {
        return Arrays.stream(EnumFacing.field_82609_l).filter(d -> this.dirs[d.ordinal()]).iterator();
    }
    
    @Override
    public void serBytes(final ByteUtils.Writer data) {
        byte mask = 0;
        for (final EnumFacing dir : EnumFacing.field_82609_l) {
            if (this.dirs[dir.ordinal()]) {
                mask |= (byte)(1 << dir.ordinal());
            }
        }
        data.writeByte(mask);
    }
    
    @Override
    public void deserBytes(final ByteUtils.Reader data) {
        final byte mask = data.readByte();
        for (final EnumFacing dir : EnumFacing.field_82609_l) {
            this.dirs[dir.ordinal()] = ((mask & 1 << dir.ordinal()) != 0x0);
        }
    }
    
    @Override
    public void serNBT(final NBTTagCompound tag) {
        for (final EnumFacing dir : EnumFacing.field_82609_l) {
            tag.func_74757_a(dir.func_176610_l(), this.dirs[dir.ordinal()]);
        }
    }
    
    @Override
    public void deserNBT(final NBTTagCompound tag) {
        for (final EnumFacing dir : EnumFacing.field_82609_l) {
            this.dirs[dir.ordinal()] = tag.func_74767_n(dir.func_176610_l());
        }
    }
}
