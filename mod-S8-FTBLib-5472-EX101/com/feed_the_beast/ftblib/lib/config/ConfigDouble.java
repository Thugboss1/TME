// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.config;

import java.util.function.DoubleConsumer;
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
import net.minecraft.util.math.MathHelper;
import java.util.function.DoubleSupplier;

public class ConfigDouble extends ConfigValue implements DoubleSupplier
{
    public static final String ID = "double";
    private double value;
    private double min;
    private double max;
    
    public ConfigDouble(final double v) {
        this.min = Double.NEGATIVE_INFINITY;
        this.max = Double.POSITIVE_INFINITY;
        this.value = v;
    }
    
    public ConfigDouble(final double v, final double mn, final double mx) {
        this(MathHelper.func_151237_a(v, mn, mx));
        this.min = mn;
        this.max = mx;
    }
    
    @Override
    public String getId() {
        return "double";
    }
    
    @Override
    public double getDouble() {
        return this.value;
    }
    
    public void setDouble(final double v) {
        this.value = MathHelper.func_151237_a(v, this.getMin(), this.getMax());
    }
    
    public ConfigDouble setMin(final double v) {
        this.min = v;
        return this;
    }
    
    public ConfigDouble setMax(final double v) {
        this.max = v;
        return this;
    }
    
    public double getMin() {
        return this.min;
    }
    
    public double getMax() {
        return this.max;
    }
    
    @Override
    public String getString() {
        final String s = Double.toString(this.getDouble());
        return s.endsWith(".0") ? s.substring(0, s.length() - 2) : s;
    }
    
    @Override
    public ITextComponent getStringForGUI() {
        return (ITextComponent)new TextComponentString(StringUtils.formatDouble(this.getDouble(), true));
    }
    
    @Override
    public boolean getBoolean() {
        return this.getDouble() != 0.0;
    }
    
    @Override
    public int getInt() {
        return (int)this.getDouble();
    }
    
    @Override
    public long getLong() {
        return (long)this.getDouble();
    }
    
    @Override
    public ConfigDouble copy() {
        return new ConfigDouble(this.getDouble(), this.getMin(), this.getMax());
    }
    
    @Override
    public boolean equalsValue(final ConfigValue value) {
        return this.getDouble() == value.getDouble();
    }
    
    @Override
    public Color4I getColor() {
        return ConfigInt.COLOR;
    }
    
    @Override
    public void addInfo(final ConfigValueInstance inst, final List<String> list) {
        super.addInfo(inst, list);
        final double min = this.getMin();
        final double max = this.getMax();
        if (min != Double.NEGATIVE_INFINITY) {
            list.add(TextFormatting.AQUA + "Min: " + TextFormatting.RESET + StringUtils.formatDouble(min));
        }
        if (max != Double.POSITIVE_INFINITY) {
            list.add(TextFormatting.AQUA + "Max: " + TextFormatting.RESET + StringUtils.formatDouble(max));
        }
    }
    
    @Override
    public boolean setValueFromString(@Nullable final ICommandSender sender, String string, final boolean simulate) {
        if (string.isEmpty()) {
            return false;
        }
        final double min = this.getMin();
        final double max = this.getMax();
        if (string.equals("+Inf")) {
            if (max != Double.POSITIVE_INFINITY) {
                return false;
            }
            if (!simulate) {
                this.setDouble(Double.POSITIVE_INFINITY);
            }
            return true;
        }
        else if (string.equals("-Inf")) {
            if (min != Double.NEGATIVE_INFINITY) {
                return false;
            }
            if (!simulate) {
                this.setDouble(Double.NEGATIVE_INFINITY);
            }
            return true;
        }
        else {
            try {
                double multiplier = 1.0;
                if (string.endsWith("K")) {
                    multiplier = 1000.0;
                    string = string.substring(0, string.length() - 1);
                }
                else if (string.endsWith("M")) {
                    multiplier = 1000000.0;
                    string = string.substring(0, string.length() - 1);
                }
                else if (string.endsWith("B")) {
                    multiplier = 1.0E9;
                    string = string.substring(0, string.length() - 1);
                }
                final double val = Double.parseDouble(string.trim()) * multiplier;
                if (val < min || val > max) {
                    return false;
                }
                if (!simulate) {
                    this.setDouble(val);
                }
                return true;
            }
            catch (final Exception ex) {
                return false;
            }
        }
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt, final String key) {
        this.value = this.getDouble();
        if (this.value != 0.0) {
            nbt.func_74780_a(key, this.value);
        }
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt, final String key) {
        this.setDouble(nbt.func_74769_h(key));
    }
    
    @Override
    public void writeData(final DataOut data) {
        data.writeDouble(this.getDouble());
        data.writeDouble(this.getMin());
        data.writeDouble(this.getMax());
    }
    
    @Override
    public void readData(final DataIn data) {
        this.setDouble(data.readDouble());
        this.setMin(data.readDouble());
        this.setMax(data.readDouble());
    }
    
    @Override
    public double getAsDouble() {
        return this.getDouble();
    }
    
    @Override
    public void setValueFromOtherValue(final ConfigValue value) {
        this.setDouble(value.getDouble());
    }
    
    @Override
    public void setValueFromJson(final JsonElement json) {
        if (json.isJsonPrimitive()) {
            this.setDouble(json.getAsDouble());
        }
    }
    
    public static class SimpleDouble extends ConfigDouble
    {
        private final DoubleSupplier get;
        private final DoubleConsumer set;
        
        public SimpleDouble(final double min, final double max, final DoubleSupplier g, final DoubleConsumer s) {
            super(0.0, min, max);
            this.get = g;
            this.set = s;
        }
        
        @Override
        public double getDouble() {
            return this.get.getAsDouble();
        }
        
        @Override
        public void setDouble(final double v) {
            this.set.accept(v);
        }
    }
}
