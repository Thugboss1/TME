// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.tile.routing;

import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.NonNullList;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.util.GhostItemHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.item.inventory.ItemInventory;
import net.minecraft.inventory.ISidedInventory;

public class TileFilteredRoutingNode extends TileRoutingNode implements ISidedInventory
{
    public int currentActiveSlot;
    public int[] priorities;
    public ItemInventory itemInventory;
    
    public TileFilteredRoutingNode(final int size, final String name) {
        super(size, name);
        this.currentActiveSlot = 0;
        this.priorities = new int[6];
        this.itemInventory = new ItemInventory(ItemStack.field_190927_a, 9, "");
    }
    
    public ItemStack getFilterStack(final EnumFacing side) {
        final int index = side.func_176745_a();
        return this.func_70301_a(index);
    }
    
    public void setGhostItemAmount(final int ghostItemSlot, final int amount) {
        final ItemStack stack = this.itemInventory.func_70301_a(ghostItemSlot);
        if (!stack.func_190926_b()) {
            GhostItemHelper.setItemGhostAmount(stack, amount);
        }
        this.func_70296_d();
    }
    
    @Override
    public boolean isInventoryConnectedToSide(final EnumFacing side) {
        return true;
    }
    
    @Override
    public void deserialize(final NBTTagCompound tag) {
        super.deserialize(tag);
        this.currentActiveSlot = tag.func_74762_e("currentSlot");
        this.priorities = tag.func_74759_k("prioritiesPeople");
        if (this.priorities.length != 6) {
            this.priorities = new int[6];
        }
        if (!tag.func_74767_n("updated")) {
            final NBTTagList tags = tag.func_150295_c("Items", 10);
            this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(this.func_70302_i_(), (Object)ItemStack.field_190927_a);
            for (int i = 0; i < tags.func_74745_c(); ++i) {
                if (!this.isSyncedSlot(i)) {
                    final NBTTagCompound data = tags.func_150305_b(i);
                    final byte j = data.func_74771_c("Slot");
                    if (j == 0) {
                        this.inventory.set(i, (Object)new ItemStack(data));
                    }
                    else if (j >= 1 && j < this.inventory.size() + 1) {
                        this.inventory.set(j - 1, (Object)new ItemStack(data));
                    }
                }
            }
        }
        this.itemInventory = new ItemInventory(this.func_70301_a(this.currentActiveSlot), 9, "");
    }
    
    @Override
    public NBTTagCompound serialize(final NBTTagCompound tag) {
        super.serialize(tag);
        tag.func_74768_a("currentSlot", this.currentActiveSlot);
        tag.func_74783_a("prioritiesPeople", this.priorities);
        tag.func_74757_a("updated", true);
        return tag;
    }
    
    public void swapFilters(final int requestedSlot) {
        this.currentActiveSlot = requestedSlot;
        this.itemInventory.initializeInventory(this.func_70301_a(this.currentActiveSlot));
        this.func_70296_d();
    }
    
    public int[] func_180463_a(final EnumFacing side) {
        return new int[0];
    }
    
    public boolean func_180462_a(final int index, final ItemStack itemStackIn, final EnumFacing direction) {
        return false;
    }
    
    public boolean func_180461_b(final int index, final ItemStack stack, final EnumFacing direction) {
        return false;
    }
    
    @Override
    public int getPriority(final EnumFacing side) {
        return this.priorities[side.func_176745_a()];
    }
    
    public void incrementCurrentPriotiryToMaximum(final int max) {
        this.priorities[this.currentActiveSlot] = Math.min(this.priorities[this.currentActiveSlot] + 1, max);
        final IBlockState state = this.func_145831_w().func_180495_p(this.field_174879_c);
        this.func_145831_w().func_184138_a(this.field_174879_c, state, state, 3);
    }
    
    public void decrementCurrentPriority() {
        this.priorities[this.currentActiveSlot] = Math.max(this.priorities[this.currentActiveSlot] - 1, 0);
        final IBlockState state = this.func_145831_w().func_180495_p(this.field_174879_c);
        this.func_145831_w().func_184138_a(this.field_174879_c, state, state, 3);
    }
}
