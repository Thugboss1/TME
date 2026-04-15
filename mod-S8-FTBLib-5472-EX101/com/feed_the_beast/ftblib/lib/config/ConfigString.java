// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.config;

import java.util.function.Consumer;
import java.util.function.Supplier;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.TextFormatting;
import java.util.List;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import javax.annotation.Nullable;
import java.util.regex.Pattern;
import com.feed_the_beast.ftblib.lib.icon.Color4I;

public class ConfigString extends ConfigValue
{
    public static final String ID = "string";
    public static final Color4I COLOR;
    private String value;
    private Pattern pattern;
    
    public ConfigString(final String v) {
        this(v, null);
    }
    
    public ConfigString(final String v, @Nullable final Pattern p) {
        this.value = v;
        this.pattern = p;
    }
    
    @Override
    public String getId() {
        return "string";
    }
    
    @Override
    public String getString() {
        return this.value;
    }
    
    public void setString(final String v) {
        this.value = v;
    }
    
    @Nullable
    public Pattern getPattern() {
        return this.pattern;
    }
    
    public void setPattern(@Nullable final Pattern p) {
        this.pattern = p;
    }
    
    @Override
    public boolean getBoolean() {
        return this.getString().equals("true");
    }
    
    @Override
    public int getInt() {
        return Integer.parseInt(this.getString());
    }
    
    @Override
    public double getDouble() {
        return Double.parseDouble(this.getString());
    }
    
    @Override
    public long getLong() {
        return Long.parseLong(this.getString());
    }
    
    @Override
    public ConfigString copy() {
        return new ConfigString(this.getString(), this.getPattern());
    }
    
    @Override
    public Color4I getColor() {
        return ConfigString.COLOR;
    }
    
    @Override
    public ITextComponent getStringForGUI() {
        return (ITextComponent)new TextComponentString('\"' + this.getString() + '\"');
    }
    
    @Override
    public boolean setValueFromString(@Nullable final ICommandSender sender, final String string, final boolean simulate) {
        if (string.length() >= 2 && string.charAt(0) == '\"' && string.charAt(string.length() - 1) == '\"') {
            return this.setValueFromString(sender, string.substring(1, string.length() - 1), simulate);
        }
        if (this.getPattern() != null && !this.getPattern().matcher(string).matches()) {
            return false;
        }
        if (!simulate) {
            this.setString(string);
        }
        return true;
    }
    
    @Override
    public void addInfo(final ConfigValueInstance inst, final List<String> list) {
        super.addInfo(inst, list);
        if (this.getPattern() != null) {
            list.add(TextFormatting.AQUA + "Regex: " + TextFormatting.RESET + this.getPattern().pattern());
        }
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt, final String key) {
        this.value = this.getString();
        if (!this.value.isEmpty()) {
            nbt.func_74778_a(key, this.value);
        }
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt, final String key) {
        this.setString(nbt.func_74779_i(key));
    }
    
    @Override
    public void writeData(final DataOut data) {
        data.writeString(this.getString());
        data.writeString((this.getPattern() == null) ? "" : this.getPattern().pattern());
    }
    
    @Override
    public void readData(final DataIn data) {
        this.setString(data.readString());
        final String p = data.readString();
        this.setPattern(p.isEmpty() ? null : Pattern.compile(p));
    }
    
    @Override
    public boolean isEmpty() {
        return this.getString().isEmpty();
    }
    
    @Override
    public void setValueFromOtherValue(final ConfigValue value) {
        this.setString(value.getString());
    }
    
    static {
        COLOR = Color4I.rgb(16755273);
    }
    
    public static class SimpleString extends ConfigString
    {
        private final Supplier<String> get;
        private final Consumer<String> set;
        
        public SimpleString(final Supplier<String> g, final Consumer<String> s, @Nullable final Pattern pattern) {
            super("", pattern);
            this.get = g;
            this.set = s;
        }
        
        @Override
        public String getString() {
            return this.get.get();
        }
        
        @Override
        public void setString(final String v) {
            this.set.accept(v);
        }
    }
}
