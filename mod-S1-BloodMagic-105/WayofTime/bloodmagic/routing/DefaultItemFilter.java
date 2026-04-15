// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.routing;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import WayofTime.bloodmagic.util.Utils;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.tileentity.TileEntity;

public class DefaultItemFilter implements IItemFilter
{
    protected TileEntity accessedTile;
    protected IItemHandler itemHandler;
    
    @Override
    public void initializeFilter(final List<ItemStack> filteredList, final TileEntity tile, final IItemHandler itemHandler, final boolean isFilterOutput) {
        this.accessedTile = tile;
        this.itemHandler = itemHandler;
    }
    
    @Override
    public ItemStack transferStackThroughOutputFilter(final ItemStack inputStack) {
        final int allowedAmount = inputStack.func_190916_E();
        if (allowedAmount <= 0) {
            return inputStack;
        }
        ItemStack testStack = inputStack.func_77946_l();
        testStack.func_190920_e(allowedAmount);
        final ItemStack remainderStack = Utils.insertStackIntoTile(testStack, this.itemHandler);
        final int changeAmount = allowedAmount - (remainderStack.func_190926_b() ? 0 : remainderStack.func_190916_E());
        testStack = inputStack.func_77946_l();
        testStack.func_190918_g(changeAmount);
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
                    final int allowedAmount = Math.min(this.itemHandler.extractItem(slot, inputStack.func_190916_E(), true).func_190916_E(), maxTransfer);
                    final ItemStack testStack = inputStack.func_77946_l();
                    testStack.func_190920_e(allowedAmount);
                    final ItemStack remainderStack = outputFilter.transferStackThroughOutputFilter(testStack);
                    final int changeAmount = allowedAmount - (remainderStack.func_190926_b() ? 0 : remainderStack.func_190916_E());
                    if (remainderStack.func_190926_b() || remainderStack.func_190916_E() != allowedAmount) {
                        this.itemHandler.extractItem(slot, changeAmount, false);
                        final World world = this.accessedTile.func_145831_w();
                        final BlockPos pos = this.accessedTile.func_174877_v();
                        world.func_184138_a(pos, world.func_180495_p(pos), world.func_180495_p(pos), 3);
                        return changeAmount;
                    }
                }
            }
        }
        return 0;
    }
    
    @Override
    public boolean doesStackMatchFilter(final ItemStack testStack) {
        return true;
    }
    
    @Override
    public boolean doStacksMatch(final ItemStack filterStack, final ItemStack testStack) {
        return true;
    }
}
