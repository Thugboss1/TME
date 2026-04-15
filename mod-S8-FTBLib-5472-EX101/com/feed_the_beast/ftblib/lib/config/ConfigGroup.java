// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.config;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.Collection;
import com.feed_the_beast.ftblib.lib.util.misc.NameMap;
import java.util.regex.Pattern;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.function.DoubleConsumer;
import java.util.function.DoubleSupplier;
import java.util.function.LongConsumer;
import java.util.function.LongSupplier;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;
import com.feed_the_beast.ftblib.lib.util.misc.BooleanConsumer;
import java.util.function.BooleanSupplier;
import javax.annotation.Nullable;
import net.minecraft.util.text.TextComponentTranslation;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.util.text.ITextComponent;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.util.FinalIDObject;

public class ConfigGroup extends FinalIDObject
{
    public static final ConfigGroup DEFAULT;
    public static final DataOut.Serializer<ConfigGroup> SERIALIZER;
    public static final DataIn.Deserializer<ConfigGroup> DESERIALIZER;
    public ConfigGroup parent;
    private ITextComponent displayName;
    private final Map<String, ConfigValueInstance> values;
    private final Map<String, ConfigGroup> groups;
    
    public static ConfigGroup newGroup(final String name) {
        return new ConfigGroup(name);
    }
    
    private ConfigGroup(final String id) {
        super(id);
        this.values = new LinkedHashMap<String, ConfigValueInstance>();
        this.groups = new LinkedHashMap<String, ConfigGroup>();
    }
    
    public ConfigGroup setDisplayName(final ITextComponent t) {
        this.displayName = t;
        return this;
    }
    
    public ITextComponent getDisplayName() {
        return (ITextComponent)((this.displayName == null) ? new TextComponentTranslation(this.getPath(), new Object[0]) : this.displayName);
    }
    
    @Nullable
    public ConfigGroup getNullableGroup(final String id) {
        return this.groups.get(id);
    }
    
    public ConfigGroup getGroup(final String id) {
        final int index = id.indexOf(46);
        if (index == -1) {
            ConfigGroup g = this.groups.get(id);
            if (g == null) {
                g = new ConfigGroup(id);
                g.parent = this;
                this.groups.put(g.getId(), g);
            }
            return g;
        }
        return this.getGroup(id.substring(0, index)).getGroup(id.substring(index + 1));
    }
    
    public ConfigValueInstance add(final ConfigValueInstance inst) {
        if (inst.getGroup() != this) {
            throw new IllegalArgumentException("Can't add to this group, parent doesn't match!");
        }
        this.values.put(inst.getId(), inst);
        return inst;
    }
    
    public <T extends ConfigValue> ConfigValueInstance add(final String id, final T value, @Nullable final T def) {
        final ConfigValueInstance instance = this.add(new ConfigValueInstance(id, this, value));
        instance.setOrder(this.values.size());
        if (def != null) {
            instance.setDefaultValue(def);
        }
        return instance;
    }
    
    public ConfigValueInstance addBool(final String id, final BooleanSupplier getter, final BooleanConsumer setter, final boolean def) {
        return this.add(id, new ConfigBoolean.SimpleBoolean(getter, setter), new ConfigBoolean(def));
    }
    
    public ConfigValueInstance addInt(final String id, final IntSupplier getter, final IntConsumer setter, final int def, final int min, final int max) {
        return this.add(id, new ConfigInt.SimpleInt(min, max, getter, setter), new ConfigInt(def));
    }
    
    public ConfigValueInstance addLong(final String id, final LongSupplier getter, final LongConsumer setter, final long def, final long min, final long max) {
        return this.add(id, new ConfigLong.SimpleLong(min, max, getter, setter), new ConfigLong(def));
    }
    
    public ConfigValueInstance addDouble(final String id, final DoubleSupplier getter, final DoubleConsumer setter, final double def, final double min, final double max) {
        return this.add(id, new ConfigDouble.SimpleDouble(min, max, getter, setter), new ConfigDouble(def));
    }
    
    public ConfigValueInstance addString(final String id, final Supplier<String> getter, final Consumer<String> setter, final String def, @Nullable final Pattern pattern) {
        return this.add(id, new ConfigString.SimpleString(getter, setter, pattern), new ConfigString(def));
    }
    
    public ConfigValueInstance addString(final String id, final Supplier<String> getter, final Consumer<String> setter, final String def) {
        return this.addString(id, getter, setter, def, null);
    }
    
    public <T> ConfigValueInstance addEnum(final String id, final Supplier<T> getter, final Consumer<T> setter, final NameMap<T> nameMap) {
        return this.add(id, new ConfigEnum.SimpleEnum(nameMap, getter, setter), (ConfigEnum)new ConfigEnum(nameMap));
    }
    
    public <C extends ConfigValue, V> ConfigValueInstance addList(final String id, final Collection<V> c, final C type, final Function<V, C> toConfig, final Function<C, V> fromConfig) {
        return this.add(id, new ConfigList.SimpleList(c, type, toConfig, fromConfig), (ConfigList)new ConfigList(type));
    }
    
    public boolean hasValue(final String key) {
        return this.values.containsKey(key);
    }
    
