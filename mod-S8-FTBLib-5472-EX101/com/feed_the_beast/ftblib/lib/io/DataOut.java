// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.io;

import it.unimi.dsi.fastutil.ints.IntIterator;
import it.unimi.dsi.fastutil.ints.IntCollection;
import com.google.gson.JsonNull;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.block.Block;
import com.feed_the_beast.ftblib.lib.util.BlockUtils;
import net.minecraft.block.state.IBlockState;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonArray;
import java.util.ArrayList;
import com.feed_the_beast.ftblib.lib.util.JsonUtils;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTPrimitive;
import net.minecraft.nbt.NBTBase;
import java.io.IOException;
import io.netty.handler.codec.EncoderException;
import java.io.DataOutput;
import net.minecraft.nbt.CompressedStreamTools;
import io.netty.buffer.ByteBufOutputStream;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import java.util.SortedMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Iterator;
import java.util.Set;
import java.util.Collection;
import java.nio.charset.StandardCharsets;
import net.minecraft.util.math.Vec3i;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;
import com.google.gson.JsonElement;
import com.feed_the_beast.ftblib.lib.math.BlockDimPos;
import net.minecraft.util.math.BlockPos;
import java.util.UUID;

public class DataOut
{
    public static final Serializer<String> STRING;
    public static final Serializer<Integer> INT;
    public static final Serializer<Boolean> BOOLEAN;
    public static final Serializer<UUID> UUID;
    public static final Serializer<BlockPos> BLOCK_POS;
    public static final Serializer<BlockDimPos> BLOCK_DIM_POS;
    public static final Serializer<JsonElement> JSON;
    public static final Serializer<ITextComponent> TEXT_COMPONENT;
    public static final Serializer<ResourceLocation> RESOURCE_LOCATION;
    public static final Serializer<ItemStack> ITEM_STACK;
    public static final Serializer<ChunkPos> CHUNK_POS;
    private final ByteBuf byteBuf;
    
    public DataOut(final ByteBuf io) {
        this.byteBuf = io;
    }
    
    public int getPosition() {
        return this.byteBuf.writerIndex();
    }
    
    public void writeBoolean(final boolean value) {
        this.byteBuf.writeBoolean(value);
    }
    
    public void writeByte(final int value) {
        this.byteBuf.writeByte(value);
    }
    
    public void writeBytes(final byte[] bytes, final int off, final int len) {
        this.byteBuf.writeBytes(bytes, off, len);
    }
    
    public void writeBytes(final byte[] bytes) {
        this.writeBytes(bytes, 0, bytes.length);
    }
    
    public void writeShort(final int value) {
        this.byteBuf.writeShort(value);
    }
    
    public void writeInt(final int value) {
        this.byteBuf.writeInt(value);
    }
    
    public void writeLong(final long value) {
        this.byteBuf.writeLong(value);
    }
    
    public void writeFloat(final float value) {
        this.byteBuf.writeFloat(value);
    }
    
    public void writeDouble(final double value) {
        this.byteBuf.writeDouble(value);
    }
    
    public void writePos(final Vec3i pos) {
        this.writeVarInt(pos.func_177958_n());
        this.writeVarInt(pos.func_177956_o());
        this.writeVarInt(pos.func_177952_p());
    }
    
    public void writeDimPos(final BlockDimPos pos) {
        this.writeVarInt(pos.dim);
        this.writeVarInt(pos.posX);
        this.writeVarInt(pos.posY);
        this.writeVarInt(pos.posZ);
    }
    
    public void writeUUID(final UUID id) {
        this.writeLong(id.getMostSignificantBits());
        this.writeLong(id.getLeastSignificantBits());
    }
    
    public void writeString(final String string) {
        if (string.isEmpty()) {
            this.writeVarInt(0);
            return;
        }
        final byte[] bytes = string.getBytes(StandardCharsets.UTF_8);
        this.writeVarInt(bytes.length);
        this.writeBytes(bytes);
    }
    
