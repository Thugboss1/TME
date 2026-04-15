// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.block;

import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import io.github.phantamanta44.libnine.LibNine;
import io.github.phantamanta44.libnine.item.L9ItemBlockStated;
import io.github.phantamanta44.libnine.item.L9ItemBlock;
import java.util.Iterator;
import gnu.trove.map.hash.TObjectIntHashMap;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraft.block.Block;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraftforge.common.property.IUnlistedProperty;
import io.github.phantamanta44.libnine.util.collection.Accrue;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import gnu.trove.map.TObjectIntMap;
import io.github.phantamanta44.libnine.block.state.VirtualState;
import net.minecraft.block.properties.IProperty;
import java.util.List;

public class L9BlockStated extends L9Block
{
    private List<IProperty<?>> props;
    private List<VirtualState> states;
    private TObjectIntMap<IBlockState> statesInv;
    private List<PropApplicator<?>> volatilePropDefaults;
    
    public L9BlockStated(final String name, final Material material) {
        super(name, material);
        this.func_180632_j(this.initDefaultState(this.func_176194_O().func_177621_b()));
    }
    
    protected void accrueProperties(final Accrue<IProperty<?>> props) {
    }
    
    protected void accrueVolatileProperties(final Accrue<IProperty<?>> props) {
    }
    
    protected void accrueExtendedProperties(final Accrue<IUnlistedProperty<?>> props) {
    }
    
    protected BlockStateContainer func_180661_e() {
        final List<IProperty<?>> propsPersistent = new ArrayList<IProperty<?>>();
        final List<IProperty<?>> propsVolatile = new ArrayList<IProperty<?>>();
        final List<IUnlistedProperty<?>> propsExt = new ArrayList<IUnlistedProperty<?>>();
        this.accrueProperties(new Accrue<IProperty<?>>(propsPersistent));
        this.accrueVolatileProperties(new Accrue<IProperty<?>>(propsVolatile));
        this.accrueExtendedProperties(new Accrue<IUnlistedProperty<?>>(propsExt));
        this.states = Collections.unmodifiableList((List<? extends VirtualState>)VirtualState.cartesian(propsPersistent));
        (this.props = new ArrayList<IProperty<?>>(propsPersistent)).addAll(propsVolatile);
        this.props = Collections.unmodifiableList((List<? extends IProperty<?>>)this.props);
        final BlockStateContainer container = (BlockStateContainer)(propsExt.isEmpty() ? new BlockStateContainer((Block)this, (IProperty[])this.props.toArray(new IProperty[0])) : new ExtendedBlockState((Block)this, (IProperty[])this.props.toArray(new IProperty[0]), (IUnlistedProperty[])propsExt.toArray(new IUnlistedProperty[0])));
        this.statesInv = (TObjectIntMap<IBlockState>)new TObjectIntHashMap();
        for (int i = 0; i < this.states.size(); ++i) {
            this.statesInv.put((Object)this.states.get(i).synthesize(container), i);
        }
        this.volatilePropDefaults = new ArrayList<PropApplicator<?>>();
        final IBlockState baseState = container.func_177621_b();
        for (final IProperty<?> prop : propsVolatile) {
            this.volatilePropDefaults.add(new PropApplicator<Object>((net.minecraft.block.properties.IProperty<Object>)prop, baseState));
        }
        return container;
    }
    
    protected IBlockState initDefaultState(final IBlockState state) {
        return state;
    }
    
    @Override
    protected L9ItemBlock initItemBlock() {
        return new L9ItemBlockStated(this);
    }
    
    @Override
    protected void initModel() {
        for (int i = 0; i < this.states.size(); ++i) {
            LibNine.PROXY.getRegistrar().queueItemBlockModelReg(this, i, this.getItemBlock().getModelName(this.states.get(i)));
        }
    }
    
    public List<IProperty<?>> getProperties() {
        return this.props;
    }
    
    public List<VirtualState> getStates() {
        return this.states;
    }
    
    @Override
    public L9ItemBlockStated getItemBlock() {
        return (L9ItemBlockStated)super.getItemBlock();
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        for (int i = 0; i < this.states.size(); ++i) {
            items.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public int func_176201_c(IBlockState state) {
        for (final PropApplicator<?> applicator : this.volatilePropDefaults) {
            state = applicator.apply(state);
        }
        return this.statesInv.get((Object)state);
    }
    
    public IBlockState func_176203_a(final int meta) {
        return (meta >= 0 && meta < this.states.size()) ? this.states.get(meta).synthesize(this.func_176194_O()) : this.func_176223_P();
    }
    
    private static class PropApplicator<T extends Comparable<T>>
    {
        private final IProperty<T> property;
        private final T value;
        
        PropApplicator(final IProperty<T> property, final IBlockState sourceState) {
            this.property = property;
            this.value = (T)sourceState.func_177229_b((IProperty)property);
        }
        
        IBlockState apply(final IBlockState state) {
            return state.func_177226_a((IProperty)this.property, (Comparable)this.value);
        }
    }
}
