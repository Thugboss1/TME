// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.block.tile.tiledata;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagList;
import java.util.Stack;
import com.jaquadro.minecraft.storagedrawers.util.CompactingHelper;
import java.util.function.Predicate;
import com.jaquadro.minecraft.storagedrawers.api.storage.attribute.LockAttribute;
import com.jaquadro.minecraft.storagedrawers.util.ItemStackOreMatcher;
import com.jaquadro.minecraft.storagedrawers.inventory.ItemStackHelper;
import com.jaquadro.minecraft.storagedrawers.api.storage.EmptyDrawerAttributes;
import com.jaquadro.minecraft.storagedrawers.util.ItemStackMatcher;
import net.minecraft.item.ItemStack;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerAttributes;
import net.minecraftforge.common.util.INBTSerializable;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawer;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nonnull;
import com.jaquadro.minecraft.storagedrawers.api.storage.Drawers;
import com.jaquadro.minecraft.storagedrawers.api.storage.IFractionalDrawer;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import com.jaquadro.minecraft.storagedrawers.capabilities.DrawerItemRepository;
import com.jaquadro.minecraft.storagedrawers.capabilities.DrawerItemHandler;
import com.jaquadro.minecraft.storagedrawers.api.capabilities.IItemRepository;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerGroup;
import com.jaquadro.minecraft.chameleon.block.tiledata.TileDataShim;

public class FractionalDrawerGroup extends TileDataShim implements IDrawerGroup
{
    @CapabilityInject(IItemHandler.class)
    public static Capability<IItemHandler> ITEM_HANDLER_CAPABILITY;
    @CapabilityInject(IItemRepository.class)
    public static Capability<IItemRepository> ITEM_REPOSITORY_CAPABILITY;
    private FractionalStorage storage;
    private FractionalDrawer[] slots;
    private int[] order;
    private final IItemHandler itemHandler;
    private final IItemRepository itemRepository;
    
    public FractionalDrawerGroup(final int slotCount) {
        this.itemHandler = (IItemHandler)new DrawerItemHandler(this);
        this.itemRepository = new DrawerItemRepository(this);
        this.storage = new FractionalStorage(this, slotCount);
        this.slots = new FractionalDrawer[slotCount];
        this.order = new int[slotCount];
        for (int i = 0; i < slotCount; ++i) {
            this.slots[i] = new FractionalDrawer(this.storage, i);
            this.order[i] = i;
        }
    }
    
    public void setCapabilityProvider(final ICapabilityProvider capProvider) {
        this.storage.setCapabilityProvider(capProvider);
    }
    
    public int getDrawerCount() {
        return this.slots.length;
    }
    
    @Nonnull
    public IFractionalDrawer getDrawer(final int slot) {
        if (slot < 0 || slot >= this.slots.length) {
            return Drawers.DISABLED_FRACTIONAL;
        }
        return this.slots[slot];
    }
    
    @Nonnull
    public int[] getAccessibleDrawerSlots() {
        return this.order;
    }
    
    public int getPooledCount() {
        return this.storage.getPooledCount();
    }
    
    public void setPooledCount(final int count) {
        this.storage.setPooledCount(count);
    }
    
    public void readFromNBT(final NBTTagCompound tag) {
        if (tag.func_74764_b("Drawers")) {
            this.storage.deserializeNBT(tag.func_74775_l("Drawers"));
        }
        else if (tag.func_74764_b("Slots")) {
            this.storage.deserializeLegacyNBT(tag);
        }
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound tag) {
        tag.func_74782_a("Drawers", (NBTBase)this.storage.serializeNBT());
        return tag;
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == FractionalDrawerGroup.ITEM_HANDLER_CAPABILITY || capability == FractionalDrawerGroup.ITEM_REPOSITORY_CAPABILITY;
    }
    
