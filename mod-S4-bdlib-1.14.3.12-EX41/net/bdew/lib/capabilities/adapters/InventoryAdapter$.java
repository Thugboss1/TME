// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.capabilities.adapters;

import scala.None$;
import net.minecraftforge.items.wrapper.InvWrapper;
import scala.Some;
import net.minecraftforge.items.wrapper.SidedInvWrapper;
import net.minecraft.inventory.ISidedInventory;
import scala.Option;
import net.minecraft.inventory.IInventory;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.items.IItemHandler;
import net.bdew.lib.capabilities.CapAdapter;

public final class InventoryAdapter$ extends CapAdapter<IItemHandler>
{
    public static final InventoryAdapter$ MODULE$;
    
    static {
        new InventoryAdapter$();
    }
    
    @Override
    public boolean canWrap(final TileEntity tile, final EnumFacing side) {
        return tile instanceof IInventory;
    }
    
    @Override
    public Option<IItemHandler> wrap(final TileEntity tile, final EnumFacing side) {
        return (Option<IItemHandler>)((tile instanceof ISidedInventory) ? new Some((Object)new SidedInvWrapper((ISidedInventory)tile, side)) : ((tile instanceof IInventory) ? new Some((Object)new InvWrapper((IInventory)tile)) : None$.MODULE$));
    }
    
    private InventoryAdapter$() {
        MODULE$ = this;
    }
}
