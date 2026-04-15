// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.config;

import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.nbt.NBTBase;
import com.google.gson.JsonElement;
import com.feed_the_beast.ftblib.lib.util.JsonUtils;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftblib.lib.io.DataReader;
import javax.annotation.Nullable;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiEditConfigValue;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.gui.IOpenableGui;
import java.util.Collections;
import net.minecraft.util.text.TextFormatting;
import java.util.List;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import com.feed_the_beast.ftblib.lib.math.Ticks;
import com.feed_the_beast.ftblib.lib.util.IWithID;

public abstract class ConfigValue implements IWithID
{
    public abstract String getString();
    
    public abstract boolean getBoolean();
    
    public abstract int getInt();
    
    public double getDouble() {
        return (double)this.getLong();
    }
    
    public long getLong() {
        return this.getInt();
    }
    
    public Ticks getTimer() {
        return Ticks.get(this.getLong());
    }
    
    public abstract ConfigValue copy();
    
    public boolean equalsValue(final ConfigValue value) {
        return value == this || this.getString().equals(value.getString());
    }
    
    public Color4I getColor() {
        return Color4I.GRAY;
    }
    
    public void addInfo(final ConfigValueInstance inst, final List<String> list) {
        if (inst.getCanEdit() && !inst.getDefaultValue().isNull()) {
            list.add(TextFormatting.AQUA + "Default: " + TextFormatting.RESET + inst.getDefaultValue().getStringForGUI().func_150254_d());
        }
    }
    
    public List<String> getVariants() {
        return Collections.emptyList();
    }
    
    public boolean isNull() {
        return false;
    }
    
    public void onClicked(final IOpenableGui gui, final ConfigValueInstance inst, final MouseButton button, final Runnable callback) {
        if (this instanceof IIteratingConfig) {
            if (inst.getCanEdit()) {
                this.setValueFromOtherValue(((IIteratingConfig)this).getIteration(button.isLeft()));
                callback.run();
            }
            return;
        }
        new GuiEditConfigValue(inst, (value, set) -> {
            if (set) {
                this.setValueFromOtherValue(value);
                callback.run();
            }
            gui.openGui();
        }).openGui();
    }
    
    public boolean setValueFromString(@Nullable final ICommandSender sender, final String string, final boolean simulate) {
        final JsonElement json = DataReader.get(string).safeJson();
        if (!json.isJsonNull()) {
            if (!simulate) {
                final NBTTagCompound nbt = new NBTTagCompound();
                final NBTBase nbt2 = JsonUtils.toNBT(json);
                if (nbt2 != null) {
                    nbt.func_74782_a("x", nbt2);
                }
                this.readFromNBT(nbt, "x");
            }
            return true;
        }
        return false;
    }
    
    public void setValueFromOtherValue(final ConfigValue value) {
        this.setValueFromString(null, value.getString(), false);
    }
    
    public void setValueFromJson(final JsonElement json) {
        if (json.isJsonPrimitive()) {
            this.setValueFromString(null, json.getAsString(), false);
        }
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof ConfigValue && this.equalsValue((ConfigValue)o);
    }
    
    @Override
    public final String toString() {
        return this.getString();
    }
    
    public ITextComponent getStringForGUI() {
        return (ITextComponent)new TextComponentString(this.getString());
    }
    
    public abstract void writeToNBT(final NBTTagCompound p0, final String p1);
    
    public abstract void readFromNBT(final NBTTagCompound p0, final String p1);
    
    public abstract void writeData(final DataOut p0);
    
    public abstract void readData(final DataIn p0);
    
    public boolean isEmpty() {
        return !this.getBoolean();
    }
}
