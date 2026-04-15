// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import java.util.Collection;
import java.util.List;
import java.util.ArrayList;
import com.google.common.collect.ForwardingList;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagByteArray;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTTagEnd;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import io.netty.buffer.Unpooled;
import forestry.core.network.IStreamable;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraft.nbt.NBTTagLongArray;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;

public abstract class NBTUtilForestry
{
    public static <T extends NBTBase> NBTList<T> getNBTList(final NBTTagCompound nbt, final String tag, final EnumNBTType type) {
        final NBTTagList nbtList = nbt.func_150295_c(tag, type.ordinal());
        return new NBTList<T>(nbtList);
    }
    
    public static long[] getLongArray(final NBTBase nbt) {
        if (!(nbt instanceof NBTTagLongArray)) {
            return new long[0];
        }
        return (long[])ObfuscationReflectionHelper.getPrivateValue((Class)NBTTagLongArray.class, (Object)nbt, 0);
    }
    
    public static NBTTagCompound writeStreamableToNbt(final IStreamable streamable, final NBTTagCompound nbt) {
        final PacketBufferForestry data = new PacketBufferForestry(Unpooled.buffer());
        streamable.writeData(data);
        final byte[] bytes = new byte[data.readableBytes()];
        data.getBytes(0, bytes);
        nbt.func_74773_a("dataBytes", bytes);
        return nbt;
    }
    
    @SideOnly(Side.CLIENT)
    public static void readStreamableFromNbt(final IStreamable streamable, final NBTTagCompound nbt) {
        if (nbt.func_74764_b("dataBytes")) {
            final byte[] bytes = nbt.func_74770_j("dataBytes");
            final PacketBufferForestry data = new PacketBufferForestry(Unpooled.wrappedBuffer(bytes));
            try {
                streamable.readData(data);
            }
            catch (final IOException e) {
                Log.error("Failed to read streamable data", e);
            }
        }
    }
    
    public enum EnumNBTType
    {
        END((Class<? extends NBTBase>)NBTTagEnd.class), 
        BYTE((Class<? extends NBTBase>)NBTTagByte.class), 
        SHORT((Class<? extends NBTBase>)NBTTagShort.class), 
        INT((Class<? extends NBTBase>)NBTTagInt.class), 
        LONG((Class<? extends NBTBase>)NBTTagLong.class), 
        FLOAT((Class<? extends NBTBase>)NBTTagFloat.class), 
        DOUBLE((Class<? extends NBTBase>)NBTTagDouble.class), 
        BYTE_ARRAY((Class<? extends NBTBase>)NBTTagByteArray.class), 
        STRING((Class<? extends NBTBase>)NBTTagString.class), 
        LIST((Class<? extends NBTBase>)NBTTagList.class), 
        COMPOUND((Class<? extends NBTBase>)NBTTagCompound.class), 
        INT_ARRAY((Class<? extends NBTBase>)NBTTagIntArray.class);
        
        public static final EnumNBTType[] VALUES;
        public final Class<? extends NBTBase> classObject;
        
        private EnumNBTType(final Class<? extends NBTBase> c) {
            this.classObject = c;
        }
        
        static {
            VALUES = values();
        }
    }
    
    public static class NBTList<T extends NBTBase> extends ForwardingList<T>
    {
        private final ArrayList<T> backingList;
        private final NBTTagList nbtList;
        
        public NBTList(final NBTTagList nbtList) {
            this.nbtList = nbtList;
            this.backingList = (ArrayList)ObfuscationReflectionHelper.getPrivateValue((Class)NBTTagList.class, (Object)nbtList, 1);
        }
        
        protected List<T> delegate() {
            return this.backingList;
        }
    }
}
