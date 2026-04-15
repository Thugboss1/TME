// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.config;

import java.io.PrintWriter;

@Deprecated
public class ConfigTag extends ConfigTagParent
{
    public ConfigTagParent parent;
    public String name;
    public String qualifiedname;
    public String value;
    public boolean brace;
    public boolean newline;
    public int position;
    private int IDBase;
    
    public ConfigTag(final ConfigTagParent parent, final String name) {
        this.position = Integer.MAX_VALUE;
        this.parent = parent;
        this.name = name;
        this.qualifiedname = parent.getNameQualifier() + name;
        this.newline = (parent.newlinemode == 2);
        parent.addChild(this);
    }
    
    @Override
    public String getNameQualifier() {
        return this.qualifiedname + ".";
    }
    
    @Override
    public void saveConfig() {
        this.parent.saveConfig();
    }
    
    public ConfigTag onLoaded() {
        return this;
    }
    
    public void setValue(final String value) {
        this.value = value;
        this.saveConfig();
    }
    
    public void setDefaultValue(final String defaultValue) {
        if (this.value == null) {
            this.value = defaultValue;
            this.saveConfig();
        }
    }
    
    public void setIntValue(final int i) {
        this.setValue(Integer.toString(i));
    }
    
    public void setBooleanValue(final boolean b) {
        this.setValue(Boolean.toString(b));
    }
    
    public void setHexValue(final int i) {
        this.setValue("0x" + Long.toString((long)i << 32 >>> 32, 16));
    }
    
    public <T> void set(final IConfigType<T> type, final T entry) {
        this.setValue(type.configValue(entry));
    }
    
    public String getValue() {
        return this.value;
    }
    
    public String getValue(final String defaultValue) {
        this.setDefaultValue(defaultValue);
        return this.value;
    }
    
    public int getIntValue() {
        return Integer.parseInt(this.getValue());
    }
    
    public int getIntValue(final int defaultValue) {
        try {
            if (this.value != null) {
                return this.getIntValue();
            }
        }
        catch (final NumberFormatException ex) {}
        this.setIntValue(defaultValue);
        return defaultValue;
    }
    
    public boolean getBooleanValue() {
        final String value = this.getValue();
        if (value != null && (value.equalsIgnoreCase("true") || value.equalsIgnoreCase("yes"))) {
            return true;
        }
        if (value != null && (value.equalsIgnoreCase("false") || value.equalsIgnoreCase("no"))) {
            return false;
        }
        throw new NumberFormatException(this.qualifiedname + ".value=" + value);
    }
    
    public boolean getBooleanValue(final boolean defaultValue) {
        try {
            if (this.value != null) {
                return this.getBooleanValue();
            }
        }
        catch (final NumberFormatException ex) {}
        this.setBooleanValue(defaultValue);
        return defaultValue;
    }
    
    public int getHexValue() {
        return (int)Long.parseLong(this.getValue().replace("0x", ""), 16);
    }
    
    public int getHexValue(final int defaultValue) {
        try {
            if (this.value != null) {
                return this.getHexValue();
            }
        }
        catch (final NumberFormatException ex) {}
        this.setHexValue(defaultValue);
        return defaultValue;
    }
    
    public <T> T get(final IConfigType<T> type) {
        try {
            return type.valueOf(this.getValue());
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    public <T> T get(final IConfigType<T> type, final T defaultValue) {
        try {
            if (this.value != null) {
                return this.get(type);
            }
        }
        catch (final Exception ex) {}
        this.set(type, defaultValue);
        return defaultValue;
    }
    
    public void save(final PrintWriter writer, final int tabs, final String bracequalifier, final boolean first) {
        String vname;
        if (this.qualifiedname.contains(".") && bracequalifier.length() > 0) {
            vname = this.qualifiedname.substring(bracequalifier.length() + 1);
        }
        else {
            vname = this.qualifiedname;
        }
        if (this.newline && !first) {
            ConfigFile.writeLine(writer, "", tabs);
        }
        this.writeComment(writer, tabs);
        if (this.value != null) {
            ConfigFile.writeLine(writer, vname + "=" + this.value, tabs);
        }
        if (!this.hasChildTags()) {
            return;
        }
        if (this.brace) {
            if (this.value == null) {
                ConfigFile.writeLine(writer, vname, tabs);
            }
            ConfigFile.writeLine(writer, "{", tabs);
            this.saveTagTree(writer, tabs + 1, this.qualifiedname);
            ConfigFile.writeLine(writer, "}", tabs);
        }
        else {
            this.saveTagTree(writer, tabs, bracequalifier);
        }
    }
    
    @Override
    public ConfigTag setComment(final String comment) {
        super.setComment(comment);
        return this;
    }
    
    @Override
    public ConfigTag setSortMode(final int mode) {
        super.setSortMode(mode);
        return this;
    }
    
    public ConfigTag setNewLine(final boolean b) {
        this.newline = b;
        this.saveConfig();
        return this;
    }
    
    public ConfigTag useBraces() {
        this.brace = true;
        if (this.parent.newlinemode == 1) {
            this.newline = true;
        }
        this.saveConfig();
        return this;
    }
    
    public ConfigTag setPosition(final int pos) {
        this.position = pos;
        this.saveConfig();
        return this;
    }
    
    @Override
    public boolean containsTag(final String tagname) {
        return this.getTag(tagname, false) != null;
    }
    
    public int getId(final String name, final int defaultValue) {
        return this.getTag(name).getIntValue(defaultValue);
    }
    
    public int getId(final String name) {
        final int ret = this.getId(name, this.IDBase);
        this.IDBase = ret + 1;
        return ret;
    }
    
    public int getAcheivementId(final String name, final int defaultValue) {
        return this.getTag(name).getIntValue(defaultValue);
    }
    
    public ConfigTag setBaseID(final int i) {
        this.IDBase = i;
        return this;
    }
    
    public interface IConfigType<T>
    {
        String configValue(final T p0);
        
        T valueOf(final String p0) throws Exception;
    }
}
