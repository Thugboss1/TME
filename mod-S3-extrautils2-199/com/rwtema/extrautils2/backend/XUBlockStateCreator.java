// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend;

import com.google.common.collect.Maps;
import java.util.List;
import java.util.function.Function;
import com.google.common.base.Predicate;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.MapPopulator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.google.common.collect.Lists;
import java.util.EnumMap;
import java.util.function.BiFunction;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Collections;
import java.util.Arrays;
import java.util.Optional;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.Block;
import com.google.common.collect.ImmutableMap;
import org.apache.commons.lang3.Validate;
import net.minecraft.block.state.IBlockState;
import gnu.trove.map.hash.TObjectIntHashMap;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.backend.model.XUBlockState;
import java.util.HashMap;
import net.minecraft.block.properties.IProperty;
import java.util.Comparator;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.util.EnumFacing;
import java.util.Map;
import net.minecraft.block.properties.PropertyDirection;
import com.rwtema.extrautils2.compatibility.BlockStateContainerCompat;

public class XUBlockStateCreator extends BlockStateContainerCompat
{
    public static final PropertyDirection ROTATION_HORIZONTAL;
    public static final PropertyDirection ROTATION_ALL;
    public static final PropertyDirection ROTATION_HORIZONTAL_INC_DOWN;
    public static final Map<EnumFacing, PropertyBool> FACING_BOOLEANS;
    public static final Comparator<IProperty> property_sorter;
    public final HashMap<IProperty, Comparable> defaultValues;
    public final XUBlockState defaultState;
    public final XUBlockState[] dropmeta2state;
    @Nonnull
    public final IMetaProperty<? extends Comparable>[] hiddenProperties;
    protected final TObjectIntHashMap<IBlockState> state2meta;
    protected final TObjectIntHashMap<IBlockState> state2dropMeta;
    final IBlockState[] meta2state;
    public XUBlock mainBlock;
    
