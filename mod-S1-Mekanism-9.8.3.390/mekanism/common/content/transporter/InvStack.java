// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.transporter;

import net.minecraftforge.items.IItemHandler;
import mekanism.common.Mekanism;
import mekanism.common.util.InventoryUtils;
import java.util.Iterator;
import mekanism.common.util.StackUtils;
import net.minecraft.item.ItemStack;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;

public final class InvStack
{
    private final TileEntity tileEntity;
    private final EnumFacing side;
    private Map<Integer, Integer> itemMap;
    private HashedItem itemType;
    private int itemCount;
    
    public InvStack(final TileEntity inv, final EnumFacing facing) {
        this.itemMap = new HashMap<Integer, Integer>();
        this.tileEntity = inv;
        this.side = facing;
    }
    
    public InvStack(final TileEntity inv, final int slotID, final ItemStack stack, final EnumFacing facing) {
        this(inv, stack, getMap(slotID, stack), facing);
    }
    
    public InvStack(final TileEntity inv, final ItemStack stack, final Map<Integer, Integer> idMap, final EnumFacing facing) {
        this.itemMap = new HashMap<Integer, Integer>();
        this.tileEntity = inv;
        this.side = facing;
        this.itemMap = idMap;
        for (final Map.Entry<Integer, Integer> entry : idMap.entrySet()) {
            this.appendStack(entry.getKey(), StackUtils.size(stack, entry.getValue()));
        }
    }
    
    public ItemStack getStack() {
        if (this.itemType == null || this.itemCount == 0) {
            return ItemStack.field_190927_a;
        }
        return StackUtils.size(this.itemType.getStack(), this.itemCount);
    }
    
    public void appendStack(final int id, final ItemStack stack) {
        if (this.itemType == null) {
            this.itemType = new HashedItem(stack);
        }
        this.itemMap.put(id, stack.func_190916_E());
        this.itemCount += stack.func_190916_E();
    }
    
    public void use(int amount) {
        if (!InventoryUtils.assertItemHandler("InvStack", this.tileEntity, this.side)) {
            return;
        }
        final IItemHandler handler = InventoryUtils.getItemHandler(this.tileEntity, this.side);
        for (final Map.Entry<Integer, Integer> entry : this.itemMap.entrySet()) {
            final int toUse = Math.min(amount, entry.getValue());
            final ItemStack ret = handler.extractItem((int)entry.getKey(), toUse, false);
            final boolean stackable = InventoryUtils.areItemsStackable(this.itemType.getStack(), ret);
            if (!stackable || ret.func_190916_E() != toUse) {
                Mekanism.logger.warn("An inventory's returned content " + (stackable ? "count" : "type") + " does not line up with InvStack's prediction.");
                Mekanism.logger.warn("InvStack item: " + this.itemType.getStack() + ", ret: " + ret);
                Mekanism.logger.warn("Tile: " + this.tileEntity + " " + this.tileEntity.func_174877_v());
            }
            amount -= toUse;
            if (amount == 0) {
                return;
            }
        }
    }
    
    public void use() {
        this.use(this.getStack().func_190916_E());
    }
    
    private static Map<Integer, Integer> getMap(final int slotID, final ItemStack stack) {
        final Map<Integer, Integer> map = new HashMap<Integer, Integer>();
        map.put(slotID, stack.func_190916_E());
        return map;
    }
}
