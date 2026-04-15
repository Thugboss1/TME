// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.routing;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import WayofTime.bloodmagic.util.Utils;
import java.util.Iterator;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import java.util.List;

public class TestItemFilter implements IItemFilter
{
    protected List<ItemStack> requestList;
    protected TileEntity accessedTile;
    protected IItemHandler itemHandler;
    
    @Override
    public void initializeFilter(final List<ItemStack> filteredList, final TileEntity tile, final IItemHandler itemHandler, final boolean isFilterOutput) {
        this.accessedTile = tile;
        this.itemHandler = itemHandler;
        if (isFilterOutput) {
            this.requestList = filteredList;
            for (int slot = 0; slot < itemHandler.getSlots(); ++slot) {
                final ItemStack checkedStack = itemHandler.getStackInSlot(slot);
                if (!checkedStack.func_190926_b()) {
                    final int stackSize = checkedStack.func_190916_E();
                    for (final ItemStack filterStack : this.requestList) {
                        if (filterStack.func_190916_E() == 0) {
                            continue;
                        }
                        if (!this.doStacksMatch(filterStack, checkedStack)) {
                            continue;
                        }
                        filterStack.func_190920_e(Math.max(filterStack.func_190916_E() - stackSize, 0));
                    }
                }
            }
        }
        else {
            this.requestList = filteredList;
            for (final ItemStack filterStack2 : this.requestList) {
                filterStack2.func_190920_e(filterStack2.func_190916_E() * -1);
            }
            for (int slot = 0; slot < itemHandler.getSlots(); ++slot) {
                final ItemStack checkedStack = itemHandler.getStackInSlot(slot);
                if (!checkedStack.func_190926_b()) {
                    final int stackSize = checkedStack.func_190916_E();
                    for (final ItemStack filterStack : filteredList) {
                        if (this.doStacksMatch(filterStack, checkedStack)) {
                            filterStack.func_190917_f(stackSize);
                        }
                    }
                }
            }
        }
        this.requestList.removeIf(ItemStack::func_190926_b);
    }
    
    @Override
    public ItemStack transferStackThroughOutputFilter(final ItemStack inputStack) {
        int allowedAmount = 0;
        for (final ItemStack filterStack : this.requestList) {
            if (this.doStacksMatch(filterStack, inputStack)) {
                allowedAmount = Math.min(filterStack.func_190916_E(), inputStack.func_190916_E());
                break;
            }
        }
        if (allowedAmount <= 0) {
            return inputStack;
        }
        ItemStack testStack = inputStack.func_77946_l();
        testStack.func_190920_e(allowedAmount);
        final ItemStack remainderStack = Utils.insertStackIntoTile(testStack, this.itemHandler);
        final int changeAmount = allowedAmount - (remainderStack.func_190926_b() ? 0 : remainderStack.func_190916_E());
        testStack = inputStack.func_77946_l();
        testStack.func_190918_g(changeAmount);
        final Iterator<ItemStack> itr = this.requestList.iterator();
        while (itr.hasNext()) {
            final ItemStack filterStack2 = itr.next();
            if (this.doStacksMatch(filterStack2, inputStack)) {
                filterStack2.func_190918_g(changeAmount);
                if (!filterStack2.func_190926_b()) {
                    continue;
                }
                itr.remove();
            }
        }
        final World world = this.accessedTile.func_145831_w();
        final BlockPos pos = this.accessedTile.func_174877_v();
        world.func_184138_a(pos, world.func_180495_p(pos), world.func_180495_p(pos), 3);
        return testStack;
    }
    
    @Override
    public int transferThroughInputFilter(final IItemFilter outputFilter, final int maxTransfer) {
        for (int slot = 0; slot < this.itemHandler.getSlots(); ++slot) {
            final ItemStack inputStack = this.itemHandler.getStackInSlot(slot);
            if (!inputStack.func_190926_b()) {
                if (!this.itemHandler.extractItem(slot, inputStack.func_190916_E(), true).func_190926_b()) {
                    int allowedAmount = 0;
                    for (final ItemStack filterStack : this.requestList) {
                        if (this.doStacksMatch(filterStack, inputStack)) {
                            allowedAmount = Math.min(maxTransfer, Math.min(filterStack.func_190916_E(), this.itemHandler.extractItem(slot, inputStack.func_190916_E(), true).func_190916_E()));
                            break;
                        }
                    }
                    if (allowedAmount > 0) {
                        final ItemStack testStack = inputStack.func_77946_l();
                        testStack.func_190920_e(allowedAmount);
                        final ItemStack remainderStack = outputFilter.transferStackThroughOutputFilter(testStack);
                        final int changeAmount = allowedAmount - (remainderStack.func_190926_b() ? 0 : remainderStack.func_190916_E());
                        if (remainderStack.func_190926_b() || remainderStack.func_190916_E() != allowedAmount) {
                            this.itemHandler.extractItem(slot, changeAmount, false);
                            final Iterator<ItemStack> itr = this.requestList.iterator();
                            while (itr.hasNext()) {
                                final ItemStack filterStack2 = itr.next();
                                if (this.doStacksMatch(filterStack2, inputStack)) {
                                    filterStack2.func_190918_g(changeAmount);
                                    if (!filterStack2.func_190926_b()) {
                                        continue;
                                    }
                                    itr.remove();
                                }
                            }
                            final World world = this.accessedTile.func_145831_w();
                            final BlockPos pos = this.accessedTile.func_174877_v();
                            world.func_184138_a(pos, world.func_180495_p(pos), world.func_180495_p(pos), 3);
                            return changeAmount;
                        }
                    }
                }
            }
        }
        return 0;
    }
    
    @Override
    public boolean doesStackMatchFilter(final ItemStack testStack) {
        for (final ItemStack filterStack : this.requestList) {
            if (this.doStacksMatch(filterStack, testStack)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean doStacksMatch(final ItemStack filterStack, final ItemStack testStack) {
        return Utils.canCombine(filterStack, testStack);
    }
}
