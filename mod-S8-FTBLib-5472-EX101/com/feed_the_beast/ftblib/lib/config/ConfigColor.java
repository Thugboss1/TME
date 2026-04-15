// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.config;

import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import com.feed_the_beast.ftblib.lib.icon.MutableColor4I;

public class ConfigColor extends ConfigValue
{
    public static final String ID = "color";
    private final MutableColor4I value;
    
    public ConfigColor(final Color4I v) {
        (this.value = Color4I.WHITE.mutable()).set(v, 255);
    }
    
    public ConfigColor(final int col) {
        (this.value = Color4I.WHITE.mutable()).set(0xFF000000 | col);
    }
    
    @Override
    public String getId() {
        return "color";
    }
    
    @Override
    public MutableColor4I getColor() {
        return this.value;
    }
    
    @Override
    public String getString() {
        return this.getColor().toString();
    }
    
    @Override
    public boolean getBoolean() {
        return !this.getColor().isEmpty();
    }
    
    @Override
    public int getInt() {
        return this.getColor().rgba();
    }
    
    @Override
    public ConfigColor copy() {
        return new ConfigColor(this.getColor());
    }
    
    @Override
    public boolean setValueFromString(@Nullable final ICommandSender sender, String string, final boolean simulate) {
        try {
            if (string.indexOf(44) != -1) {
                if (string.length() < 5) {
                    return false;
                }
                final String[] s = string.split(",");
                if (s.length == 3 || s.length == 4) {
                    final int[] c = { 0, 0, 0, 255 };
                    for (int i = 0; i < s.length; ++i) {
                        c[i] = Integer.parseInt(s[i]);
                    }
                    if (!simulate) {
                        this.getColor().set(c[0], c[1], c[2], c[3]);
                    }
                    return true;
                }
            }
            else {
                if (string.length() < 6) {
                    return false;
                }
                if (string.startsWith("#")) {
                    string = string.substring(1);
                }
                final int hex = Integer.parseInt(string, 16);
                if (!simulate) {
                    this.getColor().set(0xFF000000 | hex);
                }
                return true;
            }
        }
        catch (final Exception ex) {}
        return false;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt, final String key) {
        nbt.func_74768_a(key, this.getInt());
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt, final String key) {
        this.getColor().set(0xFF000000 | nbt.func_74762_e(key));
    }
    
    @Override
    public void writeData(final DataOut data) {
        data.writeInt(this.getInt());
    }
    
    @Override
    public void readData(final DataIn data) {
        this.getColor().set(data.readInt());
    }
    
    @Override
    public void setValueFromOtherValue(final ConfigValue value) {
        this.getColor().set(value.getColor());
    }
}