    protected XUBlockStateCreator(final XUBlock block, @Nonnull final IProperty<? extends Comparable>[] worldProperties, @Nonnull final IProperty<? extends Comparable>[] dropProperties, @Nonnull final IMetaProperty<? extends Comparable>[] hiddenProperties, final HashMap<IProperty, Comparable> defaultValues) {
        super(block, (IProperty<?>[])Validate.noNullElements((Object[])joinProperties(joinProperties(worldProperties, dropProperties), (IProperty[])hiddenProperties)), (ImmutableMap<IUnlistedProperty<?>, Optional<?>>)ImmutableMap.of());
        this.state2meta = (TObjectIntHashMap<IBlockState>)new TObjectIntHashMap();
        this.state2dropMeta = (TObjectIntHashMap<IBlockState>)new TObjectIntHashMap();
        this.mainBlock = block;
        this.hiddenProperties = hiddenProperties;
        Arrays.sort(worldProperties, XUBlockStateCreator.property_sorter);
        Arrays.sort(dropProperties, XUBlockStateCreator.property_sorter);
        Arrays.sort(hiddenProperties, (Comparator<? super IMetaProperty<? extends Comparable>>)XUBlockStateCreator.property_sorter);
        if (defaultValues == null) {
            this.defaultValues = new HashMap<IProperty, Comparable>();
        }
        else {
            this.defaultValues = defaultValues;
        }
        for (final IProperty<?> iProperty : this.func_177623_d()) {
            if (defaultValues == null || !this.defaultValues.containsKey(iProperty)) {
                final Collection<? extends Comparable> allowedValues = iProperty.func_177700_c();
                this.defaultValues.put(iProperty, Collections.min(allowedValues));
            }
        }
        final ImmutableList<IBlockState> validStates = (ImmutableList<IBlockState>)super.func_177619_a();
        IBlockState defaultState = (IBlockState)validStates.get(0);
        for (final Map.Entry<IProperty, Comparable> entry : this.defaultValues.entrySet()) {
            defaultState = defaultState.func_177226_a((IProperty)entry.getKey(), (Comparable)entry.getValue());
        }
        this.defaultState = (XUBlockState)defaultState;
        final Collection<IBlockState> myStates = this.getMyStates(validStates);
        final LinkedHashSet<IBlockState> significantStates = new LinkedHashSet<IBlockState>();
        for (IBlockState validState : myStates) {
            validState = this.collapseStateToMetaState(worldProperties, dropProperties, hiddenProperties, defaultState, validState);
            significantStates.add(validState);
        }
        this.meta2state = significantStates.toArray(new IBlockState[0]);
        for (int i = 0; i < this.meta2state.length; ++i) {
            this.state2meta.put((Object)this.meta2state[i], i);
        }
        for (final IBlockState validState : validStates) {
            final IBlockState significantState = this.collapseStateToMetaState(worldProperties, dropProperties, hiddenProperties, defaultState, validState);
            this.state2meta.putIfAbsent((Object)validState, this.state2meta.get((Object)significantState));
        }
        Validate.isTrue(this.meta2state.length <= 16);
        for (final int j : this.state2meta.values()) {
            Validate.isTrue(j >= 0 && j < 16);
        }
        final LinkedHashSet<IBlockState> dropMetas = new LinkedHashSet<IBlockState>();
        for (final IBlockState validState2 : validStates) {
            IBlockState metaState = this.collapseStateToMetaState(worldProperties, dropProperties, hiddenProperties, defaultState, validState2);
            for (final IProperty property : worldProperties) {
                metaState = metaState.func_177226_a(property, this.collapseToProperDropState(metaState, property));
            }
            dropMetas.add(metaState);
        }
        this.dropmeta2state = dropMetas.toArray(new XUBlockState[0]);
        for (int k = 0; k < this.dropmeta2state.length; ++k) {
            this.state2dropMeta.put((Object)this.dropmeta2state[k], k);
        }
        for (final IBlockState validState2 : validStates) {
            if (!this.state2dropMeta.containsKey((Object)validState2)) {
                IBlockState metaState = validState2;
                for (final IProperty property : worldProperties) {
                    metaState = metaState.func_177226_a(property, this.collapseToProperDropState(metaState, property));
                }
                for (final IProperty hiddenProperty : hiddenProperties) {
                    metaState = metaState.func_177226_a(hiddenProperty, (Comparable)this.defaultValues.get(hiddenProperty));
                }
                this.state2dropMeta.put((Object)validState2, this.state2dropMeta.get((Object)metaState));
            }
        }
        for (final IBlockState validState2 : validStates) {
            final StringBuilder builder = new StringBuilder();
            boolean flag = false;
            for (final IProperty<? extends Comparable> dropProperty : dropProperties) {
                if (flag) {
                    builder.append(".");
                }
                else {
                    flag = true;
                }
                builder.append(validState2.func_177229_b((IProperty)dropProperty).toString().toLowerCase());
            }
            for (final IMetaProperty<? extends Comparable> metaProperty : hiddenProperties) {
                if (metaProperty.addLocalization()) {
                    if (flag) {
                        builder.append(".");
                    }
                    else {
                        flag = true;
                    }
                    builder.append(validState2.func_177229_b((IProperty)metaProperty).toString().toLowerCase());
                }
            }
            ((XUBlockState)validState2).dropName = builder.toString();
        }
        for (final IBlockState validState2 : validStates) {
            final XUBlockState xuBlockState = (XUBlockState)validState2;
            xuBlockState.metadata = this.state2meta.get((Object)xuBlockState);
            xuBlockState.dropMeta = this.state2dropMeta.get((Object)xuBlockState);
        }
    }
    
    public XUBlockStateCreator(final XUBlock xuBlock) {
        this(xuBlock, (IProperty<?>[])new IProperty[0]);
    }
    
    public XUBlockStateCreator(final XUBlock xuBlock, final IProperty<?>... properties) {
        this(xuBlock, properties, (IProperty<?>[])new IProperty[0]);
    }
    
