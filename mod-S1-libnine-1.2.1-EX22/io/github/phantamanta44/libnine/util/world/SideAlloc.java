// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.world;

import net.minecraft.nbt.NBTTagCompound;
import io.github.phantamanta44.libnine.util.data.ByteUtils;
import java.util.function.BiPredicate;
import java.util.EnumMap;
import net.minecraft.util.EnumFacing;
import java.util.function.Supplier;
import io.github.phantamanta44.libnine.util.data.ISerializable;

public class SideAlloc<E extends Enum<E>> implements IAllocableSides<E>, ISerializable
{
    private final Class<E> enumType;
    private final Supplier<EnumFacing> frontGetter;
    private final EnumMap<BlockSide, E> faces;
    
    public SideAlloc(final E defaultState, final Supplier<EnumFacing> frontGetter) {
        this.enumType = defaultState.getDeclaringClass();
        this.frontGetter = frontGetter;
        this.faces = new EnumMap<BlockSide, E>(BlockSide.class);
        for (final BlockSide face : BlockSide.values()) {
            this.faces.put(face, defaultState);
        }
    }
    
    @Override
    public void setFace(final BlockSide face, final E state) {
        this.faces.put(face, state);
    }
    
    @Override
    public E getFace(final BlockSide face) {
        return this.faces.get(face);
    }
    
    public <T> BiPredicate<T, EnumFacing> getPredicate(final E state) {
        return (t, f) -> f != null && this.faces.get(BlockSide.fromDirection(this.frontGetter.get(), f)) == state;
    }
    
    @Override
    public void serBytes(final ByteUtils.Writer data) {
        for (final BlockSide side : BlockSide.values()) {
            data.writeShort((short)this.faces.get(side).ordinal());
        }
    }
    
    @Override
    public void deserBytes(final ByteUtils.Reader data) {
        final E[] values = this.enumType.getEnumConstants();
        for (final BlockSide side : BlockSide.values()) {
            this.faces.put(side, values[data.readShort()]);
        }
    }
    
    @Override
    public void serNBT(final NBTTagCompound tag) {
        for (final BlockSide side : BlockSide.values()) {
            tag.func_74778_a(side.name(), this.faces.get(side).toString());
        }
    }
    
    @Override
    public void deserNBT(final NBTTagCompound tag) {
        for (final BlockSide side : BlockSide.values()) {
            this.faces.put(side, Enum.valueOf(this.enumType, tag.func_74779_i(side.name())));
        }
    }
}
