// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.model;

import java.util.List;
import net.minecraft.block.state.IBlockState;

class KeyedBlockState
{
    private IBlockState state;
    private List<Object> key;
    
    public KeyedBlockState(final IBlockState state, final List<Object> key) {
        this.state = state;
        this.key = key;
    }
    
    public IBlockState getState() {
        return this.state;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        final KeyedBlockState other = (KeyedBlockState)obj;
        return this.key.equals(other.key);
    }
    
    @Override
    public int hashCode() {
        return this.key.hashCode();
    }
}
