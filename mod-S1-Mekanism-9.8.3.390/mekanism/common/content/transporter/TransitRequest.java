// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.transporter;

import java.util.Iterator;
import net.minecraftforge.items.IItemHandler;
import mekanism.common.util.StackUtils;
import mekanism.common.util.InventoryUtils;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import java.util.HashMap;
import org.apache.commons.lang3.tuple.Pair;
import java.util.Map;

public class TransitRequest
{
    private Map<HashedItem, Pair<Integer, Map<Integer, Integer>>> itemMap;
    
    public TransitRequest() {
        this.itemMap = new HashMap<HashedItem, Pair<Integer, Map<Integer, Integer>>>();
    }
    
    public static TransitRequest getFromTransport(final TransporterStack stack) {
        return getFromStack(stack.itemStack);
    }
    
    public static TransitRequest getFromStack(final ItemStack stack) {
        final TransitRequest ret = new TransitRequest();
        ret.addItem(stack, -1);
        return ret;
    }
    
    public static TransitRequest buildInventoryMap(final TileEntity tile, final EnumFacing side, final int amount) {
        return buildInventoryMap(tile, side, amount, new Finder.FirstFinder());
    }
    
    public static TransitRequest buildInventoryMap(final TileEntity tile, final EnumFacing side, final int amount, final Finder finder) {
        final TransitRequest ret = new TransitRequest();
        final Map<HashedItem, Integer> itemCountMap = new HashMap<HashedItem, Integer>();
        if (!InventoryUtils.assertItemHandler("TransitRequest", tile, side.func_176734_d())) {
            return ret;
        }
        final IItemHandler inventory = InventoryUtils.getItemHandler(tile, side.func_176734_d());
        for (int i = inventory.getSlots() - 1; i >= 0; --i) {
            final ItemStack stack = inventory.extractItem(i, amount, true);
            if (!stack.func_190926_b() && finder.modifies(stack)) {
                final HashedItem hashed = new HashedItem(stack);
                final int currentCount = itemCountMap.getOrDefault(hashed, -1);
                final int toUse = (currentCount != -1) ? Math.min(stack.func_190916_E(), amount - currentCount) : stack.func_190916_E();
                if (toUse != 0) {
                    ret.addItem(StackUtils.size(stack, toUse), i);
                    if (currentCount != -1) {
                        itemCountMap.put(hashed, currentCount + toUse);
                    }
                    else {
                        itemCountMap.put(hashed, toUse);
                    }
                }
            }
        }
        return ret;
    }
    
    public Map<HashedItem, Pair<Integer, Map<Integer, Integer>>> getItemMap() {
        return this.itemMap;
    }
    
    public boolean isEmpty() {
        return this.itemMap.isEmpty();
    }
    
    public void addItem(final ItemStack stack, final int slot) {
        final HashedItem hashed = new HashedItem(stack);
        if (!this.itemMap.containsKey(hashed)) {
            final Map<Integer, Integer> slotMap = new HashMap<Integer, Integer>();
            slotMap.put(slot, stack.func_190916_E());
            this.itemMap.put(hashed, (Pair<Integer, Map<Integer, Integer>>)Pair.of((Object)stack.func_190916_E(), (Object)slotMap));
        }
        else {
            final Pair<Integer, Map<Integer, Integer>> itemInfo = this.itemMap.get(hashed);
            final int count = (int)itemInfo.getLeft() + stack.func_190916_E();
            final Map<Integer, Integer> slotMap2 = (Map<Integer, Integer>)itemInfo.getRight();
            slotMap2.put(slot, stack.func_190916_E());
            this.itemMap.put(hashed, (Pair<Integer, Map<Integer, Integer>>)Pair.of((Object)count, (Object)slotMap2));
        }
    }
    
    public ItemStack getSingleStack() {
        return this.itemMap.keySet().iterator().next().getStack();
    }
    
    public boolean hasType(final ItemStack stack) {
        return this.itemMap.keySet().stream().anyMatch(item -> InventoryUtils.areItemsStackable(stack, item.getStack()));
    }
    
    public static class TransitResponse
    {
        public static final TransitResponse EMPTY;
        private Map<Integer, Integer> idMap;
        private ItemStack toSend;
        
        private TransitResponse() {
            this.idMap = new HashMap<Integer, Integer>();
            this.toSend = ItemStack.field_190927_a;
        }
        
        public TransitResponse(final ItemStack i, final Map<Integer, Integer> slots) {
            this.idMap = new HashMap<Integer, Integer>();
            this.toSend = ItemStack.field_190927_a;
            this.toSend = i;
            int amount = this.getSendingAmount();
            for (final Map.Entry<Integer, Integer> entry : slots.entrySet()) {
                final int toUse = Math.min(amount, entry.getValue());
                this.idMap.put(entry.getKey(), toUse);
                amount -= toUse;
                if (amount == 0) {
                    break;
                }
            }
        }
        
        public ItemStack getStack() {
            return this.toSend;
        }
        
        public int getSendingAmount() {
            return this.toSend.func_190916_E();
        }
        
        public boolean isEmpty() {
            return this == TransitResponse.EMPTY || this.idMap.isEmpty() || (this.toSend != null && this.toSend.func_190926_b());
        }
        
        public ItemStack getRejected(final ItemStack orig) {
            return StackUtils.size(orig, orig.func_190916_E() - this.getSendingAmount());
        }
        
        public InvStack getInvStack(final TileEntity tile, final EnumFacing side) {
            return new InvStack(tile, this.toSend, this.idMap, side);
        }
        
        static {
            EMPTY = new TransitResponse();
        }
    }
}