    @Nullable
    public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == FractionalDrawerGroup.ITEM_HANDLER_CAPABILITY) {
            return (T)this.itemHandler;
        }
        if (capability == FractionalDrawerGroup.ITEM_REPOSITORY_CAPABILITY) {
            return (T)this.itemRepository;
        }
        return null;
    }
    
    public void syncAttributes() {
        this.storage.syncAttributes();
    }
    
    protected World getWorld() {
        return null;
    }
    
    protected void log(final String message) {
    }
    
    protected int getStackCapacity() {
        return 0;
    }
    
    protected void onItemChanged() {
    }
    
    protected void onAmountChanged() {
    }
    
    static {
        FractionalDrawerGroup.ITEM_HANDLER_CAPABILITY = null;
        FractionalDrawerGroup.ITEM_REPOSITORY_CAPABILITY = null;
    }
    
    private static class FractionalStorage implements INBTSerializable<NBTTagCompound>
    {
        @CapabilityInject(IDrawerAttributes.class)
        static Capability<IDrawerAttributes> ATTR_CAPABILITY;
        private FractionalDrawerGroup group;
        private int slotCount;
        private ItemStack[] protoStack;
        private ItemStack[] publicStack;
        private int[] convRate;
        private ItemStackMatcher[] matchers;
        private int pooledCount;
        IDrawerAttributes attrs;
        
        public FractionalStorage(final FractionalDrawerGroup group, final int slotCount) {
            this.group = group;
            this.slotCount = slotCount;
            this.protoStack = new ItemStack[slotCount];
            this.publicStack = new ItemStack[slotCount];
            this.matchers = new ItemStackMatcher[slotCount];
            for (int i = 0; i < slotCount; ++i) {
                this.protoStack[i] = ItemStack.field_190927_a;
                this.publicStack[i] = ItemStack.field_190927_a;
                this.matchers[i] = ItemStackMatcher.EMPTY;
            }
            this.convRate = new int[slotCount];
            this.attrs = new EmptyDrawerAttributes();
        }
        
        public void setCapabilityProvider(final ICapabilityProvider capProvider) {
            final IDrawerAttributes capAttrs = (IDrawerAttributes)capProvider.getCapability((Capability)FractionalStorage.ATTR_CAPABILITY, (EnumFacing)null);
            if (capAttrs != null) {
                this.attrs = capAttrs;
            }
        }
        
        public int getPooledCount() {
            return this.pooledCount;
        }
        
        public void setPooledCount(final int count) {
            if (this.pooledCount != count) {
                this.pooledCount = count;
                this.group.onAmountChanged();
            }
        }
        
        @Nonnull
        public ItemStack getStack(final int slot) {
            return this.protoStack[slot];
        }
        
        @Nonnull
        public ItemStack getPublicStack(final int slot) {
            this.publicStack[slot].func_190920_e(this.getStoredCount(slot));
            return this.publicStack[slot];
        }
        
        @Nonnull
        public ItemStack baseStack() {
            return this.protoStack[0];
        }
        
        @Nonnull
        public ItemStack getPublicBaseStack() {
            this.publicStack[0].func_190920_e(this.getStoredCount(0));
            return this.publicStack[0];
        }
        
        public int baseRate() {
            return this.convRate[0];
        }
        
        public IFractionalDrawer setStoredItem(int slot, @Nonnull ItemStack itemPrototype) {
            itemPrototype = ItemStackHelper.getItemPrototype(itemPrototype);
            if (itemPrototype.func_190926_b()) {
                this.reset();
                return this.group.getDrawer(slot);
            }
            if (this.baseRate() == 0) {
                this.populateSlots(itemPrototype);
                for (int i = 0; i < this.slotCount; ++i) {
                    if (ItemStackOreMatcher.areItemsEqual(this.protoStack[i], itemPrototype)) {
                        slot = i;
                        this.pooledCount = 0;
                    }
                }
                this.group.onItemChanged();
            }
            return this.group.getDrawer(slot);
        }
        
        public int getStoredCount(final int slot) {
            if (this.convRate[slot] == 0) {
                return 0;
            }
            if (this.attrs.isUnlimitedVending()) {
                return Integer.MAX_VALUE;
            }
            return this.pooledCount / this.convRate[slot];
        }
        
        public void setStoredItemCount(final int slot, final int amount) {
            if (this.convRate[slot] == 0) {
                return;
            }
            if (this.attrs.isUnlimitedVending()) {
                return;
            }
            final int oldCount = this.pooledCount;
            this.pooledCount = this.pooledCount % this.convRate[slot] + this.convRate[slot] * amount;
            this.pooledCount = Math.min(this.pooledCount, this.getMaxCapacity(0) * this.convRate[0]);
            this.pooledCount = Math.max(this.pooledCount, 0);
            if (this.pooledCount == oldCount) {
                return;
            }
            if (this.pooledCount == 0 && !this.attrs.isItemLocked(LockAttribute.LOCK_POPULATED)) {
                this.reset();
            }
            else {
                this.group.onAmountChanged();
            }
        }
        
        public int adjustStoredItemCount(final int slot, int amount) {
            if (this.convRate[slot] == 0 || amount == 0) {
                return Math.abs(amount);
            }
            if (amount > 0) {
                if (this.attrs.isUnlimitedVending()) {
                    return 0;
                }
                int poolMax = this.getMaxCapacity(0) * this.convRate[0];
                if (poolMax < 0) {
                    poolMax = Integer.MAX_VALUE;
                }
                final int canAdd = (poolMax - this.pooledCount) / this.convRate[slot];
                final int willAdd = Math.min(amount, canAdd);
                if (willAdd > 0) {
                    this.pooledCount += this.convRate[slot] * willAdd;
                    this.group.onAmountChanged();
                }
                if (this.attrs.isVoid()) {
                    return 0;
                }
                return amount - willAdd;
            }
            else {
                amount = -amount;
                final int canRemove = this.pooledCount / this.convRate[slot];
                final int willRemove = Math.min(amount, canRemove);
                if (willRemove == 0) {
                    return amount;
                }
                this.pooledCount -= willRemove * this.convRate[slot];
                if (this.pooledCount == 0 && !this.attrs.isItemLocked(LockAttribute.LOCK_POPULATED)) {
                    this.reset();
                }
                else {
                    this.group.onAmountChanged();
                }
                return amount - willRemove;
            }
        }
        
        public int getMaxCapacity(final int slot) {
            if (this.baseStack().func_190926_b() || this.convRate[slot] == 0) {
                return 0;
            }
            if (this.attrs.isUnlimitedStorage() || this.attrs.isUnlimitedVending()) {
                return Integer.MAX_VALUE / this.convRate[slot];
            }
            return this.baseStack().func_77973_b().getItemStackLimit(this.baseStack()) * this.group.getStackCapacity() * (this.baseRate() / this.convRate[slot]);
        }
        
        public int getMaxCapacity(final int slot, @Nonnull final ItemStack itemPrototype) {
            if (this.attrs.isUnlimitedStorage() || this.attrs.isUnlimitedVending()) {
                if (this.convRate[slot] == 0) {
                    return Integer.MAX_VALUE;
                }
                return Integer.MAX_VALUE / this.convRate[slot];
            }
            else {
                if (this.baseStack().func_190926_b()) {
                    int itemStackLimit = 64;
                    if (!itemPrototype.func_190926_b()) {
                        itemStackLimit = itemPrototype.func_77973_b().getItemStackLimit(itemPrototype);
                    }
                    return itemStackLimit * this.group.getStackCapacity();
                }
                if (ItemStackOreMatcher.areItemsEqual(this.protoStack[slot], itemPrototype)) {
                    return this.getMaxCapacity(slot);
                }
                return 0;
            }
        }
        
        public int getAcceptingMaxCapacity(final int slot, @Nonnull final ItemStack itemPrototype) {
            if (this.attrs.isVoid()) {
                return Integer.MAX_VALUE;
            }
            return this.getMaxCapacity(slot, itemPrototype);
        }
        
        public int getRemainingCapacity(final int slot) {
            if (this.baseStack().func_190926_b() || this.convRate[slot] == 0) {
                return 0;
            }
            if (this.attrs.isUnlimitedVending()) {
                return Integer.MAX_VALUE;
            }
            final int rawMaxCapacity = this.getMaxCapacity(0) * this.baseRate();
            final int rawRemaining = rawMaxCapacity - this.pooledCount;
            return rawRemaining / this.convRate[slot];
        }
        
        public int getAcceptingRemainingCapacity(final int slot) {
            if (this.baseStack().func_190926_b() || this.convRate[slot] == 0) {
                return 0;
            }
            if (this.attrs.isUnlimitedVending() || this.attrs.isVoid()) {
                return Integer.MAX_VALUE;
            }
            final int rawMaxCapacity = this.getMaxCapacity(0) * this.baseRate();
            final int rawRemaining = rawMaxCapacity - this.pooledCount;
            return rawRemaining / this.convRate[slot];
        }
        
        public boolean isEmpty(final int slot) {
            return this.protoStack[slot].func_190926_b();
        }
        
        public boolean isEnabled(final int slot) {
            return this.baseStack().func_190926_b() || !this.protoStack[slot].func_190926_b();
        }
        
        public boolean canItemBeStored(final int slot, @Nonnull final ItemStack itemPrototype, final Predicate<ItemStack> predicate) {
            if (this.protoStack[slot].func_190926_b() && this.protoStack[0].func_190926_b() && !this.attrs.isItemLocked(LockAttribute.LOCK_EMPTY)) {
                return true;
            }
            if (predicate == null) {
                return this.matchers[slot].matches(itemPrototype);
            }
            return predicate.test(this.protoStack[slot]);
        }
        
        public boolean canItemBeExtracted(final int slot, @Nonnull final ItemStack itemPrototype, final Predicate<ItemStack> predicate) {
            if (this.protoStack[slot].func_190926_b()) {
                return false;
            }
            if (predicate == null) {
                return this.matchers[slot].matches(itemPrototype);
            }
            return predicate.test(this.protoStack[slot]);
        }
        
        public int getConversionRate(final int slot) {
            if (this.baseStack().func_190926_b() || this.convRate[slot] == 0) {
                return 0;
            }
            return this.convRate[0] / this.convRate[slot];
        }
        
        public int getStoredItemRemainder(final int slot) {
            if (this.convRate[slot] == 0) {
                return 0;
            }
            if (slot == 0) {
                return this.pooledCount / this.baseRate();
            }
            return this.pooledCount / this.convRate[slot] % (this.convRate[slot - 1] / this.convRate[slot]);
        }
        
        public boolean isSmallestUnit(final int slot) {
            return !this.baseStack().func_190926_b() && this.convRate[slot] != 0 && this.convRate[slot] == 1;
        }
        
        private void reset() {
            this.pooledCount = 0;
            for (int i = 0; i < this.slotCount; ++i) {
                this.protoStack[i] = ItemStack.field_190927_a;
                this.publicStack[i] = ItemStack.field_190927_a;
                this.matchers[i] = ItemStackMatcher.EMPTY;
                this.convRate[i] = 0;
            }
            this.group.onItemChanged();
        }
        
        private void populateSlots(@Nonnull final ItemStack itemPrototype) {
            final World world = this.group.getWorld();
            if (world == null) {
                this.protoStack[0] = itemPrototype;
                this.publicStack[0] = itemPrototype.func_77946_l();
                this.convRate[0] = 1;
                this.matchers[0] = (this.attrs.isDictConvertible() ? new ItemStackOreMatcher(this.protoStack[0]) : new ItemStackMatcher(this.protoStack[0]));
                return;
            }
            final CompactingHelper compacting = new CompactingHelper(world);
            final Stack<CompactingHelper.Result> resultStack = new Stack<CompactingHelper.Result>();
            ItemStack lookupTarget = itemPrototype;
            for (int i = 0; i < this.slotCount - 1; ++i) {
                final CompactingHelper.Result lookup = compacting.findHigherTier(lookupTarget);
                if (lookup.getStack().func_190926_b()) {
                    break;
                }
                resultStack.push(lookup);
                lookupTarget = lookup.getStack();
            }
            int index = 0;
            for (int n = resultStack.size(); index < n; ++index) {
                final CompactingHelper.Result result = resultStack.pop();
                this.populateRawSlot(index, result.getStack(), result.getSize());
                this.group.log("Picked candidate " + result.getStack().toString() + " with conv=" + result.getSize());
                for (int j = 0; j < index; ++j) {
                    final int[] convRate = this.convRate;
                    final int n2 = j;
                    convRate[n2] *= result.getSize();
                }
            }
            if (index == this.slotCount) {
                return;
            }
            this.populateRawSlot(index++, itemPrototype, 1);
            lookupTarget = itemPrototype;
            while (index < this.slotCount) {
                final CompactingHelper.Result lookup = compacting.findLowerTier(lookupTarget);
                if (lookup.getStack().func_190926_b()) {
                    break;
                }
                this.populateRawSlot(index, lookup.getStack(), 1);
                this.group.log("Picked candidate " + lookup.getStack().toString() + " with conv=" + lookup.getSize());
                for (int k = 0; k < index; ++k) {
                    final int[] convRate2 = this.convRate;
                    final int n3 = k;
                    convRate2[n3] *= lookup.getSize();
                }
                lookupTarget = lookup.getStack();
                ++index;
            }
        }
        
        private void populateRawSlot(final int slot, @Nonnull final ItemStack itemPrototype, final int rate) {
            this.protoStack[slot] = itemPrototype;
            this.publicStack[slot] = itemPrototype.func_77946_l();
            this.convRate[slot] = rate;
            this.matchers[slot] = (this.attrs.isDictConvertible() ? new ItemStackOreMatcher(this.protoStack[slot]) : new ItemStackMatcher(this.protoStack[slot]));
        }
        
        private void normalizeGroup() {
            for (int limit = this.slotCount - 1; limit > 0; --limit) {
                for (int i = 0; i < limit; ++i) {
                    if (this.protoStack[i].func_190926_b()) {
                        this.protoStack[i] = this.protoStack[i + 1];
                        this.publicStack[i] = this.publicStack[i + 1];
                        this.matchers[i] = this.matchers[i + 1];
                        this.convRate[i] = this.convRate[i + 1];
                        this.protoStack[i + 1] = ItemStack.field_190927_a;
                        this.publicStack[i + 1] = ItemStack.field_190927_a;
                        this.matchers[i + 1] = ItemStackMatcher.EMPTY;
                        this.convRate[i + 1] = 0;
                    }
                }
            }
            int minConvRate = Integer.MAX_VALUE;
            for (int i = 0; i < this.slotCount; ++i) {
                if (this.convRate[i] > 0) {
                    minConvRate = Math.min(minConvRate, this.convRate[i]);
                }
            }
            if (minConvRate > 1) {
                for (int i = 0; i < this.slotCount; ++i) {
                    final int[] convRate = this.convRate;
                    final int n = i;
                    convRate[n] /= minConvRate;
                }
                this.pooledCount /= minConvRate;
            }
        }
        
        public NBTTagCompound serializeNBT() {
            final NBTTagList itemList = new NBTTagList();
            for (int i = 0; i < this.slotCount; ++i) {
                if (!this.protoStack[i].func_190926_b()) {
                    final NBTTagCompound itemTag = new NBTTagCompound();
                    this.protoStack[i].func_77955_b(itemTag);
                    final NBTTagCompound slotTag = new NBTTagCompound();
                    slotTag.func_74774_a("Slot", (byte)i);
                    slotTag.func_74768_a("Conv", this.convRate[i]);
                    slotTag.func_74782_a("Item", (NBTBase)itemTag);
                    itemList.func_74742_a((NBTBase)slotTag);
                }
            }
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74768_a("Count", this.pooledCount);
            tag.func_74782_a("Items", (NBTBase)itemList);
            return tag;
        }
        
        public void deserializeNBT(final NBTTagCompound tag) {
            for (int i = 0; i < this.slotCount; ++i) {
                this.protoStack[i] = ItemStack.field_190927_a;
                this.publicStack[i] = ItemStack.field_190927_a;
                this.matchers[i] = ItemStackMatcher.EMPTY;
                this.convRate[i] = 0;
            }
            this.pooledCount = tag.func_74762_e("Count");
            final NBTTagList itemList = tag.func_150295_c("Items", 10);
            for (int j = 0; j < itemList.func_74745_c(); ++j) {
                final NBTTagCompound slotTag = itemList.func_150305_b(j);
                final int slot = slotTag.func_74771_c("Slot");
                this.protoStack[slot] = new ItemStack(slotTag.func_74775_l("Item"));
                this.publicStack[slot] = this.protoStack[slot].func_77946_l();
                this.convRate[slot] = slotTag.func_74771_c("Conv");
                this.matchers[slot] = (this.attrs.isDictConvertible() ? new ItemStackOreMatcher(this.protoStack[slot]) : new ItemStackMatcher(this.protoStack[slot]));
            }
            this.normalizeGroup();
        }
        
        public void deserializeLegacyNBT(final NBTTagCompound tag) {
            for (int i = 0; i < this.slotCount; ++i) {
                this.protoStack[i] = ItemStack.field_190927_a;
                this.publicStack[i] = ItemStack.field_190927_a;
                this.convRate[i] = 0;
            }
            this.pooledCount = tag.func_74762_e("Count");
            if (tag.func_74764_b("Conv0")) {
                this.convRate[0] = tag.func_74771_c("Conv0");
            }
            if (tag.func_74764_b("Conv1")) {
                this.convRate[1] = tag.func_74771_c("Conv1");
            }
            if (tag.func_74764_b("Conv2")) {
                this.convRate[2] = tag.func_74771_c("Conv2");
            }
            final NBTTagList slots = tag.func_150295_c("Slots", 10);
            for (int j = 0; j < this.slotCount; ++j) {
                final NBTTagCompound slot = slots.func_150305_b(j);
                if (slot.func_74764_b("Item")) {
                    final Item item = Item.func_150899_d((int)slot.func_74765_d("Item"));
                    if (item != null) {
                        final ItemStack stack = new ItemStack(item);
                        stack.func_77964_b((int)slot.func_74765_d("Meta"));
                        if (slot.func_74764_b("Tags")) {
                            stack.func_77982_d(slot.func_74775_l("Tags"));
                        }
                        this.protoStack[j] = stack;
                        this.publicStack[j] = stack.func_77946_l();
                        this.matchers[j] = (this.attrs.isDictConvertible() ? new ItemStackOreMatcher(this.protoStack[j]) : new ItemStackMatcher(this.protoStack[j]));
                    }
                }
            }
        }
        
        public void syncAttributes() {
            for (int i = 0; i < this.slotCount; ++i) {
                if (!this.protoStack[i].func_190926_b()) {
                    this.matchers[i] = (this.attrs.isDictConvertible() ? new ItemStackOreMatcher(this.protoStack[i]) : new ItemStackMatcher(this.protoStack[i]));
                }
            }
        }
        
        static {
            FractionalStorage.ATTR_CAPABILITY = null;
        }
    }
    
    private static class FractionalDrawer implements IFractionalDrawer
    {
        private FractionalStorage storage;
        private int slot;
        private Map<String, Object> auxData;
        
        public FractionalDrawer(final FractionalStorage storage, final int slot) {
            this.storage = storage;
            this.slot = slot;
        }
        
        @Nonnull
        @Override
        public ItemStack getStoredItemPrototype() {
            return this.storage.getStack(this.slot);
        }
        
        @Nonnull
        @Override
        public ItemStack getPublicItemStack() {
            return this.storage.getPublicStack(this.slot);
        }
        
        @Nonnull
        @Override
        public IDrawer setStoredItem(@Nonnull final ItemStack itemPrototype) {
            return this.storage.setStoredItem(this.slot, itemPrototype);
        }
        
        @Override
        public int getStoredItemCount() {
            return this.storage.getStoredCount(this.slot);
        }
        
        @Override
        public void setStoredItemCount(final int amount) {
            this.storage.setStoredItemCount(this.slot, amount);
        }
        
        @Override
        public int adjustStoredItemCount(final int amount) {
            return this.storage.adjustStoredItemCount(this.slot, amount);
        }
        
        @Override
        public int getMaxCapacity() {
            return this.storage.getMaxCapacity(this.slot);
        }
        
        @Override
        public int getMaxCapacity(@Nonnull final ItemStack itemPrototype) {
            return this.storage.getMaxCapacity(this.slot, itemPrototype);
        }
        
        @Override
        public int getAcceptingMaxCapacity(@Nonnull final ItemStack itemPrototype) {
            return this.storage.getAcceptingMaxCapacity(this.slot, itemPrototype);
        }
        
        @Override
        public int getRemainingCapacity() {
            return this.storage.getRemainingCapacity(this.slot);
        }
        
        @Override
        public int getAcceptingRemainingCapacity() {
            return this.storage.getAcceptingRemainingCapacity(this.slot);
        }
        
        @Override
        public boolean canItemBeStored(@Nonnull final ItemStack itemPrototype, final Predicate<ItemStack> matchPredicate) {
            return this.storage.canItemBeStored(this.slot, itemPrototype, matchPredicate);
        }
        
        @Override
        public boolean canItemBeExtracted(@Nonnull final ItemStack itemPrototype, final Predicate<ItemStack> matchPredicate) {
            return this.storage.canItemBeExtracted(this.slot, itemPrototype, matchPredicate);
        }
        
        @Override
        public boolean isEmpty() {
            return this.storage.isEmpty(this.slot);
        }
        
        @Override
        public boolean isEnabled() {
            return this.storage.isEnabled(this.slot);
        }
        
        @Override
        public int getConversionRate() {
            return this.storage.getConversionRate(this.slot);
        }
        
        @Override
        public int getStoredItemRemainder() {
            return this.storage.getStoredItemRemainder(this.slot);
        }
        
        @Override
        public boolean isSmallestUnit() {
            return this.storage.isSmallestUnit(this.slot);
        }
        
        @Override
        public Object getExtendedData(final String key) {
            if (this.auxData == null || !this.auxData.containsKey(key)) {
                return null;
            }
            return this.auxData.get(key);
        }
        
        @Override
        public void setExtendedData(final String key, final Object data) {
            if (this.auxData == null) {
                this.auxData = new HashMap<String, Object>();
            }
            this.auxData.put(key, data);
        }
    }
}
