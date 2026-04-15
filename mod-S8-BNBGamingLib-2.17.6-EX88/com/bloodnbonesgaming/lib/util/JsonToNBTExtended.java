// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.util;

import net.minecraft.nbt.NBTPrimitive;
import com.google.common.collect.Lists;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.nbt.NBTTagLongArray;
import java.util.List;
import net.minecraft.nbt.NBTTagByteArray;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTBase;
import com.google.common.annotations.VisibleForTesting;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTTagCompound;
import java.util.regex.Pattern;

public class JsonToNBTExtended
{
    private static final Pattern DOUBLE_PATTERN_NOSUFFIX;
    private static final Pattern DOUBLE_PATTERN;
    private static final Pattern FLOAT_PATTERN;
    private static final Pattern BYTE_PATTERN;
    private static final Pattern LONG_PATTERN;
    private static final Pattern SHORT_PATTERN;
    private static final Pattern INT_PATTERN;
    private final String string;
    private int cursor;
    
    public static NBTTagCompound getTagFromJson(final String jsonString) throws NBTException {
        return new JsonToNBTExtended(jsonString).readSingleStruct();
    }
    
    @VisibleForTesting
    NBTTagCompound readSingleStruct() throws NBTException {
        final NBTTagCompound nbttagcompound = this.readStruct();
        this.skipWhitespace();
        if (this.canRead()) {
            ++this.cursor;
            throw this.exception("Trailing data found");
        }
        return nbttagcompound;
    }
    
    @VisibleForTesting
    JsonToNBTExtended(final String stringIn) {
        this.string = stringIn;
    }
    
    protected String readKey() throws NBTException {
        this.skipWhitespace();
        if (!this.canRead()) {
            throw this.exception("Expected key");
        }
        return (this.peek() == '\"') ? this.readQuotedString() : this.readString();
    }
    
    private NBTException exception(final String message) {
        return new NBTException(message, this.string, this.cursor);
    }
    
    protected NBTBase readTypedValue() throws NBTException {
        this.skipWhitespace();
        if (this.peek() == '\"') {
            return (NBTBase)new NBTTagString(this.readQuotedString());
        }
        final String s = this.readString();
        if (s.isEmpty()) {
            throw this.exception("Expected value");
        }
        return this.type(s);
    }
    
    private NBTBase type(final String stringIn) {
        try {
            if (stringIn.contains("~")) {
                return (NBTBase)new NBTTagString(stringIn);
            }
            if (JsonToNBTExtended.FLOAT_PATTERN.matcher(stringIn).matches()) {
                return (NBTBase)new NBTTagFloat(Float.parseFloat(stringIn.substring(0, stringIn.length() - 1)));
            }
            if (JsonToNBTExtended.BYTE_PATTERN.matcher(stringIn).matches()) {
                return (NBTBase)new NBTTagByte(Byte.parseByte(stringIn.substring(0, stringIn.length() - 1)));
            }
            if (JsonToNBTExtended.LONG_PATTERN.matcher(stringIn).matches()) {
                return (NBTBase)new NBTTagLong(Long.parseLong(stringIn.substring(0, stringIn.length() - 1)));
            }
            if (JsonToNBTExtended.SHORT_PATTERN.matcher(stringIn).matches()) {
                return (NBTBase)new NBTTagShort(Short.parseShort(stringIn.substring(0, stringIn.length() - 1)));
            }
            if (JsonToNBTExtended.INT_PATTERN.matcher(stringIn).matches()) {
                return (NBTBase)new NBTTagInt(Integer.parseInt(stringIn));
            }
            if (JsonToNBTExtended.DOUBLE_PATTERN.matcher(stringIn).matches()) {
                return (NBTBase)new NBTTagDouble(Double.parseDouble(stringIn.substring(0, stringIn.length() - 1)));
            }
            if (JsonToNBTExtended.DOUBLE_PATTERN_NOSUFFIX.matcher(stringIn).matches()) {
                return (NBTBase)new NBTTagDouble(Double.parseDouble(stringIn));
            }
            if ("true".equalsIgnoreCase(stringIn)) {
                return (NBTBase)new NBTTagByte((byte)1);
            }
            if ("false".equalsIgnoreCase(stringIn)) {
                return (NBTBase)new NBTTagByte((byte)0);
            }
        }
        catch (final NumberFormatException ex) {}
        return (NBTBase)new NBTTagString(stringIn);
    }
    
