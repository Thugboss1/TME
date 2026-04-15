// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.config;

import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftblib.lib.io.DataReader;
import javax.annotation.Nullable;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.util.JsonUtils;
import net.minecraft.util.text.ITextComponent;

public class ConfigTextComponent extends ConfigValue
{
    public static final String ID = "text_component";
    private ITextComponent value;
    
    public ConfigTextComponent(final ITextComponent c) {
        this.value = c;
    }
    
    @Override
    public String getId() {
        return "text_component";
    }
    
    public ITextComponent getText() {
        return this.value;
    }
    
    public void setText(final ITextComponent c) {
        this.value = c;
    }
    
    @Override
    public String getString() {
        return JsonUtils.serializeTextComponent(this.getText()).toString();
    }
    
    @Override
    public boolean setValueFromString(@Nullable final ICommandSender sender, final String string, final boolean simulate) {
        final ITextComponent component = JsonUtils.deserializeTextComponent(DataReader.get(string).safeJson());
        if (component != null) {
            if (!simulate) {
                this.setText(component);
            }
            return true;
        }
        return false;
    }
    
    @Override
    public boolean getBoolean() {
        return !this.getString().isEmpty();
    }
    
    @Override
    public int getInt() {
        return this.getString().length();
    }
    
    @Override
    public ConfigTextComponent copy() {
        return new ConfigTextComponent(this.getText());
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt, final String key) {
        nbt.func_74782_a(key, JsonUtils.toNBT(JsonUtils.serializeTextComponent(this.getText())));
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt, final String key) {
        this.setText(JsonUtils.deserializeTextComponent(JsonUtils.toJson(nbt.func_74781_a(key))));
    }
    
    @Override
    public void writeData(final DataOut data) {
        data.writeTextComponent(this.getText());
    }
    
    @Override
    public void readData(final DataIn data) {
        this.setText(data.readTextComponent());
    }
    
    @Override
    public ITextComponent getStringForGUI() {
        return this.getText().func_150259_f();
    }
    
    @Override
    public void setValueFromOtherValue(final ConfigValue value) {
        if (value instanceof ConfigTextComponent) {
            this.setText(((ConfigTextComponent)value).getText().func_150259_f());
        }
        else {
            super.setValueFromOtherValue(value);
        }
    }
    
    @Override
    public boolean isEmpty() {
        return this.getText().func_150260_c().isEmpty();
    }
}
