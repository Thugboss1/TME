// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.util;

import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import java.util.function.Consumer;
import net.minecraft.nbt.NBTTagCompound;
import java.util.function.Function;
import net.minecraftforge.common.capabilities.Capability;

public final class SimpleStorage<T> implements Capability.IStorage<T>
{
    private final Function<T, NBTTagCompound> serializer;
    private final Consumer<NBTTagCompound> deserializer;
    
    private SimpleStorage(final Function<T, NBTTagCompound> serializer, final Consumer<NBTTagCompound> deserializer) {
        this.serializer = serializer;
        this.deserializer = deserializer;
    }
    
    public NBTBase writeNBT(final Capability<T> capability, final T instance, final EnumFacing side) {
        return (NBTBase)this.serializer.apply(instance);
    }
    
    public void readNBT(final Capability<T> capability, final T instance, final EnumFacing side, final NBTBase tag) {
        this.deserializer.accept((tag instanceof NBTTagCompound) ? ((NBTTagCompound)tag) : new NBTTagCompound());
    }
    
    public static <T> SimpleStorage<T> ofVoid() {
        return new SimpleStorage<T>(instance -> null, tag -> {});
    }
    
    public static <T> SimpleStorage<T> of(final Function<T, NBTTagCompound> serializer, final Consumer<NBTTagCompound> deserializer) {
        return new SimpleStorage<T>(serializer, deserializer);
    }
}
