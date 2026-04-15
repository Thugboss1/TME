// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api;

import net.minecraft.world.World;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.tileentity.TileEntity;

public interface ITileBlock<T extends TileEntity> extends ITileEntityProvider
{
    Class<T> getTileClass();
    
    default TileEntity func_149915_a(final World worldIn, final int meta) {
        return this.newTile();
    }
    
    default T newTile() {
        try {
            return this.getTileClass().getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
        }
        catch (final Throwable err) {
            err.printStackTrace();
            return null;
        }
    }
}
