// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.integration.corporea;

import vazkii.botania.api.corporea.IWrappedInventory;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.List;
import vazkii.botania.api.corporea.CorporeaRequest;
import vazkii.botania.api.corporea.ICorporeaSpark;
import vazkii.botania.api.corporea.InvWithLocation;

public class WrappedIInventory extends WrappedInventoryBase
{
    protected final InvWithLocation inv;
    
    protected WrappedIInventory(final InvWithLocation inv, final ICorporeaSpark spark) {
        super(spark);
        this.inv = inv;
    }
    
    @Override
    public InvWithLocation getWrappedObject() {
        return this.inv;
    }
    
    @Override
    public List<ItemStack> countItems(final CorporeaRequest request) {
        return this.iterateOverSlots(request, false);
    }
    
    @Override
    public List<ItemStack> extractItems(final CorporeaRequest request) {
        return this.iterateOverSlots(request, true);
    }
    
    protected List<ItemStack> iterateOverSlots(final CorporeaRequest request, final boolean doit) {
        final List<ItemStack> stacks = new ArrayList<ItemStack>();
        for (int i = this.inv.handler.getSlots() - 1; i >= 0; --i) {
            final ItemStack stackAt = this.inv.handler.getStackInSlot(i);
            if (this.isMatchingItemStack(request.matcher, request.checkNBT, stackAt)) {
                final int rem = Math.min(stackAt.func_190916_E(), (request.count == -1) ? stackAt.func_190916_E() : request.count);
                request.foundItems += stackAt.func_190916_E();
                if (rem > 0) {
                    stacks.add(this.inv.handler.extractItem(i, rem, !doit));
                    if (doit && this.spark != null) {
                        this.spark.onItemExtracted(stackAt);
                    }
                }
                request.extractedItems += rem;
                if (request.count != -1) {
                    request.count -= rem;
                }
            }
        }
        return stacks;
    }
    
    public static IWrappedInventory wrap(final InvWithLocation inv, final ICorporeaSpark spark) {
        return new WrappedIInventory(inv, spark);
    }
}
