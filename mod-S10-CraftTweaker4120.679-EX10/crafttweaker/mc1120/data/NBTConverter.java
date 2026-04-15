// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.data;

import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTTagInt;
import java.util.Iterator;
import java.util.Map;
import crafttweaker.api.data.DataIntArray;
import net.minecraft.nbt.NBTTagIntArray;
import crafttweaker.api.data.DataMap;
import net.minecraft.nbt.NBTTagCompound;
import java.util.HashMap;
import crafttweaker.api.data.DataList;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Collection;
import net.minecraft.nbt.NBTTagList;
import crafttweaker.api.data.DataString;
import net.minecraft.nbt.NBTTagString;
import crafttweaker.api.data.DataByteArray;
import net.minecraft.nbt.NBTTagByteArray;
import crafttweaker.api.data.DataDouble;
import crafttweaker.api.data.DataFloat;
import crafttweaker.api.data.DataLong;
import crafttweaker.api.data.DataInt;
import crafttweaker.api.data.DataShort;
import crafttweaker.api.data.DataByte;
import net.minecraft.nbt.NBTPrimitive;
import crafttweaker.api.data.IData;
import net.minecraft.nbt.NBTBase;
import crafttweaker.api.data.IDataConverter;

public class NBTConverter implements IDataConverter<NBTBase>
{
    private static final NBTConverter INSTANCE;
    
    public static NBTBase from(final IData data) {
        return data.convert((IDataConverter<NBTBase>)NBTConverter.INSTANCE);
    }
    
    public static IData from(final NBTBase nbt, final boolean immutable) {
        if (nbt == null) {
            return null;
        }
        switch (nbt.func_74732_a()) {
            case 1: {
                return new DataByte(((NBTPrimitive)nbt).func_150290_f());
            }
            case 2: {
                return new DataShort(((NBTPrimitive)nbt).func_150289_e());
            }
            case 3: {
                return new DataInt(((NBTPrimitive)nbt).func_150287_d());
            }
            case 4: {
                return new DataLong(((NBTPrimitive)nbt).func_150291_c());
            }
            case 5: {
                return new DataFloat(((NBTPrimitive)nbt).func_150288_h());
            }
            case 6: {
                return new DataDouble(((NBTPrimitive)nbt).func_150286_g());
            }
            case 7: {
                return new DataByteArray(((NBTTagByteArray)nbt).func_150292_c(), immutable);
            }
            case 8: {
                return new DataString(((NBTTagString)nbt).func_150285_a_());
            }
            case 9: {
                final List<NBTBase> original = ((NBTTagList)nbt).field_74747_a;
                final List<IData> values = new ArrayList<IData>((Collection<? extends IData>)original.stream().map(value -> from(value, immutable)).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
                return new DataList(values, immutable);
            }
            case 10: {
                final Map<String, IData> values2 = new HashMap<String, IData>();
                final NBTTagCompound original2 = (NBTTagCompound)nbt;
                for (final String key : original2.func_150296_c()) {
                    values2.put(key, from(original2.func_74781_a(key), immutable));
                }
                return new DataMap(values2, immutable);
            }
            case 11: {
                return new DataIntArray(((NBTTagIntArray)nbt).func_150302_c(), immutable);
            }
            default: {
                throw new RuntimeException("Unknown tag type: " + nbt.func_74732_a());
            }
        }
    }
    
    public static void updateMap(final NBTTagCompound nbt, final IData data) {
        final NBTUpdater updater = new NBTUpdater(nbt);
        data.convert((IDataConverter<Object>)updater);
    }
    
    @Override
    public NBTBase fromBool(final boolean value) {
        return (NBTBase)new NBTTagInt((int)(value ? 1 : 0));
    }
    
    @Override
    public NBTBase fromByte(final byte value) {
        return (NBTBase)new NBTTagByte(value);
    }
    
    @Override
    public NBTBase fromShort(final short value) {
        return (NBTBase)new NBTTagShort(value);
    }
    
    @Override
    public NBTBase fromInt(final int value) {
        return (NBTBase)new NBTTagInt(value);
    }
    
    @Override
    public NBTBase fromLong(final long value) {
        return (NBTBase)new NBTTagLong(value);
    }
    
    @Override
    public NBTBase fromFloat(final float value) {
        return (NBTBase)new NBTTagFloat(value);
    }
    
    @Override
    public NBTBase fromDouble(final double value) {
        return (NBTBase)new NBTTagDouble(value);
    }
    
    @Override
    public NBTBase fromString(final String value) {
        return (NBTBase)new NBTTagString(value);
    }
    
    @Override
    public NBTBase fromList(final List<IData> values) {
        final NBTTagList result = new NBTTagList();
        for (final IData value : values) {
            result.func_74742_a(from(value));
        }
        return (NBTBase)result;
    }
    
    @Override
    public NBTBase fromMap(final Map<String, IData> values) {
        final NBTTagCompound result = new NBTTagCompound();
        for (final Map.Entry<String, IData> entry : values.entrySet()) {
            result.func_74782_a((String)entry.getKey(), from(entry.getValue()));
        }
        return (NBTBase)result;
    }
    
    @Override
    public NBTBase fromByteArray(final byte[] value) {
        return (NBTBase)new NBTTagByteArray(value);
    }
    
    @Override
    public NBTBase fromIntArray(final int[] value) {
        return (NBTBase)new NBTTagIntArray(value);
    }
    
    static {
        INSTANCE = new NBTConverter();
    }
}