    private String readQuotedString() throws NBTException {
        final int i = ++this.cursor;
        StringBuilder stringbuilder = null;
        boolean flag = false;
        while (this.canRead()) {
            final char c0 = this.pop();
            if (flag) {
                if (c0 != '\\' && c0 != '\"') {
                    throw this.exception("Invalid escape of '" + c0 + "'");
                }
                flag = false;
            }
            else if (c0 == '\\') {
                flag = true;
                if (stringbuilder == null) {
                    stringbuilder = new StringBuilder(this.string.substring(i, this.cursor - 1));
                    continue;
                }
                continue;
            }
            else if (c0 == '\"') {
                return (stringbuilder == null) ? this.string.substring(i, this.cursor - 1) : stringbuilder.toString();
            }
            if (stringbuilder != null) {
                stringbuilder.append(c0);
            }
        }
        throw this.exception("Missing termination quote");
    }
    
    private String readRangeAsString() throws NBTException {
        final int i = ++this.cursor;
        final StringBuilder stringbuilder = null;
        final boolean flag = false;
        while (this.canRead()) {
            final char c0 = this.pop();
            if (c0 == '\"') {
                return (stringbuilder == null) ? this.string.substring(i, this.cursor - 1) : stringbuilder.toString();
            }
            if (stringbuilder == null) {
                continue;
            }
            stringbuilder.append(c0);
        }
        throw this.exception("Missing termination quote");
    }
    
    private String readString() {
        final int i = this.cursor;
        while (this.canRead() && this.isAllowedInKey(this.peek())) {
            ++this.cursor;
        }
        return this.string.substring(i, this.cursor);
    }
    
    protected NBTBase readValue() throws NBTException {
        this.skipWhitespace();
        if (!this.canRead()) {
            throw this.exception("Expected value");
        }
        final char c0 = this.peek();
        if (c0 == '{') {
            return (NBTBase)this.readStruct();
        }
        return (c0 == '[') ? this.readList() : this.readTypedValue();
    }
    
    protected NBTBase readList() throws NBTException {
        return (this.canRead(2) && this.peek(1) != '\"' && this.peek(2) == ';') ? this.readArrayTag() : this.readListTag();
    }
    
    protected NBTTagCompound readStruct() throws NBTException {
        this.expect('{');
        final NBTTagCompound nbttagcompound = new NBTTagCompound();
        this.skipWhitespace();
        while (this.canRead() && this.peek() != '}') {
            final String s = this.readKey();
            if (s.isEmpty()) {
                throw this.exception("Expected non-empty key");
            }
            this.expect(':');
            nbttagcompound.func_74782_a(s, this.readValue());
            if (!this.hasElementSeparator()) {
                break;
            }
            if (!this.canRead()) {
                throw this.exception("Expected key");
            }
        }
        this.expect('}');
        return nbttagcompound;
    }
    
    private NBTBase readListTag() throws NBTException {
        this.expect('[');
        this.skipWhitespace();
        if (!this.canRead()) {
            throw this.exception("Expected value");
        }
        final NBTTagList nbttaglist = new NBTTagList();
        int i = -1;
        while (this.peek() != ']') {
            final NBTBase nbtbase = this.readValue();
            final int j = nbtbase.func_74732_a();
            if (i < 0) {
                i = j;
            }
            else if (j != i) {
                throw this.exception("Unable to insert " + NBTBase.func_193581_j(j) + " into ListTag of type " + NBTBase.func_193581_j(i));
            }
            nbttaglist.func_74742_a(nbtbase);
            if (!this.hasElementSeparator()) {
                break;
            }
            if (!this.canRead()) {
                throw this.exception("Expected value");
            }
        }
        this.expect(']');
        return (NBTBase)nbttaglist;
    }
    
