// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util.misc;

import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.util.text.TextComponentString;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import java.util.Random;
import com.feed_the_beast.ftblib.lib.tile.EnumSaveType;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftblib.lib.math.MathUtils;
import java.util.Iterator;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import net.minecraft.util.text.TextComponentTranslation;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import java.util.function.Function;
import javax.annotation.Nullable;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.command.ICommandSender;
import java.util.function.BiFunction;
import com.feed_the_beast.ftblib.lib.util.CommonUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.io.DataIn;

public final class NameMap<E> implements Iterable<E>, DataIn.Deserializer<E>, DataOut.Serializer<E>
{
    private final ObjectProperties<E> objectProperties;
    public final E defaultValue;
    public final Map<String, E> map;
    public final List<String> keys;
    public final List<E> values;
    
    @SafeVarargs
    public static <T> NameMap<T> create(final T defaultValue, final ObjectProperties<T> objectProperties, final T... values) {
        final List<T> list = new ArrayList<T>(values.length);
        for (final T e : values) {
            if (e != null) {
                list.add(e);
            }
        }
        if (list.isEmpty()) {
            throw new IllegalStateException("Value list can't be empty!");
        }
        return new NameMap<T>(defaultValue, objectProperties, list);
    }
    
    @SafeVarargs
    public static <T> NameMap<T> create(final T defaultValue, final T... values) {
        return create(defaultValue, CommonUtils.cast(ObjectProperties.DEFAULT), values);
    }
    
    @SafeVarargs
    public static <T> NameMap<T> createWithName(final T defaultValue, final BiFunction<ICommandSender, T, ITextComponent> nameGetter, final T... values) {
        return create(defaultValue, new ObjectProperties<T>() {
            @Override
            public ITextComponent getDisplayName(@Nullable final ICommandSender sender, final T value) {
                return nameGetter.apply(sender, value);
            }
        }, values);
    }
    
    @SafeVarargs
    public static <T> NameMap<T> createWithNameAndColor(final T defaultValue, final BiFunction<ICommandSender, T, ITextComponent> nameGetter, final Function<T, Color4I> colorGetter, final T... values) {
        return create(defaultValue, new ObjectProperties<T>() {
            @Override
            public ITextComponent getDisplayName(@Nullable final ICommandSender sender, final T value) {
                return nameGetter.apply(sender, value);
            }
            
            @Override
            public Color4I getColor(final T object) {
                return colorGetter.apply(object);
            }
        }, values);
    }
    
    @SafeVarargs
    public static <T> NameMap<T> createWithTranslation(final T defaultValue, final BiFunction<ICommandSender, T, String> nameGetter, final T... values) {
        return create(defaultValue, new ObjectProperties<T>() {
            @Override
            public ITextComponent getDisplayName(@Nullable final ICommandSender sender, final T value) {
                return (ITextComponent)new TextComponentTranslation((String)nameGetter.apply(sender, value), new Object[0]);
            }
        }, values);
    }
    
    @SafeVarargs
    public static <T> NameMap<T> createWithBaseTranslationKey(final T defaultValue, final String baseTranslationKey, final T... values) {
        return create(defaultValue, new ObjectProperties<T>() {
            @Override
            public ITextComponent getDisplayName(@Nullable final ICommandSender sender, final T value) {
                return (ITextComponent)new TextComponentTranslation(baseTranslationKey + "." + this.getName(value), new Object[0]);
            }
        }, values);
    }
    
    private NameMap(final E def, final ObjectProperties<E> ng, final List<E> v) {
        this.objectProperties = ng;
        this.values = v;
        final Map<String, E> map0 = new LinkedHashMap<String, E>(this.size());
        for (final E value : this.values) {
            map0.put(this.getName(value), value);
        }
        this.map = Collections.unmodifiableMap((Map<? extends String, ? extends E>)map0);
        this.keys = Collections.unmodifiableList((List<? extends String>)new ArrayList<String>(this.map.keySet()));
        this.defaultValue = this.get(this.getName(def));
    }
    
    private NameMap(final E def, final NameMap<E> n) {
        this.objectProperties = n.objectProperties;
        this.map = n.map;
        this.keys = n.keys;
        this.values = n.values;
        this.defaultValue = this.get(this.getName(def));
    }
    
    public String getName(final E value) {
        return this.objectProperties.getName(value);
    }
    
    public ITextComponent getDisplayName(@Nullable final ICommandSender sender, final E value) {
        return this.objectProperties.getDisplayName(sender, value);
    }
    
    public Color4I getColor(final E value) {
        return this.objectProperties.getColor(value);
    }
    
    public NameMap<E> withDefault(final E def) {
        if (def == this.defaultValue) {
            return this;
        }
        return new NameMap<E>(def, this);
    }
    
    public int size() {
        return this.values.size();
    }
    
    public E get(@Nullable final String s) {
        if (s == null || s.isEmpty() || s.charAt(0) == '-') {
            return this.defaultValue;
        }
        final E e = this.map.get(s);
        return (e == null) ? this.defaultValue : e;
    }
    
    @Nullable
    public E getNullable(@Nullable final String s) {
        if (s == null || s.isEmpty() || s.charAt(0) == '-') {
            return null;
        }
        return this.map.get(s);
    }
    
    public E get(final int index) {
        return (index < 0 || index >= this.size()) ? this.defaultValue : this.values.get(index);
    }
    
    public E offset(final E value, final int index) {
        return this.get(MathUtils.mod(this.getIndex(value) + index, this.size()));
    }
    
    public E getNext(final E value) {
        return this.offset(value, 1);
    }
    
    public E getPrevious(final E value) {
        return this.offset(value, -1);
    }
    
    public int getIndex(final E e) {
        return this.values.indexOf(e);
    }
    
    public int getStringIndex(final String s) {
        return this.getIndex(this.map.get(s));
    }
    
    public void writeToNBT(final NBTTagCompound nbt, final String name, final EnumSaveType type, final E value) {
        if (value == this.defaultValue) {
            return;
        }
        if (!type.save) {
            final int index = this.getIndex(value);
            if (index == 0) {
                return;
            }
            if (this.size() >= 128) {
                nbt.func_74777_a(name, (short)index);
            }
            else {
                nbt.func_74774_a(name, (byte)index);
            }
        }
        else {
            nbt.func_74778_a(name, this.getName(value));
        }
    }
    
    public E readFromNBT(final NBTTagCompound nbt, final String name, final EnumSaveType type) {
        if (!nbt.func_74764_b(name)) {
            return this.defaultValue;
        }
        return (!type.save || nbt.func_150297_b(name, 99)) ? this.get(nbt.func_74762_e(name)) : this.get(nbt.func_74779_i(name));
    }
    
    public E getRandom(final Random rand) {
        return this.values.get(rand.nextInt(this.size()));
    }
    
    @Override
    public Iterator<E> iterator() {
        return this.values.iterator();
    }
    
    @Override
    public void write(final DataOut data, final E object) {
        data.writeVarInt(this.getIndex(object));
    }
    
    @Override
    public E read(final DataIn data) {
        return this.get(data.readVarInt());
    }
    
    public static class ObjectProperties<T>
    {
        public static final ObjectProperties<Object> DEFAULT;
        
        public String getName(final T object) {
            return StringUtils.getID(object, 6);
        }
        
        public ITextComponent getDisplayName(@Nullable final ICommandSender sender, final T value) {
            return (ITextComponent)new TextComponentString(this.getName(value));
        }
        
        public Color4I getColor(final T object) {
            return Icon.EMPTY;
        }
        
        static {
            DEFAULT = new ObjectProperties<Object>();
        }
    }
}
