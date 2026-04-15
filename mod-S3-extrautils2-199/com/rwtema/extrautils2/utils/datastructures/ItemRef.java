// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import java.util.Collections;
import java.io.IOException;
import com.google.common.base.Throwables;
import com.rwtema.extrautils2.utils.helpers.NBTCopyHelper;
import com.rwtema.extrautils2.ExtraUtils2;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.CacheBuilder;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import net.minecraft.block.Block;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import com.rwtema.extrautils2.utils.helpers.NullHelper;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import net.minecraft.item.Item;
import com.google.common.cache.LoadingCache;
import com.rwtema.extrautils2.items.itemmatching.IMatcherMaker;
import com.rwtema.extrautils2.backend.entries.IItemStackMaker;
import com.rwtema.extrautils2.items.itemmatching.IMatcher;

public abstract class ItemRef implements IMatcher, IItemStackMaker, IMatcherMaker
{
    public static final ItemRef NULL;
    private static final LoadingCache<Item, ItemRef> loadingCache;
    
    private ItemRef() {
    }
    
    public static ItemRef read(final XUPacketBuffer buffer) {
        final byte b = buffer.readByte();
        switch (b) {
            default: {
                return ItemRef.NULL;
            }
            case 1: {
                return Simple.readFromPacket(buffer);
            }
            case 2: {
                return Meta.readFromPacket(buffer);
            }
            case 3: {
                return SimpleNBT.readFromPacket(buffer);
            }
            case 4: {
                return MetaNBT.readFromPacket(buffer);
            }
        }
    }
    
    public static ItemRef wrapCrafting(final ItemStack stack) {
        if (StackHelper.isNull(stack)) {
            return ItemRef.NULL;
        }
        final Item item = getItem(stack);
        if (item == null) {
            return ItemRef.NULL;
        }
        if (item.func_77614_k() && stack.func_77960_j() != 32767) {
            return new Meta(item, stack.func_77952_i());
        }
        return createSimpleItem(item);
    }
    
    public static ItemRef wrapNoNBT(final ItemStack stack) {
        if (StackHelper.isNull(stack)) {
            return ItemRef.NULL;
        }
        final Item item = getItem(stack);
        if (item == null) {
            return ItemRef.NULL;
        }
        if (item.func_77614_k() || item.func_77645_m()) {
            return new Meta(item, stack.func_77952_i());
        }
        return createSimpleItem(item);
    }
    
    @Nullable
    public static Item getItem(final ItemStack stack) {
        return NullHelper.nullable(stack.func_77973_b());
    }
    
    public static ItemRef wrap(final ItemStack stack) {
        if (StackHelper.isNull(stack)) {
            return ItemRef.NULL;
        }
        final Item item = getItem(stack);
        if (item == null) {
            return ItemRef.NULL;
        }
        if (item.func_77614_k() || item.func_77645_m()) {
            final NBTTagCompound nbt = stack.func_77978_p();
            if (nbt == null) {
                return new Meta(item, stack.func_77952_i());
            }
            return new MetaNBT(item, stack.func_77952_i(), nbt);
        }
        else {
            final NBTTagCompound nbt = stack.func_77978_p();
            if (nbt == null) {
                return createSimpleItem(item);
            }
            return new SimpleNBT(item, nbt);
        }
    }
    
    @Nonnull
    private static ItemRef createSimpleItem(@Nonnull final Item item) {
        return (ItemRef)ItemRef.loadingCache.getUnchecked((Object)item);
    }
    
    public static ItemRef wrap(final Item item) {
        return createSimpleItem(item);
    }
    
    public static ItemRef wrap(final Block block) {
        final Item item = Item.func_150898_a(block);
        if (item == StackHelper.nullItem()) {
            return ItemRef.NULL;
        }
        return createSimpleItem(item);
    }
    
    @Override
    public ItemStack newStack() {
        return this.createItemStack(1);
    }
    
    public ItemRef toCraftingVersion() {
        return this;
    }
    
    public ItemRef toNoMetaVersion() {
        return this;
    }
    
    @Override
    public boolean matchesItemStack(@Nullable final ItemStack input) {
        return StackHelper.isNonNull(input) && this.equalsItemStack(input);
    }
    
    public ItemStack createItemStack(final int amount) {
        final ItemStack itemStack = new ItemStack(this.getItem(), amount, this.getMeta());
        itemStack.func_77982_d(this.getTagCompound());
        return itemStack;
    }
    
