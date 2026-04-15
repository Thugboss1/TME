// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.config;

import java.util.function.IntConsumer;
import com.google.gson.JsonElement;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.text.TextFormatting;
import java.util.List;
import net.minecraft.util.math.MathHelper;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import java.util.function.IntSupplier;

public class ConfigInt extends ConfigValue implements IntSupplier
{
    public static final String ID = "int";
    public static final Color4I COLOR;
    private int value;
    private int min;
    private int max;
    
    public ConfigInt() {
        this.min = Integer.MIN_VALUE;
        this.max = Integer.MAX_VALUE;
    }
    
    public ConfigInt(final int v) {
        this.min = Integer.MIN_VALUE;
        this.max = Integer.MAX_VALUE;
        this.value = v;
    }
    
    public ConfigInt(final int v, final int mn, final int mx) {
        this(MathHelper.func_76125_a(v, mn, mx));
        this.min = mn;
        this.max = mx;
    }
    
    @Override
    public String getId() {
        return "int";
    }
    
    public ConfigInt setMin(final int v) {
        this.min = v;
        return this;
    }
    
    public ConfigInt setMax(final int v) {
        this.max = v;
        return this;
    }
    
    public int getMin() {
        return this.min;
    }
    
    public int getMax() {
        return this.max;
    }
    
    public void setInt(final int v) {
        this.value = MathHelper.func_76125_a(v, this.getMin(), this.getMax());
    }
    
    @Override
    public String getString() {
        return Integer.toString(this.getInt());
    }
    
    @Override
    public boolean getBoolean() {
        return this.getInt() != 0;
    }
    
    @Override
    public int getInt() {
        return this.value;
    }
    
    @Override
    public ConfigInt copy() {
        return new ConfigInt(this.getInt(), this.getMin(), this.getMax());
    }
    
    @Override
    public boolean equalsValue(final ConfigValue value) {
        return this.getInt() == value.getInt();
    }
    
    @Override
    public Color4I getColor() {
        return ConfigInt.COLOR;
    }
    
    @Override
    public void addInfo(final ConfigValueInstance inst, final List<String> list) {
        super.addInfo(inst, list);
        int m = this.getMin();
        if (m != Integer.MIN_VALUE) {
            list.add(TextFormatting.AQUA + "Min: " + TextFormatting.RESET + m);
        }
        m = this.getMax();
        if (m != Integer.MAX_VALUE) {
            list.add(TextFormatting.AQUA + "Max: " + TextFormatting.RESET + m);
        }
    }
    
    @Override
    public boolean setValueFromString(@Nullable final ICommandSender sender, final String string, final boolean simulate) {
        try {
            final int val = string.startsWith("#") ? Long.decode(string).intValue() : Integer.parseInt(string);
            if (val < this.getMin() || val > this.getMax()) {
                return false;
            }
            if (!simulate) {
                this.setInt(val);
            }
            return true;
        }
        catch (final Exception ex) {
            return false;
        }
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt, final String key) {
        this.value = this.getInt();
        if (this.value != 0) {
            nbt.func_74780_a(key, (double)this.value);
        }
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt, final String key) {
        this.setInt(nbt.func_74762_e(key));
    }
    
    @Override
    public void writeData(final DataOut data) {
        data.writeVarInt(this.getInt());
        data.writeVarInt(this.getMin());
        data.writeVarInt(this.getMax());
    }
    
    @Override
    public void readData(final DataIn data) {
        this.setInt(data.readVarInt());
        this.setMin(data.readVarInt());
        this.setMax(data.readVarInt());
    }
    
    @Override
    public int getAsInt() {
        return this.getInt();
    }
    
    @Override
    public void setValueFromOtherValue(final ConfigValue value) {
        this.setInt(value.getInt());
    }
    
    @Override
    public void setValueFromJson(final JsonElement json) {
        if (json.isJsonPrimitive()) {
            this.setInt(json.getAsInt());
        }
    }
    
    static {
        COLOR = Color4I.rgb(11164392);
    }
    
    public static class SimpleInt extends ConfigInt
    {
        private final IntSupplier get;
        private final IntConsumer set;
        
        public SimpleInt(final int min, final int max, final IntSupplier g, final IntConsumer s) {
            super(0, min, max);
            this.get = g;
            this.set = s;
        }
        
        @Override
        public int getInt() {
            return this.get.getAsInt();
        }
        
        @Override
        public void setInt(final int v) {
            this.set.accept(v);
        }
    }
}
