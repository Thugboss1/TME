// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui.misc;

import javax.annotation.Nullable;
import net.minecraft.inventory.Container;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;

public abstract class BlockGuiSupplier
{
    public final Object mod;
    public final int id;
    
    public BlockGuiSupplier(final Object _mod, final int _id) {
        this.mod = _mod;
        this.id = _id;
    }
    
    public void open(final EntityPlayer player, final BlockPos pos) {
        player.openGui(this.mod, this.id, player.field_70170_p, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }
    
    @Nullable
    public abstract Container getContainer(final EntityPlayer p0, final TileEntity p1);
    
    public abstract Object getGui(final Container p0);
}
