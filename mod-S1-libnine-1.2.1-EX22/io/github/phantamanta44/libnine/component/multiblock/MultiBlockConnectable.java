// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.component.multiblock;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import io.github.phantamanta44.libnine.util.data.ByteUtils;
import net.minecraft.util.math.BlockPos;
import java.util.Iterator;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import io.github.phantamanta44.libnine.util.world.DirectionToggle;
import io.github.phantamanta44.libnine.util.data.ISerializable;

public abstract class MultiBlockConnectable<T extends IMultiBlockUnit<T>> implements Iterable<MultiBlockConnectable<T>>, ISerializable
{
    private final T unit;
    private final MultiBlockType<T> type;
    private final DirectionToggle childDirs;
    
    public MultiBlockConnectable(final T unit, final MultiBlockType<T> type) {
        this.childDirs = new DirectionToggle();
        this.unit = unit;
        this.type = type;
    }
    
    public T getUnit() {
        return this.unit;
    }
    
    public MultiBlockType<T> getType() {
        return this.type;
    }
    
    @Nullable
    public abstract MultiBlockCore<T> getCore();
    
    public abstract void setCore(@Nullable final MultiBlockCore<T> p0);
    
    public Iterable<EnumFacing> getEmittingDirs() {
        return this.childDirs;
    }
    
    public MultiBlockConnectionResult tryEmit(final EnumFacing dir) {
        final MultiBlockConnectable<T> adjacent = this.getAdjacent(dir);
        if (adjacent == null) {
            return MultiBlockConnectionResult.NO_ADJACENT;
        }
        final MultiBlockCore<T> adjCore = adjacent.getCore();
        if (adjCore == null) {
            this.childDirs.set(dir, true);
            adjacent.setCore(this.getCore());
            return MultiBlockConnectionResult.SUCCESS;
        }
        if (adjCore == this.getCore()) {
            return MultiBlockConnectionResult.EXISTING_CONNECTION;
        }
        return MultiBlockConnectionResult.CONFLICT;
    }
    
    public void clearEmission() {
        for (final EnumFacing dir : this.childDirs) {
            final MultiBlockConnectable<T> adjacent = this.getAdjacent(dir);
            if (adjacent != null) {
                adjacent.setCore(null);
            }
        }
        this.childDirs.clear();
    }
    
    public abstract void disconnect();
    
    @Nullable
    public MultiBlockConnectable<T> getAdjacent(final EnumFacing dir) {
        return this.getAtPos(this.getUnit().getWorldPos().getPos().func_177972_a(dir));
    }
    
    @Nullable
    public MultiBlockConnectable<T> getAtPos(final BlockPos pos) {
        final T component = this.getType().checkComponent(this.getUnit().getWorldPos().getWorld().func_175625_s(pos));
        return (component != null) ? component.getMultiBlockConnection() : null;
    }
    
    @Override
    public Iterator<MultiBlockConnectable<T>> iterator() {
        return new MultiBlockIterator<T>(this);
    }
    
    @Override
    public void serBytes(final ByteUtils.Writer data) {
        this.childDirs.serBytes(data);
    }
    
    @Override
    public void deserBytes(final ByteUtils.Reader data) {
        this.childDirs.deserBytes(data);
    }
    
    @Override
    public void serNBT(final NBTTagCompound tag) {
        final NBTTagCompound dirsTag = new NBTTagCompound();
        this.childDirs.serNBT(dirsTag);
        tag.func_74782_a("ChildDirs", (NBTBase)dirsTag);
    }
    
    @Override
    public void deserNBT(final NBTTagCompound tag) {
        this.childDirs.deserNBT(tag.func_74775_l("ChildDirs"));
    }
}
