// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.api.itemconfig;

import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class IntegerConfigField implements IItemConfigField
{
    protected final String name;
    protected String description;
    private EnumControlType controlType;
    protected int minValue;
    protected int maxValue;
    protected int value;
    private String extension;
    private String prefix;
    
    public IntegerConfigField(final String name, final int defaultValue, final int minValue, final int maxValue, final String description, final EnumControlType controlType) {
        this.extension = "";
        this.prefix = "";
        this.name = name;
        this.value = defaultValue;
        this.minValue = minValue;
        this.maxValue = maxValue;
        this.description = description;
        this.controlType = controlType;
    }
    
    public IntegerConfigField setExtension(final String extension) {
        this.extension = extension;
        return this;
    }
    
    public IntegerConfigField setPrefix(final String prefix) {
        this.prefix = prefix;
        return this;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public String getUnlocalizedName() {
        return "config.field." + this.getName() + ".entry";
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public String getReadableValue() {
        return this.prefix + String.valueOf(this.value) + this.extension;
    }
    
    @Override
    public String getValueFraction(final double percent) {
        return String.valueOf((int)(this.minValue + percent * (this.maxValue - this.minValue))) + this.extension;
    }
    
    @Override
    public String getDescription() {
        return this.description;
    }
    
    @Override
    public Integer getMin() {
        return this.minValue;
    }
    
    @Override
    public Integer getMax() {
        return this.maxValue;
    }
    
    @Override
    public Integer getValue() {
        return this.value;
    }
    
    @Override
    public double getFractionalValue() {
        return (this.value - this.minValue) / (double)(this.maxValue - this.minValue);
    }
    
    @Override
    public void handleButton(final EnumButton button, final int data) {
        switch (button) {
            case MINUS1: {
                --this.value;
                break;
            }
            case MINUS2: {
                this.value -= 10;
                break;
            }
            case MINUS3: {
                this.value -= 100;
                break;
            }
            case PLUS1: {
                ++this.value;
                break;
            }
            case PLUS2: {
                this.value += 10;
                break;
            }
            case PLUS3: {
                this.value += 100;
                break;
            }
            case MIN: {
                this.value = this.minValue;
                break;
            }
            case MAX: {
                this.value = this.maxValue;
                break;
            }
            case SELECTION: {
                this.value = data;
                break;
            }
            case SLIDER: {
                final double range = this.maxValue - this.minValue;
                final double pos = data / 10000.0 * range;
                this.value = (int)(this.minValue + pos);
                break;
            }
        }
        if (this.value > this.maxValue) {
            this.value = this.maxValue;
        }
        else if (this.value < this.minValue) {
            this.value = this.minValue;
        }
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound compound) {
        compound.func_74768_a(this.name, this.value);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound compound) {
        this.value = compound.func_74762_e(this.name);
        if (this.value > this.maxValue) {
            this.value = this.maxValue;
            this.writeToNBT(compound);
        }
        else if (this.value < this.minValue) {
            this.value = this.minValue;
            this.writeToNBT(compound);
        }
    }
    
    @Override
    public EnumControlType getType() {
        return this.controlType;
    }
    
    @Override
    public Map<Integer, String> getValues() {
        final Map<Integer, String> list = new LinkedHashMap<Integer, String>();
        if (this.controlType == EnumControlType.SELECTIONS) {
            for (int i = this.minValue; i <= this.maxValue; ++i) {
                list.put(i, i + this.extension);
            }
        }
        return list;
    }
}
