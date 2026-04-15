// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.io;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntLists;
import it.unimi.dsi.fastutil.ints.IntList;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.block.Block;
import com.feed_the_beast.ftblib.lib.util.BlockUtils;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import com.google.gson.JsonPrimitive;
import com.feed_the_beast.ftblib.lib.util.JsonUtils;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonNull;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTBase;
import java.io.IOException;
import io.netty.handler.codec.EncoderException;
import java.io.DataInput;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTSizeTracker;
import io.netty.buffer.ByteBufInputStream;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import java.util.HashMap;
import java.util.LinkedHashMap;
import com.feed_the_beast.ftblib.lib.util.CommonUtils;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectLinkedOpenHashMap;
import java.util.Map;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.Collections;
import javax.annotation.Nullable;
import java.util.Collection;
import java.nio.charset.StandardCharsets;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;
import com.google.gson.JsonElement;
import com.feed_the_beast.ftblib.lib.math.BlockDimPos;
import net.minecraft.util.math.BlockPos;
import java.util.UUID;

public class DataIn
{
    public static final Deserializer<String> STRING;
    public static final Deserializer<Integer> INT;
    public static final Deserializer<Boolean> BOOLEAN;
    public static final Deserializer<UUID> UUID;
    public static final Deserializer<BlockPos> BLOCK_POS;
    public static final Deserializer<BlockDimPos> BLOCK_DIM_POS;
    public static final Deserializer<JsonElement> JSON;
    public static final Deserializer<ITextComponent> TEXT_COMPONENT;
    public static final Deserializer<ResourceLocation> RESOURCE_LOCATION;
    public static final Deserializer<ItemStack> ITEM_STACK;
    public static final Deserializer<ChunkPos> CHUNK_POS;
    private final ByteBuf byteBuf;
    
    public DataIn(final ByteBuf io) {
        this.byteBuf = io;
    }
    
    public int getPosition() {
        return this.byteBuf.readerIndex();
    }
    
    public boolean readBoolean() {
        return this.byteBuf.readBoolean();
    }
    
    public byte readByte() {
        return this.byteBuf.readByte();
    }
    
    public void readBytes(final byte[] bytes, final int off, final int len) {
        this.byteBuf.readBytes(bytes, off, len);
    }
    
    public void readBytes(final byte[] bytes) {
        this.readBytes(bytes, 0, bytes.length);
    }
    
    public short readUnsignedByte() {
        return this.byteBuf.readUnsignedByte();
    }
    
    public short readShort() {
        return this.byteBuf.readShort();
    }
    
    public int readUnsignedShort() {
        return this.byteBuf.readUnsignedShort();
    }
    
    public int readInt() {
        return this.byteBuf.readInt();
    }
    
    public long readLong() {
        return this.byteBuf.readLong();
    }
    
    public float readFloat() {
        return this.byteBuf.readFloat();
    }
    
    public double readDouble() {
        return this.byteBuf.readDouble();
    }
    
    public String readString() {
        final int s = this.readVarInt();
        if (s == 0) {
            return "";
        }
        final byte[] bytes = new byte[s];
        this.readBytes(bytes);
        return new String(bytes, StandardCharsets.UTF_8);
    }
    
    public <T> Collection<T> readCollection(@Nullable Collection<T> collection, final Deserializer<T> deserializer) {
        if (collection != null) {
            collection.clear();
        }
        final int num = this.readVarInt();
        if (num == 0) {
            return (Collection<T>)((collection == null) ? Collections.emptyList() : collection);
        }
        int size = Math.abs(num);
        if (collection == null) {
            final boolean list = num > 0;
            if (size == 1) {
                return (Collection<T>)(list ? Collections.singletonList(deserializer.read(this)) : Collections.singleton(deserializer.read(this)));
            }
            collection = (Collection<T>)(list ? new ArrayList<Object>(size) : new HashSet<Object>(size));
        }
        while (--size >= 0) {
            collection.add(deserializer.read(this));
        }
        return collection;
    }
    
