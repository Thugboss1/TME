// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.tile;

import com.feed_the_beast.ftbquests.quest.loot.LootCrate;
import com.feed_the_beast.ftbquests.item.ItemLootCrate;
import net.minecraft.nbt.NBTTagString;
import net.minecraftforge.items.CapabilityItemHandler;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraft.nbt.NBTBase;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import com.feed_the_beast.ftblib.lib.tile.EnumSaveType;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import com.feed_the_beast.ftbquests.quest.QuestFile;
import com.feed_the_beast.ftbquests.quest.loot.RewardTable;
import com.feed_the_beast.ftbquests.FTBQuests;
import net.minecraft.world.World;
import com.feed_the_beast.ftbquests.item.FTBQuestsItems;
import net.minecraft.item.ItemStack;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraftforge.items.IItemHandler;
import com.feed_the_beast.ftblib.lib.tile.TileBase;

public class TileLootCrateStorage extends TileBase implements IItemHandler
{
    public Object2IntOpenHashMap<String> crates;
    private ItemStack tempLootcrate;
    
    public TileLootCrateStorage() {
        this.crates = (Object2IntOpenHashMap<String>)new Object2IntOpenHashMap();
        this.tempLootcrate = new ItemStack(FTBQuestsItems.LOOTCRATE);
    }
    
    public TileLootCrateStorage(final World world) {
        this.crates = (Object2IntOpenHashMap<String>)new Object2IntOpenHashMap();
        this.tempLootcrate = new ItemStack(FTBQuestsItems.LOOTCRATE);
        final QuestFile file = FTBQuests.PROXY.getQuestFile(world);
        if (file != null && !file.rewardTables.isEmpty()) {
            for (final RewardTable table : file.rewardTables) {
                if (table.lootCrate != null && !table.lootCrate.stringID.isEmpty()) {
                    this.crates.put((Object)table.lootCrate.stringID, 0);
                }
            }
        }
    }
    
    protected void writeData(final NBTTagCompound nbt, final EnumSaveType type) {
        if (type.full && !this.crates.isEmpty()) {
            final NBTTagCompound nbt2 = new NBTTagCompound();
            for (final Object2IntMap.Entry<String> entry : this.crates.object2IntEntrySet()) {
                nbt2.func_74768_a((String)entry.getKey(), entry.getIntValue());
            }
            nbt.func_74782_a("crates", (NBTBase)nbt2);
        }
    }
    
    protected void readData(final NBTTagCompound nbt, final EnumSaveType type) {
        if (type.full) {
            final NBTTagCompound nbt2 = nbt.func_74775_l("crates");
            this.crates = (Object2IntOpenHashMap<String>)new Object2IntOpenHashMap(nbt2.func_186856_d());
            for (final String s : nbt2.func_150296_c()) {
                this.crates.put((Object)s, nbt2.func_74762_e(s));
            }
        }
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability((Capability)capability, facing);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        return (T)((capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) ? this : super.getCapability((Capability)capability, facing));
    }
    
    public int getSlots() {
        return 1 + this.crates.size();
    }
    
    public ItemStack getStackInSlot(final int slot) {
        if (slot <= 0 || slot - 1 >= this.crates.size()) {
            return ItemStack.field_190927_a;
        }
        int i = 0;
        final Iterator<Object2IntMap.Entry<String>> iterator = (Iterator<Object2IntMap.Entry<String>>)this.crates.object2IntEntrySet().fastIterator();
        while (iterator.hasNext()) {
            final Object2IntMap.Entry<String> entry = iterator.next();
            if (slot == i) {
                if (entry.getIntValue() <= 0) {
                    return ItemStack.field_190927_a;
                }
                this.tempLootcrate.func_77983_a("type", (NBTBase)new NBTTagString((String)entry.getKey()));
                this.tempLootcrate.func_190920_e(entry.getIntValue());
                return this.tempLootcrate;
            }
            else {
                ++i;
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public ItemStack insertItem(final int slot, final ItemStack stack, final boolean simulate) {
        if (slot != 0) {
            return stack;
        }
        final LootCrate crate = ItemLootCrate.getCrate(this.field_145850_b, stack);
        if (crate == null) {
            return stack;
        }
        if (!simulate && !this.field_145850_b.field_72995_K) {
            this.crates.put((Object)crate.stringID, this.crates.getInt((Object)crate.stringID) + stack.func_190916_E());
            this.func_70296_d();
        }
        return ItemStack.field_190927_a;
    }
    
    public boolean isItemValid(final int slot, final ItemStack stack) {
        return slot == 0 && ItemLootCrate.getCrate(this.field_145850_b, stack) != null;
    }
    
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        if (slot == 0 || amount <= 0) {
            return ItemStack.field_190927_a;
        }
        int i = 1;
        final Iterator<Object2IntMap.Entry<String>> iterator = (Iterator<Object2IntMap.Entry<String>>)this.crates.object2IntEntrySet().fastIterator();
        while (iterator.hasNext()) {
            final Object2IntMap.Entry<String> entry = iterator.next();
            if (slot == i) {
                if (entry.getIntValue() <= 0) {
                    return ItemStack.field_190927_a;
                }
                final int a = Math.min(64, Math.min(entry.getIntValue(), amount));
                final ItemStack stack = new ItemStack(FTBQuestsItems.LOOTCRATE);
                stack.func_190920_e(a);
                stack.func_77983_a("type", (NBTBase)new NBTTagString((String)entry.getKey()));
                if (!simulate) {
                    this.crates.put(entry.getKey(), entry.getIntValue() - a);
                    this.func_70296_d();
                }
                return stack;
            }
            else {
                ++i;
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public int getSlotLimit(final int slot) {
        return Integer.MAX_VALUE;
    }
    
    public void func_70296_d() {
        this.sendDirtyUpdate();
    }
}
