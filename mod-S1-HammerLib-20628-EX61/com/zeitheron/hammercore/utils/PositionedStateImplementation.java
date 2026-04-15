// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import com.google.common.collect.ImmutableTable;
import net.minecraft.block.properties.IProperty;
import com.google.common.collect.ImmutableMap;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import java.lang.ref.WeakReference;
import net.minecraft.block.state.BlockStateContainer;

public class PositionedStateImplementation extends BlockStateContainer.StateImplementation
{
    public WeakReference<IBlockAccess> world;
    public BlockPos pos;
    
    public static PositionedStateImplementation convert(final BlockStateContainer.StateImplementation si) {
        return new PositionedStateImplementation(si.func_177230_c(), (ImmutableMap<IProperty<?>, Comparable<?>>)si.func_177228_b(), (ImmutableTable<IProperty<?>, Comparable<?>, IBlockState>)si.getPropertyValueTable());
    }
    
    public PositionedStateImplementation withPos(final BlockPos pos, final IBlockAccess world) {
        this.pos = pos.func_185334_h();
        this.world = new WeakReference<IBlockAccess>(world);
        return this;
    }
    
    public IBlockAccess getWorld() {
        return (this.world != null) ? this.world.get() : null;
    }
    
    public BlockPos getPos() {
        return this.pos;
    }
    
    public PositionedStateImplementation(final Block blockIn, final ImmutableMap<IProperty<?>, Comparable<?>> propertiesIn) {
        super(blockIn, (ImmutableMap)propertiesIn);
        this.world = new WeakReference<IBlockAccess>(null);
    }
    
    public PositionedStateImplementation(final Block blockIn, final ImmutableMap<IProperty<?>, Comparable<?>> propertiesIn, final ImmutableTable<IProperty<?>, Comparable<?>, IBlockState> propertyValueTable) {
        super(blockIn, (ImmutableMap)propertiesIn, (ImmutableTable)propertyValueTable);
        this.world = new WeakReference<IBlockAccess>(null);
    }
}
