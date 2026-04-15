// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend;

import java.util.Collections;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.google.common.base.Optional;
import java.util.Collection;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.properties.IProperty;

public interface IMetaProperty<T extends Comparable<T>> extends IProperty<T>
{
    T calculateValue(final IBlockAccess p0, final BlockPos p1, final IBlockState p2);
    
    default boolean isVisible() {
        return false;
    }
    
    T getDefaultValue();
    
    default boolean addLocalization() {
        return false;
    }
    
    public abstract static class Wrap<T extends Comparable<T>> implements IMetaProperty<T>
    {
        final IProperty<T> base;
        final T defaultValue;
        
        public Wrap(final IProperty<T> base, final T defaultValue) {
            this.base = base;
            this.defaultValue = defaultValue;
        }
        
        @Nonnull
        public String func_177701_a() {
            return this.base.func_177701_a();
        }
        
        @Nonnull
        public Collection<T> func_177700_c() {
            return this.base.func_177700_c();
        }
        
        @Nonnull
        public Class<T> func_177699_b() {
            return this.base.func_177699_b();
        }
        
        @Nonnull
        @SideOnly(Side.CLIENT)
        public Optional<T> func_185929_b(@Nonnull final String value) {
            return (Optional<T>)this.base.func_185929_b(value);
        }
        
        @Nonnull
        public String func_177702_a(@Nonnull final T value) {
            return this.base.func_177702_a((Comparable)value);
        }
        
        @Override
        public T getDefaultValue() {
            return this.defaultValue;
        }
    }
    
    public abstract static class WrapTile<T extends Comparable<T>, K extends TileEntity> extends Wrap<T>
    {
        private final Class<K> clazz;
        
        public WrapTile(final Class<K> clazz, final IProperty<T> base) {
            this(clazz, (net.minecraft.block.properties.IProperty<Comparable>)base, Collections.min((Collection<? extends Comparable>)base.func_177700_c()));
        }
        
        public WrapTile(final Class<K> clazz, final IProperty<T> base, final T defaultVal) {
            super(base, defaultVal);
            this.clazz = clazz;
        }
        
        @Override
        public T calculateValue(final IBlockAccess worldIn, final BlockPos pos, final IBlockState originalState) {
            final TileEntity tile = worldIn.func_175625_s(pos);
            if (tile != null && this.clazz.isAssignableFrom(tile.getClass())) {
                return this.getValue(tile);
            }
            return (T)this.defaultValue;
        }
        
        public abstract T getValue(final K p0);
    }
}