    public XUBlockStateCreator(final XUBlock xuBlock, final boolean dummy, final IProperty<?>... dropProperties) {
        this(xuBlock, (IProperty<?>[])new IProperty[0], dropProperties);
    }
    
    public XUBlockStateCreator(final XUBlock xuBlock, final IProperty<?>[] properties, final IProperty<?>[] dropProperties) {
        this(xuBlock, (IProperty<? extends Comparable>[])properties, (IProperty<? extends Comparable>[])dropProperties, new IMetaProperty[0], null);
    }
    
    @Nonnull
    public static <T extends IProperty<Boolean>> EnumMap<EnumFacing, T> createDirectionBooleanMap(final String name, final BiFunction<String, EnumFacing, T> function) {
        return new EnumMap<EnumFacing, T>(MapPopulator.func_179400_b((Iterable)Lists.newArrayList((Object[])EnumFacing.values()), (Iterable)Lists.newArrayList((Object[])EnumFacing.values()).stream().map(input -> {
            String dirName = input.func_176610_l().toLowerCase();
            if (name != null) {
                dirName = name + "_" + dirName;
            }
            return (IProperty)function.apply(dirName, input);
        }).collect(Collectors.toList())));
    }
    
    public static IProperty<?>[] joinProperties(final IProperty[] a, final IProperty[] b) {
        if (b == null || b.length == 0) {
            return (IProperty<?>[])a;
        }
        final IProperty[] properties = new IProperty[a.length + b.length];
        System.arraycopy(a, 0, properties, 0, a.length);
        System.arraycopy(b, 0, properties, a.length, b.length);
        return (IProperty<?>[])properties;
    }
    
    public static Builder builder(final XUBlock block) {
        return new Builder(block);
    }
    
    private IBlockState collapseStateToMetaState(@Nonnull final IProperty<? extends Comparable>[] worldProperties, @Nonnull final IProperty<? extends Comparable>[] dropProperties, @Nonnull final IMetaProperty<? extends Comparable>[] hiddenProperties, final IBlockState defaultState, final IBlockState validState) {
        IBlockState significantState = validState;
        for (final IProperty hiddenProperty : hiddenProperties) {
            significantState = significantState.func_177226_a(hiddenProperty, (Comparable)this.defaultValues.get(hiddenProperty));
        }
        for (final IProperty<? extends Comparable> iProperty : worldProperties) {
            significantState = this.collapseToProperMetaState(iProperty, significantState, defaultState);
        }
        for (final IProperty<? extends Comparable> iProperty : dropProperties) {
            significantState = this.collapseToProperMetaState(iProperty, significantState, defaultState);
        }
        return significantState;
    }
    
    protected IBlockState collapseToProperMetaState(final IProperty<? extends Comparable> iProperty, final IBlockState validState, final IBlockState defaultState) {
        return validState;
    }
    
    protected Comparable collapseToProperDropState(final IBlockState metaState, final IProperty property) {
        return this.defaultValues.get(property);
    }
    
    protected Collection<IBlockState> getMyStates(final ImmutableList<IBlockState> validStates) {
        return (Collection<IBlockState>)validStates;
    }
    
    @Nonnull
    @Override
    protected BlockStateContainer.StateImplementation createState(@Nonnull final Block block, @Nonnull final ImmutableMap<IProperty<?>, Comparable<?>> properties) {
        return new XUBlockState(block, properties);
    }
    
    public IBlockState getStateFromMeta(final int meta) {
        if (meta < 0 || meta >= this.meta2state.length) {
            return (IBlockState)this.defaultState;
        }
        return this.meta2state[meta];
    }
    
    public int getMetaFromState(final IBlockState state) {
        final int i = this.state2meta.get((Object)state);
        return (i >= 0) ? i : 0;
    }
    
    public XUBlockState getStateFromDropMeta(final int meta) {
        if (meta < 0 || meta >= this.dropmeta2state.length) {
            return this.defaultState;
        }
        return this.dropmeta2state[meta];
    }
    
