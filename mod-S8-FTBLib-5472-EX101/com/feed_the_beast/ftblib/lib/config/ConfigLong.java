// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.config;

import java.util.function.LongConsumer;
import com.google.gson.JsonElement;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.text.TextFormatting;
import java.util.List;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import net.minecraft.util.text.TextComponentString;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import net.minecraft.util.text.ITextComponent;
import java.util.function.LongSupplier;

public class ConfigLong extends ConfigValue implements LongSupplier
{
    public static final String ID = "long";
    private long value;
    private long min;
    private long max;
    
    public ConfigLong(final long v) {
        this.min = Long.MIN_VALUE;
        this.max = Long.MAX_VALUE;
        this.value = v;
    }
    
    public ConfigLong(final long v, final long mn, final long mx) {
        this(Math.min(Math.max(v, mn), mx));
        this.min = mn;
        this.max = mx;
    }
    
    @Override
    public String getId() {
        return "long";
    }
    
    @Override
    public long getLong() {
        return this.value;
    }
    
    public void setLong(final long v) {
        this.value = v;
    }
    
    public ConfigLong setMin(final long v) {
        this.min = v;
        return this;
    }
    
    public ConfigLong setMax(final long v) {
        this.max = v;
        return this;
    }
    
    public long getMin() {
        return this.min;
    }
    
    public long getMax() {
        return this.max;
    }
    
    @Override
    public ITextComponent getStringForGUI() {
        return (ITextComponent)new TextComponentString(StringUtils.formatDouble((double)this.getLong(), true));
    }
    
    @Override
    public String getString() {
        return Long.toString(this.getLong());
    }
    
    @Override
    public boolean getBoolean() {
        return this.getLong() != 0.0;
    }
    
    @Override
    public int getInt() {
        return (int)this.getLong();
    }
    
    @Override
    public ConfigLong copy() {
        return new ConfigLong(this.getLong());
    }
    
    @Override
    public boolean equalsValue(final ConfigValue value) {
        return this.getLong() == value.getLong();
    }
    
    @Override
    public Color4I getColor() {
        return ConfigInt.COLOR;
    }
    
    @Override
    public void addInfo(final ConfigValueInstance inst, final List<String> list) {
        super.addInfo(inst, list);
        long m = this.getMin();
        if (m != Long.MIN_VALUE) {
            list.add(TextFormatting.AQUA + "Min: " + TextFormatting.RESET + StringUtils.formatDouble((double)m));
        }
        m = this.getMax();
        if (m != Long.MAX_VALUE) {
            list.add(TextFormatting.AQUA + "Max: " + TextFormatting.RESET + StringUtils.formatDouble((double)m));
        }
    }
    
    @Override
    public boolean setValueFromString(@Nullable final ICommandSender sender, final String string, final boolean simulate) {
        if (string.isEmpty()) {
            return false;
        }
        try {
            final long l = Long.parseLong(string);
            if (!simulate) {
                this.setLong(l);
            }
            return true;
        }
        catch (final Exception ex) {
            return false;
        }
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt, final String key) {
        this.value = this.getLong();
        if (this.value != 0L) {
            nbt.func_74772_a(key, this.value);
        }
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt, final String key) {
        this.setLong(nbt.func_74763_f(key));
    }
    
    @Override
    public void writeData(final DataOut data) {
        data.writeVarLong(this.getLong());
        data.writeVarLong(this.getMin());
        data.writeVarLong(this.getMax());
    }
    
    @Override
    public void readData(final DataIn data) {
        this.setLong(data.readVarLong());
        this.setMin(data.readVarLong());
        this.setMax(data.readVarLong());
    }
    
    @Override
    public long getAsLong() {
        return this.getLong();
    }
    
    @Override
    public void setValueFromOtherValue(final ConfigValue value) {
        this.setLong(value.getLong());
    }
    
    @Override
    public void setValueFromJson(final JsonElement json) {
        if (json.isJsonPrimitive()) {
            this.setLong(json.getAsLong());
        }
    }
    
    public static class SimpleLong extends ConfigLong
    {
        private final LongSupplier get;
        private final LongConsumer set;
        
        public SimpleLong(final long min, final long max, final LongSupplier g, final LongConsumer s) {
            super(0L, min, max);
            this.get = g;
            this.set = s;
        }
        
        @Override
        public long getLong() {
            return this.get.getAsLong();
        }
        
        @Override
        public void setLong(final long v) {
            this.set.accept(v);
        }
    }
}
