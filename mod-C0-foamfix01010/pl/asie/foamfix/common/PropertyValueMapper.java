// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.common;

import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.Hash;
import it.unimi.dsi.fastutil.objects.Object2IntOpenCustomHashMap;
import pl.asie.foamfix.util.HashingStrategies;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.minecraft.util.math.MathHelper;
import java.util.IdentityHashMap;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyInteger;
import java.util.function.Function;
import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import gnu.trove.map.hash.TObjectIntHashMap;
import com.google.common.collect.Lists;
import net.minecraft.block.state.IBlockState;
import gnu.trove.map.TObjectIntMap;
import net.minecraft.block.state.BlockStateContainer;
import java.util.Map;
import net.minecraft.block.properties.IProperty;
import java.util.Comparator;

public class PropertyValueMapper
{
    private static final Comparator<? super IProperty<?>> COMPARATOR_BIT_FITNESS;
    private static final Map<IProperty, Entry> entryMap;
    private static final Map<BlockStateContainer, PropertyValueMapper> mapperMap;
    private final Entry[] entryList;
    private final TObjectIntMap<String> entryPositionMap;
    private final IBlockState[] stateMap;
    
    public PropertyValueMapper(final BlockStateContainer container) {
        final Collection<IProperty<?>> properties = container.func_177623_d();
        this.entryList = new Entry[properties.size()];
        final List<IProperty<?>> propertiesSortedFitness = Lists.newArrayList((Iterable)properties);
        propertiesSortedFitness.sort(PropertyValueMapper.COMPARATOR_BIT_FITNESS);
        int i = 0;
        for (final IProperty p : propertiesSortedFitness) {
            this.entryList[i++] = getPropertyEntry(p);
        }
        this.entryPositionMap = (TObjectIntMap<String>)new TObjectIntHashMap(10, 0.5f, -1);
        int bitPos = 0;
        Entry lastEntry = null;
        for (final Entry ee : this.entryList) {
            this.entryPositionMap.put((Object)ee.property.func_177701_a(), bitPos);
            bitPos += ee.bits;
            lastEntry = ee;
        }
        if (lastEntry == null) {
            this.stateMap = new IBlockState[1 << bitPos];
        }
        else {
            this.stateMap = new IBlockState[(1 << bitPos - lastEntry.bits) * lastEntry.property.func_177700_c().size()];
        }
    }
    
    public static PropertyValueMapper getOrCreate(final BlockStateContainer owner) {
        synchronized (PropertyValueMapper.mapperMap) {
            return PropertyValueMapper.mapperMap.computeIfAbsent(owner, PropertyValueMapper::new);
        }
    }
    
    protected static Entry getPropertyEntry(final IProperty property) {
        Entry e = PropertyValueMapper.entryMap.get(property);
        if (e == null) {
            final Class<?> propertyClass = property.getClass();
            if (propertyClass == PropertyInteger.class) {
                e = IntegerEntry.create((PropertyInteger)property);
            }
            else if (propertyClass == PropertyBool.class && property.func_177700_c().size() == 2) {
                e = new BooleanEntry(property);
            }
            else if (propertyClass == PropertyEnum.class || propertyClass == PropertyDirection.class) {
                e = EnumEntrySorted.create((PropertyEnum)property);
            }
            else {
                e = new ObjectEntry(property, false);
            }
            PropertyValueMapper.entryMap.put(property, e);
        }
        return e;
    }
    
    protected int generateValue(final IBlockState state) {
        int bitPos = 0;
        int value = 0;
        for (final Entry e : this.entryList) {
            value |= e.get(state.func_177229_b(e.property)) << bitPos;
            bitPos += e.bits;
        }
        this.stateMap[value] = state;
        return value;
    }
    
    public <T extends Comparable<T>, V extends T> IBlockState withProperty(int value, final IProperty<T> property, final V propertyValue) {
        final int bitPos = this.entryPositionMap.get((Object)property.func_177701_a());
        if (bitPos < 0) {
            return null;
        }
        final Entry e = getPropertyEntry(property);
        final int nv = e.get(propertyValue);
        if (nv < 0) {
            return null;
        }
        final int bitMask = e.bitSize - 1;
        value = ((value & ~(bitMask << bitPos)) | nv << bitPos);
        return this.stateMap[value];
    }
    
    public IBlockState getPropertyByValue(final int value) {
        return this.stateMap[value];
    }
    