    public int getDropMetaFromState(final IBlockState state) {
        final int i = this.state2dropMeta.get((Object)state);
        return (i >= 0) ? i : 0;
    }
    
    public XUBlockState getStateFromItemStack(final ItemStack item) {
        return this.mainBlock.getStateFromItemStack(item);
    }
    
    static {
        ROTATION_HORIZONTAL = PropertyDirection.func_177712_a("facing", (Predicate)EnumFacing.Plane.HORIZONTAL);
        ROTATION_ALL = PropertyDirection.func_177713_a("facing", (Collection)Arrays.asList(EnumFacing.values()));
        ROTATION_HORIZONTAL_INC_DOWN = PropertyDirection.func_177713_a("facing", (Collection)Arrays.asList(EnumFacing.DOWN, EnumFacing.WEST, EnumFacing.EAST, EnumFacing.NORTH, EnumFacing.SOUTH));
        FACING_BOOLEANS = createDirectionBooleanMap((String)null, (name, side) -> PropertyBool.func_177716_a(name));
        property_sorter = Comparator.comparing((Function<? super IProperty, ? extends Comparable>)IProperty::func_177701_a);
    }
    
    public static class Builder
    {
        final List<IProperty<? extends Comparable>> worldProperties;
        final List<IProperty<? extends Comparable>> dropProperties;
        final List<IMetaProperty<? extends Comparable>> metaProperties;
        final HashMap<IProperty, Comparable> defaultValues;
        final XUBlock block;
        
        public Builder(final XUBlock block) {
            this.worldProperties = Lists.newArrayList();
            this.dropProperties = Lists.newArrayList();
            this.metaProperties = Lists.newArrayList();
            this.defaultValues = Maps.newHashMap();
            this.block = block;
        }
        
        public <T extends Comparable<T>> Builder addMetaProperty(final IMetaProperty<T> property) {
            this.metaProperties.add(property);
            this.defaultValues.put((IProperty)property, property.getDefaultValue());
            return this;
        }
        
        public <T extends Comparable<T>> Builder addWorldPropertyWithDefault(final IProperty<T> property, final T value) {
            this.worldProperties.add(property);
            this.defaultValues.put(property, value);
            return this;
        }
        
        public <T extends Comparable<T>> Builder addDropPropertyWithDefault(final IProperty<T> property, final T value) {
            this.dropProperties.add(property);
            this.defaultValues.put(property, value);
            return this;
        }
        
        public Builder addWorldProperties(final IProperty<?>... properties) {
            Collections.addAll((Collection<? super IProperty<?>>)this.worldProperties, properties);
            return this;
        }
        
        public Builder addDropProperties(final IProperty<?>... properties) {
            Collections.addAll((Collection<? super IProperty<?>>)this.dropProperties, properties);
            return this;
        }
        
        public <T extends Comparable<T>> Builder setDefaultValue(final IProperty<T> property, final T value) {
            this.defaultValues.put(property, value);
            return this;
        }
        
        public Builder addWorldProperties(final Collection<IProperty<?>> properties) {
            this.worldProperties.addAll((Collection<? extends IProperty<? extends Comparable>>)properties);
            return this;
        }
        
        public Builder addDropProperties(final Collection<IProperty<?>> properties) {
            this.dropProperties.addAll((Collection<? extends IProperty<? extends Comparable>>)properties);
            return this;
        }
        
        public XUBlockStateCreator build() {
            final IProperty<?>[] worldProperties = this.worldProperties.toArray(new IProperty[0]);
            final IProperty<?>[] dropProperties = this.dropProperties.toArray(new IProperty[0]);
            final IMetaProperty<?>[] hiddenProperties = this.metaProperties.toArray(new IMetaProperty[0]);
            return new XUBlockStateCreator(this.block, (IProperty<? extends Comparable>[])worldProperties, (IProperty<? extends Comparable>[])dropProperties, (IMetaProperty<? extends Comparable>[])hiddenProperties, this.defaultValues.isEmpty() ? null : this.defaultValues);
        }
    }
}
