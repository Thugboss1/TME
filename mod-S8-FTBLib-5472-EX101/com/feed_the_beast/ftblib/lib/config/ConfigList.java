// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.config;

import java.util.function.Function;
import java.util.Collection;
import com.google.gson.JsonElement;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiEditConfigList;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.gui.IOpenableGui;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftblib.lib.data.FTBLibAPI;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import java.util.ArrayList;
import java.util.List;
import com.feed_the_beast.ftblib.lib.icon.Color4I;

public class ConfigList<T extends ConfigValue> extends ConfigValue implements Iterable<T>
{
    public static final String ID = "list";
    public static final Color4I COLOR;
    public final List<T> list;
    public T type;
    
    public ConfigList(final T t) {
        this.list = new ArrayList<T>();
        this.type = t;
    }
    
    @Override
    public String getId() {
        return "list";
    }
    
    public boolean canAdd(final ConfigValue value) {
        return !value.isNull() && this.type.getId().equals(value.getId());
    }
    
    public ConfigList<T> add(final ConfigValue v) {
        if (this.canAdd(v)) {
            this.writeToList();
            final ConfigValue v2 = this.type.copy();
            v2.setValueFromOtherValue(v);
            this.list.add((T)v2);
            this.readFromList();
        }
        return this;
    }
    
    @Override
    public void writeData(final DataOut data) {
        this.writeToList();
        data.writeString(this.type.getId());
        this.type.writeData(data);
        data.writeVarInt(this.list.size());
        for (final ConfigValue s : this.list) {
            s.writeData(data);
        }
    }
    
    @Override
    public void readData(final DataIn data) {
        this.list.clear();
        (this.type = (T)FTBLibAPI.createConfigValueFromId(data.readString())).readData(data);
        int s = data.readVarInt();
        while (--s >= 0) {
            final ConfigValue v = this.type.copy();
            v.readData(data);
            this.list.add((T)v);
        }
        this.readFromList();
    }
    
    @Override
    public String getString() {
        this.writeToList();
        final StringBuilder builder = new StringBuilder("[");
        for (int i = 0; i < this.list.size(); ++i) {
            builder.append(this.list.get(i).getString());
            if (i != this.list.size() - 1) {
                builder.append(',');
                builder.append(' ');
            }
        }
        builder.append(']');
        return builder.toString();
    }
    
    @Override
    public boolean getBoolean() {
        return !this.list.isEmpty();
    }
    
    @Override
    public int getInt() {
        return this.list.size();
    }
    
    @Override
    public ConfigList<T> copy() {
        this.writeToList();
        final ConfigList<T> l = new ConfigList<T>((T)this.type.copy());
        for (final T value : this.list) {
            l.list.add((T)value.copy());
        }
        return l;
    }
    
    @Override
    public Color4I getColor() {
        return ConfigList.COLOR;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt, final String key) {
        this.writeToList();
        final NBTTagList l = new NBTTagList();
        for (final T value : this.list) {
            final NBTTagCompound nbt2 = new NBTTagCompound();
            value.writeToNBT(nbt2, "value");
            l.func_74742_a((NBTBase)nbt2);
        }
        nbt.func_74782_a(key, (NBTBase)l);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt, final String key) {
        this.list.clear();
        final NBTTagList l = nbt.func_150295_c(key, 10);
        for (int i = 0; i < l.func_74745_c(); ++i) {
            final ConfigValue v = this.type.copy();
            v.readFromNBT(l.func_150305_b(i), "value");
            this.list.add((T)v);
        }
        this.readFromList();
    }
    
    @Override
    public void addInfo(final ConfigValueInstance inst, final List<String> l) {
        l.add(TextFormatting.AQUA + "Type: " + TextFormatting.RESET + this.type.getId());
        if (this.list.isEmpty()) {
            l.add(TextFormatting.AQUA + "Value: []");
        }
        else {
            l.add(TextFormatting.AQUA + "Value: [");
            for (final T value : this.list) {
                l.add("  " + value.getStringForGUI().func_150254_d());
            }
            l.add(TextFormatting.AQUA + "]");
        }
        if (inst.getCanEdit() && inst.getDefaultValue() instanceof ConfigList) {
            final ConfigList<T> val = (ConfigList<T>)inst.getDefaultValue();
            if (val.list.isEmpty()) {
                l.add(TextFormatting.AQUA + "Default: []");
            }
            else {
                l.add(TextFormatting.AQUA + "Default: [");
                for (final T value2 : val.list) {
                    l.add("  " + value2.getStringForGUI().func_150254_d());
                }
                l.add(TextFormatting.AQUA + "]");
            }
        }
    }
    
    @Override
    public void onClicked(final IOpenableGui gui, final ConfigValueInstance inst, final MouseButton button, final Runnable callback) {
        new GuiEditConfigList(inst, callback).openGui();
    }
    
    @Override
    public ITextComponent getStringForGUI() {
        return (ITextComponent)new TextComponentString("...");
    }
    
    @Override
    public Iterator<T> iterator() {
        return this.list.iterator();
    }
    
    @Override
    public boolean isEmpty() {
        return this.list.isEmpty();
    }
    
    @Override
    public void setValueFromOtherValue(final ConfigValue ovalue) {
        this.list.clear();
        if (ovalue instanceof ConfigList && !ovalue.isEmpty() && this.type.equals(((ConfigList)ovalue).type)) {
            for (final ConfigValue v : (ConfigList)ovalue) {
                final ConfigValue value = this.type.copy();
                value.setValueFromOtherValue(v);
                this.list.add((T)value);
            }
        }
        this.readFromList();
    }
    
    @Override
    public void setValueFromJson(final JsonElement json) {
        this.list.clear();
        if (json.isJsonArray()) {
            for (final JsonElement e : json.getAsJsonArray()) {
                final ConfigValue value = this.type.copy();
                value.setValueFromJson(e);
                this.list.add((T)value);
            }
        }
        this.readFromList();
    }
    
    public void readFromList() {
    }
    
    public void writeToList() {
    }
    
    static {
        COLOR = Color4I.rgb(16755273);
    }
    
    public static class SimpleList<C extends ConfigValue, V> extends ConfigList<C>
    {
        public final Collection<V> collection;
        public final Function<V, C> toConfig;
        public final Function<C, V> fromConfig;
        
        public SimpleList(final Collection<V> c, final C type, final Function<V, C> to, final Function<C, V> from) {
            super(type);
            this.collection = c;
            this.toConfig = to;
            this.fromConfig = from;
        }
        
        @Override
        public void readFromList() {
            if (this.list.size() == this.collection.size() && this.collection instanceof List) {
                for (int i = 0; i < this.list.size(); ++i) {
                    ((List)this.collection).set(i, this.fromConfig.apply((C)this.list.get(i)));
                }
                return;
            }
            this.collection.clear();
            for (final C value : this.list) {
                this.collection.add(this.fromConfig.apply(value));
            }
        }
        
        @Override
        public void writeToList() {
            this.list.clear();
            for (final V value : this.collection) {
                this.list.add((T)this.toConfig.apply(value));
            }
        }
    }
}