    public abstract Item getItem();
    
    public abstract int getMeta();
    
    public abstract NBTTagCompound getTagCompound();
    
    public abstract int getTagHash();
    
    public void write(final XUPacketBuffer buffer) {
        this.writeToPacket(buffer);
    }
    
    protected abstract void writeToPacket(final XUPacketBuffer p0);
    
    public abstract boolean equalsItemStack(final ItemStack p0);
    
    public abstract boolean hasMeta();
    
    public String getDisplayName() {
        final ItemStack itemStack = this.createItemStack(1);
        return itemStack.func_82833_r();
    }
    
    public int getMaxStackSize() {
        return this.createItemStack(1).func_77976_d();
    }
    
    @Nonnull
    @Override
    public Collection<ItemStack> getSubItems() {
        return (Collection<ItemStack>)ImmutableList.of((Object)this.createItemStack(1));
    }
    
    @Override
    public ItemStack getMainStack() {
        return this.newStack();
    }
    
    static {
        NULL = new NullRef();
        loadingCache = CacheBuilder.newBuilder().maximumSize(200L).build(CacheLoader.from(t -> {
            if (t == null) {
                return ItemRef.NULL;
            }
            return new Simple(t);
        }));
    }
    
    private static final class Simple extends ItemRef
    {
        @Nonnull
        private final Item item;
        
        public Simple(@Nonnull final Item item) {
            super(null);
            this.item = item;
        }
        
        public static ItemRef readFromPacket(final XUPacketBuffer buffer) {
            final Item item = NullHelper.nullable(Item.func_150899_d(buffer.readUnsignedShort()));
            if (item == null) {
                return Simple.NULL;
            }
            return createSimpleItem(item);
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null) {
                return false;
            }
            if (Simple.class != o.getClass()) {
                return false;
            }
            final Simple simple = (Simple)o;
            return this.item == simple.item;
        }
        
        @Override
        public int hashCode() {
            return System.identityHashCode(this.item);
        }
        
        @Nonnull
        @Override
        public Item getItem() {
            return this.item;
        }
        
        @Override
        public int getMeta() {
            return 0;
        }
        
        @Override
        public NBTTagCompound getTagCompound() {
            return null;
        }
        
        @Override
        public int getTagHash() {
            return 0;
        }
        
        @Override
        protected void writeToPacket(final XUPacketBuffer buffer) {
            buffer.writeByte(1);
            buffer.writeShort(Item.func_150891_b(this.item));
        }
        
        @Override
        public boolean equalsItemStack(final ItemStack stack) {
            return StackHelper.isNonNull(stack) && this.item == ItemRef.getItem(stack) && !stack.func_77942_o();
        }
        
        @Override
        public boolean hasMeta() {
            return false;
        }
        