    public <T extends Comparable<T>, V extends T> int withPropertyValue(int value, final IProperty<T> property, final V propertyValue) {
        final int bitPos = this.entryPositionMap.get((Object)property.func_177701_a());
        if (bitPos < 0) {
            return -1;
        }
        final Entry e = getPropertyEntry(property);
        final int nv = e.get(propertyValue);
        if (nv < 0) {
            return -1;
        }
        final int bitMask = e.bitSize - 1;
        value = ((value & ~(bitMask << bitPos)) | nv << bitPos);
        return value;
    }
    
    static {
        COMPARATOR_BIT_FITNESS = ((first, second) -> {
            final int diff1 = getPropertyEntry(first).bitSize - first.func_177700_c().size();
            final int diff2 = getPropertyEntry(second).bitSize - second.func_177700_c().size();
            if (diff1 == diff2) {
                return first.func_177701_a().compareTo(second.func_177701_a());
            }
            else {
                return diff1 - diff2;
            }
        });
        entryMap = new IdentityHashMap<IProperty, Entry>();
        mapperMap = new IdentityHashMap<BlockStateContainer, PropertyValueMapper>();
    }
    
    public abstract static class Entry
    {
        private final IProperty property;
        private final int bitSize;
        private final int bits;
        
        private Entry(final IProperty property) {
            this.property = property;
            this.bitSize = MathHelper.func_151236_b(property.func_177700_c().size());
            int bits = 0;
            for (int b = this.bitSize - 1; b != 0; b >>= 1) {
                ++bits;
            }
            this.bits = bits;
        }
        
        public abstract int get(final Object p0);
        
        @Override
        public boolean equals(final Object other) {
            return other instanceof Entry && ((Entry)other).property.equals(this.property);
        }
        
        @Override
        public int hashCode() {
            return this.property.hashCode();
        }
    }
    
    public static class BooleanEntry extends Entry
    {
        private BooleanEntry(final IProperty property) {
            super(property);
        }
        
        @Override
        public int get(final Object v) {
            return (v == Boolean.TRUE) ? 1 : 0;
        }
    }
    
    public static class ObjectEntry extends Entry
    {
        private Object2IntMap values;
        
        private ObjectEntry(final IProperty property, final boolean identity) {
            super(property);
            (this.values = (Object2IntMap)(identity ? new Object2IntOpenCustomHashMap((Hash.Strategy)HashingStrategies.FASTUTIL_IDENTITY) : new Object2IntOpenHashMap())).defaultReturnValue(-1);
            final Collection<Object> allowedValues = property.func_177700_c();
            int i = 0;
            for (final Object o : allowedValues) {
                this.values.put(o, i++);
            }
        }
        
        @Override
        public int get(final Object v) {
            return this.values.getInt(v);
        }
    }
    
    public static class EnumEntrySorted extends Entry
    {
        private EnumEntrySorted(final IProperty property, final int count) {
            super(property);
        }
        
        @Override
        public int get(final Object v) {
            return ((Enum)v).ordinal();
        }
        
        public static Entry create(final PropertyEnum entry) {
            final Object[] values = entry.func_177699_b().getEnumConstants();
            if (entry.func_177700_c().size() == values.length) {
                return new EnumEntrySorted((IProperty)entry, values.length);
            }
            return new ObjectEntry((IProperty)entry, true);
        }
    }
    
    public static class IntegerEntrySorted extends Entry
    {
        private final int minValue;
        private final int count;
        
        private IntegerEntrySorted(final IProperty property, final int minValue, final int count) {
            super(property);
            this.minValue = minValue;
            this.count = count;
        }
        
        @Override
        public int get(final Object v) {
            final int vv = (int)v - this.minValue;
            return (vv < this.count) ? vv : -1;
        }
    }
    
    public static class IntegerEntry extends Entry
    {
        private Int2IntMap values;
        
        private IntegerEntry(final IProperty property) {
            super(property);
            (this.values = (Int2IntMap)new Int2IntOpenHashMap()).defaultReturnValue(-1);
            final Collection<Object> allowedValues = property.func_177700_c();
            int i = 0;
            for (final Object o : allowedValues) {
                this.values.put((int)o, i++);
            }
        }
        
        @Override
        public int get(final Object v) {
            return this.values.get((int)v);
        }
        
        public static Entry create(final PropertyInteger entry) {
            final List<Integer> sorted = Lists.newArrayList((Iterable)entry.func_177700_c());
            sorted.sort(Comparator.naturalOrder());
            final int min = sorted.get(0);
            for (int i = 1; i < sorted.size(); ++i) {
                if (sorted.get(i) - sorted.get(i - 1) != 1) {
                    return new IntegerEntry((IProperty)entry);
                }
            }
            return new IntegerEntrySorted((IProperty)entry, min, sorted.size());
        }
    }
}
