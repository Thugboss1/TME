// 
// Decompiled by Procyon v0.6.0
// 

package appeng.debug;

import javax.annotation.Nonnull;
import java.util.ArrayDeque;
import net.minecraftforge.items.CapabilityItemHandler;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import java.util.Iterator;
import java.util.Collection;
import net.minecraft.util.NonNullList;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.item.ItemStack;
import java.util.Queue;
import appeng.tile.AEBaseTile;

public class TileItemGen extends AEBaseTile
{
    private static final Queue<ItemStack> POSSIBLE_ITEMS;
    private final IItemHandler handler;
    
    public TileItemGen() {
        this.handler = (IItemHandler)new QueuedItemHandler();
        if (TileItemGen.POSSIBLE_ITEMS.isEmpty()) {
            for (final Object obj : Item.field_150901_e) {
                final Item mi = (Item)obj;
                if (mi != null && mi != Items.field_190931_a) {
                    if (mi.func_77645_m()) {
                        for (int dmg = 0; dmg < mi.func_77612_l(); ++dmg) {
                            TileItemGen.POSSIBLE_ITEMS.add(new ItemStack(mi, 1, dmg));
                        }
                    }
                    else {
                        final NonNullList<ItemStack> list = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                        mi.func_150895_a(mi.func_77640_w(), (NonNullList)list);
                        TileItemGen.POSSIBLE_ITEMS.addAll((Collection<?>)list);
                    }
                }
            }
        }
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return CapabilityItemHandler.ITEM_HANDLER_CAPABILITY == capability || super.hasCapability((Capability)capability, facing);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (CapabilityItemHandler.ITEM_HANDLER_CAPABILITY == capability) {
            return (T)this.handler;
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    static {
        POSSIBLE_ITEMS = new ArrayDeque<ItemStack>();
    }
    
    class QueuedItemHandler implements IItemHandler
    {
        @Nonnull
        public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
            return stack;
        }
        
        @Nonnull
        public ItemStack getStackInSlot(final int slot) {
            return (TileItemGen.POSSIBLE_ITEMS.peek() != null) ? TileItemGen.POSSIBLE_ITEMS.peek().func_77946_l() : ItemStack.field_190927_a;
        }
        
        public int getSlots() {
            return 1;
        }
        
        public int getSlotLimit(final int slot) {
            return 1;
        }
        
        @Nonnull
        public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
            final ItemStack is = TileItemGen.POSSIBLE_ITEMS.peek();
            if (is == null) {
                return ItemStack.field_190927_a;
            }
            return simulate ? is.func_77946_l() : this.getNextItem();
        }
        
        private ItemStack getNextItem() {
            final ItemStack is = TileItemGen.POSSIBLE_ITEMS.poll();
            TileItemGen.POSSIBLE_ITEMS.add(is);
            return is.func_77946_l();
        }
    }
}
