// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core.gui;

import com.supermartijn642.core.ClientUtils;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;

public abstract class TileEntityBaseScreen<T extends TileEntity> extends ObjectBaseScreen<T>
{
    protected final BlockPos tilePos;
    
    protected TileEntityBaseScreen(final ITextComponent title, final BlockPos tilePos) {
        super(title);
        this.tilePos = tilePos;
    }
    
    protected TileEntityBaseScreen(final ITextComponent title) {
        this(title, null);
    }
    
    @Override
    protected T getObject() {
        return this.getTileEntity();
    }
    
    protected T getTileEntity() {
        final TileEntity tile = ClientUtils.getWorld().func_175625_s(this.tilePos);
        if (tile == null) {
            return null;
        }
        try {
            return (T)tile;
        }
        catch (final ClassCastException ex) {
            return null;
        }
    }
}
