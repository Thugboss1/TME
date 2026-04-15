// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.util;

import net.minecraft.util.math.MathHelper;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.HashMap;
import net.minecraft.util.EnumFacing;
import java.util.List;
import java.util.Map;
import hellfirepvp.modularmachinery.common.tiles.base.TileEntitySynchronized;
import net.minecraftforge.items.IItemHandlerModifiable;

public class IOInventory implements IItemHandlerModifiable
{
    public boolean allowAnySlots;
    private final TileEntitySynchronized owner;
    private Map<Integer, Integer> slotLimits;
    private Map<Integer, SlotStackHolder> inventory;
    private int[] inSlots;
    private int[] outSlots;
    private int[] miscSlots;
    private InventoryUpdateListener listener;
    public List<EnumFacing> accessibleSides;
    
    private IOInventory(final TileEntitySynchronized owner) {
        this.allowAnySlots = false;
        this.slotLimits = new HashMap<Integer, Integer>();
        this.inventory = new HashMap<Integer, SlotStackHolder>();
        this.inSlots = new int[0];
        this.outSlots = new int[0];
        this.miscSlots = new int[0];
        this.listener = null;
        this.accessibleSides = new ArrayList<EnumFacing>();
        this.owner = owner;
    }
    
    public IOInventory(final TileEntitySynchronized owner, final int[] inSlots, final int[] outSlots) {
        this(owner, inSlots, outSlots, EnumFacing.field_82609_l);
    }
    
    public IOInventory(final TileEntitySynchronized owner, final int[] inSlots, final int[] outSlots, final EnumFacing... accessibleFrom) {
        this.allowAnySlots = false;
        this.slotLimits = new HashMap<Integer, Integer>();
        this.inventory = new HashMap<Integer, SlotStackHolder>();
        this.inSlots = new int[0];
        this.outSlots = new int[0];
        this.miscSlots = new int[0];
        this.listener = null;
        this.accessibleSides = new ArrayList<EnumFacing>();
        this.owner = owner;
        this.inSlots = inSlots;
        this.outSlots = outSlots;
        for (final Integer slot : inSlots) {
            this.inventory.put(slot, new SlotStackHolder((int)slot));
        }
        for (final Integer slot : outSlots) {
            this.inventory.put(slot, new SlotStackHolder((int)slot));
        }
        this.accessibleSides = Arrays.asList(accessibleFrom);
    }
    
    public IOInventory setMiscSlots(final int... miscSlots) {
        this.miscSlots = miscSlots;
        for (final Integer slot : miscSlots) {
            this.inventory.put(slot, new SlotStackHolder((int)slot));
        }
        return this;
    }
    
    public IOInventory setStackLimit(final int limit, final int... slots) {
        for (final int slot : slots) {
            this.slotLimits.put(slot, limit);
        }
        return this;
    }
    
    public IOInventory setListener(final InventoryUpdateListener listener) {
        this.listener = listener;
        return this;
    }
    
    public TileEntitySynchronized getOwner() {
        return this.owner;
    }
    
    public IItemHandlerModifiable asGUIAccess() {
        return (IItemHandlerModifiable)new GuiAccess(this);
    }
    
    public void setStackInSlot(final int slot, @Nonnull final ItemStack stack) {
        if (this.inventory.containsKey(slot)) {
            this.inventory.get(slot).itemStack = stack;
            this.getOwner().markForUpdate();
            if (this.listener != null) {
                this.listener.onChange();
            }
        }
    }
    
    public int getSlots() {
        return this.inventory.size();
    }
    
    public int getSlotLimit(final int slot) {
        if (this.slotLimits.containsKey(slot)) {
            return this.slotLimits.get(slot);
        }
        return 64;
    }
    
    @Nonnull
    public ItemStack getStackInSlot(final int slot) {
        return this.inventory.containsKey(slot) ? this.inventory.get(slot).itemStack : ItemStack.field_190927_a;
    }
    
