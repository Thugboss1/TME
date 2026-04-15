// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.config;

import net.optifine.util.StrUtils;
import java.util.Iterator;
import java.util.Set;
import org.apache.commons.lang3.StringEscapeUtils;
import java.util.Arrays;
import java.util.regex.Pattern;

public class NbtTagValue
{
    private String[] parents;
    private String name;
    private boolean negative;
    private int type;
    private String value;
    private int valueFormat;
    private static final int TYPE_TEXT = 0;
    private static final int TYPE_PATTERN = 1;
    private static final int TYPE_IPATTERN = 2;
    private static final int TYPE_REGEX = 3;
    private static final int TYPE_IREGEX = 4;
    private static final String PREFIX_PATTERN = "pattern:";
    private static final String PREFIX_IPATTERN = "ipattern:";
    private static final String PREFIX_REGEX = "regex:";
    private static final String PREFIX_IREGEX = "iregex:";
    private static final int FORMAT_DEFAULT = 0;
    private static final int FORMAT_HEX_COLOR = 1;
    private static final String PREFIX_HEX_COLOR = "#";
    private static final Pattern PATTERN_HEX_COLOR;
    
    public NbtTagValue(final String tag, String value) {
        this.parents = null;
        this.name = null;
        this.negative = false;
        this.type = 0;
        this.value = null;
        this.valueFormat = 0;
        final String[] names = Config.tokenize(tag, ".");
        this.parents = Arrays.copyOfRange(names, 0, names.length - 1);
        this.name = names[names.length - 1];
        if (value.startsWith("!")) {
            this.negative = true;
            value = value.substring(1);
        }
        if (value.startsWith("pattern:")) {
            this.type = 1;
            value = value.substring("pattern:".length());
        }
        else if (value.startsWith("ipattern:")) {
            this.type = 2;
            value = value.substring("ipattern:".length()).toLowerCase();
        }
        else if (value.startsWith("regex:")) {
            this.type = 3;
            value = value.substring("regex:".length());
        }
        else if (value.startsWith("iregex:")) {
            this.type = 4;
            value = value.substring("iregex:".length()).toLowerCase();
        }
        else {
            this.type = 0;
        }
        value = StringEscapeUtils.unescapeJava(value);
        if (this.type == 0 && NbtTagValue.PATTERN_HEX_COLOR.matcher(value).matches()) {
            this.valueFormat = 1;
        }
        this.value = value;
    }
    
    public boolean matches(final fy nbt) {
        if (this.negative) {
            return !this.matchesCompound(nbt);
        }
        return this.matchesCompound(nbt);
    }
    
    public boolean matchesCompound(final fy nbt) {
        if (nbt == null) {
            return false;
        }
        gn tagBase = (gn)nbt;
        for (int i = 0; i < this.parents.length; ++i) {
            final String tag = this.parents[i];
            tagBase = getChildTag(tagBase, tag);
            if (tagBase == null) {
                return false;
            }
        }
        if (this.name.equals("*")) {
            return this.matchesAnyChild(tagBase);
        }
        tagBase = getChildTag(tagBase, this.name);
        return tagBase != null && this.matchesBase(tagBase);
    }
    
    private boolean matchesAnyChild(final gn tagBase) {
        if (tagBase instanceof fy) {
            final fy tagCompound = (fy)tagBase;
            final Set nbtKeySet = tagCompound.c();
            for (final String key : nbtKeySet) {
                final gn nbtBase = tagCompound.c(key);
                if (this.matchesBase(nbtBase)) {
                    return true;
                }
            }
        }
        if (tagBase instanceof ge) {
            final ge tagList = (ge)tagBase;
            for (int count = tagList.c(), i = 0; i < count; ++i) {
                final gn nbtBase2 = tagList.i(i);
                if (this.matchesBase(nbtBase2)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private static gn getChildTag(final gn tagBase, final String tag) {
        if (tagBase instanceof fy) {
            final fy tagCompound = (fy)tagBase;
            return tagCompound.c(tag);
        }
        if (!(tagBase instanceof ge)) {
            return null;
        }
        final ge tagList = (ge)tagBase;
        if (tag.equals("count")) {
            return (gn)new gd(tagList.c());
        }
        final int index = Config.parseInt(tag, -1);
        if (index < 0 || index >= tagList.c()) {
            return null;
        }
        return tagList.i(index);
    }
    
    public boolean matchesBase(final gn nbtBase) {
        if (nbtBase == null) {
            return false;
        }
        final String nbtValue = getNbtString(nbtBase, this.valueFormat);
        return this.matchesValue(nbtValue);
    }
    
    public boolean matchesValue(final String nbtValue) {
        if (nbtValue == null) {
            return false;
        }
        switch (this.type) {
            case 0: {
                return nbtValue.equals(this.value);
            }
            case 1: {
                return this.matchesPattern(nbtValue, this.value);
            }
            case 2: {
                return this.matchesPattern(nbtValue.toLowerCase(), this.value);
            }
            case 3: {
                return this.matchesRegex(nbtValue, this.value);
            }
            case 4: {
                return this.matchesRegex(nbtValue.toLowerCase(), this.value);
            }
            default: {
                throw new IllegalArgumentException("Unknown NbtTagValue type: " + this.type);
            }
        }
    }
    
    private boolean matchesPattern(final String str, final String pattern) {
        return StrUtils.equalsMask(str, pattern, '*', '?');
    }
    
    private boolean matchesRegex(final String str, final String regex) {
        return str.matches(regex);
    }
    
    private static String getNbtString(final gn nbtBase, final int format) {
        if (nbtBase == null) {
            return null;
        }
        if (nbtBase instanceof gm) {
            final gm nbtString = (gm)nbtBase;
            return nbtString.c_();
        }
        if (nbtBase instanceof gd) {
            final gd i = (gd)nbtBase;
            if (format == 1) {
                return "#" + StrUtils.fillLeft(Integer.toHexString(i.e()), 6, '0');
            }
            return Integer.toString(i.e());
        }
        else {
            if (nbtBase instanceof fx) {
                final fx b = (fx)nbtBase;
                return Byte.toString(b.g());
            }
            if (nbtBase instanceof gl) {
                final gl s = (gl)nbtBase;
                return Short.toString(s.f());
            }
            if (nbtBase instanceof gg) {
                final gg l = (gg)nbtBase;
                return Long.toString(l.d());
            }
            if (nbtBase instanceof gb) {
                final gb f = (gb)nbtBase;
                return Float.toString(f.i());
            }
            if (nbtBase instanceof fz) {
                final fz d = (fz)nbtBase;
                return Double.toString(d.h());
            }
            return nbtBase.toString();
        }
    }
    
    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer();
        for (int i = 0; i < this.parents.length; ++i) {
            final String parent = this.parents[i];
            if (i > 0) {
                sb.append(".");
            }
            sb.append(parent);
        }
        if (sb.length() > 0) {
            sb.append(".");
        }
        sb.append(this.name);
        sb.append(" = ");
        sb.append(this.value);
        return sb.toString();
    }
    
    static {
        PATTERN_HEX_COLOR = Pattern.compile("^#[0-9a-f]{6}+$");
    }
}