    public <T> void writeCollection(final Collection<T> collection, final Serializer<T> serializer) {
        final int size = collection.size();
        if (size == 0) {
            this.writeVarInt(0);
            return;
        }
        if (collection instanceof Set) {
            this.writeVarInt(-size);
        }
        else {
            this.writeVarInt(size);
        }
        for (final T object : collection) {
            serializer.write(this, object);
        }
    }
    
    public <K, V> void writeMap(final Map<K, V> map, final Serializer<K> keySerializer, final Serializer<V> valueSerializer) {
        final int size = map.size();
        if (size == 0) {
            this.writeVarInt(0);
            return;
        }
        if (map instanceof LinkedHashMap || map instanceof SortedMap) {
            this.writeVarInt(-size);
        }
        else {
            this.writeVarInt(size);
        }
        for (final Map.Entry<K, V> entry : map.entrySet()) {
            keySerializer.write(this, entry.getKey());
            valueSerializer.write(this, entry.getValue());
        }
    }
    
    public void writeItemStack(final ItemStack stack) {
        if (stack.func_190926_b() || stack.func_77973_b().getRegistryName() == null) {
            this.writeVarInt(0);
            return;
        }
        this.writeVarInt(Item.func_150891_b(stack.func_77973_b()));
        this.writeVarInt(stack.func_190916_E());
        this.writeVarInt(stack.func_77960_j());
        this.writeNBT((stack.func_77973_b().func_77645_m() || stack.func_77973_b().func_77651_p()) ? stack.func_77973_b().getNBTShareTag(stack) : null);
    }
    
    public void writeNBT(@Nullable final NBTTagCompound nbt) {
        if (nbt == null) {
            this.writeByte(0);
        }
        else {
            try {
                CompressedStreamTools.func_74800_a(nbt, (DataOutput)new ByteBufOutputStream(this.byteBuf));
            }
            catch (final IOException ex) {
                throw new EncoderException((Throwable)ex);
            }
        }
    }
    
    public void writeNBTBase(@Nullable final NBTBase nbt) {
        if (nbt == null || nbt.func_74732_a() == 0) {
            this.writeByte(0);
            return;
        }
        this.writeByte(nbt.func_74732_a());
        switch (nbt.func_74732_a()) {
            case 1: {
                this.writeByte(((NBTPrimitive)nbt).func_150290_f());
                return;
            }
            case 2: {
                this.writeShort(((NBTPrimitive)nbt).func_150289_e());
                return;
            }
            case 3: {
                this.writeInt(((NBTPrimitive)nbt).func_150287_d());
                return;
            }
            case 4: {
                this.writeLong(((NBTPrimitive)nbt).func_150291_c());
                return;
            }
            case 5: {
                this.writeFloat(((NBTPrimitive)nbt).func_150288_h());
                return;
            }
            case 6: {
                this.writeDouble(((NBTPrimitive)nbt).func_150286_g());
                return;
            }
            case 8: {
                this.writeString(((NBTTagString)nbt).func_150285_a_());
                return;
            }
            case 10: {
                this.writeNBT((NBTTagCompound)nbt);
                return;
            }
            default: {
                final NBTTagCompound nbt2 = new NBTTagCompound();
                nbt2.func_74782_a("_", nbt);
                this.writeNBT(nbt2);
            }
        }
    }
    
    public void writeResourceLocation(final ResourceLocation r) {
        this.writeString(r.toString());
    }
    