    public <T> Collection<T> readCollection(final Deserializer<T> deserializer) {
        return this.readCollection(null, deserializer);
    }
    
    public <K, V> Map<K, V> readMap(@Nullable Map<K, V> map, final Deserializer<K> keyDeserializer, final Deserializer<V> valueDeserializer) {
        if (map != null) {
            map.clear();
        }
        final int num = this.readVarInt();
        if (num == 0) {
            return (map == null) ? Collections.emptyMap() : map;
        }
        int size = Math.abs(num);
        if (map == null) {
            final boolean linked = num < 0;
            if (keyDeserializer == DataIn.INT) {
                map = CommonUtils.cast(linked ? new Int2ObjectLinkedOpenHashMap(size) : new Int2ObjectOpenHashMap(size));
            }
            else {
                map = (linked ? new LinkedHashMap<K, V>(size) : new HashMap<K, V>(size));
            }
        }
        while (--size >= 0) {
            final K key = keyDeserializer.read(this);
            final V value = valueDeserializer.read(this);
            map.put(key, value);
        }
        return map;
    }
    
    public <K, V> Map<K, V> readMap(final Deserializer<K> keyDeserializer, final Deserializer<V> valueDeserializer) {
        return this.readMap(null, keyDeserializer, valueDeserializer);
    }
    
    public ItemStack readItemStack() {
        final int id = this.readVarInt();
        if (id == 0) {
            return ItemStack.field_190927_a;
        }
        final Item item = Item.func_150899_d(id);
        if (item == null || item == Items.field_190931_a) {
            return ItemStack.field_190927_a;
        }
        final int size = this.readVarInt();
        final int meta = this.readVarInt();
        final ItemStack stack = new ItemStack(item, size, meta);
        stack.func_77973_b().readNBTShareTag(stack, this.readNBT());
        return stack;
    }
    
    @Nullable
    public NBTTagCompound readNBT() {
        final int i = this.byteBuf.readerIndex();
        final byte b0 = this.byteBuf.readByte();
        if (b0 == 0) {
            return null;
        }
        this.byteBuf.readerIndex(i);
        try {
            return CompressedStreamTools.func_152456_a((DataInput)new ByteBufInputStream(this.byteBuf), NBTSizeTracker.field_152451_a);
        }
        catch (final IOException ex) {
            throw new EncoderException((Throwable)ex);
        }
    }
    
    @Nullable
    public NBTBase readNBTBase() {
        switch (this.readByte()) {
            case 0: {
                return null;
            }
            case 1: {
                return (NBTBase)new NBTTagByte(this.readByte());
            }
            case 2: {
                return (NBTBase)new NBTTagShort(this.readShort());
            }
            case 3: {
                return (NBTBase)new NBTTagInt(this.readInt());
            }
            case 4: {
                return (NBTBase)new NBTTagLong(this.readLong());
            }
            case 5: {
                return (NBTBase)new NBTTagFloat(this.readFloat());
            }
            case 6: {
                return (NBTBase)new NBTTagDouble(this.readDouble());
            }
            case 8: {
                return (NBTBase)new NBTTagString(this.readString());
            }
            case 10: {
                return (NBTBase)this.readNBT();
            }
            default: {
                return this.readNBT().func_74781_a("_");
            }
        }
    }
    
    public BlockPos readPos() {
        final int x = this.readVarInt();
        final int y = this.readVarInt();
        final int z = this.readVarInt();
        return new BlockPos(x, y, z);
    }
    
    public BlockDimPos readDimPos() {
        final int d = this.readVarInt();
        final int x = this.readVarInt();
        final int y = this.readVarInt();
        final int z = this.readVarInt();
        return new BlockDimPos(x, y, z, d);
    }
    
    public UUID readUUID() {
        final long msb = this.readLong();
        final long lsb = this.readLong();
        return new UUID(msb, lsb);
    }
    
