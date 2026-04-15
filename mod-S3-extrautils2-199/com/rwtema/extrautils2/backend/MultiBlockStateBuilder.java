// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend;

import java.util.Iterator;
import com.google.common.collect.ImmutableList;
import net.minecraft.block.state.BlockStateContainer;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import com.google.common.collect.ImmutableMap;
import net.minecraft.util.MapPopulator;
import net.minecraft.util.math.Cartesian;
import java.util.Comparator;
import java.util.Arrays;
import java.util.Collections;
import java.util.Collection;
import com.google.common.collect.Maps;
import com.google.common.collect.Lists;
import com.rwtema.extrautils2.backend.multiblockstate.XUBlockStateMulti;
import com.rwtema.extrautils2.backend.model.XUBlockState;
import java.util.Map;
import java.util.HashSet;
import gnu.trove.map.hash.TObjectIntHashMap;
import net.minecraft.block.state.IBlockState;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import net.minecraft.block.properties.IProperty;
import java.util.List;

public class MultiBlockStateBuilder<T extends XUBlock>
{
    public final Class<T> clazz;
    private final List<IProperty<? extends Comparable>> worldProperties;
    private final List<IProperty<? extends Comparable>> dropProperties;
    private final List<IProperty<? extends Comparable>> metaProperties;
    private final HashMap<IProperty, Comparable> defaultValues;
    private final Constructor<T> constructor;
    private final Object[] parameters;
    public IBlockState[] meta2states;
    public TObjectIntHashMap<IBlockState> states2meta;
    public HashSet<IBlockState> genericPipeStates;
    public HashMap<Map<IProperty<?>, Comparable<?>>, XUBlockState> propertyStateBlockStatesMap;
    public boolean initialized;
    public XUBlockStateMulti defaultState;
    public T mainBlock;
    