    private NBTBase readArrayTag() throws NBTException {
        this.expect('[');
        final char c0 = this.pop();
        this.pop();
        this.skipWhitespace();
        if (!this.canRead()) {
            throw this.exception("Expected value");
        }
        if (c0 == 'B') {
            return (NBTBase)new NBTTagByteArray((List)this.readArray((byte)7, (byte)1));
        }
        if (c0 == 'L') {
            return (NBTBase)new NBTTagLongArray((List)this.readArray((byte)12, (byte)4));
        }
        if (c0 == 'I') {
            return (NBTBase)new NBTTagIntArray((List)this.readArray((byte)11, (byte)3));
        }
        throw this.exception("Invalid array type '" + c0 + "' found");
    }
    
    private <T extends Number> List<T> readArray(final byte p_193603_1_, final byte p_193603_2_) throws NBTException {
        final List<T> list = Lists.newArrayList();
        while (this.peek() != ']') {
            final NBTBase nbtbase = this.readValue();
            final int i = nbtbase.func_74732_a();
            if (i != p_193603_2_) {
                throw this.exception("Unable to insert " + NBTBase.func_193581_j(i) + " into " + NBTBase.func_193581_j((int)p_193603_1_));
            }
            if (p_193603_2_ == 1) {
                list.add((T)((NBTPrimitive)nbtbase).func_150290_f());
            }
            else if (p_193603_2_ == 4) {
                list.add((T)((NBTPrimitive)nbtbase).func_150291_c());
            }
            else {
                list.add((T)((NBTPrimitive)nbtbase).func_150287_d());
            }
            if (!this.hasElementSeparator()) {
                break;
            }
            if (!this.canRead()) {
                throw this.exception("Expected value");
            }
        }
        this.expect(']');
        return list;
    }
    
    private void skipWhitespace() {
        while (this.canRead() && Character.isWhitespace(this.peek())) {
            ++this.cursor;
        }
    }
    
    private boolean hasElementSeparator() {
        this.skipWhitespace();
        if (this.canRead() && this.peek() == ',') {
            ++this.cursor;
            this.skipWhitespace();
            return true;
        }
        return false;
    }
    
    private void expect(final char expected) throws NBTException {
        this.skipWhitespace();
        final boolean flag = this.canRead();
        if (flag && this.peek() == expected) {
            ++this.cursor;
            return;
        }
        throw new NBTException("Expected '" + expected + "' but got '" + (flag ? Character.valueOf(this.peek()) : "<EOF>") + "'", this.string, this.cursor + 1);
    }
    
    protected boolean isAllowedInKey(final char charIn) {
        return (charIn >= '0' && charIn <= '9') || (charIn >= 'A' && charIn <= 'Z') || (charIn >= 'a' && charIn <= 'z') || charIn == '_' || charIn == '-' || charIn == '.' || charIn == '+' || charIn == '~';
    }
    
    private boolean canRead(final int p_193608_1_) {
        return this.cursor + p_193608_1_ < this.string.length();
    }
    
    boolean canRead() {
        return this.canRead(0);
    }
    
    private char peek(final int p_193597_1_) {
        return this.string.charAt(this.cursor + p_193597_1_);
    }
    
    private char peek() {
        return this.peek(0);
    }
    
    private char pop() {
        return this.string.charAt(this.cursor++);
    }
    
    static {
        DOUBLE_PATTERN_NOSUFFIX = Pattern.compile("[-+]?(?:[0-9]+[.]|[0-9]*[.][0-9]+)(?:e[-+]?[0-9]+)?", 2);
        DOUBLE_PATTERN = Pattern.compile("[-+]?(?:[0-9]+[.]?|[0-9]*[.][0-9]+)(?:e[-+]?[0-9]+)?d", 2);
        FLOAT_PATTERN = Pattern.compile("[-+]?(?:[0-9]+[.]?|[0-9]*[.][0-9]+)(?:e[-+]?[0-9]+)?f", 2);
        BYTE_PATTERN = Pattern.compile("[-+]?(?:0|[1-9][0-9]*)b", 2);
        LONG_PATTERN = Pattern.compile("[-+]?(?:0|[1-9][0-9]*)l", 2);
        SHORT_PATTERN = Pattern.compile("[-+]?(?:0|[1-9][0-9]*)s", 2);
        INT_PATTERN = Pattern.compile("[-+]?(?:0|[1-9][0-9]*)");
    }
}
