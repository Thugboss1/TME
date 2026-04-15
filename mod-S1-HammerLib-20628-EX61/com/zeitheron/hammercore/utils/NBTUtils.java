// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import java.io.InputStream;
import java.io.DataInputStream;
import java.io.ByteArrayInputStream;
import java.nio.ByteOrder;
import java.nio.ByteBuffer;
import org.apache.commons.lang3.ArrayUtils;
import java.io.IOException;
import java.io.DataOutput;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagList;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.nbt.NBTTagCompound;

public class NBTUtils
{
    public static void writeNumberToNBT(final String key, final NBTTagCompound nbt, final Number number) {
        final NumberUtils.EnumNumberType type = NumberUtils.getType(number);
        if (type != null && type != NumberUtils.EnumNumberType.UNDEFINED) {
            nbt.func_74773_a(key, NumberUtils.asBytes(number));
        }
    }
    
    public static Number readNumberFromNBT(final String key, final NBTTagCompound nbt) {
        return NumberUtils.fromBytes(nbt.func_74770_j(key));
    }
    
    public static void writeStringArrayToNBT(final String key, final NBTTagCompound nbt, final String... $) {
        nbt.func_74768_a(key + "Length", $.length);
        for (int i = 0; i < $.length; ++i) {
            nbt.func_74778_a(key + i, $[i]);
        }
    }
    
    public static String[] readStringArrayFromNBT(final String key, final NBTTagCompound nbt) {
        final String[] $ = new String[nbt.func_74762_e(key + "Length")];
        for (int i = 0; i < $.length; ++i) {
            $[i] = nbt.func_74779_i(key + i);
        }
        return $;
    }
    
    public static void writeUUIDArrayToNBT(final String key, final NBTTagCompound nbt, final UUID... $) {
        nbt.func_74768_a(key + "Length", $.length);
        for (int i = 0; i < $.length; ++i) {
            nbt.func_186854_a(key + i, $[i]);
        }
    }
    
    public static UUID[] readUUIDArrayFromNBT(final String key, final NBTTagCompound nbt) {
        final UUID[] $ = new UUID[nbt.func_74762_e(key + "Length")];
        for (int i = 0; i < $.length; ++i) {
            $[i] = nbt.func_186857_a(key + i);
        }
        return $;
    }
    
    public static List<String> readStringListFromNBT(final NBTTagCompound nbt, final String key) {
        final List<String> list = new ArrayList<String>();
        final NBTTagList tl = nbt.func_150295_c(key, 8);
        for (int i = 0; i < tl.func_74745_c(); ++i) {
            list.add(tl.func_150307_f(i));
        }
        return list;
    }
    
    public static NBTTagCompound writeStringListToNBT(final NBTTagCompound nbt, final String key, final List<String> list) {
        final NBTTagList tl = new NBTTagList();
        for (int i = 0; i < list.size(); ++i) {
            tl.func_74742_a((NBTBase)new NBTTagString((String)list.get(i)));
        }
        nbt.func_74782_a(key, (NBTBase)tl);
        return nbt;
    }
    
    public static void removeTagFromItemStack(final ItemStack stack, final String tag) {
        if (!stack.func_190926_b() && stack.func_77942_o()) {
            stack.func_77978_p().func_82580_o(tag);
            if (stack.func_77978_p().func_82582_d()) {
                stack.func_77982_d((NBTTagCompound)null);
            }
        }
    }
    
    public static int[] toIA(final NBTTagCompound comp) {
        final ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try {
            CompressedStreamTools.func_74800_a(comp, (DataOutput)new DataOutputStream(baos));
        }
        catch (final IOException ex) {}
        byte[] data;
        for (data = baos.toByteArray(); data.length % 4 != 0; data = ArrayUtils.add(data, (byte)0)) {}
        final ByteBuffer buffer = ByteBuffer.wrap(data).order(ByteOrder.LITTLE_ENDIAN);
        final int[] ret = new int[data.length / 4];
        buffer.asIntBuffer().get(ret);
        return ret;
    }
    
    public static NBTTagCompound toNBT(final int[] ia) {
        final ByteBuffer buffer = ByteBuffer.allocate(ia.length * 4).order(ByteOrder.LITTLE_ENDIAN);
        buffer.asIntBuffer().put(ia);
        buffer.flip();
        final byte[] data = buffer.array();
        try {
            return CompressedStreamTools.func_74794_a(new DataInputStream(new ByteArrayInputStream(data)));
        }
        catch (final IOException e) {
            return new NBTTagCompound();
        }
    }
}
