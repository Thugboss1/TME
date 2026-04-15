// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.tile;

import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftbquests.quest.loot.LootCrate;
import com.feed_the_beast.ftblib.lib.item.ItemEntry;
import net.minecraft.tileentity.TileEntity;
import com.feed_the_beast.ftbquests.quest.loot.WeightedReward;
import com.feed_the_beast.ftbquests.item.ItemLootCrate;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.CapabilityItemHandler;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import com.feed_the_beast.ftblib.lib.tile.EnumSaveType;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;
import java.util.UUID;
import com.feed_the_beast.ftblib.lib.item.ItemEntryWithCount;
import java.util.List;
import net.minecraftforge.items.IItemHandler;
import com.feed_the_beast.ftblib.lib.tile.TileBase;

public class TileLootCrateOpener extends TileBase implements IItemHandler
{
    public List<ItemEntryWithCount> items;
    public UUID owner;
    
    public TileLootCrateOpener() {
        this.items = new ArrayList<ItemEntryWithCount>();
        this.owner = null;
    }
    
    protected void writeData(final NBTTagCompound nbt, final EnumSaveType type) {
        if (!type.save) {
            return;
        }
        final NBTTagList itemsTag = new NBTTagList();
        for (final ItemEntryWithCount entry : this.items) {
            if (!entry.isEmpty()) {
                itemsTag.func_74742_a((NBTBase)entry.serializeNBT());
            }
        }
        nbt.func_74782_a("items", (NBTBase)itemsTag);
        if (this.owner != null && !type.item) {
            nbt.func_74778_a("owner", StringUtils.fromUUID(this.owner));
        }
    }
    
    protected void readData(final NBTTagCompound nbt, final EnumSaveType type) {
        if (!type.save) {
            return;
        }
        final NBTTagList itemsTag = nbt.func_150295_c("items", 10);
        this.items = new ArrayList<ItemEntryWithCount>(itemsTag.func_74745_c());
        for (int i = 0; i < itemsTag.func_74745_c(); ++i) {
            final ItemEntryWithCount entry = new ItemEntryWithCount(itemsTag.func_179238_g(i));
            if (!entry.isEmpty()) {
                this.items.add(entry);
            }
        }
        this.owner = (nbt.func_74764_b("owner") ? StringUtils.fromString(nbt.func_74779_i("owner")) : null);
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability((Capability)capability, facing);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        return (T)((capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) ? this : super.getCapability((Capability)capability, facing));
    }
    
    public int getSlots() {
        return 2;
    }
    
    public ItemStack getStackInSlot(final int slot) {
        return (slot == 0 || this.items.isEmpty()) ? ItemStack.field_190927_a : this.items.get(0).getStack(false);
    }
    
    public ItemStack insertItem(final int slot, final ItemStack stack, final boolean simulate) {
        if (slot != 0 || this.field_145850_b == null || this.field_145850_b.field_72995_K) {
            return stack;
        }
        final LootCrate crate = ItemLootCrate.getCrate(this.field_145850_b, stack);
        if (crate == null) {
            return stack;
        }
        final int totalWeight = crate.table.getTotalWeight(true);
        final EntityPlayerMP player = (this.owner == null) ? null : this.field_145850_b.func_73046_m().func_184103_al().func_177451_a(this.owner);
        boolean update = false;
        if (totalWeight > 0) {
            for (int j = 0; j < stack.func_190916_E() * crate.table.lootSize; ++j) {
                final int number = this.field_145850_b.field_73012_v.nextInt(totalWeight) + 1;
                int currentWeight = crate.table.emptyWeight;
                if (currentWeight < number) {
                    for (final WeightedReward reward : crate.table.rewards) {
                        currentWeight += reward.weight;
                        if (currentWeight >= number) {
                            final List<ItemStack> stacks = new ArrayList<ItemStack>();
                            if (!reward.reward.automatedClaimPre((TileEntity)this, stacks, this.field_145850_b.field_73012_v, this.owner, player)) {
                                break;
                            }
                            update = true;
                            if (!simulate) {
                                for (final ItemStack stack2 : stacks) {
                                    final ItemEntry entry = ItemEntry.get(stack2);
                                    for (final ItemEntryWithCount entry2 : this.items) {
                                        if (entry2.entry.equalsEntry(entry)) {
                                            final ItemEntryWithCount itemEntryWithCount = entry2;
                                            itemEntryWithCount.count += stack2.func_190916_E();
                                            return ItemStack.field_190927_a;
                                        }
                                    }
                                    this.items.add(new ItemEntryWithCount(entry, stack2.func_190916_E()));
                                    reward.reward.automatedClaimPost((TileEntity)this, this.owner, player);
                                }
                                break;
                            }
                            break;
                        }
                    }
                }
            }
        }
        if (update && !simulate) {
            this.func_70296_d();
        }
        return ItemStack.field_190927_a;
    }
    
    public boolean isItemValid(final int slot, final ItemStack stack) {
        return slot == 0 && ItemLootCrate.getCrate(this.field_145850_b, stack) != null;
    }
    
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        if (slot == 0 || amount <= 0 || this.items.isEmpty()) {
            return ItemStack.field_190927_a;
        }
        final ItemEntryWithCount entry = this.items.get(0);
        final ItemStack stack1 = entry.getStack(true);
        final int a = Math.min(entry.count, Math.min(amount, stack1.func_77976_d()));
        stack1.func_190920_e(a);
        if (!simulate && !this.field_145850_b.field_72995_K) {
            final ItemEntryWithCount itemEntryWithCount = entry;
            itemEntryWithCount.count -= a;
            if (entry.isEmpty()) {
                this.items.remove(0);
            }
            this.func_70296_d();
        }
        return stack1;
    }
    
    public int getSlotLimit(final int slot) {
        return 64;
    }
    
    public void func_70296_d() {
        this.sendDirtyUpdate();
    }
}
