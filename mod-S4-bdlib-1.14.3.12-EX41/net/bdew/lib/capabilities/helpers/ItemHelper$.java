// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.capabilities.helpers;

import scala.runtime.NonLocalReturnControl;
import scala.Predef$;
import scala.runtime.RichInt$;
import scala.runtime.IntRef;
import scala.Function1;
import scala.Some;
import scala.None$;
import net.minecraftforge.items.IItemHandler;
import scala.Option;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.bdew.lib.capabilities.CapAdapters$;
import net.minecraftforge.common.capabilities.Capability;
import net.bdew.lib.capabilities.Capabilities$;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class ItemHelper$
{
    public static final ItemHelper$ MODULE$;
    
    static {
        new ItemHelper$();
    }
    
    public boolean hasItemHandler(final World world, final BlockPos pos, final EnumFacing side) {
        final TileEntity tile = world.func_175625_s(pos);
        return tile != null && (tile.hasCapability((Capability)Capabilities$.MODULE$.CAP_ITEM_HANDLER(), side) || CapAdapters$.MODULE$.get(Capabilities$.MODULE$.CAP_ITEM_HANDLER()).canWrap(tile, side));
    }
    
    public boolean hasItemHandler(final ItemStack stack) {
        return !stack.func_190926_b() && (stack.hasCapability((Capability)Capabilities$.MODULE$.CAP_ITEM_HANDLER(), (EnumFacing)null) || CapAdapters$.MODULE$.get(Capabilities$.MODULE$.CAP_ITEM_HANDLER()).canWrap(stack));
    }
    
    public Option<IItemHandler> getItemHandler(final World world, final BlockPos pos, final EnumFacing side) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile == null) {
            return (Option<IItemHandler>)None$.MODULE$;
        }
        if (tile.hasCapability((Capability)Capabilities$.MODULE$.CAP_ITEM_HANDLER(), side)) {
            final IItemHandler cap = (IItemHandler)tile.getCapability((Capability)Capabilities$.MODULE$.CAP_ITEM_HANDLER(), side);
            if (cap != null) {
                return (Option<IItemHandler>)new Some((Object)cap);
            }
        }
        return CapAdapters$.MODULE$.get(Capabilities$.MODULE$.CAP_ITEM_HANDLER()).wrap(tile, side);
    }
    
    public Option<IItemHandler> getItemHandler(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return (Option<IItemHandler>)None$.MODULE$;
        }
        if (stack.hasCapability((Capability)Capabilities$.MODULE$.CAP_ITEM_HANDLER(), (EnumFacing)null)) {
            final IItemHandler cap = (IItemHandler)stack.getCapability((Capability)Capabilities$.MODULE$.CAP_ITEM_HANDLER(), (EnumFacing)null);
            if (cap != null) {
                return (Option<IItemHandler>)new Some((Object)cap);
            }
        }
        return CapAdapters$.MODULE$.get(Capabilities$.MODULE$.CAP_ITEM_HANDLER()).wrap(stack);
    }
    
    public void pushItems(final IItemHandler from, final IItemHandler to, final int maxItems, final Function1<ItemStack, Object> filter) {
        final Object o = new Object();
        try {
            final IntRef itemsPushed = IntRef.create(0);
            RichInt$.MODULE$.until$extension0(Predef$.MODULE$.intWrapper(0), from.getSlots()).withFilter((Function1)new ItemHelper$$anonfun$pushItems.ItemHelper$$anonfun$pushItems$1(from, (Function1)filter)).foreach((Function1)new ItemHelper$$anonfun$pushItems.ItemHelper$$anonfun$pushItems$2(from, to, maxItems, itemsPushed, o));
        }
        catch (final NonLocalReturnControl nonLocalReturnControl) {
            if (nonLocalReturnControl.key() != o) {
                throw nonLocalReturnControl;
            }
            nonLocalReturnControl.value$mcV$sp();
        }
    }
    
    public int pushItems$default$3() {
        return Integer.MAX_VALUE;
    }
    
    public Function1<ItemStack, Object> pushItems$default$4() {
        return (Function1<ItemStack, Object>)new ItemHelper$$anonfun$pushItems$default$4.ItemHelper$$anonfun$pushItems$default$4$1();
    }
    
    private ItemHelper$() {
        MODULE$ = this;
    }
}
