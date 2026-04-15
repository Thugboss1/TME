// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.config;

import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.text.TextFormatting;
import java.util.List;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import com.feed_the_beast.ftblib.lib.math.Ticks;
import java.util.function.LongSupplier;

public class ConfigTimer extends ConfigValue implements LongSupplier
{
    public static final String ID = "timer";
    private Ticks value;
    private Ticks maxValue;
    
    public ConfigTimer(final Ticks v) {
        this.maxValue = Ticks.NO_TICKS;
        this.value = v;
    }
    
    public ConfigTimer(final Ticks v, final Ticks max) {
        this(v);
        this.maxValue = max;
    }
    
    @Override
    public String getId() {
        return "timer";
    }
    
    public ConfigTimer setMax(final Ticks v) {
        this.maxValue = v;
        return this;
    }
    
    public Ticks getMax() {
        return this.maxValue;
    }
    
    @Override
    public Ticks getTimer() {
        return this.value;
    }
    
    public void setTimer(final Ticks v) {
        final Ticks max = this.getMax();
        this.value = ((max.hasTicks() && v.ticks() >= max.ticks()) ? max : v);
    }
    
    @Override
    public String getString() {
        return this.getTimer().toString();
    }
    
    @Override
    public boolean getBoolean() {
        return this.getTimer().hasTicks();
    }
    
    @Override
    public int getInt() {
        return (int)this.getTimer().ticks();
    }
    
    @Override
    public long getLong() {
        return this.getTimer().ticks();
    }
    
    @Override
    public ConfigTimer copy() {
        return new ConfigTimer(this.getTimer(), this.getMax());
    }
    
    @Override
    public boolean equalsValue(final ConfigValue value) {
        return value instanceof ConfigTimer && this.getTimer().equalsTimer(value.getTimer());
    }
    
    @Override
    public Color4I getColor() {
        return ConfigInt.COLOR;
    }
    
    @Override
    public void addInfo(final ConfigValueInstance inst, final List<String> list) {
        super.addInfo(inst, list);
        final Ticks max = this.getMax();
        if (max.hasTicks()) {
            list.add(TextFormatting.AQUA + "Max: " + TextFormatting.RESET + max);
        }
    }
    
    @Override
    public boolean setValueFromString(@Nullable final ICommandSender sender, String string, final boolean simulate) {
        if (string.length() > 2 && string.startsWith("\"") && string.endsWith("\"")) {
            string = string.substring(1, string.length() - 1);
        }
        if (string.isEmpty()) {
            return false;
        }
        try {
            this.value = Ticks.get(string);
            if (!simulate) {
                this.setTimer(this.value);
            }
            return true;
        }
        catch (final Exception ex) {
            return false;
        }
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt, final String key) {
        nbt.func_74778_a(key, this.getTimer().toString());
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt, final String key) {
        this.setTimer(Ticks.NO_TICKS);
        this.setValueFromString(null, nbt.func_74779_i(key), false);
    }
    
    @Override
    public void writeData(final DataOut data) {
        data.writeVarLong(this.getTimer().ticks());
        data.writeVarLong(this.getMax().ticks());
    }
    
    @Override
    public void readData(final DataIn data) {
        this.setTimer(Ticks.get(data.readVarLong()));
        this.setMax(Ticks.get(data.readVarLong()));
    }
    
    @Override
    public long getAsLong() {
        return this.getTimer().ticks();
    }
    
    @Override
    public void setValueFromOtherValue(final ConfigValue value) {
        this.setTimer(value.getTimer());
    }
}
