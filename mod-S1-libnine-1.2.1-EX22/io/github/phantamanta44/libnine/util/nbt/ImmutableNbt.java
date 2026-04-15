// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.nbt;

import com.google.common.collect.UnmodifiableIterator;
import java.util.Map;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import io.github.phantamanta44.libnine.util.helper.JsonUtils9;
import com.google.gson.JsonElement;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagList;
import com.google.common.collect.ImmutableList;
import net.minecraft.nbt.NBTTagCompound;
import com.google.common.collect.ImmutableMap;
import net.minecraft.nbt.NBTBase;

public interface ImmutableNbt<T extends NBTBase>
{
    default <T extends NBTBase> ImmutableNbt<T> wrap(final T tag) {
        switch (tag.func_74732_a()) {
            case 10: {
                final ImmutableMap.Builder<String, ImmutableNbt<?>> entries = (ImmutableMap.Builder<String, ImmutableNbt<?>>)ImmutableMap.builder();
                final NBTTagCompound compoundTag = (NBTTagCompound)tag;
                for (final String key : compoundTag.func_150296_c()) {
                    entries.put((Object)key, (Object)wrap(compoundTag.func_74781_a(key)));
                }
                return (ImmutableNbt<T>)new ImmCompound((ImmutableMap<String, ImmutableNbt<?>>)entries.build());
            }
            case 9: {
                final ImmutableList.Builder<ImmutableNbt<?>> entries2 = (ImmutableList.Builder<ImmutableNbt<?>>)ImmutableList.builder();
                for (final NBTBase entry : (NBTTagList)tag) {
                    entries2.add((Object)wrap(entry));
                }
                return (ImmutableNbt<T>)new ImmList((ImmutableList<ImmutableNbt<?>>)entries2.build());
            }
            case 8: {
                return (ImmutableNbt<T>)new ImmString(((NBTTagString)tag).func_150285_a_());
            }
            case 3: {
                return (ImmutableNbt<T>)new ImmInteger(((NBTTagInt)tag).func_150287_d());
            }
            case 1: {
                return (ImmutableNbt<T>)new ImmByte(((NBTTagByte)tag).func_150290_f());
            }
            default: {
                throw new UnsupportedOperationException("NBT tag type not supported: " + tag.getClass().getSimpleName());
            }
        }
    }
    
    default ImmutableNbt<?> parse(final JsonElement dto) {
        if (dto.isJsonObject()) {
            return parseObject(dto.getAsJsonObject());
        }
        if (dto.isJsonArray()) {
            final ImmutableList.Builder<ImmutableNbt<?>> entries = (ImmutableList.Builder<ImmutableNbt<?>>)ImmutableList.builder();
            for (final JsonElement entry : dto.getAsJsonArray()) {
                entries.add((Object)parse(entry));
            }
            return new ImmList((ImmutableList<ImmutableNbt<?>>)entries.build());
        }
        if (dto.isJsonPrimitive()) {
            final JsonPrimitive primDto = dto.getAsJsonPrimitive();
            if (primDto.isNumber()) {
                return new ImmInteger(primDto.getAsInt());
            }
            if (primDto.isString()) {
                return new ImmString(primDto.getAsString());
            }
            if (primDto.isBoolean()) {
                return new ImmByte((byte)(primDto.getAsBoolean() ? 1 : 0));
            }
        }
        throw new IllegalArgumentException("Cannot parse NBT from JSON: " + JsonUtils9.GSON.toJson(dto));
    }
    
    default ImmCompound parseObject(final JsonObject dto) {
        final ImmutableMap.Builder<String, ImmutableNbt<?>> entries = (ImmutableMap.Builder<String, ImmutableNbt<?>>)ImmutableMap.builder();
        for (final Map.Entry<String, JsonElement> entry : dto.entrySet()) {
            entries.put((Object)entry.getKey(), (Object)parse(entry.getValue()));
        }
        return new ImmCompound((ImmutableMap<String, ImmutableNbt<?>>)entries.build());
    }
    
    int getTagType();
    
    T createTag();
    
    default T write(final T tag) {
        return this.createTag();
    }
    
    default T writeUnchecked(final NBTBase tag) {
        return (T)this.write(tag);
    }
    
    public static class ImmCompound implements ImmutableNbt<NBTTagCompound>
    {
        private final Map<String, ImmutableNbt<?>> entries;
        
        public ImmCompound(final ImmutableMap<String, ImmutableNbt<?>> entries) {
            this.entries = (Map<String, ImmutableNbt<?>>)entries;
        }
        
        @Override
        public int getTagType() {
            return 10;
        }
        
        @Override
        public NBTTagCompound createTag() {
            return this.write(new NBTTagCompound());
        }
        
        @Override
        public NBTTagCompound write(final NBTTagCompound tag) {
            this.entries.forEach((k, v) -> {
                if (tag.func_150297_b(k, v.getTagType())) {
                    final NBTBase value = tag.func_74781_a(k);
                    final NBTBase newValue = v.writeUnchecked(value);
                    if (value != newValue) {
                        tag.func_74782_a(k, newValue);
                    }
                }
                else {
                    tag.func_74782_a(k, v.createTag());
                }
                return;
            });
            return tag;
        }
    }
    
    public static class ImmList implements ImmutableNbt<NBTTagList>
    {
        private final ImmutableList<ImmutableNbt<?>> entries;
        
        public ImmList(final ImmutableList<ImmutableNbt<?>> entries) {
            this.entries = entries;
        }
        
        @Override
        public int getTagType() {
            return 9;
        }
        
        @Override
        public NBTTagList createTag() {
            return this.write(new NBTTagList());
        }
        
        @Override
        public NBTTagList write(final NBTTagList tag) {
            for (final ImmutableNbt<?> entry : this.entries) {
                tag.func_74742_a((NBTBase)entry.createTag());
            }
            return tag;
        }
    }
    
    public static class ImmString implements ImmutableNbt<NBTTagString>
    {
        private final String value;
        
        public ImmString(final String value) {
            this.value = value;
        }
        
        @Override
        public int getTagType() {
            return 8;
        }
        
        @Override
        public NBTTagString createTag() {
            return new NBTTagString(this.value);
        }
    }
    
    public static class ImmInteger implements ImmutableNbt<NBTTagInt>
    {
        private final int value;
        
        public ImmInteger(final int value) {
            this.value = value;
        }
        
        @Override
        public int getTagType() {
            return 3;
        }
        
        @Override
        public NBTTagInt createTag() {
            return new NBTTagInt(this.value);
        }
    }
    
    public static class ImmByte implements ImmutableNbt<NBTTagByte>
    {
        private final byte value;
        
        public ImmByte(final byte value) {
            this.value = value;
        }
        
        @Override
        public int getTagType() {
            return 1;
        }
        
        @Override
        public NBTTagByte createTag() {
            return new NBTTagByte(this.value);
        }
    }
}
