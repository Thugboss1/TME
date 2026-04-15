// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.quests;

import noppes.npcs.api.CustomNPCsException;
import noppes.npcs.util.ValueUtil;
import java.util.ArrayList;
import noppes.npcs.api.handler.data.IQuestObjective;
import noppes.npcs.NoppesUtilServer;
import java.util.HashMap;
import java.util.Map;
import java.util.Iterator;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import noppes.npcs.NoppesUtilPlayer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.NpcMiscInventory;

public class QuestItem extends QuestInterface
{
    public NpcMiscInventory items;
    public boolean leaveItems;
    public boolean ignoreDamage;
    public boolean ignoreNBT;
    
    public QuestItem() {
        this.items = new NpcMiscInventory(3);
        this.leaveItems = false;
        this.ignoreDamage = false;
        this.ignoreNBT = false;
    }
    
    @Override
    public void readEntityFromNBT(final NBTTagCompound compound) {
        this.items.setFromNBT(compound.func_74775_l("Items"));
        this.leaveItems = compound.func_74767_n("LeaveItems");
        this.ignoreDamage = compound.func_74767_n("IgnoreDamage");
        this.ignoreNBT = compound.func_74767_n("IgnoreNBT");
    }
    
    @Override
    public void writeEntityToNBT(final NBTTagCompound compound) {
        compound.func_74782_a("Items", (NBTBase)this.items.getToNBT());
        compound.func_74757_a("LeaveItems", this.leaveItems);
        compound.func_74757_a("IgnoreDamage", this.ignoreDamage);
        compound.func_74757_a("IgnoreNBT", this.ignoreNBT);
    }
    
    @Override
    public boolean isCompleted(final EntityPlayer player) {
        final List<ItemStack> questItems = NoppesUtilPlayer.countStacks((IInventory)this.items, this.ignoreDamage, this.ignoreNBT);
        for (final ItemStack reqItem : questItems) {
            if (!NoppesUtilPlayer.compareItems(player, reqItem, this.ignoreDamage, this.ignoreNBT)) {
                return false;
            }
        }
        return true;
    }
    
    public Map<ItemStack, Integer> getProgressSet(final EntityPlayer player) {
        final HashMap<ItemStack, Integer> map = new HashMap<ItemStack, Integer>();
        final List<ItemStack> questItems = NoppesUtilPlayer.countStacks((IInventory)this.items, this.ignoreDamage, this.ignoreNBT);
        for (final ItemStack item : questItems) {
            if (NoppesUtilServer.IsItemStackNull(item)) {
                continue;
            }
            map.put(item, 0);
        }
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack item = player.field_71071_by.func_70301_a(i);
            if (!NoppesUtilServer.IsItemStackNull(item)) {
                for (final Map.Entry<ItemStack, Integer> questItem : map.entrySet()) {
                    if (NoppesUtilPlayer.compareItems(questItem.getKey(), item, this.ignoreDamage, this.ignoreNBT)) {
                        map.put(questItem.getKey(), questItem.getValue() + item.func_190916_E());
                    }
                }
            }
        }
        return map;
    }
    
    @Override
    public void handleComplete(final EntityPlayer player) {
        if (this.leaveItems) {
            return;
        }
        for (final ItemStack questitem : this.items.items) {
            if (questitem.func_190926_b()) {
                continue;
            }
            int stacksize = questitem.func_190916_E();
            for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
                final ItemStack item = player.field_71071_by.func_70301_a(i);
                if (!NoppesUtilServer.IsItemStackNull(item)) {
                    if (NoppesUtilPlayer.compareItems(item, questitem, this.ignoreDamage, this.ignoreNBT)) {
                        final int size = item.func_190916_E();
                        if (stacksize - size >= 0) {
                            player.field_71071_by.func_70299_a(i, ItemStack.field_190927_a);
                            item.func_77979_a(size);
                        }
                        else {
                            item.func_77979_a(stacksize);
                        }
                        stacksize -= size;
                        if (stacksize <= 0) {
                            break;
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public IQuestObjective[] getObjectives(final EntityPlayer player) {
        final List<IQuestObjective> list = new ArrayList<IQuestObjective>();
        final List<ItemStack> questItems = NoppesUtilPlayer.countStacks((IInventory)this.items, this.ignoreDamage, this.ignoreNBT);
        for (final ItemStack stack : questItems) {
            if (!stack.func_190926_b()) {
                list.add(new QuestItemObjective(player, stack));
            }
        }
        return list.toArray(new IQuestObjective[list.size()]);
    }
    
    class QuestItemObjective implements IQuestObjective
    {
        private final EntityPlayer player;
        private final ItemStack questItem;
        
        public QuestItemObjective(final EntityPlayer player, final ItemStack item) {
            this.player = player;
            this.questItem = item;
        }
        
        @Override
        public int getProgress() {
            int count = 0;
            for (int i = 0; i < this.player.field_71071_by.func_70302_i_(); ++i) {
                final ItemStack item = this.player.field_71071_by.func_70301_a(i);
                if (!NoppesUtilServer.IsItemStackNull(item)) {
                    if (NoppesUtilPlayer.compareItems(this.questItem, item, QuestItem.this.ignoreDamage, QuestItem.this.ignoreNBT)) {
                        count += item.func_190916_E();
                    }
                }
            }
            return ValueUtil.CorrectInt(count, 0, this.questItem.func_190916_E());
        }
        
        @Override
        public void setProgress(final int progress) {
            throw new CustomNPCsException("Cant set the progress of ItemQuests", new Object[0]);
        }
        
        @Override
        public int getMaxProgress() {
            return this.questItem.func_190916_E();
        }
        
        @Override
        public boolean isCompleted() {
            return NoppesUtilPlayer.compareItems(this.player, this.questItem, QuestItem.this.ignoreDamage, QuestItem.this.ignoreNBT);
        }
        
        @Override
        public String getText() {
            return this.questItem.func_82833_r() + ": " + this.getProgress() + "/" + this.getMaxProgress();
        }
    }
}
