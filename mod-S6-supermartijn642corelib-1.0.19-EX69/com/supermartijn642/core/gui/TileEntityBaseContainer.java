// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core.gui;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;

public abstract class TileEntityBaseContainer<T extends TileEntity> extends ObjectBaseContainer<T>
{
    protected final World tileWorld;
    protected final BlockPos tilePos;
    
    public TileEntityBaseContainer(final EntityPlayer player, final World tileWorld, final BlockPos tilePos) {
        super(player);
        this.tileWorld = tileWorld;
        this.tilePos = tilePos;
    }
    
    public TileEntityBaseContainer(final EntityPlayer player, final BlockPos tilePos) {
        this(player, player.field_70170_p, tilePos);
    }
    
    @Override
    public boolean func_75145_c(final EntityPlayer playerIn) {
        return super.func_75145_c(playerIn);
    }
    
    @Override
    protected T getObject() {
        final TileEntity tile = this.tileWorld.func_175625_s(this.tilePos);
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
