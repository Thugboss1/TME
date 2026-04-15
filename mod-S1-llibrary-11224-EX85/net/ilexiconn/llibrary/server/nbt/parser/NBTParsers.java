// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.nbt.parser;

import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagByteArray;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;

public enum NBTParsers implements INBTParser
{
    BOOLEAN {
        @Override
        public Object parseTag(final NBTBase tag) {
            return ((NBTTagByte)tag).func_150290_f() != 0;
        }
        
        @Override
        public NBTBase parseValue(final Object value) {
            return (NBTBase)new NBTTagByte((byte)(((boolean)value) ? 1 : 0));
        }
    }, 
    BYTE {
        @Override
        public Object parseTag(final NBTBase tag) {
            return ((NBTTagByte)tag).func_150290_f();
        }
        
        @Override
        public NBTBase parseValue(final Object value) {
            return (NBTBase)new NBTTagByte((byte)value);
        }
    }, 
    CHAR {
        @Override
        public Object parseTag(final NBTBase tag) {
            return (char)((NBTTagShort)tag).func_150289_e();
        }
        
        @Override
        public NBTBase parseValue(final Object value) {
            return (NBTBase)new NBTTagShort((short)(char)value);
        }
    }, 
    SHORT {
        @Override
        public Object parseTag(final NBTBase tag) {
            return ((NBTTagShort)tag).func_150289_e();
        }
        
        @Override
        public NBTBase parseValue(final Object value) {
            return (NBTBase)new NBTTagShort((short)value);
        }
    }, 
    INTEGER {
        @Override
        public Object parseTag(final NBTBase tag) {
            return ((NBTTagInt)tag).func_150287_d();
        }
        
        @Override
        public NBTBase parseValue(final Object value) {
            return (NBTBase)new NBTTagInt((int)value);
        }
    }, 
    FLOAT {
        @Override
        public Object parseTag(final NBTBase tag) {
            return ((NBTTagFloat)tag).func_150288_h();
        }
        
        @Override
        public NBTBase parseValue(final Object value) {
            return (NBTBase)new NBTTagFloat((float)value);
        }
    }, 
    LONG {
        @Override
        public Object parseTag(final NBTBase tag) {
            return ((NBTTagLong)tag).func_150291_c();
        }
        
        @Override
        public NBTBase parseValue(final Object value) {
            return (NBTBase)new NBTTagLong((long)value);
        }
    }, 
    DOUBLE {
        @Override
        public Object parseTag(final NBTBase tag) {
            return ((NBTTagDouble)tag).func_150286_g();
        }
        
        @Override
        public NBTBase parseValue(final Object value) {
            return (NBTBase)new NBTTagDouble((double)value);
        }
    }, 
    STRING {
        @Override
        public Object parseTag(final NBTBase tag) {
            return ((NBTTagString)tag).func_150285_a_();
        }
        
        @Override
        public NBTBase parseValue(final Object value) {
            return (NBTBase)new NBTTagString((String)value);
        }
    }, 
    BOOLEAN_ARRAY {
        @Override
        public Object parseTag(final NBTBase tag) {
            final NBTTagCompound list = (NBTTagCompound)tag;
            final Boolean[] boolArray = new Boolean[list.func_74762_e("length")];
            final byte[] boolList = list.func_74770_j("array");
            for (int i = 0; i < boolArray.length; ++i) {
                boolArray[i] = ((boolList[i / 8] >>> i % 8 & 0x1) != 0x0);
            }
            return boolArray;
        }
        
        @Override
        public NBTBase parseValue(final Object value) {
            final Boolean[] valueBoolArray = (Boolean[])value;
            final byte[] valueByteArray = new byte[(valueBoolArray.length + 7) / 8];
            for (int i = 0; i < valueBoolArray.length; ++i) {
                final byte[] array = valueByteArray;
                final int n = i / 8;
                array[n] |= (byte)((((boolean)valueBoolArray[i]) ? 1 : 0) << i % 8);
            }
            final NBTTagCompound byteArrayCompound = new NBTTagCompound();
            byteArrayCompound.func_74768_a("length", valueBoolArray.length);
            byteArrayCompound.func_74773_a("array", valueByteArray);
            return (NBTBase)byteArrayCompound;
        }
    }, 
    BOOLEAN_ARRAY_PRIM {
        @Override
        public Object parseTag(final NBTBase tag) {
            final NBTTagCompound list = (NBTTagCompound)tag;
            final boolean[] boolArray = new boolean[list.func_74762_e("length")];
            final byte[] boolList = list.func_74770_j("array");
            for (int i = 0; i < boolArray.length; ++i) {
                boolArray[i] = ((boolList[i / 8] >>> i % 8 & 0x1) != 0x0);
            }
            return boolArray;
        }
        
        @Override
        public NBTBase parseValue(final Object value) {
            final boolean[] valueBoolArray = (boolean[])value;
            final byte[] valueByteArray = new byte[(valueBoolArray.length + 7) / 8];
            for (int i = 0; i < valueBoolArray.length; ++i) {
                final byte[] array = valueByteArray;
                final int n = i / 8;
                array[n] |= (byte)((valueBoolArray[i] ? 1 : 0) << i % 8);
            }
            final NBTTagCompound byteArrayCompound = new NBTTagCompound();
            byteArrayCompound.func_74768_a("length", valueBoolArray.length);
            byteArrayCompound.func_74773_a("array", valueByteArray);
            return (NBTBase)byteArrayCompound;
        }
    }, 
    BYTE_ARRAY {
        @Override
        public Object parseTag(final NBTBase tag) {
            final byte[] bytePrimArray = ((NBTTagByteArray)tag).func_150292_c();
            final Byte[] byteArray = new Byte[bytePrimArray.length];
            for (int i = 0; i < byteArray.length; ++i) {
                byteArray[i] = bytePrimArray[i];
            }
            return byteArray;
        }
        
        @Override
        public NBTBase parseValue(final Object value) {
            final Byte[] valueByteArray = (Byte[])value;
            final byte[] valuePrimByteArray = new byte[valueByteArray.length];
            for (int i = 0; i < valueByteArray.length; ++i) {
                valuePrimByteArray[i] = valueByteArray[i];
            }
            return (NBTBase)new NBTTagByteArray(valuePrimByteArray);
        }
    }, 
    BYTE_ARRAY_PRIM {
        @Override
        public Object parseTag(final NBTBase tag) {
            return ((NBTTagByteArray)tag).func_150292_c();
        }
        
        @Override
        public NBTBase parseValue(final Object value) {
            return (NBTBase)new NBTTagByteArray((byte[])value);
        }
    }, 
    CHAR_ARRAY {
        @Override
        public Object parseTag(final NBTBase tag) {
            final NBTTagList charList = (NBTTagList)tag;
            final Character[] charArray = new Character[charList.func_74745_c()];
            for (int i = 0; i < charArray.length; ++i) {
                charArray[i] = (char)((NBTTagShort)charList.func_179238_g(i)).func_150289_e();
            }
            return charArray;
        }
        
        @Override
        public NBTBase parseValue(final Object value) {
            final Character[] valueCharArray = (Character[])value;
            final NBTTagList list = new NBTTagList();
            for (final Character aValueCharArray : valueCharArray) {
                list.func_74742_a((NBTBase)new NBTTagShort((short)(char)aValueCharArray));
            }
            return (NBTBase)list;
        }
    }, 
    CHAR_ARRAY_PRIM {
        @Override
        public Object parseTag(final NBTBase tag) {
            final NBTTagList charList = (NBTTagList)tag;
            final char[] charArray = new char[charList.func_74745_c()];
            for (int i = 0; i < charArray.length; ++i) {
                charArray[i] = (char)((NBTTagShort)charList.func_179238_g(i)).func_150289_e();
            }
            return charArray;
        }
        
        @Override
        public NBTBase parseValue(final Object value) {
            final char[] valueCharArray = (char[])value;
            final NBTTagList list = new NBTTagList();
            for (final Character aValueCharArray : valueCharArray) {
                list.func_74742_a((NBTBase)new NBTTagShort((short)(char)aValueCharArray));
            }
            return (NBTBase)list;
        }
    }, 
    SHORT_ARRAY {
        @Override
        public Object parseTag(final NBTBase tag) {
            final NBTTagList charList = (NBTTagList)tag;
            final Short[] charArray = new Short[charList.func_74745_c()];
            for (int i = 0; i < charArray.length; ++i) {
                charArray[i] = ((NBTTagShort)charList.func_179238_g(i)).func_150289_e();
            }
            return charArray;
        }
        
        @Override
        public NBTBase parseValue(final Object value) {
            final Short[] valueShortArray = (Short[])value;
            final NBTTagList list = new NBTTagList();
            for (final Short aValueShortArray : valueShortArray) {
                list.func_74742_a((NBTBase)new NBTTagShort((short)aValueShortArray));
            }
            return (NBTBase)list;
        }
    }, 
    SHORT_ARRAY_PRIM {
        @Override
        public Object parseTag(final NBTBase tag) {
            final NBTTagList charList = (NBTTagList)tag;
            final short[] charArray = new short[charList.func_74745_c()];
            for (int i = 0; i < charArray.length; ++i) {
                charArray[i] = ((NBTTagShort)charList.func_179238_g(i)).func_150289_e();
            }
            return charArray;
        }
        
        @Override
        public NBTBase parseValue(final Object value) {
            final short[] valueShortArray = (short[])value;
            final NBTTagList list = new NBTTagList();
            for (final Short aValueShortArray : valueShortArray) {
                list.func_74742_a((NBTBase)new NBTTagShort((short)aValueShortArray));
            }
            return (NBTBase)list;
        }
    }, 
    INTEGER_ARRAY {
        @Override
        public Object parseTag(final NBTBase tag) {
            final NBTTagIntArray intList = (NBTTagIntArray)tag;
            final int[] intPrimArray = intList.func_150302_c();
            final Integer[] intArray = new Integer[intPrimArray.length];
            for (int i = 0; i < intArray.length; ++i) {
                intArray[i] = intPrimArray[i];
            }
            return intArray;
        }
        
        @Override
        public NBTBase parseValue(final Object value) {
            final Integer[] valueIntArray = (Integer[])value;
            final int[] valuePrimIntArray = new int[valueIntArray.length];
            for (int i = 0; i < valueIntArray.length; ++i) {
                valuePrimIntArray[i] = valueIntArray[i];
            }
            return (NBTBase)new NBTTagIntArray(valuePrimIntArray);
        }
    }, 
    INTEGER_ARRAY_PRIM {
        @Override
        public Object parseTag(final NBTBase tag) {
            return ((NBTTagIntArray)tag).func_150302_c();
        }
        
        @Override
        public NBTBase parseValue(final Object value) {
            return (NBTBase)new NBTTagIntArray((int[])value);
        }
    }, 
    FLOAT_ARRAY {
        @Override
        public Object parseTag(final NBTBase tag) {
            final NBTTagList floatList = (NBTTagList)tag;
            final Float[] floatArray = new Float[floatList.func_74745_c()];
            for (int i = 0; i < floatArray.length; ++i) {
                floatArray[i] = ((NBTTagFloat)floatList.func_179238_g(i)).func_150288_h();
            }
            return floatArray;
        }
        
        @Override
        public NBTBase parseValue(final Object value) {
            final Float[] valueFloatArray = (Float[])value;
            final NBTTagList list = new NBTTagList();
            for (final Float aValueFloatArray : valueFloatArray) {
                list.func_74742_a((NBTBase)new NBTTagFloat((float)aValueFloatArray));
            }
            return (NBTBase)list;
        }
    }, 
    FLOAT_ARRAY_PRIM {
        @Override
        public Object parseTag(final NBTBase tag) {
            final NBTTagList floatList = (NBTTagList)tag;
            final float[] floatArray = new float[floatList.func_74745_c()];
            for (int i = 0; i < floatArray.length; ++i) {
                floatArray[i] = ((NBTTagFloat)floatList.func_179238_g(i)).func_150288_h();
            }
            return floatArray;
        }
        
        @Override
        public NBTBase parseValue(final Object value) {
            final float[] valueFloatArray = (float[])value;
            final NBTTagList list = new NBTTagList();
            for (final float aValueFloatArray : valueFloatArray) {
                list.func_74742_a((NBTBase)new NBTTagFloat(aValueFloatArray));
            }
            return (NBTBase)list;
        }
    }, 
    LONG_ARRAY {
        @Override
        public Object parseTag(final NBTBase tag) {
            final NBTTagList longList = (NBTTagList)tag;
            final Long[] longArray = new Long[longList.func_74745_c()];
            for (int i = 0; i < longArray.length; ++i) {
                longArray[i] = ((NBTTagLong)longList.func_179238_g(i)).func_150291_c();
            }
            return longArray;
        }
        
        @Override
        public NBTBase parseValue(final Object value) {
            final Long[] valueLongArray = (Long[])value;
            final NBTTagList list = new NBTTagList();
            for (final Long aValueLongArray : valueLongArray) {
                list.func_74742_a((NBTBase)new NBTTagLong((long)aValueLongArray));
            }
            return (NBTBase)list;
        }
    }, 
    LONG_ARRAY_PRIM {
        @Override
        public Object parseTag(final NBTBase tag) {
            final NBTTagList longList = (NBTTagList)tag;
            final long[] longArray = new long[longList.func_74745_c()];
            for (int i = 0; i < longArray.length; ++i) {
                longArray[i] = ((NBTTagLong)longList.func_179238_g(i)).func_150291_c();
            }
            return longArray;
        }
        
        @Override
        public NBTBase parseValue(final Object value) {
            final long[] valueLongArray = (long[])value;
            final NBTTagList list = new NBTTagList();
            for (final long aValueLongArray : valueLongArray) {
                list.func_74742_a((NBTBase)new NBTTagLong(aValueLongArray));
            }
            return (NBTBase)list;
        }
    }, 
    DOUBLE_ARRAY {
        @Override
        public Object parseTag(final NBTBase tag) {
            final NBTTagList doubleList = (NBTTagList)tag;
            final Double[] doubleArray = new Double[doubleList.func_74745_c()];
            for (int i = 0; i < doubleArray.length; ++i) {
                doubleArray[i] = ((NBTTagDouble)doubleList.func_179238_g(i)).func_150286_g();
            }
            return doubleArray;
        }
        
        @Override
        public NBTBase parseValue(final Object value) {
            final Double[] valueDoubleArray = (Double[])value;
            final NBTTagList list = new NBTTagList();
            for (final Double aValueDoubleArray : valueDoubleArray) {
                list.func_74742_a((NBTBase)new NBTTagDouble((double)aValueDoubleArray));
            }
            return (NBTBase)list;
        }
    }, 
    DOUBLE_ARRAY_PRIM {
        @Override
        public Object parseTag(final NBTBase tag) {
            final NBTTagList doubleList = (NBTTagList)tag;
            final double[] doubleArray = new double[doubleList.func_74745_c()];
            for (int i = 0; i < doubleArray.length; ++i) {
                doubleArray[i] = ((NBTTagDouble)doubleList.func_179238_g(i)).func_150286_g();
            }
            return doubleArray;
        }
        
        @Override
        public NBTBase parseValue(final Object value) {
            final double[] valueDoubleArray = (double[])value;
            final NBTTagList list = new NBTTagList();
            for (final double aValueDoubleArray : valueDoubleArray) {
                list.func_74742_a((NBTBase)new NBTTagDouble(aValueDoubleArray));
            }
            return (NBTBase)list;
        }
    }, 
    STRING_ARRAY {
        @Override
        public Object parseTag(final NBTBase tag) {
            final NBTTagList stringList = (NBTTagList)tag;
            final String[] stringArray = new String[stringList.func_74745_c()];
            for (int i = 0; i < stringArray.length; ++i) {
                stringArray[i] = ((NBTTagString)stringList.func_179238_g(i)).func_150285_a_();
            }
            return stringArray;
        }
        
        @Override
        public NBTBase parseValue(final Object value) {
            final String[] valueStringArray = (String[])value;
            final NBTTagList list = new NBTTagList();
            for (final String aValueStringArray : valueStringArray) {
                list.func_74742_a((NBTBase)new NBTTagString(aValueStringArray));
            }
            return (NBTBase)list;
        }
    }, 
    ITEM_STACK {
        @Override
        public Object parseTag(final NBTBase tag) {
            return new ItemStack((NBTTagCompound)tag);
        }
        
        @Override
        public NBTBase parseValue(final Object value) {
            final NBTTagCompound itemStackCompound = new NBTTagCompound();
            ((ItemStack)value).func_77955_b(itemStackCompound);
            return (NBTBase)itemStackCompound;
        }
    }, 
    BLOCK_POS {
        @Override
        public Object parseTag(final NBTBase tag) {
            final NBTTagCompound blockPosCompound = (NBTTagCompound)tag;
            return new BlockPos(blockPosCompound.func_74762_e("x"), blockPosCompound.func_74762_e("y"), blockPosCompound.func_74762_e("z"));
        }
        
        @Override
        public NBTBase parseValue(final Object value) {
            final NBTTagCompound blockPosCompound = new NBTTagCompound();
            blockPosCompound.func_74768_a("x", ((BlockPos)value).func_177958_n());
            blockPosCompound.func_74768_a("y", ((BlockPos)value).func_177956_o());
            blockPosCompound.func_74768_a("z", ((BlockPos)value).func_177952_p());
            return (NBTBase)blockPosCompound;
        }
    };
    
