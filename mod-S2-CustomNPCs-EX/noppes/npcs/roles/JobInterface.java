// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.roles;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import noppes.npcs.api.item.IItemStack;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.api.entity.data.INPCJob;

public abstract class JobInterface implements INPCJob
{
    public EntityNPCInterface npc;
    public boolean overrideMainHand;
    public boolean overrideOffHand;
    
    public JobInterface(final EntityNPCInterface npc) {
        this.overrideMainHand = false;
        this.overrideOffHand = false;
        this.npc = npc;
    }
    
    public abstract NBTTagCompound writeToNBT(final NBTTagCompound p0);
    
    public abstract void readFromNBT(final NBTTagCompound p0);
    
    public void killed() {
    }
    
    public void delete() {
    }
    
    public boolean aiShouldExecute() {
        return false;
    }
    
    public boolean aiContinueExecute() {
        return this.aiShouldExecute();
    }
    
    public void aiStartExecuting() {
    }
    
    public void aiUpdateTask() {
    }
    
    public void reset() {
    }
    
    public void resetTask() {
    }
    
    public IItemStack getMainhand() {
        return null;
    }
    
    public IItemStack getOffhand() {
        return null;
    }
    
    public boolean isFollowing() {
        return false;
    }
    
    public int getMutexBits() {
        return 0;
    }
    
    public ItemStack stringToItem(String s) {
        if (s.isEmpty()) {
            return ItemStack.field_190927_a;
        }
        int damage = 0;
        if (s.contains(" - ")) {
            final String[] split = s.split(" - ");
            if (split.length == 2) {
                try {
                    damage = Integer.parseInt(split[1]);
                }
                catch (final NumberFormatException ex) {}
                s = split[0];
            }
        }
        final Item item = Item.func_111206_d(s);
        if (item == null) {
            return ItemStack.field_190927_a;
        }
        return new ItemStack(item, 1, damage);
    }
    
    public String itemToString(final ItemStack item) {
        if (item == null || item.func_190926_b()) {
            return "";
        }
        return Item.field_150901_e.func_177774_c((Object)item.func_77973_b()) + " - " + item.func_77952_i();
    }
    
    @Override
    public int getType() {
        return this.npc.advanced.job;
    }
}
