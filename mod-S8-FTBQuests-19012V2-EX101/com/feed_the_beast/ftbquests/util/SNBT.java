// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.util;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import net.minecraft.nbt.NBTTagLong;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraft.nbt.NBTTagLongArray;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTTagByteArray;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagEnd;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import java.io.Writer;
import java.io.PrintWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.FileOutputStream;
import java.util.regex.Matcher;
import net.minecraft.nbt.NBTException;
import com.feed_the_beast.ftbquests.FTBQuests;
import net.minecraft.nbt.JsonToNBT;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.FileInputStream;
import javax.annotation.Nullable;
import com.feed_the_beast.ftblib.lib.util.NBTUtils;
import net.minecraft.nbt.NBTTagCompound;
import java.io.File;
import net.minecraft.nbt.NBTTagString;
import java.util.regex.Pattern;

public class SNBT
{
    private static final Pattern SIMPLE_VALUE;
    private static final Pattern BYTE_ARRAY_MATCHER;
    private static final Pattern LONG_ARRAY_MATCHER;
    
    public static String handleEscape(final String string) {
        return SNBT.SIMPLE_VALUE.matcher(string).matches() ? string : NBTTagString.func_193588_a(string);
    }
    
    @Nullable
    public static NBTTagCompound readOrTransform(final File dir, final String filename) {
        final File snbtFile = new File(dir, filename + ".snbt");
        final File nbtFile = new File(dir, filename + ".nbt");
        NBTTagCompound nbt = read(snbtFile);
        if (nbt != null) {
            if (nbtFile.exists()) {
                nbtFile.delete();
            }
            return nbt;
        }
        nbt = NBTUtils.readNBT(nbtFile);
        if (nbt != null && nbtFile.delete()) {
            write(snbtFile, nbt);
        }
        return nbt;
    }
    