    public static <V, T extends NBTBase> INBTParser<V, T> getBuiltinParser(final Class<V> type) {
        if (Boolean.class.isAssignableFrom(type) || Boolean.TYPE.isAssignableFrom(type)) {
            return NBTParsers.BOOLEAN;
        }
        if (Byte.class.isAssignableFrom(type) || Byte.TYPE.isAssignableFrom(type)) {
            return NBTParsers.BYTE;
        }
        if (Character.class.isAssignableFrom(type) || Character.TYPE.isAssignableFrom(type)) {
            return NBTParsers.CHAR;
        }
        if (Short.class.isAssignableFrom(type) || Short.TYPE.isAssignableFrom(type)) {
            return NBTParsers.SHORT;
        }
        if (Integer.class.isAssignableFrom(type) || Integer.TYPE.isAssignableFrom(type)) {
            return NBTParsers.INTEGER;
        }
        if (Float.class.isAssignableFrom(type) || Float.TYPE.isAssignableFrom(type)) {
            return NBTParsers.FLOAT;
        }
        if (Long.class.isAssignableFrom(type) || Long.TYPE.isAssignableFrom(type)) {
            return NBTParsers.LONG;
        }
        if (Double.class.isAssignableFrom(type) || Double.TYPE.isAssignableFrom(type)) {
            return NBTParsers.DOUBLE;
        }
        if (String.class.isAssignableFrom(type)) {
            return NBTParsers.STRING;
        }
        if (Boolean[].class.isAssignableFrom(type)) {
            return NBTParsers.BOOLEAN_ARRAY;
        }
        if (Byte[].class.isAssignableFrom(type)) {
            return NBTParsers.BYTE_ARRAY;
        }
        if (Character[].class.isAssignableFrom(type)) {
            return NBTParsers.CHAR_ARRAY;
        }
        if (Short[].class.isAssignableFrom(type)) {
            return NBTParsers.SHORT_ARRAY;
        }
        if (Integer[].class.isAssignableFrom(type)) {
            return NBTParsers.INTEGER_ARRAY;
        }
        if (Float[].class.isAssignableFrom(type)) {
            return NBTParsers.FLOAT_ARRAY;
        }
        if (Long[].class.isAssignableFrom(type)) {
            return NBTParsers.LONG_ARRAY;
        }
        if (Double[].class.isAssignableFrom(type)) {
            return NBTParsers.DOUBLE_ARRAY;
        }
        if (boolean[].class.isAssignableFrom(type)) {
            return NBTParsers.BOOLEAN_ARRAY_PRIM;
        }
        if (byte[].class.isAssignableFrom(type)) {
            return NBTParsers.BYTE_ARRAY_PRIM;
        }
        if (char[].class.isAssignableFrom(type)) {
            return NBTParsers.CHAR_ARRAY_PRIM;
        }
        if (short[].class.isAssignableFrom(type)) {
            return NBTParsers.SHORT_ARRAY_PRIM;
        }
        if (int[].class.isAssignableFrom(type)) {
            return NBTParsers.INTEGER_ARRAY_PRIM;
        }
        if (float[].class.isAssignableFrom(type)) {
            return NBTParsers.FLOAT_ARRAY_PRIM;
        }
        if (long[].class.isAssignableFrom(type)) {
            return NBTParsers.LONG_ARRAY_PRIM;
        }
        if (double[].class.isAssignableFrom(type)) {
            return NBTParsers.DOUBLE_ARRAY_PRIM;
        }
        if (String[].class.isAssignableFrom(type)) {
            return NBTParsers.STRING_ARRAY;
        }
        if (type == ItemStack.class) {
            return NBTParsers.ITEM_STACK;
        }
        if (type == BlockPos.class) {
            return NBTParsers.BLOCK_POS;
        }
        return null;
    }
}