    public int writeJson(@Nullable final JsonElement element) {
        if (JsonUtils.isNull(element)) {
            this.writeByte(0);
            return 0;
        }
        if (element.isJsonObject()) {
            this.writeByte(1);
            final Set<Map.Entry<String, JsonElement>> set = element.getAsJsonObject().entrySet();
            final Map<String, JsonElement> map = new LinkedHashMap<String, JsonElement>(set.size());
            for (final Map.Entry<String, JsonElement> entry : set) {
                map.put(entry.getKey(), entry.getValue());
            }
            this.writeMap(map, DataOut.STRING, DataOut.JSON);
            return 1;
        }
        if (element.isJsonArray()) {
            this.writeByte(2);
            final JsonArray json = element.getAsJsonArray();
            final Collection<JsonElement> collection = new ArrayList<JsonElement>(json.size());
            for (final JsonElement json2 : json) {
                collection.add(json2);
            }
            this.writeCollection(collection, DataOut.JSON);
            return 2;
        }
        final JsonPrimitive primitive = element.getAsJsonPrimitive();
        if (primitive.isBoolean()) {
            if (primitive.getAsBoolean()) {
                this.writeByte(5);
                return 5;
            }
            this.writeByte(6);
            return 6;
        }
        else if (primitive.isNumber()) {
            if (primitive == JsonUtils.JSON_ZERO) {
                this.writeByte(4);
                return 4;
            }
            final Number number = primitive.getAsNumber();
            if (number.doubleValue() == 0.0) {
                this.writeByte(4);
                return 4;
            }
            final Class<? extends Number> n = number.getClass();
            if (n == Float.class) {
                this.writeByte(8);
                this.writeFloat(primitive.getAsFloat());
                return 8;
            }
            if (n == Double.class) {
                this.writeByte(9);
                this.writeDouble(primitive.getAsDouble());
                return 9;
            }
            this.writeByte(7);
            this.writeVarLong(primitive.getAsLong());
            return 7;
        }
        else {
            final String string = primitive.getAsString();
            if (string.isEmpty()) {
                this.writeByte(10);
                return 10;
            }
            this.writeByte(3);
            this.writeString(string);
            return 3;
        }
    }
    
    public void writeTextComponent(@Nullable final ITextComponent component) {
        this.writeJson(JsonUtils.serializeTextComponent(component));
    }
    
    public void writeBlockState(final IBlockState state) {
        this.writeInt((state == BlockUtils.AIR_STATE) ? 0 : Block.func_176210_f(state));
    }
    
    public void writeIcon(@Nullable final Icon icon) {
        this.writeJson((JsonElement)((icon == null || icon.isEmpty()) ? JsonNull.INSTANCE : icon.getJson()));
    }
    
    public void writeIntList(final IntCollection collection) {
        this.writeVarInt(collection.size());
        if (!collection.isEmpty()) {
            final IntIterator iterator = collection.iterator();
            while (iterator.hasNext()) {
                this.writeInt(iterator.nextInt());
            }
        }
    }
    
    public void writeVarInt(final int value) {
        if (value > 32767 || value < -32768) {
            this.writeByte(123);
            this.writeInt(value);
        }
        else if (value > 127 || value < -128) {
            this.writeByte(122);
            this.writeShort(value);
        }
        else if (value >= 121 && value <= 123) {
            this.writeByte(121);
            this.writeByte(value);
        }
        else {
            this.writeByte(value);
        }
    }
    
    public void writeVarLong(final long value) {
        if (value > 2147483647L || value < -2147483648L) {
            this.writeByte(124);
            this.writeLong(value);
        }
        else if (value > 32767L || value < -32768L) {
            this.writeByte(123);
            this.writeInt((int)value);
        }
        else if (value > 127L || value < -128L) {
            this.writeByte(122);
            this.writeShort((int)value);
        }
        else if (value >= 121L && value <= 124L) {
            this.writeByte(121);
            this.writeByte((int)value);
        }
        else {
            this.writeByte((int)value);
        }
    }
    
    static {
        STRING = DataOut::writeString;
        INT = DataOut::writeInt;
        BOOLEAN = DataOut::writeBoolean;
        UUID = DataOut::writeUUID;
        BLOCK_POS = DataOut::writePos;
        BLOCK_DIM_POS = DataOut::writeDimPos;
        JSON = DataOut::writeJson;
        TEXT_COMPONENT = DataOut::writeTextComponent;
        RESOURCE_LOCATION = DataOut::writeResourceLocation;
        ITEM_STACK = DataOut::writeItemStack;
        CHUNK_POS = ((data, pos) -> {
            data.writeVarInt(pos.field_77276_a);
            data.writeVarInt(pos.field_77275_b);
        });
    }
    
    @FunctionalInterface
    public interface Serializer<T>
    {
        void write(final DataOut p0, final T p1);
    }
}
