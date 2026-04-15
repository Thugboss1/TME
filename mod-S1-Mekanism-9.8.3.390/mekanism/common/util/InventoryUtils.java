// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.util;

import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.items.CapabilityItemHandler;
import mekanism.common.Mekanism;
import mekanism.common.base.ISideConfiguration;
import mekanism.api.EnumColor;
import mekanism.common.content.transporter.InvStack;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import mekanism.common.content.transporter.TransporterManager;
import org.apache.commons.lang3.tuple.Pair;
import mekanism.common.content.transporter.HashedItem;
import java.util.Map;
import mekanism.common.tile.TileEntityLogisticalSorter;
import net.minecraft.util.EnumFacing;
import mekanism.common.content.transporter.TransitRequest;
import net.minecraft.tileentity.TileEntity;

public final class InventoryUtils
{
    public static final int[] EMPTY;
    
    public static int[] getIntRange(final int start, final int end) {
        final int[] ret = new int[1 + end - start];
        for (int i = start; i <= end; ++i) {
            ret[i - start] = i;
        }
        return ret;
    }
    
    public static TransitRequest.TransitResponse putStackInInventory(final TileEntity tile, final TransitRequest request, final EnumFacing side, final boolean force) {
        if (force && tile instanceof TileEntityLogisticalSorter) {
            return ((TileEntityLogisticalSorter)tile).sendHome(request.getSingleStack());
        }
        for (final Map.Entry<HashedItem, Pair<Integer, Map<Integer, Integer>>> requestEntry : request.getItemMap().entrySet()) {
            final ItemStack origInsert = StackUtils.size(requestEntry.getKey().getStack(), (int)requestEntry.getValue().getLeft());
            ItemStack toInsert = origInsert.func_77946_l();
            if (!isItemHandler(tile, side.func_176734_d())) {
                return TransitRequest.TransitResponse.EMPTY;
            }
            final IItemHandler inventory = getItemHandler(tile, side.func_176734_d());
            for (int i = 0; i < inventory.getSlots(); ++i) {
                if (inventory.isItemValid(i, toInsert)) {
                    toInsert = inventory.insertItem(i, toInsert, false);
                    if (toInsert.func_190926_b()) {
                        return new TransitRequest.TransitResponse(origInsert, (Map<Integer, Integer>)requestEntry.getValue().getRight());
                    }
                }
            }
            if (TransporterManager.didEmit(origInsert, toInsert)) {
                return new TransitRequest.TransitResponse(TransporterManager.getToUse(origInsert, toInsert), (Map<Integer, Integer>)requestEntry.getValue().getRight());
            }
        }
        return TransitRequest.TransitResponse.EMPTY;
    }
    
    public static boolean areItemsStackable(final ItemStack toInsert, final ItemStack inSlot) {
        return toInsert.func_190926_b() || inSlot.func_190926_b() || ItemHandlerHelper.canItemStacksStack(inSlot, toInsert);
    }
    
    public static InvStack takeDefinedItem(final TileEntity tile, final EnumFacing side, final ItemStack type, final int min, final int max) {
        final InvStack ret = new InvStack(tile, side.func_176734_d());
        if (!isItemHandler(tile, side.func_176734_d())) {
            return null;
        }
        final IItemHandler inventory = getItemHandler(tile, side.func_176734_d());
        for (int i = inventory.getSlots() - 1; i >= 0; --i) {
            final ItemStack stack = inventory.extractItem(i, max, true);
            if (!stack.func_190926_b() && StackUtils.equalsWildcardWithNBT(stack, type)) {
                final int current = ret.getStack().func_190916_E();
                if (current + stack.func_190916_E() <= max) {
                    ret.appendStack(i, stack.func_77946_l());
                }
                else {
                    final ItemStack copy = stack.func_77946_l();
                    copy.func_190920_e(max - current);
                    ret.appendStack(i, copy);
                }
                if (!ret.getStack().func_190926_b() && ret.getStack().func_190916_E() == max) {
                    return ret;
                }
            }
        }
        if (!ret.getStack().func_190926_b() && ret.getStack().func_190916_E() >= min) {
            return ret;
        }
        return null;
    }
    
    public static boolean canInsert(final TileEntity tileEntity, final EnumColor color, final ItemStack itemStack, final EnumFacing side, final boolean force) {
        if (force && tileEntity instanceof TileEntityLogisticalSorter) {
            return ((TileEntityLogisticalSorter)tileEntity).canSendHome(itemStack);
        }
        if (!force && tileEntity instanceof ISideConfiguration) {
            final ISideConfiguration config = (ISideConfiguration)tileEntity;
            if (config.getEjector().hasStrictInput()) {
                final EnumFacing tileSide = config.getOrientation();
                final EnumColor configColor = config.getEjector().getInputColor(MekanismUtils.getBaseOrientation(side, tileSide).func_176734_d());
                if (configColor != null && configColor != color) {
                    return false;
                }
            }
        }
        if (!isItemHandler(tileEntity, side.func_176734_d())) {
            return false;
        }
        final IItemHandler inventory = getItemHandler(tileEntity, side.func_176734_d());
        for (int i = 0; i < inventory.getSlots(); ++i) {
            if (inventory.isItemValid(i, itemStack)) {
                final ItemStack rejects = inventory.insertItem(i, itemStack, true);
                if (TransporterManager.didEmit(itemStack, rejects)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static boolean assertItemHandler(final String desc, final TileEntity tileEntity, final EnumFacing side) {
        if (!isItemHandler(tileEntity, side)) {
            Mekanism.logger.warn("'" + desc + "' was wrapped around a non-IItemHandler inventory. This should not happen!", (Throwable)new Exception());
            if (tileEntity == null) {
                Mekanism.logger.warn(" - null tile");
            }
            else {
                Mekanism.logger.warn(" - details: " + tileEntity + " " + tileEntity.func_174877_v());
            }
            return false;
        }
        return true;
    }
    
    public static boolean isItemHandler(final TileEntity tile, final EnumFacing side) {
        return CapabilityUtils.hasCapability((ICapabilityProvider)tile, (Capability<?>)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, side);
    }
    
    public static IItemHandler getItemHandler(final TileEntity tile, final EnumFacing side) {
        return CapabilityUtils.getCapability((ICapabilityProvider)tile, (net.minecraftforge.common.capabilities.Capability<IItemHandler>)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, side);
    }
    
    public static boolean canStack(final ItemStack stack1, final ItemStack stack2) {
        return stack1.func_190926_b() || stack2.func_190926_b() || (stack1.func_77973_b() == stack2.func_77973_b() && (!stack2.func_77981_g() || stack2.func_77952_i() == stack1.func_77952_i()) && ItemStack.func_77970_a(stack2, stack1) && stack1.func_77985_e());
    }
    
    static {
        EMPTY = new int[0];
    }
}