    @Nonnull
    public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
        if (stack.func_190926_b()) {
            return stack;
        }
        if (!this.allowAnySlots && !this.arrayContains(this.inSlots, slot)) {
            return stack;
        }
        if (!this.inventory.containsKey(slot)) {
            return stack;
        }
        final SlotStackHolder holder = this.inventory.get(slot);
        final ItemStack toInsert = this.copyWithSize(stack, stack.func_190916_E());
        if (!holder.itemStack.func_190926_b()) {
            final ItemStack existing = this.copyWithSize(holder.itemStack, holder.itemStack.func_190916_E());
            final int max = Math.min(existing.func_77976_d(), this.getSlotLimit(slot));
            if (existing.func_190916_E() >= max || !this.canMergeItemStacks(existing, toInsert)) {
                return stack;
            }
            final int movable = Math.min(max - existing.func_190916_E(), stack.func_190916_E());
            if (!simulate) {
                holder.itemStack.func_190917_f(movable);
                this.getOwner().markForUpdate();
                if (this.listener != null) {
                    this.listener.onChange();
                }
            }
            if (movable >= stack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            final ItemStack copy = stack.func_77946_l();
            copy.func_190918_g(movable);
            return copy;
        }
        else {
            final int max2 = Math.min(stack.func_77976_d(), this.getSlotLimit(slot));
            if (max2 >= stack.func_190916_E()) {
                if (!simulate) {
                    holder.itemStack = stack.func_77946_l();
                    this.getOwner().markForUpdate();
                    if (this.listener != null) {
                        this.listener.onChange();
                    }
                }
                return ItemStack.field_190927_a;
            }
            ItemStack copy2 = stack.func_77946_l();
            copy2.func_190920_e(max2);
            if (!simulate) {
                holder.itemStack = copy2;
                this.getOwner().markForUpdate();
                if (this.listener != null) {
                    this.listener.onChange();
                }
            }
            copy2 = stack.func_77946_l();
            copy2.func_190918_g(max2);
            return copy2;
        }
    }
    
    @Nonnull
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        if (!this.allowAnySlots && !this.arrayContains(this.outSlots, slot)) {
            return ItemStack.field_190927_a;
        }
        if (!this.inventory.containsKey(slot)) {
            return ItemStack.field_190927_a;
        }
        final SlotStackHolder holder = this.inventory.get(slot);
        if (holder.itemStack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack extract = this.copyWithSize(holder.itemStack, Math.min(amount, holder.itemStack.func_190916_E()));
        if (extract.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (!simulate) {
            holder.itemStack = this.copyWithSize(holder.itemStack, holder.itemStack.func_190916_E() - extract.func_190916_E());
            if (this.listener != null) {
                this.listener.onChange();
            }
        }
        this.getOwner().markForUpdate();
        return extract;
    }
    
    @Nonnull
    private ItemStack copyWithSize(@Nonnull final ItemStack stack, final int amount) {
        if (stack.func_190926_b() || amount <= 0) {
            return ItemStack.field_190927_a;
        }
        final ItemStack s = stack.func_77946_l();
        s.func_190920_e(Math.min(amount, stack.func_77976_d()));
        return s;
    }
    
    private boolean arrayContains(final int[] array, final int i) {
        for (final int id : array) {
            if (id == i) {
                return true;
            }
        }
        return false;
    }
    
    public NBTTagCompound writeNBT() {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74783_a("inSlots", this.inSlots);
        tag.func_74783_a("outSlots", this.outSlots);
        tag.func_74783_a("miscSlots", this.miscSlots);
        final NBTTagList inv = new NBTTagList();
        for (final Integer slot : this.inventory.keySet()) {
            final SlotStackHolder holder = this.inventory.get(slot);
            final NBTTagCompound holderTag = new NBTTagCompound();
            holderTag.func_74757_a("holderEmpty", holder.itemStack.func_190926_b());
            holderTag.func_74768_a("holderId", (int)slot);
            if (!holder.itemStack.func_190926_b()) {
                holder.itemStack.func_77955_b(holderTag);
            }
            inv.func_74742_a((NBTBase)holderTag);
        }
        tag.func_74782_a("inventoryArray", (NBTBase)inv);
        final int[] sides = new int[this.accessibleSides.size()];
        for (int i = 0; i < this.accessibleSides.size(); ++i) {
            final EnumFacing side = this.accessibleSides.get(i);
            sides[i] = side.ordinal();
        }
        tag.func_74783_a("sides", sides);
        return tag;
    }
    
    public void readNBT(final NBTTagCompound tag) {
        this.inSlots = tag.func_74759_k("inSlots");
        this.outSlots = tag.func_74759_k("outSlots");
        this.miscSlots = tag.func_74759_k("miscSlots");
        this.inventory.clear();
        final NBTTagList list = tag.func_150295_c("inventoryArray", 10);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound holderTag = list.func_150305_b(i);
            final int slot = holderTag.func_74762_e("holderId");
            final boolean isEmpty = holderTag.func_74767_n("holderEmpty");
            ItemStack stack = ItemStack.field_190927_a;
            if (!isEmpty) {
                stack = new ItemStack(holderTag);
            }
            final SlotStackHolder holder = new SlotStackHolder(slot);
            holder.itemStack = stack;
            this.inventory.put(slot, holder);
        }
        final int[] func_74759_k;
        final int[] sides = func_74759_k = tag.func_74759_k("sides");
        for (final int j : func_74759_k) {
            this.accessibleSides.add(EnumFacing.values()[j]);
        }
        if (this.listener != null) {
            this.listener.onChange();
        }
    }
    
