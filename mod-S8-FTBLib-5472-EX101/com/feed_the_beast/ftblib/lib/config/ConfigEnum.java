// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.config;

import java.util.function.Consumer;
import java.util.function.Supplier;
import com.google.gson.JsonElement;
import javax.annotation.Nullable;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import java.util.Map;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.gui.SimpleTextButton;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.client.Minecraft;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiButtonListBase;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.gui.IOpenableGui;
import java.util.Iterator;
import net.minecraft.util.text.TextFormatting;
import java.util.List;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.text.ITextComponent;
import com.feed_the_beast.ftblib.lib.util.misc.NameMap;
import com.feed_the_beast.ftblib.lib.icon.Color4I;

public class ConfigEnum<E> extends ConfigValue implements IIteratingConfig
{
    public static final String ID = "enum";
    public static final Color4I COLOR;
    private final NameMap<E> nameMap;
    private E value;
    
    public ConfigEnum(final NameMap<E> nm) {
        this.nameMap = nm;
        this.value = nm.defaultValue;
    }
    
    @Override
    public String getId() {
        return "enum";
    }
    
    public NameMap<E> getNameMap() {
        return this.nameMap;
    }
    
    public E getValue() {
        return this.value;
    }
    
    public void setValue(final E e) {
        this.value = e;
    }
    
    public void setValue(final String value) {
        this.setValue(this.getNameMap().get(value));
    }
    
    @Override
    public String getString() {
        return this.getNameMap().getName(this.getValue());
    }
    
    @Override
    public ITextComponent getStringForGUI() {
        return this.getNameMap().getDisplayName(null, this.getValue());
    }
    
    @Override
    public boolean getBoolean() {
        return !this.isDefault();
    }
    
    @Override
    public int getInt() {
        return this.getNameMap().getIndex(this.getValue());
    }
    
    @Override
    public ConfigEnum<E> copy() {
        return new ConfigEnum<E>(this.getNameMap().withDefault(this.getNameMap().get(this.getInt())));
    }
    
    @Override
    public Color4I getColor() {
        final Color4I col = this.getNameMap().getColor(this.getValue());
        return col.isEmpty() ? ConfigEnum.COLOR : col;
    }
    
    @Override
    public void addInfo(final ConfigValueInstance inst, final List<String> list) {
        final NameMap<E> nameMap = this.getNameMap();
        if (inst.getCanEdit() && !inst.getDefaultValue().isNull()) {
            list.add(TextFormatting.AQUA + "Default: " + TextFormatting.RESET + nameMap.getDisplayName(null, nameMap.get(inst.getDefaultValue().getString())).func_150254_d());
        }
        list.add("");
        for (final E v : nameMap) {
            list.add(((v == this.getValue()) ? (TextFormatting.AQUA + "+ ") : (TextFormatting.DARK_GRAY + "- ")) + nameMap.getDisplayName(null, v).func_150260_c());
        }
    }
    
    @Override
    public void onClicked(final IOpenableGui gui, final ConfigValueInstance inst, final MouseButton button, final Runnable callback) {
        if (this.getNameMap().values.size() > 16 || Widget.isCtrlKeyDown()) {
            final GuiButtonListBase g = new GuiButtonListBase() {
                @Override
                public void addButtons(final Panel panel) {
                    for (final E v : ConfigEnum.this.getNameMap()) {
                        panel.add(new SimpleTextButton(panel, ConfigEnum.this.getNameMap().getDisplayName((ICommandSender)Minecraft.func_71410_x().field_71439_g, v).func_150260_c(), Icon.EMPTY) {
                            @Override
                            public void onClicked(final MouseButton button) {
                                GuiHelper.playClickSound();
                                ConfigEnum.this.setValue(v);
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
        return this.getNameMap().keys;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt, final String key) {
        nbt.func_74778_a(key, this.getString());
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt, final String key) {
        this.setValue(nbt.func_74779_i(key));
    }
    
    @Override
    public void writeData(final DataOut data) {
        final NameMap<E> nameMap = this.getNameMap();
        data.writeVarInt(nameMap.size());
        for (final Map.Entry<String, E> entry : nameMap.map.entrySet()) {
            data.writeString(entry.getKey());
            data.writeTextComponent(nameMap.getDisplayName(null, entry.getValue()));
            data.writeInt(nameMap.getColor(entry.getValue()).rgba());
        }
        data.writeString(this.getString());
    }
    
    @Override
    public void readData(final DataIn data) {
        throw new IllegalStateException("Can't read Abstract Enum property!");
    }
    
    @Override
    public ConfigValue getIteration(final boolean next) {
        final ConfigEnum<E> c = this.copy();
        c.setValue((Object)(next ? this.getNameMap().getNext(this.getValue()) : this.getNameMap().getPrevious(this.getValue())));
        return c;
    }
    
    @Override
    public boolean setValueFromString(@Nullable final ICommandSender sender, final String string, final boolean simulate) {
        final E val = this.getNameMap().getNullable(string);
        if (val != null) {
            if (!simulate) {
                this.setValue(val);
            }
            return true;
        }
        return false;
    }
    
    @Override
    public void setValueFromOtherValue(final ConfigValue value) {
        this.setValue(value.getString());
    }
    
    @Override
    public void setValueFromJson(final JsonElement json) {
        if (json.isJsonPrimitive()) {
            this.setValue(json.getAsString());
        }
    }
    
    public boolean isDefault() {
        return this.getValue() == this.getNameMap().defaultValue;
    }
    
    static {
        COLOR = Color4I.rgb(38143);
    }
    
    public static class SimpleEnum<T> extends ConfigEnum<T>
    {
        private final Supplier<T> get;
        private final Consumer<T> set;
        
        public SimpleEnum(final NameMap<T> nm, final Supplier<T> g, final Consumer<T> s) {
            super(nm);
            this.get = g;
            this.set = s;
        }
        
        @Override
        public T getValue() {
            return this.get.get();
        }
        
        @Override
        public void setValue(final T e) {
            this.set.accept(e);
        }
    }
}