        @Nonnull
        @Override
        public Collection<ItemStack> getSubItems() {
            return ExtraUtils2.proxy.getSubItems(this.item);
        }
    }
    
    private static final class Meta extends ItemRef
    {
        @Nonnull
        private final Item item;
        private final int meta;
        
        public Meta(@Nonnull final Item item, final int meta) {
            super(null);
            this.item = item;
            this.meta = meta;
        }
        
        public static ItemRef readFromPacket(final XUPacketBuffer buffer) {
            final Item item = NullHelper.nullable(Item.func_150899_d((int)buffer.readShort()));
            final int damage = buffer.readShort();
            if (item == null) {
                return Meta.NULL;
            }
            return new Meta(item, damage);
        }
        
        @Override
        public ItemRef toCraftingVersion() {
            if (!this.item.func_77614_k() || this.meta == 32767) {
                return createSimpleItem(this.item);
            }
            return this;
        }
        
        @Override
        public ItemRef toNoMetaVersion() {
            return createSimpleItem(this.item);
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null) {
                return false;
            }
            if (Meta.class != o.getClass()) {
                return false;
            }
            final Meta meta = (Meta)o;
            return this.meta == meta.meta && this.item == meta.item;
        }
        
        @Override
        public int hashCode() {
            int result = System.identityHashCode(this.item);
            result = 31 * result + this.meta;
            return result;
        }
        
        @Override
        public boolean equalsItemStack(final ItemStack stack) {
            return StackHelper.isNonNull(stack) && this.item == ItemRef.getItem(stack) && this.meta == stack.func_77952_i() && !stack.func_77942_o();
        }
        
        @Override
        public boolean hasMeta() {
            return true;
        }
        
        @Nonnull
        @Override
        public Item getItem() {
            return this.item;
        }
        
        @Override
        public int getMeta() {
            return this.meta;
        }
        
        @Override
        public NBTTagCompound getTagCompound() {
            return null;
        }
        
        @Override
        public int getTagHash() {
            return 0;
        }
        
        @Override
        protected void writeToPacket(final XUPacketBuffer buffer) {
            buffer.writeByte(2);
            buffer.writeShort(Item.func_150891_b(this.item));
            buffer.writeShort(this.meta);
        }
    }
    
    private static class SimpleNBT extends ItemRef
    {
        @Nonnull
        protected final Item item;
        @Nonnull
        protected final NBTTagCompound tag;
        protected final int tagHash;
        byte[] packetBytes;
        
        public SimpleNBT(@Nonnull final Item item, @Nonnull final NBTTagCompound tag) {
            super(null);
            this.packetBytes = null;
            this.item = item;
            final NBTCopyHelper.ResultNBT resultNBT = NBTCopyHelper.copyAndHashNBT(tag);
            this.tag = resultNBT.copy;
            this.tagHash = resultNBT.hash;
        }
        
        public SimpleNBT(@Nonnull final Item item, @Nonnull final NBTTagCompound tag, final int tagHash) {
            super(null);
            this.packetBytes = null;
            this.item = item;
            this.tag = tag;
            this.tagHash = tagHash;
        }
        
        public static ItemRef readFromPacket(final XUPacketBuffer buffer) {
            final Item item = NullHelper.nullable(Item.func_150899_d(buffer.readUnsignedShort()));
            final int tagHash = buffer.readInt();
            final NBTTagCompound nbt = buffer.readNBT();
            if (item == null) {
                return SimpleNBT.NULL;
            }
            if (nbt == null) {
                return ItemRef.wrap(item);
            }
            return new SimpleNBT(item, nbt, tagHash);
        }
        
        @Override
        public ItemRef toCraftingVersion() {
            return createSimpleItem(this.item);
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null) {
                return false;
            }
            if (SimpleNBT.class != o.getClass()) {
                return false;
            }
            final SimpleNBT simpleNbt = (SimpleNBT)o;
            if (this.item == simpleNbt.item && this.tagHash == simpleNbt.tagHash && this.tagEquals(simpleNbt.tag)) {
                if (this.packetBytes == null) {
                    this.packetBytes = simpleNbt.packetBytes;
                }
                else if (simpleNbt.packetBytes == null) {
                    simpleNbt.packetBytes = this.packetBytes;
                }
                return true;
            }
            return false;
        }
        
        public boolean tagEquals(final NBTTagCompound otherTag) {
            return this.tag == otherTag || NBTCopyHelper.equalNBT(this.tag, otherTag);
        }
        
        @Override
        public int hashCode() {
            return System.identityHashCode(this.item) * 31 + this.tagHash;
        }
        
        @Override
        public boolean equalsItemStack(final ItemStack stack) {
            return StackHelper.isNonNull(stack) && this.item == ItemRef.getItem(stack) && stack.func_77942_o() && this.tagEquals(stack.func_77978_p());
        }
        
        @Override
        public boolean hasMeta() {
            return false;
        }
        
        @Nonnull
        @Override
        public Item getItem() {
            return this.item;
        }
        
        @Override
        public int getMeta() {
            return 0;
        }
        
        @Override
        public NBTTagCompound getTagCompound() {
            return this.tag;
        }
        
        @Override
        public int getTagHash() {
            return this.tagHash;
        }
        
        @Override
        protected void writeToPacket(final XUPacketBuffer buffer) {
            buffer.writeByte(3);
            buffer.writeShort(Item.func_150891_b(this.item));
            this.writeNBT(buffer);
        }
        
        protected void writeNBT(final XUPacketBuffer buffer) {
            buffer.writeInt(this.tagHash);
            if (this.packetBytes == null) {
                if (this.item.func_77651_p() || this.item.func_77645_m()) {
                    final ItemStack stack = new ItemStack(this.item);
                    stack.func_77982_d(this.tag);
                    final NBTTagCompound shareTag = NullHelper.nullable(this.item.getNBTShareTag(stack));
                    if (shareTag == null) {
                        this.packetBytes = new byte[0];
                    }
                    else {
                        try {
                            this.packetBytes = XUPacketBuffer.compress(shareTag);
                        }
                        catch (final IOException e) {
                            throw Throwables.propagate((Throwable)e);
                        }
                    }
                }
                else {
                    this.packetBytes = new byte[0];
                }
                if (this.packetBytes == null) {
                    buffer.writeShort(0);
                    return;
                }
            }
            buffer.writeShort(this.packetBytes.length);
            buffer.writeBytes(this.packetBytes);
        }
    }
    
    private static final class MetaNBT extends SimpleNBT
    {
        private final int meta;
        
        public MetaNBT(@Nonnull final Item item, final int meta, @Nonnull final NBTTagCompound tag) {
            super(item, tag);
            this.meta = meta;
        }
        
        public MetaNBT(@Nonnull final Item item, final int meta, @Nonnull final NBTTagCompound tag, final int tagHash) {
            super(item, tag, tagHash);
            this.meta = meta;
        }
        
        public static ItemRef readFromPacket(final XUPacketBuffer buffer) {
            final Item item = NullHelper.nullable(Item.func_150899_d(buffer.readUnsignedShort()));
            final int meta = buffer.readShort();
            final int tagHash = buffer.readInt();
            final NBTTagCompound nbt = buffer.readNBT();
            if (item == null) {
                return MetaNBT.NULL;
            }
            if (nbt == null) {
                return new Meta(item, meta);
            }
            return new MetaNBT(item, meta, nbt, tagHash);
        }
        
        @Override
        public ItemRef toNoMetaVersion() {
            return createSimpleItem(this.item);
        }
        
        @Override
        public ItemRef toCraftingVersion() {
            if (!this.item.func_77614_k()) {
                return createSimpleItem(this.item);
            }
            return new Meta(this.item, this.meta);
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null) {
                return false;
            }
            if (MetaNBT.class != o.getClass()) {
                return false;
            }
            final MetaNBT metaNBT = (MetaNBT)o;
            return this.meta == metaNBT.meta && this.tagHash == metaNBT.tagHash && this.item == metaNBT.item && this.tagEquals(metaNBT.tag);
        }
        
        @Override
        public int getMeta() {
            return this.meta;
        }
        
        @Override
        public int hashCode() {
            int result = System.identityHashCode(this.item) + 1;
            result = 31 * result + this.tagHash;
            result = 31 * result + this.meta;
            return result;
        }
        
        @Override
        public boolean equalsItemStack(final ItemStack stack) {
            return StackHelper.isNonNull(stack) && this.item == ItemRef.getItem(stack) && this.meta == stack.func_77952_i() && stack.func_77942_o() && this.tagEquals(stack.func_77978_p());
        }
        
        @Override
        protected void writeToPacket(final XUPacketBuffer buffer) {
            buffer.writeByte(4);
            buffer.writeShort(Item.func_150891_b(this.item));
            buffer.writeShort(this.meta);
            this.writeNBT(buffer);
        }
    }
    
    private static class NullRef extends ItemRef
    {
        private NullRef() {
            super(null);
        }
        
        @Override
        public boolean matchesItemStack(@Nullable final ItemStack input) {
            return StackHelper.isNull(input) || super.matchesItemStack(input);
        }
        
        @Override
        public int getMaxStackSize() {
            return 0;
        }
        
        @Nonnull
        @Override
        public Collection<ItemStack> getSubItems() {
            return (Collection<ItemStack>)Collections.emptyList();
        }
        
        @Override
        public ItemStack createItemStack(final int amount) {
            return StackHelper.empty();
        }
        
        @Override
        public String getDisplayName() {
            return "[Null]";
        }
        
        @Override
        public int hashCode() {
            return 0;
        }
        
        @Override
        public boolean equals(final Object obj) {
            return this == obj;
        }
        
        @Override
        public Item getItem() {
            return null;
        }
        
        @Override
        public int getMeta() {
            return 0;
        }
        
        @Override
        public NBTTagCompound getTagCompound() {
            return null;
        }
        
        @Override
        public int getTagHash() {
            return 0;
        }
        
        @Override
        protected void writeToPacket(final XUPacketBuffer buffer) {
            buffer.writeByte(0);
        }
        
        @Override
        public boolean equalsItemStack(final ItemStack stack) {
            return StackHelper.isNull(stack) || ItemRef.getItem(stack) == null;
        }
        
        @Override
        public boolean hasMeta() {
            return false;
        }
    }
}
