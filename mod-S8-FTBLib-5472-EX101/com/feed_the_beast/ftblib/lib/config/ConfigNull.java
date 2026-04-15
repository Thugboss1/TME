// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.config;

import com.google.gson.JsonElement;
import javax.annotation.Nullable;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.gui.IOpenableGui;
import java.util.List;
import com.feed_the_beast.ftblib.lib.icon.Color4I;

public class ConfigNull extends ConfigValue
{
    public static final String ID = "null";
    public static final ConfigNull INSTANCE;
    public static final Color4I COLOR;
    
    private ConfigNull() {
    }
    
    @Override
    public String getId() {
        return "null";
    }
    
    @Override
    public String getString() {
        return "null";
    }
    
    @Override
    public boolean getBoolean() {
        return false;
    }
    
    @Override
    public int getInt() {
        return 0;
    }
    
    @Override
    public ConfigNull copy() {
        return this;
    }
    
    @Override
    public boolean equalsValue(final ConfigValue value) {
        return value == this;
    }
    
    @Override
    public Color4I getColor() {
        return ConfigNull.COLOR;
    }
    
    @Override
    public void addInfo(final ConfigValueInstance inst, final List<String> list) {
    }
    
    @Override
    public void onClicked(final IOpenableGui gui, final ConfigValueInstance inst, final MouseButton button, final Runnable callback) {
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt, final String key) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt, final String key) {
    }
    
    @Override
    public void writeData(final DataOut data) {
    }
    
    @Override
    public void readData(final DataIn data) {
    }
    
    @Override
    public boolean isNull() {
        return true;
    }
    
    @Override
    public boolean setValueFromString(@Nullable final ICommandSender sender, final String string, final boolean simulate) {
        return false;
    }
    
    @Override
    public void setValueFromOtherValue(final ConfigValue value) {
    }
    
    @Override
    public void setValueFromJson(final JsonElement json) {
    }
    
    static {
        INSTANCE = new ConfigNull();
        COLOR = Color4I.rgb(3355443);
    }
}
