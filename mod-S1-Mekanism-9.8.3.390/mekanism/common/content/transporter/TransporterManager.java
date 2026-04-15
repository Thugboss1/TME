// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.transporter;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.NonNullList;
import java.util.HashMap;
import java.util.Iterator;
import org.apache.commons.lang3.tuple.Pair;
import mekanism.common.Mekanism;
import mekanism.common.util.MekanismUtils;
import mekanism.common.base.ISideConfiguration;
import net.minecraft.util.EnumFacing;
import mekanism.api.EnumColor;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.StackUtils;
import mekanism.common.util.InventoryUtils;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import java.util.HashSet;
import java.util.Set;
import mekanism.api.Coord4D;
import java.util.Map;

public class TransporterManager
{
    private static Map<Coord4D, Set<TransporterStack>> flowingStacks;
    
    public static void reset() {
        TransporterManager.flowingStacks.clear();
    }
    
    public static void add(final TransporterStack stack) {
        TransporterManager.flowingStacks.computeIfAbsent(stack.getDest(), k -> new HashSet()).add(stack);
    }
    
    public static void remove(final TransporterStack stack) {
        if (stack.hasPath() && stack.getPathType() != TransporterStack.Path.NONE) {
            TransporterManager.flowingStacks.get(stack.getDest()).remove(stack);
        }
    }
    
    private static int simulateInsert(final IItemHandler handler, final InventoryInfo inventoryInfo, final ItemStack stack, int count) {
        final int originalCount = stack.func_190916_E();
        if (count != originalCount) {
            stack.func_190920_e(count);
        }
        for (int i = 0; i < handler.getSlots() && !stack.func_190926_b(); ++i) {
            final int max = handler.getSlotLimit(i);
            if (max != 0) {
                if (handler.isItemValid(i, stack)) {
                    final int destCount = inventoryInfo.stackSizes.get(i);
                    if (destCount <= 0 || InventoryUtils.areItemsStackable((ItemStack)inventoryInfo.inventory.get(i), stack)) {
                        if (destCount != 0 || !ItemStack.func_77989_b(handler.insertItem(i, stack, true), stack)) {
                            final int mergedCount = count + destCount;
                            if (mergedCount <= max) {
                                inventoryInfo.stackSizes.set(i, mergedCount);
                                if (count != originalCount) {
                                    stack.func_190920_e(originalCount);
                                }
                                return 0;
                            }
                            inventoryInfo.stackSizes.set(i, max);
                            count = mergedCount - max;
                            stack.func_190920_e(count);
                        }
                    }
                }
            }
        }
        if (count != originalCount) {
            stack.func_190920_e(originalCount);
        }
        return count;
    }
    
    public static boolean didEmit(final ItemStack stack, final ItemStack returned) {
        return returned.func_190926_b() || returned.func_190916_E() < stack.func_190916_E();
    }
    
    public static ItemStack getToUse(final ItemStack stack, final ItemStack returned) {
        return returned.func_190926_b() ? stack : StackUtils.size(stack, stack.func_190916_E() - returned.func_190916_E());
    }
    
    public static TransitRequest.TransitResponse getPredictedInsert(final TileEntity tileEntity, final EnumColor color, final TransitRequest request, final EnumFacing side) {
        if (tileEntity instanceof ISideConfiguration) {
            final ISideConfiguration config = (ISideConfiguration)tileEntity;
            if (config.getEjector().hasStrictInput()) {
                final EnumFacing tileSide = config.getOrientation();
                final EnumColor configColor = config.getEjector().getInputColor(MekanismUtils.getBaseOrientation(side, tileSide).func_176734_d());
                if (configColor != null && configColor != color) {
                    return TransitRequest.TransitResponse.EMPTY;
                }
            }
        }
        final IItemHandler handler = InventoryUtils.getItemHandler(tileEntity, side.func_176734_d());
        if (handler == null) {
            Mekanism.logger.error("Failed to predict insert; not an IItemHandler: {}", (Object)tileEntity);
            return TransitRequest.TransitResponse.EMPTY;
        }
        final InventoryInfo inventoryInfo = new InventoryInfo(handler);
        final Set<TransporterStack> transporterStacks = TransporterManager.flowingStacks.get(Coord4D.get(tileEntity));
        if (transporterStacks != null) {
            for (final TransporterStack stack : transporterStacks) {
                if (stack != null && stack.getPathType() != TransporterStack.Path.NONE && simulateInsert(handler, inventoryInfo, stack.itemStack, stack.itemStack.func_190916_E()) > 0) {
                    return TransitRequest.TransitResponse.EMPTY;
                }
            }
        }
        for (final Map.Entry<HashedItem, Pair<Integer, Map<Integer, Integer>>> requestEntry : request.getItemMap().entrySet()) {
            final ItemStack stack2 = requestEntry.getKey().getStack();
            final int numToSend = (int)requestEntry.getValue().getLeft();
            final int numLeftOver = simulateInsert(handler, inventoryInfo, stack2, numToSend);
            if (numLeftOver == numToSend) {
                continue;
            }
            return new TransitRequest.TransitResponse(StackUtils.size(stack2, numToSend - numLeftOver), (Map<Integer, Integer>)requestEntry.getValue().getRight());
        }
        return TransitRequest.TransitResponse.EMPTY;
    }
    
    static {
        TransporterManager.flowingStacks = new HashMap<Coord4D, Set<TransporterStack>>();
    }
    
    private static class InventoryInfo
    {
        public NonNullList<ItemStack> inventory;
        public List<Integer> stackSizes;
        
        public InventoryInfo(final IItemHandler handler) {
            this.stackSizes = new ArrayList<Integer>();
            this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(handler.getSlots(), (Object)ItemStack.field_190927_a);
            for (int i = 0; i < handler.getSlots(); ++i) {
                final ItemStack stack = handler.getStackInSlot(i);
                this.inventory.set(i, (Object)stack);
                this.stackSizes.add(stack.func_190916_E());
            }
        }
    }
}