    public ResourceLocation readResourceLocation() {
        return new ResourceLocation(this.readString());
    }
    
    public JsonElement readJson() {
        switch (this.readUnsignedByte()) {
            case 0: {
                return (JsonElement)JsonNull.INSTANCE;
            }
            case 1: {
                final JsonObject json = new JsonObject();
                for (final Map.Entry<String, JsonElement> entry : this.readMap(DataIn.STRING, DataIn.JSON).entrySet()) {
                    json.add((String)entry.getKey(), (JsonElement)entry.getValue());
                }
                return (JsonElement)json;
            }
            case 2: {
                final JsonArray json2 = new JsonArray();
                for (final JsonElement json3 : this.readCollection(DataIn.JSON)) {
                    json2.add(json3);
                }
                return (JsonElement)json2;
            }
            case 3: {
                final String s = this.readString();
                return (JsonElement)(s.isEmpty() ? JsonUtils.JSON_EMPTY_STRING : new JsonPrimitive(s));
            }
            case 4: {
                return (JsonElement)JsonUtils.JSON_ZERO;
            }
            case 5: {
                return (JsonElement)JsonUtils.JSON_TRUE;
            }
            case 6: {
                return (JsonElement)JsonUtils.JSON_FALSE;
            }
            case 7: {
                return (JsonElement)new JsonPrimitive((Number)this.readVarLong());
            }
            case 8: {
                return (JsonElement)new JsonPrimitive((Number)this.readFloat());
            }
            case 9: {
                return (JsonElement)new JsonPrimitive((Number)this.readDouble());
            }
            case 10: {
                return (JsonElement)JsonUtils.JSON_EMPTY_STRING;
            }
            default: {
                return (JsonElement)JsonNull.INSTANCE;
            }
        }
    }
    
    @Nullable
    public ITextComponent readTextComponent() {
        return JsonUtils.deserializeTextComponent(this.readJson());
    }
    
    public IBlockState readBlockState() {
        final int id = this.readInt();
        return (id == 0) ? BlockUtils.AIR_STATE : Block.func_176220_d(id);
    }
    
    public Icon readIcon() {
        return Icon.getIcon(this.readJson());
    }
    
    public IntList readIntList() {
        final int size = this.readVarInt();
        if (size == 0) {
            return (IntList)IntLists.EMPTY_LIST;
        }
        if (size == 1) {
            return IntLists.singleton(this.readInt());
        }
        final IntList list = (IntList)new IntArrayList();
        for (int i = 0; i < size; ++i) {
            list.add(this.readInt());
        }
        return list;
    }
    
    public int readVarInt() {
        final int b = this.readByte();
        switch (b) {
            case 121: {
                return this.readByte();
            }
            case 122: {
                return this.readShort();
            }
            case 123: {
                return this.readInt();
            }
            default: {
                return b;
            }
        }
    }
    
    public long readVarLong() {
        final int b = this.readByte();
        switch (b) {
            case 121: {
                return this.readByte();
            }
            case 122: {
                return this.readShort();
            }
            case 123: {
                return this.readInt();
            }
            case 124: {
                return this.readLong();
            }
            default: {
                return b;
            }
        }
    }
    
    static {
        STRING = DataIn::readString;
        INT = DataIn::readInt;
        BOOLEAN = DataIn::readBoolean;
        UUID = DataIn::readUUID;
        BLOCK_POS = DataIn::readPos;
        BLOCK_DIM_POS = DataIn::readDimPos;
        JSON = DataIn::readJson;
        TEXT_COMPONENT = DataIn::readTextComponent;
        RESOURCE_LOCATION = DataIn::readResourceLocation;
        ITEM_STACK = DataIn::readItemStack;
        CHUNK_POS = (data -> {
            final int x = data.readVarInt();
            final int z = data.readVarInt();
            return new ChunkPos(x, z);
        });
    }
    
    @FunctionalInterface
    public interface Deserializer<T>
    {
        T read(final DataIn p0);
    }
}