    @Nullable
    public static NBTTagCompound read(final File file) {
        if (!file.exists()) {
            return null;
        }
        final StringBuilder s = new StringBuilder();
        try (final BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                s.append(line.trim());
            }
            String s2 = s.toString();
            StringBuffer sb = new StringBuffer(s2.length());
            Matcher matcher = SNBT.BYTE_ARRAY_MATCHER.matcher(s2);
            while (matcher.find()) {
                final String s3 = matcher.group(1);
                if (!s3.isEmpty()) {
                    final String[] s4 = s3.split(",");
                    for (int i = 0; i < s4.length; ++i) {
                        if (!s4[i].endsWith("b") && !s4[i].endsWith("B")) {
                            final StringBuilder sb2 = new StringBuilder();
                            final String[] array = s4;
                            final int n = i;
                            array[n] = sb2.append(array[n]).append('b').toString();
                        }
                    }
                    matcher.appendReplacement(sb, "[B;" + String.join(",", (CharSequence[])s4) + "]");
                }
                else {
                    matcher.appendReplacement(sb, "[B;]");
                }
            }
            matcher.appendTail(sb);
            s2 = sb.toString();
            sb = new StringBuffer(s2.length());
            matcher = SNBT.LONG_ARRAY_MATCHER.matcher(s2);
            while (matcher.find()) {
                final String s3 = matcher.group(1);
                if (!s3.isEmpty()) {
                    final String[] s4 = s3.split(",");
                    for (int i = 0; i < s4.length; ++i) {
                        if (!s4[i].endsWith("l") && !s4[i].endsWith("L")) {
                            final StringBuilder sb3 = new StringBuilder();
                            final String[] array2 = s4;
                            final int n2 = i;
                            array2[n2] = sb3.append(array2[n2]).append('L').toString();
                        }
                    }
                    matcher.appendReplacement(sb, "[L;" + String.join(",", (CharSequence[])s4) + "]");
                }
                else {
                    matcher.appendReplacement(sb, "[L;]");
                }
            }
            matcher.appendTail(sb);
            s2 = sb.toString();
            return JsonToNBT.func_180713_a(s2);
        }
        catch (final NBTException ex) {
            FTBQuests.LOGGER.error("Failed to read " + file.getAbsolutePath() + ": " + ex);
        }
        catch (final Exception ex2) {}
        return null;
    }
    
    public static void write(final File file, final NBTTagCompound out) {
        if (!file.exists()) {
            final File p = file.getParentFile();
            if (!p.exists()) {
                p.mkdirs();
            }
            try {
                file.createNewFile();
            }
            catch (final Exception ex) {}
        }
        try (final PrintWriter writer = new PrintWriter(new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8))) {
            final SNBTBuilder builder = new SNBTBuilder();
            append(builder, (NBTBase)out);
            builder.println();
            for (final String s : builder.lines) {
                writer.println(s);
            }
        }
        catch (final Exception ex2) {}
    }
    
    private static void append(final SNBTBuilder builder, @Nullable final NBTBase nbt) {
        if (nbt == null || nbt instanceof NBTTagEnd) {
            builder.print("null");
        }
        else if (nbt instanceof NBTTagCompound) {
            final NBTTagCompound compound = (NBTTagCompound)nbt;
            if (compound.func_82582_d()) {
                builder.print("{}");
                return;
            }
            builder.print("{");
            builder.println();
            builder.push();
            int index = 0;
            for (final String key : compound.func_150296_c()) {
                ++index;
                builder.print(handleEscape(key));
                builder.print(": ");
                append(builder, compound.func_74781_a(key));
                if (index != compound.func_186856_d()) {
                    builder.print(",");
                }
                builder.println();
            }
            builder.pop();
            builder.print("}");
        }
        else if (nbt instanceof NBTTagList) {
            final NBTTagList list = (NBTTagList)nbt;
            appendCollection(builder, list.func_150303_d(), list.func_74745_c(), list::func_179238_g, "");
        }
        else if (nbt instanceof NBTTagByteArray) {
            final byte[] array = ((NBTTagByteArray)nbt).func_150292_c();
            appendCollection(builder, 1, array.length, i -> new NBTTagByte(array[i]), "B;");
        }
        else if (nbt instanceof NBTTagIntArray) {
            final int[] array2 = ((NBTTagIntArray)nbt).func_150302_c();
            final byte[] array;
            appendCollection(builder, 3, array2.length, i -> new NBTTagInt(array[i]), "I;");
        }
        else if (nbt instanceof NBTTagLongArray) {
            long[] array3 = new long[0];
            try {
                array3 = (long[])ObfuscationReflectionHelper.getPrivateValue((Class)NBTTagLongArray.class, (Object)nbt, "field_193587_b");
            }
            catch (final Throwable t) {}
            final long[] array4 = array3;
            final byte[] array;
            appendCollection(builder, 4, array4.length, i -> new NBTTagLong(array[i]), "L;");
        }
        else if (nbt == SNBTTagCompound.TRUE) {
            builder.print("true");
        }
        else if (nbt == SNBTTagCompound.FALSE) {
            builder.print("false");
        }
        else {
            builder.print(nbt.toString());
        }
    }
    
    private static void appendCollection(final SNBTBuilder builder, final int type, final int size, final Function<Integer, NBTBase> function, final String opening) {
        if (size <= 0) {
            builder.print("[");
            builder.print(opening);
            builder.print("]");
            return;
        }
        builder.print("[");
        builder.print(opening);
        if (type != 10 && type != 9) {
            builder.println();
            builder.push();
        }
        for (int index = 0; index < size; ++index) {
            append(builder, function.apply(index));
            if (index != size - 1) {
                builder.print(",");
                builder.println();
            }
            else if (type != 10 && type != 9) {
                builder.println();
            }
        }
        if (type != 10 && type != 9) {
            builder.pop();
        }
        builder.print("]");
    }
    
    static {
        SIMPLE_VALUE = Pattern.compile("[A-Za-z0-9._+-]+");
        BYTE_ARRAY_MATCHER = Pattern.compile("\\[B;([\\s\\d,b]*)\\]", 2);
        LONG_ARRAY_MATCHER = Pattern.compile("\\[L;([\\s\\d,l]*)\\]", 2);
    }
    
    private static class SNBTBuilder
    {
        private String indent;
        private final List<String> lines;
        private final StringBuilder line;
        
        private SNBTBuilder() {
            this.indent = "";
            this.lines = new ArrayList<String>();
            this.line = new StringBuilder();
        }
        
        private void print(final Object string) {
            this.line.append(string);
        }
        
        private void println() {
            this.line.insert(0, this.indent);
            this.lines.add(this.line.toString());
            this.line.setLength(0);
        }
        
        private void push() {
            this.indent += "\t";
        }
        
        private void pop() {
            this.indent = this.indent.substring(1);
        }
    }
}
