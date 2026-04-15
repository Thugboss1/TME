// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.config;

import java.util.Arrays;
import com.google.gson.JsonElement;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import java.util.List;
import com.feed_the_beast.ftblib.lib.util.misc.BooleanConsumer;
import java.util.function.BooleanSupplier;

public class ConfigBoolean extends ConfigValue implements BooleanSupplier, BooleanConsumer, IIteratingConfig
{
    public static final List<String> VARIANTS;
    public static final String ID = "bool";
    public static final Color4I COLOR_TRUE;
    public static final Color4I COLOR_FALSE;
    private boolean value;
    
    public ConfigBoolean(final boolean v) {
        this.value = v;
    }
    
    @Override
    public String getId() {
        return "bool";
    }
    
    @Override
    public boolean getBoolean() {
        return this.value;
    }
    
    public void setBoolean(final boolean v) {
        this.value = v;
    }
    
    @Override
    public String getString() {
        return this.getBoolean() ? "true" : "false";
    }
    
    @Override
    public int getInt() {
        return this.getBoolean() ? 1 : 0;
    }
    
    @Override
    public ConfigBoolean copy() {
        return new ConfigBoolean(this.getBoolean());
    }
    
    @Override
    public boolean equalsValue(final ConfigValue value) {
        return this.getBoolean() == value.getBoolean();
    }
    
    @Override
    public Color4I getColor() {
        return this.getBoolean() ? ConfigBoolean.COLOR_TRUE : ConfigBoolean.COLOR_FALSE;
    }
    
    @Override
    public List<String> getVariants() {
        return ConfigBoolean.VARIANTS;
    }
    
    @Override
    public ConfigValue getIteration(final boolean next) {
        return new ConfigBoolean(!this.getBoolean());
    }
    
    @Override
    public boolean setValueFromString(@Nullable final ICommandSender sender, final String string, final boolean simulate) {
        if (simulate) {
            return string.equals("true") || string.equals("false") || string.equals("toggle");
        }
        if (string.equals("toggle")) {
            this.setBoolean(!this.getBoolean());
        }
        else {
            this.setBoolean(string.equals("true"));
        }
        return true;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt, final String key) {
        if (this.getBoolean()) {
            nbt.func_74757_a(key, true);
        }
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt, final String key) {
        this.setBoolean(nbt.func_74767_n(key));
    }
    
    @Override
    public void writeData(final DataOut data) {
        data.writeBoolean(this.getBoolean());
    }
    
    @Override
    public void readData(final DataIn data) {
        this.setBoolean(data.readBoolean());
    }
    
    @Override
    public boolean getAsBoolean() {
        return this.getBoolean();
    }
    
    @Override
    public void setValueFromOtherValue(final ConfigValue value) {
        this.setBoolean(value.getBoolean());
    }
    
    @Override
    public void setValueFromJson(final JsonElement json) {
        this.setBoolean(json.getAsBoolean());
    }
    
    @Override
    public final void accept(final boolean v) {
        this.setBoolean(v);
    }
    
    static {
        VARIANTS = Arrays.asList("true", "false");
        COLOR_TRUE = Color4I.rgb(3385907);
        COLOR_FALSE = Color4I.rgb(13969460);
    }
    
    public static class SimpleBoolean extends ConfigBoolean
    {
        private final BooleanSupplier get;
        private final BooleanConsumer set;
        
        public SimpleBoolean(final BooleanSupplier g, final BooleanConsumer s) {
            super(false);
            this.get = g;
            this.set = s;
        }
        
        @Override
        public boolean getBoolean() {
            return this.get.getAsBoolean();
        }
        
        @Override
        public void setBoolean(final boolean v) {
            this.set.accept(v);
        }
    }
}