    public void removeValue(final String key) {
        this.values.remove(key);
    }
    
    @Nullable
    public ConfigValueInstance getValueInstance(final String key) {
        final int index = key.indexOf(46);
        return (index == -1) ? this.values.get(key) : this.getGroup(key.substring(0, index)).values.get(key);
    }
    
    public ConfigValue getValue(final String key) {
        final ConfigValueInstance v = this.getValueInstance(key);
        return (v == null) ? ConfigNull.INSTANCE : v.getValue();
    }
    
    public final Collection<ConfigValueInstance> getValues() {
        return this.values.values();
    }
    
    public final List<ConfigValueInstance> getValueTree() {
        final List<ConfigValueInstance> list = new ArrayList<ConfigValueInstance>(this.getValues());
        for (final ConfigGroup group : this.getGroups()) {
            list.addAll(group.getValueTree());
        }
        return list;
    }
    
    public final Collection<ConfigGroup> getGroups() {
        return this.groups.values();
    }
    
    public ConfigGroup copy() {
        final ConfigGroup g = new ConfigGroup(this.getId());
        g.displayName = ((this.displayName == null) ? null : this.displayName.func_150259_f());
        for (final ConfigGroup group : this.getGroups()) {
            final ConfigGroup gr = group.copy();
            gr.parent = g;
            g.groups.put(gr.getId(), gr);
        }
        for (final ConfigValueInstance instance : this.getValues()) {
            g.add(instance.copy(g));
        }
        return g;
    }
    
    public String getPath() {
        if (this.parent == null) {
            return this.getId();
        }
        return this.parent.getPath() + "." + this.getId();
    }
    
    public ITextComponent getDisplayNameOf(final ConfigValueInstance inst) {
        return (ITextComponent)new TextComponentTranslation(inst.getPath(), new Object[0]);
    }
    
    public ITextComponent getInfoOf(final ConfigValueInstance inst) {
        final ITextComponent name = inst.getDisplayName();
        if (name instanceof TextComponentTranslation) {
            return (ITextComponent)new TextComponentTranslation(((TextComponentTranslation)name).func_150268_i() + ".tooltip", new Object[0]);
        }
        return (ITextComponent)new TextComponentTranslation(inst.getPath() + ".tooltip", new Object[0]);
    }
    
    public List<String> getValueKeyTree() {
        final List<String> list = new ArrayList<String>();
        this.getValueKeyTree0(list, "");
        return list;
    }
    
    private void getValueKeyTree0(final List<String> list, final String path) {
        for (final ConfigValueInstance instance : this.getValues()) {
            if (path.isEmpty()) {
                list.add(instance.getId());
            }
            else {
                list.add(path + "." + instance.getId());
            }
        }
    }
    
    @Override
    public String toString() {
        final Map<String, String> map = new LinkedHashMap<String, String>();
        for (final ConfigGroup group : this.getGroups()) {
            map.put(group.getId(), group.toString());
        }
        for (final ConfigValueInstance instance : this.getValues()) {
            map.put(instance.getId(), instance.getValue().getString());
        }
        return (this.parent == null) ? (this.getId() + "#" + map) : map.toString();
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound nbt = new NBTTagCompound();
        for (final ConfigValueInstance instance : this.getValues()) {
            if (!instance.getExcluded()) {
                instance.getValue().writeToNBT(nbt, instance.getId());
            }
        }
        for (final ConfigGroup group : this.getGroups()) {
            nbt.func_74782_a(group.getId(), (NBTBase)group.serializeNBT());
        }
        return nbt;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        for (final ConfigValueInstance instance : this.getValues()) {
            if (!instance.getExcluded() && instance.getCanEdit()) {
                instance.getValue().readFromNBT(nbt, instance.getId());
            }
        }
        for (final ConfigGroup group : this.getGroups()) {
            group.deserializeNBT(nbt.func_74775_l(group.getId()));
        }
    }
    
    static {
        DEFAULT = newGroup("default");
        SERIALIZER = ((data, object) -> {
            data.writeString(object.getId());
            data.writeTextComponent(object.displayName);
            data.writeVarInt(object.values.size());
            object.getValues().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final ConfigValueInstance instance = iterator.next();
                data.writeString(instance.getId());
                instance.writeData(data);
            }
            data.writeVarInt(object.groups.size());
            object.getGroups().iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final ConfigGroup group = iterator2.next();
                ConfigGroup.SERIALIZER.write(data, group);
            }
            return;
        });
        DESERIALIZER = (data -> {
            final ConfigGroup group2 = newGroup(data.readString());
            group2.displayName = data.readTextComponent();
            final int s = data.readVarInt();
            group2.values.clear();
            for (int i = 0; i < s; ++i) {
                final ConfigValueInstance inst = new ConfigValueInstance(group2, data);
                group2.values.put(inst.getId(), inst);
            }
            final int s2 = data.readVarInt();
            group2.groups.clear();
            for (int j = 0; j < s2; ++j) {
                final ConfigGroup group3 = ConfigGroup.DESERIALIZER.read(data);
                group3.parent = group2;
                group2.groups.put(group3.getId(), group3);
            }
            return group2;
        });
    }
}
