// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.integration.corporea;

import java.util.List;
import java.util.ArrayList;
import java.util.Collection;
import vazkii.botania.api.corporea.CorporeaHelper;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.corporea.ICorporeaSpark;
import vazkii.botania.api.corporea.IWrappedInventory;

public abstract class WrappedInventoryBase implements IWrappedInventory
{
    protected final ICorporeaSpark spark;
    
    public WrappedInventoryBase(final ICorporeaSpark spark) {
        this.spark = spark;
    }
    
    @Override
    public ICorporeaSpark getSpark() {
        return this.spark;
    }
    
    protected boolean isMatchingItemStack(final Object matcher, final boolean checkNBT, final ItemStack stackAt) {
        return (matcher instanceof ItemStack) ? CorporeaHelper.stacksMatch((ItemStack)matcher, stackAt, checkNBT) : (matcher instanceof String && CorporeaHelper.stacksMatch(stackAt, (String)matcher));
    }
    
    protected Collection<? extends ItemStack> breakDownBigStack(final ItemStack stack) {
        final List<ItemStack> stacks = new ArrayList<ItemStack>();
        final int additionalStacks = stack.func_190916_E() / stack.func_77976_d();
        final int lastStackSize = stack.func_190916_E() % stack.func_77976_d();
        if (additionalStacks > 0) {
            final ItemStack fullStack = stack.func_77946_l();
            fullStack.func_190920_e(stack.func_77976_d());
            for (int i = 0; i < additionalStacks; ++i) {
                stacks.add(fullStack.func_77946_l());
            }
        }
        final ItemStack lastStack = stack.func_77946_l();
        lastStack.func_190920_e(lastStackSize);
        stacks.add(lastStack);
        return stacks;
    }
}
