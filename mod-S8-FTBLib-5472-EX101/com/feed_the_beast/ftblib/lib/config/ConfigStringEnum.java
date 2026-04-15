// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.config;

import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftblib.lib.math.MathUtils;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.gui.SimpleTextButton;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiButtonListBase;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.gui.IOpenableGui;
import net.minecraft.util.text.TextFormatting;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

public class ConfigStringEnum extends ConfigValue implements IIteratingConfig
{
    private final List<StringEnumValue> values;
    private StringEnumValue value;
    
    public ConfigStringEnum(final List<String> k, final String v) {
        this.values = new ArrayList<StringEnumValue>(k.size());
        for (int i = 0; i < k.size(); ++i) {
            this.values.add(new StringEnumValue(i, k.get(i)));
        }
        this.value = this.get(v);
    }
    
    private ConfigStringEnum(final ConfigStringEnum copyFrom) {
        this.values = new ArrayList<StringEnumValue>(copyFrom.values.size());
        for (int i = 0; i < copyFrom.values.size(); ++i) {
            final StringEnumValue v0 = copyFrom.values.get(i);
            final StringEnumValue v2 = new StringEnumValue(i, v0.id);
            v2.customName = ((v0.customName == null) ? null : v0.customName.func_150259_f());
            v2.customColor = v0.customColor.copy();
            this.values.add(v2);
        }
        this.setString(copyFrom.getString());
    }
    
    @Nullable
    public StringEnumValue get(final String v) {
        if (v.isEmpty()) {
            return null;
        }
        for (final StringEnumValue value : this.values) {
            if (value.id.equals(v)) {
                return value;
            }
        }
        return null;
    }
    
    @Override
    public String getId() {
        return "enum";
    }
    
    public void setString(final String v) {
        this.value = this.get(v);
    }
    
    @Override
    public String getString() {
        return (this.value == null) ? "" : this.value.id;
    }
    
    @Override
    public ITextComponent getStringForGUI() {
        return (ITextComponent)((this.value == null) ? new TextComponentString("null") : ((this.value.customName == null) ? new TextComponentString(this.getString()) : this.value.customName.func_150259_f()));
    }
    
    @Override
    public boolean getBoolean() {
        return true;
    }
    
    @Override
    public int getInt() {
        return (this.value == null) ? -1 : this.value.index;
    }
    
    @Override
    public ConfigStringEnum copy() {
        return new ConfigStringEnum(this);
    }
    
    @Override
    public Color4I getColor() {
        return (this.value == null || this.value.customColor.isEmpty()) ? ConfigEnum.COLOR : this.value.customColor;
    }
    
    @Override
    public void addInfo(final ConfigValueInstance inst, final List<String> list) {
        if (inst.getCanEdit() && !inst.getDefaultValue().isNull()) {
            final StringEnumValue value = this.get(inst.getDefaultValue().getString());
            final ITextComponent component = (value == null) ? null : value.customName;
            list.add(TextFormatting.AQUA + "Default: " + TextFormatting.RESET + ((component == null) ? inst.getDefaultValue() : component.func_150254_d()));
        }
        list.add("");
        for (final StringEnumValue v : this.values) {
            list.add(((v == this.value) ? (TextFormatting.AQUA + "+ ") : (TextFormatting.DARK_GRAY + "- ")) + ((v.customName == null) ? v.id : v.customName.func_150260_c()));
        }
    }
    
    @Override
    public void onClicked(final IOpenableGui gui, final ConfigValueInstance inst, final MouseButton button, final Runnable callback) {
        if (this.values.size() > 16 || Widget.isCtrlKeyDown()) {
            final GuiButtonListBase g = new GuiButtonListBase() {
                @Override
                public void addButtons(final Panel panel) {
                    for (final StringEnumValue v : ConfigStringEnum.this.values) {
                        panel.add(new SimpleTextButton(panel, (v.customName == null) ? ConfigStringEnum.this.getString() : v.customName.func_150260_c(), Icon.EMPTY) {
                            @Override
                            public void onClicked(final MouseButton button) {
                                GuiHelper.playClickSound();
                                ConfigStringEnum.this.setString(v.id);
                                gui.openGui();
                                callback.run();
                            }
                        });
                    }
                }
            };
            g.setHasSearchBox(true);
            g.openGui();
            return;
        }
        super.onClicked(gui, inst, button, callback);
    }
    
    @Override
    public List<String> getVariants() {
        final List<String> l = new ArrayList<String>(this.values.size());
        for (final StringEnumValue v : this.values) {
            l.add(v.id);
        }
        return l;
    }
    
    @Override
    public ConfigValue getIteration(final boolean next) {
        final ConfigStringEnum c = this.copy();
        c.setString((this.value == null) ? "" : c.values.get(MathUtils.mod(c.value.index + (next ? 1 : -1), c.values.size())).id);
        return c;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt, final String key) {
        nbt.func_74778_a(key, this.getString());
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt, final String key) {
        this.setString(nbt.func_74779_i(key));
    }
    
    @Override
    public void writeData(final DataOut data) {
        data.writeVarInt(this.values.size());
        for (final StringEnumValue v : this.values) {
            data.writeString(v.id);
            data.writeTextComponent(v.customName);
            data.writeInt(v.customColor.rgba());
        }
        data.writeString(this.getString());
    }
    
    @Override
    public void readData(final DataIn data) {
        this.values.clear();
        for (int s = data.readVarInt(), i = 0; i < s; ++i) {
            final StringEnumValue v = new StringEnumValue(i, data.readString());
            v.customName = data.readTextComponent();
            v.customColor = Color4I.rgba(data.readInt());
            this.values.add(v);
        }
        this.setString(data.readString());
    }
    
    @Override
    public boolean setValueFromString(@Nullable final ICommandSender sender, final String string, final boolean simulate) {
        this.setString(string);
        return true;
    }
    
    @Override
    public void setValueFromOtherValue(final ConfigValue value) {
        this.setString(value.getString());
    }
    
    public static final class StringEnumValue
    {
        public final int index;
        public final String id;
        public ITextComponent customName;
        public Color4I customColor;
        
        public StringEnumValue(final int idx, final String i) {
            this.customName = null;
            this.customColor = Icon.EMPTY;
            this.index = idx;
            this.id = i;
        }
        
        @Override
        public int hashCode() {
            return this.index;
        }
        
        @Override
        public boolean equals(final Object o) {
            return o == this || this.index == o.hashCode();
        }
        
        @Override
        public String toString() {
            return this.id;
        }
    }
}