    public MultiBlockStateBuilder(final Class<T> clazz, final Object... parameters) {
        this.worldProperties = Lists.newArrayList();
        this.dropProperties = Lists.newArrayList();
        this.metaProperties = Lists.newArrayList();
        this.defaultValues = Maps.newHashMap();
        this.genericPipeStates = new HashSet<IBlockState>();
        this.initialized = false;
        this.clazz = clazz;
        this.parameters = parameters;
        final Class<?>[] parameClazzes = new Class[parameters.length];
        for (int i = 0; i < parameters.length; ++i) {
            if (parameters[i] == null) {
                parameClazzes[i] = Integer.TYPE;
            }
            else {
                parameClazzes[i] = parameters[i].getClass();
            }
        }
        try {
            this.constructor = clazz.getConstructor(parameClazzes);
        }
        catch (final NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }
    
    public MultiBlockStateBuilder<T> addMetaProperties(final Collection<IProperty<?>> properties) {
        this.metaProperties.addAll((Collection<? extends IProperty<? extends Comparable>>)properties);
        return this;
    }
    
    public <K extends Comparable<K>> MultiBlockStateBuilder<T> addWorldProperties(final Collection<IProperty<K>> properties) {
        this.worldProperties.addAll(properties);
        return this;
    }
    
    public <K extends Comparable<K>> MultiBlockStateBuilder<T> addDropProperties(final Collection<IProperty<K>> properties) {
        this.dropProperties.addAll(properties);
        return this;
    }
    
    public MultiBlockStateBuilder<T> addWorldProperties(final IProperty<?>... properties) {
        Collections.addAll((Collection<? super IProperty<?>>)this.worldProperties, properties);
        return this;
    }
    
    public MultiBlockStateBuilder<T> addDropProperties(final IProperty<?>... properties) {
        Collections.addAll((Collection<? super IProperty<?>>)this.dropProperties, properties);
        return this;
    }
    
    public <K extends Comparable<K>> MultiBlockStateBuilder<T> setDefaultValue(final IProperty<K> property, final K value) {
        this.defaultValues.put(property, value);
        return this;
    }
    
    public List<T> createBlocks(final T firstBlock) {
        final IProperty<?>[] worldProperties = this.worldProperties.toArray(new IProperty[0]);
        final IProperty<?>[] dropProperties = this.dropProperties.toArray(new IProperty[0]);
        final IProperty<?>[] properties = XUBlockStateCreator.joinProperties(worldProperties, dropProperties);
        Arrays.sort(properties, XUBlockStateCreator.property_sorter);
        final IMetaProperty<?>[] metaProperties = this.metaProperties.toArray(new IMetaProperty[0]);
        final List<Collection<? extends Comparable<?>>> allowedValues = Lists.newArrayList();
        for (final IProperty<?> property : properties) {
            allowedValues.add(property.func_177700_c());
        }
        final List<List<Comparable<?>>> propertyStates = Lists.newArrayList(Cartesian.func_179321_a((Iterable)allowedValues));
        if (propertyStates.size() < 16) {
            throw new RuntimeException("No of iblockstates = " + propertyStates.size() + " - Dont be silly");
        }
        final int numBlocks = (int)Math.ceil(propertyStates.size() / 16.0);
        final List<T> blocks = Lists.newArrayListWithCapacity(numBlocks);
        if (firstBlock != null) {
            blocks.add(firstBlock);
        }
        while (blocks.size() < numBlocks) {
            try {
                final Object[] par = new Object[this.parameters.length];
                for (int i = 0; i < par.length; ++i) {
                    if (this.parameters[i] == null) {
                        par[i] = blocks.size();
                    }
                    else {
                        par[i] = this.parameters[i];
                    }
                }
                blocks.add(this.constructor.newInstance(par));
                continue;
            }
            catch (final Exception err) {
                throw new RuntimeException(err);
            }
            break;
        }
        this.mainBlock = blocks.get(0);
        final HashMap<Map<IProperty<?>, Comparable<?>>, T> propertyStateBlockMap = new HashMap<Map<IProperty<?>, Comparable<?>>, T>();
        this.propertyStateBlockStatesMap = new HashMap<Map<IProperty<?>, Comparable<?>>, XUBlockState>();
        for (int i = 0; i < propertyStates.size(); ++i) {
            final List<Comparable<?>> propertState = propertyStates.get(i);
            final ImmutableMap<IProperty<?>, Comparable<?>> map1 = (ImmutableMap<IProperty<?>, Comparable<?>>)ImmutableMap.copyOf(MapPopulator.func_179400_b((Iterable)Arrays.asList(properties), (Iterable)propertState));
            final T t = blocks.get(i / 16);
            propertyStateBlockMap.put((Map<IProperty<?>, Comparable<?>>)map1, t);
        }
        this.meta2states = new IBlockState[propertyStates.size()];
        final HashMap<T, XUBlockStateCreator> map2 = new HashMap<T, XUBlockStateCreator>();
        for (int j = 0; j < blocks.size(); ++j) {
            final T curBlock = blocks.get(j);
            final List<IBlockState> myStates = Lists.newArrayList();
            final XUBlockStateCreator creator = new XUBlockStateCreator(curBlock, worldProperties, dropProperties, metaProperties, this.defaultValues) {
                @Nonnull
                @Override
                protected BlockStateContainer.StateImplementation createState(@Nonnull final Block block, @Nonnull final ImmutableMap<IProperty<?>, Comparable<?>> properties) {
                    if (MultiBlockStateBuilder.this.propertyStateBlockStatesMap.containsKey(properties)) {
                        final XUBlockState xuBlockState = MultiBlockStateBuilder.this.propertyStateBlockStatesMap.get(properties);
                        xuBlockState.clearPropertyTable();
                        if (xuBlockState.func_177230_c() == curBlock) {
                            myStates.add(xuBlockState);
                        }
                        return xuBlockState;
                    }
                    final Map<IProperty<?>, Comparable<?>> cleanProps = new HashMap<IProperty<?>, Comparable<?>>((Map<? extends IProperty<?>, ? extends Comparable<?>>)properties);
                    for (final IMetaProperty metaProperty : metaProperties) {
                        cleanProps.remove(metaProperty);
                    }
                    final T blockIn = propertyStateBlockMap.get(cleanProps);
                    final XUBlockState state = MultiBlockStateBuilder.this.createXUBlockStateMulti(blockIn, properties, MultiBlockStateBuilder.this.mainBlock);
                    if (blockIn == curBlock) {
                        myStates.add(state);
                    }
                    MultiBlockStateBuilder.this.propertyStateBlockStatesMap.put((Map<IProperty<?>, Comparable<?>>)properties, state);
                    return state;
                }
                
                @Nonnull
                public ImmutableList<IBlockState> func_177619_a() {
                    return (ImmutableList<IBlockState>)ImmutableList.copyOf((Collection)myStates);
                }
                
                @Override
                protected Collection<IBlockState> getMyStates(final ImmutableList<IBlockState> validStates) {
                    return myStates;
                }
            };
            creator.mainBlock = this.mainBlock;
            System.arraycopy(creator.meta2state, 0, this.meta2states, j * 16, creator.meta2state.length);
            this.genericPipeStates.addAll((Collection<?>)myStates);
            map2.put(curBlock, creator);
        }
        this.states2meta = (TObjectIntHashMap<IBlockState>)new TObjectIntHashMap();
        for (int j = 0; j < this.meta2states.length; ++j) {
            this.states2meta.put((Object)this.meta2states[j], j);
        }
        for (final XUBlockState curState : this.propertyStateBlockStatesMap.values()) {
            XUBlockState state = curState;
            for (final IMetaProperty property2 : metaProperties) {
                Comparable obj;
                if (this.defaultValues.containsKey(property2)) {
                    obj = this.defaultValues.get(property2);
                }
                else {
                    obj = Collections.min((Collection<? extends Comparable>)property2.func_177700_c());
                }
                state = (XUBlockState)state.func_177226_a((IProperty)property2, obj);
            }
            this.states2meta.putIfAbsent((Object)curState, this.states2meta.get((Object)state));
        }
        this.defaultState = (XUBlockStateMulti)map2.get(this.mainBlock).defaultState;
        this.initialized = true;
        for (final Map.Entry<T, XUBlockStateCreator> entry : map2.entrySet()) {
            entry.getKey().setBlockState(entry.getValue());
        }
        return blocks;
    }
    
    @Nonnull
    protected XUBlockStateMulti createXUBlockStateMulti(final T blockIn, final ImmutableMap<IProperty<?>, Comparable<?>> properties, final T mainBlock) {
        return new XUBlockStateMulti(blockIn, properties, mainBlock);
    }
}
