// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.util.nbt;

import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTTagCompound;
import java.util.regex.Pattern;

public class NBTJsonDeserializer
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
    
    public static NBTTagCompound deserialize(final String json) throws NBTException {
        return new NBTJsonDeserializer(json).readCompound();
    }
    
    private NBTJsonDeserializer(final String string) {
        this.string = string;
    }
    
    private NBTTagCompound readCompound() throws NBTException {
        final NBTTagCompound nbttagcompound = this.readStruct();
        this.skipWhitespace();
        if (this.canRead()) {
            ++this.cursor;
            throw this.exception("Trailing data found");
        }
        return nbttagcompound;
    }
    
    private String readKey() throws NBTException {
        this.skipWhitespace();
        if (!this.canRead()) {
            throw this.exception("Expected key");
        }
        return this.readQuotedString();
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
    
    protected NBTBase readTypedValue() throws NBTException {
        this.skipWhitespace();
        final String s = this.readQuotedString();
        if (s.isEmpty()) {
            throw this.exception("Expected value");
        }
        return this.type(s);
    }
    
    private NBTBase type(String stringIn) {
        final NBTComparableNumber.ComparisonMode peekedMode = NBTComparableNumber.ComparisonMode.peekMode(stringIn);
        if (peekedMode != null) {
            stringIn = stringIn.substring(peekedMode.getIdentifier().length());
        }
        try {
            if (NBTJsonDeserializer.FLOAT_PATTERN.matcher(stringIn).matches()) {
                return (NBTBase)new NBTComparableFloat((peekedMode == null) ? NBTComparableNumber.ComparisonMode.EQUAL : peekedMode, Float.parseFloat(stringIn.substring(0, stringIn.length() - 1)));
            }
            if (NBTJsonDeserializer.BYTE_PATTERN.matcher(stringIn).matches()) {
                return (NBTBase)new NBTComparableByte((peekedMode == null) ? NBTComparableNumber.ComparisonMode.EQUAL : peekedMode, Byte.parseByte(stringIn.substring(0, stringIn.length() - 1)));
            }
            if (NBTJsonDeserializer.LONG_PATTERN.matcher(stringIn).matches()) {
                return (NBTBase)new NBTComparableLong((peekedMode == null) ? NBTComparableNumber.ComparisonMode.EQUAL : peekedMode, Long.parseLong(stringIn.substring(0, stringIn.length() - 1)));
            }
            if (NBTJsonDeserializer.SHORT_PATTERN.matcher(stringIn).matches()) {
                return (NBTBase)new NBTComparableShort((peekedMode == null) ? NBTComparableNumber.ComparisonMode.EQUAL : peekedMode, Short.parseShort(stringIn.substring(0, stringIn.length() - 1)));
            }
            if (NBTJsonDeserializer.INT_PATTERN.matcher(stringIn).matches()) {
                return (NBTBase)new NBTComparableInteger((peekedMode == null) ? NBTComparableNumber.ComparisonMode.EQUAL : peekedMode, Integer.parseInt(stringIn));
            }
            if (NBTJsonDeserializer.DOUBLE_PATTERN.matcher(stringIn).matches()) {
                return (NBTBase)new NBTComparableDouble((peekedMode == null) ? NBTComparableNumber.ComparisonMode.EQUAL : peekedMode, Double.parseDouble(stringIn.substring(0, stringIn.length() - 1)));
            }
            if (NBTJsonDeserializer.DOUBLE_PATTERN_NOSUFFIX.matcher(stringIn).matches()) {
                return (NBTBase)new NBTComparableDouble((peekedMode == null) ? NBTComparableNumber.ComparisonMode.EQUAL : peekedMode, Double.parseDouble(stringIn));
            }
            if ("true".equalsIgnoreCase(stringIn)) {
                return (NBTBase)new NBTTagByte((byte)1);
            }
            if ("false".equalsIgnoreCase(stringIn)) {
                return (NBTBase)new NBTTagByte((byte)0);
            }
        }
        catch (final NumberFormatException ex) {}
        if (peekedMode != null) {
            stringIn = peekedMode.getIdentifier() + stringIn;
        }
        return (NBTBase)new NBTPatternString(stringIn);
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
    
    protected NBTBase readList() throws NBTException {
        return this.readListTag();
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
    
    private NBTException exception(final String message) {
        return new NBTException(message, this.string, this.cursor);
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
        final boolean dataLeft = this.canRead();
        if (dataLeft && this.peek() == expected) {
            ++this.cursor;
            return;
        }
        throw new NBTException("Expected '" + expected + "' but got '" + (dataLeft ? Character.valueOf(this.peek()) : "<EOF>") + "'", this.string, this.cursor + 1);
    }
    
    protected boolean isAllowedInKey(final char charIn) {
        return (charIn >= '0' && charIn <= '9') || (charIn >= 'A' && charIn <= 'Z') || (charIn >= 'a' && charIn <= 'z') || charIn == '_' || charIn == '-' || charIn == '.' || charIn == '+';
    }
    
    private boolean canRead(final int count) {
        return this.cursor + count < this.string.length();
    }
    
    private boolean canRead() {
        return this.canRead(0);
    }
    
    private char peek(final int count) {
        return this.string.charAt(this.cursor + count);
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