    private boolean canMergeItemStacks(@Nonnull final ItemStack stack, @Nonnull final ItemStack other) {
        return !stack.func_190926_b() && !other.func_190926_b() && stack.func_77985_e() && other.func_77985_e() && stack.func_77969_a(other) && ItemStack.func_77970_a(stack, other);
    }
    
    public static IOInventory deserialize(final TileEntitySynchronized owner, final NBTTagCompound tag) {
        final IOInventory inv = new IOInventory(owner);
        inv.readNBT(tag);
        return inv;
    }
    
    public boolean hasCapability(final EnumFacing facing) {
        return facing == null || this.accessibleSides.contains(facing);
    }
    
    public IItemHandlerModifiable getCapability(final EnumFacing facing) {
        if (this.hasCapability(facing)) {
            return (IItemHandlerModifiable)this;
        }
        return null;
    }
    
    public int calcRedstoneFromInventory() {
        int i = 0;
        float f = 0.0f;
        for (int j = 0; j < this.getSlots(); ++j) {
            final ItemStack itemstack = this.getStackInSlot(j);
            if (!itemstack.func_190926_b()) {
                f += itemstack.func_190916_E() / (float)Math.min(this.getSlotLimit(j), itemstack.func_77976_d());
                ++i;
            }
        }
        f /= this.getSlots();
        return MathHelper.func_76141_d(f * 14.0f) + ((i > 0) ? 1 : 0);
    }
    
    public static IOInventory mergeBuild(final TileEntitySynchronized tile, final IOInventory... inventories) {
        final IOInventory merged = new IOInventory(tile);
        int slotOffset = 0;
        for (final IOInventory inventory : inventories) {
            for (final Integer key : inventory.inventory.keySet()) {
                merged.inventory.put(key + slotOffset, inventory.inventory.get(key));
            }
            for (final Integer key : inventory.slotLimits.keySet()) {
                merged.slotLimits.put(key + slotOffset, inventory.slotLimits.get(key));
            }
            slotOffset += inventory.inventory.size();
        }
        return merged;
    }
    
    private static class SlotStackHolder
    {
        private final int slotId;
        @Nonnull
        private ItemStack itemStack;
        
        private SlotStackHolder(final int slotId) {
            this.itemStack = ItemStack.field_190927_a;
            this.slotId = slotId;
        }
    }
    
    public static class GuiAccess implements IItemHandlerModifiable
    {
        private final IOInventory inventory;
        
        public GuiAccess(final IOInventory inventory) {
            this.inventory = inventory;
        }
        
        public void setStackInSlot(final int slot, @Nonnull final ItemStack stack) {
            this.inventory.setStackInSlot(slot, stack);
        }
        
        public int getSlots() {
            return this.inventory.getSlots();
        }
        
        @Nonnull
        public ItemStack getStackInSlot(final int slot) {
            return this.inventory.getStackInSlot(slot);
        }
        
        @Nonnull
        public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
            final boolean allowPrev = this.inventory.allowAnySlots;
            this.inventory.allowAnySlots = true;
            final ItemStack insert = this.inventory.insertItem(slot, stack, simulate);
            this.inventory.allowAnySlots = allowPrev;
            return insert;
        }
        
        @Nonnull
        public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
            final boolean allowPrev = this.inventory.allowAnySlots;
            this.inventory.allowAnySlots = true;
            final ItemStack extract = this.inventory.extractItem(slot, amount, simulate);
            this.inventory.allowAnySlots = allowPrev;
            return extract;
        }
        
        public int getSlotLimit(final int slot) {
            return this.inventory.getSlotLimit(slot);
        }
    }
}
