// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util;

import net.minecraft.entity.player.EntityPlayer;
import java.io.DataOutput;
import java.io.DataOutputStream;
import com.feed_the_beast.ftblib.lib.io.ByteCounterOutputStream;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.nbt.NBTTagByteArray;
import net.minecraft.nbt.NBTTagList;
import java.util.Iterator;
import javax.annotation.Nullable;
import java.io.InputStream;
import java.io.FileInputStream;
import net.minecraft.world.storage.ThreadedFileIOBase;
import java.io.OutputStream;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.FileOutputStream;
import java.io.File;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.nbt.NBTTagByte;

public class NBTUtils
{
    public static final NBTTagByte BYTE_0;
    public static final NBTTagByte BYTE_1;
    private static final TextFormatting[] COLORS;
    
    public static void renameTag(final NBTTagCompound nbt, final String oldName, final String newName) {
        final NBTBase tag = nbt.func_74781_a(oldName);
        if (tag != null) {
            nbt.func_82580_o(oldName);
            nbt.func_74782_a(newName, tag);
        }
    }
    
    public static void writeNBT(final File file, final NBTTagCompound tag) {
        try (final FileOutputStream stream = new FileOutputStream(FileUtils.newFile(file))) {
            CompressedStreamTools.func_74799_a(tag, (OutputStream)stream);
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
    
    public static void writeNBTSafe(final File file, final NBTTagCompound tag) {
        ThreadedFileIOBase.func_178779_a().func_75735_a(() -> {
            writeNBT(file, tag);
            return false;
        });
    }
    
    @Nullable
    public static NBTTagCompound readNBT(final File file) {
        if (!file.exists() || !file.isFile()) {
            return null;
        }
        try (final InputStream stream = new FileInputStream(file)) {
            return CompressedStreamTools.func_74796_a(stream);
        }
        catch (final Exception ex) {
            try {
                return CompressedStreamTools.func_74797_a(file);
            }
            catch (final Exception ex2) {
                return null;
            }
        }
    }
    
    public static void copyTags(@Nullable final NBTTagCompound from, @Nullable final NBTTagCompound to) {
        if (from != null && to != null && !from.func_82582_d()) {
            for (final String key : from.func_150296_c()) {
                to.func_74782_a(key, from.func_74781_a(key));
            }
        }
    }
    
    @Nullable
    public static NBTTagCompound minimize(@Nullable final NBTTagCompound nbt) {
        if (nbt == null || nbt.func_82582_d()) {
            return null;
        }
        NBTTagCompound nbt2 = null;
        for (final String key : nbt.func_150296_c()) {
            NBTBase nbt3 = nbt.func_74781_a(key);
            if (nbt3 instanceof NBTTagCompound) {
                nbt3 = (NBTBase)minimize((NBTTagCompound)nbt3);
            }
            else if (nbt3 instanceof NBTTagList) {
                nbt3 = (NBTBase)minimize((NBTTagList)nbt3);
            }
            if (nbt3 != null) {
                if (nbt2 == null) {
                    nbt2 = new NBTTagCompound();
                }
                nbt2.func_74782_a(key, nbt3);
            }
        }
        return nbt2;
    }
    
    @Nullable
    public static NBTTagList minimize(@Nullable final NBTTagList nbt) {
        return (nbt == null || nbt.func_82582_d()) ? null : nbt;
    }
    
    public static String getColoredNBTString(@Nullable final NBTBase nbt) {
        return getColoredNBTString(new StringBuilder(), nbt, 0).toString();
    }
    
    private static StringBuilder getColoredNBTString(final StringBuilder builder, @Nullable final NBTBase nbt, final int level) {
        if (nbt == null) {
            return builder.append(TextFormatting.DARK_GRAY).append("null");
        }
        switch (nbt.func_74732_a()) {
            case 0: {
                return builder.append(TextFormatting.DARK_GRAY).append("null");
            }
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 99: {
                return builder.append(TextFormatting.GRAY).append(nbt.toString());
            }
            case 8: {
                return builder.append(TextFormatting.GRAY).append(nbt.toString());
            }
            case 9: {
                final NBTTagList list = (NBTTagList)nbt;
                builder.append(NBTUtils.COLORS[level % NBTUtils.COLORS.length]).append('[');
                for (int i = 0; i < list.func_74745_c(); ++i) {
                    if (i > 0) {
                        builder.append(TextFormatting.DARK_GRAY).append(',').append(' ');
                    }
                    getColoredNBTString(builder, list.func_179238_g(i), level + 1);
                }
                return builder.append(NBTUtils.COLORS[level % NBTUtils.COLORS.length]).append(']');
            }
            case 10: {
                final NBTTagCompound map = (NBTTagCompound)nbt;
                builder.append(NBTUtils.COLORS[level % NBTUtils.COLORS.length]).append('{');
                boolean first = true;
                for (final String key : map.func_150296_c()) {
                    if (first) {
                        first = false;
                    }
                    else {
                        builder.append(TextFormatting.DARK_GRAY).append(',').append(' ');
                    }
                    builder.append(TextFormatting.DARK_GRAY).append(key).append(':').append(' ');
                    getColoredNBTString(builder, map.func_74781_a(key), level + 1);
                }
                return builder.append(NBTUtils.COLORS[level % NBTUtils.COLORS.length]).append('}');
            }
            case 7: {
                final NBTTagByteArray list2 = (NBTTagByteArray)nbt;
                builder.append(NBTUtils.COLORS[level % NBTUtils.COLORS.length]).append('[');
                for (int i = 0; i < list2.func_150292_c().length; ++i) {
                    if (i > 0) {
                        builder.append(TextFormatting.DARK_GRAY).append(',').append(' ');
                    }
                    builder.append(TextFormatting.GRAY).append(list2.func_150292_c()[i]);
                }
                return builder.append(NBTUtils.COLORS[level % NBTUtils.COLORS.length]).append(']');
            }
            case 11: {
                final NBTTagIntArray list3 = (NBTTagIntArray)nbt;
                builder.append(NBTUtils.COLORS[level % NBTUtils.COLORS.length]).append('[');
                for (int i = 0; i < list3.func_150302_c().length; ++i) {
                    if (i > 0) {
                        builder.append(TextFormatting.DARK_GRAY).append(',').append(' ');
                    }
                    builder.append(TextFormatting.GRAY).append(list3.func_150302_c()[i]);
                }
                return builder.append(NBTUtils.COLORS[level % NBTUtils.COLORS.length]).append(']');
            }
            default: {
                return builder.append(TextFormatting.GRAY).append(nbt.toString());
            }
        }
    }
    
    public static long getSizeInBytes(final NBTTagCompound nbt, final boolean compressed) {
        try {
            final ByteCounterOutputStream byteCounter = new ByteCounterOutputStream();
            if (compressed) {
                CompressedStreamTools.func_74799_a(nbt, (OutputStream)byteCounter);
            }
            else {
                CompressedStreamTools.func_74800_a(nbt, (DataOutput)new DataOutputStream(byteCounter));
            }
            return byteCounter.getSize();
        }
        catch (final Exception ex) {
            return -1L;
        }
    }
    
    public static NBTTagCompound getPersistedData(final EntityPlayer player, final boolean createIfMissing) {
        final NBTTagCompound tag = player.getEntityData().func_74775_l("PlayerPersisted");
        if (createIfMissing) {
            player.getEntityData().func_74782_a("PlayerPersisted", (NBTBase)tag);
        }
        return tag;
    }
    
    static {
        BYTE_0 = new NBTTagByte((byte)0);
        BYTE_1 = new NBTTagByte((byte)1);
        COLORS = new TextFormatting[] { TextFormatting.BLUE, TextFormatting.DARK_GREEN, TextFormatting.YELLOW, TextFormatting.RED };
    }
}
