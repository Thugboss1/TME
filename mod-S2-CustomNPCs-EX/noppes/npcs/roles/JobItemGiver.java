// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.roles;

import net.minecraft.entity.Entity;
import java.util.Collection;
import noppes.npcs.NoppesUtilServer;
import net.minecraft.item.Item;
import noppes.npcs.controllers.data.PlayerItemGiverData;
import noppes.npcs.controllers.data.Line;
import net.minecraft.item.ItemStack;
import java.util.Vector;
import noppes.npcs.controllers.data.PlayerData;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagList;
import java.util.HashMap;
import noppes.npcs.controllers.GlobalDataController;
import net.minecraft.nbt.NBTBase;
import noppes.npcs.NBTTags;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.controllers.data.Availability;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import noppes.npcs.NpcMiscInventory;

public class JobItemGiver extends JobInterface
{
    public int cooldownType;
    public int givingMethod;
    public int cooldown;
    public NpcMiscInventory inventory;
    public int itemGiverId;
    public List<String> lines;
    private int ticks;
    private List<EntityPlayer> recentlyChecked;
    private List<EntityPlayer> toCheck;
    public Availability availability;
    
    public JobItemGiver(final EntityNPCInterface npc) {
        super(npc);
        this.cooldownType = 0;
        this.givingMethod = 0;
        this.cooldown = 10;
        this.itemGiverId = 0;
        this.lines = new ArrayList<String>();
        this.ticks = 10;
        this.recentlyChecked = new ArrayList<EntityPlayer>();
        this.availability = new Availability();
        this.inventory = new NpcMiscInventory(9);
        this.lines.add("Have these items {player}");
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        nbttagcompound.func_74768_a("igCooldownType", this.cooldownType);
        nbttagcompound.func_74768_a("igGivingMethod", this.givingMethod);
        nbttagcompound.func_74768_a("igCooldown", this.cooldown);
        nbttagcompound.func_74768_a("ItemGiverId", this.itemGiverId);
        nbttagcompound.func_74782_a("igLines", (NBTBase)NBTTags.nbtStringList(this.lines));
        nbttagcompound.func_74782_a("igJobInventory", (NBTBase)this.inventory.getToNBT());
        nbttagcompound.func_74782_a("igAvailability", (NBTBase)this.availability.writeToNBT(new NBTTagCompound()));
        return nbttagcompound;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbttagcompound) {
        this.itemGiverId = nbttagcompound.func_74762_e("ItemGiverId");
        this.cooldownType = nbttagcompound.func_74762_e("igCooldownType");
        this.givingMethod = nbttagcompound.func_74762_e("igGivingMethod");
        this.cooldown = nbttagcompound.func_74762_e("igCooldown");
        this.lines = NBTTags.getStringList(nbttagcompound.func_150295_c("igLines", 10));
        this.inventory.setFromNBT(nbttagcompound.func_74775_l("igJobInventory"));
        if (this.itemGiverId == 0 && GlobalDataController.instance != null) {
            this.itemGiverId = GlobalDataController.instance.incrementItemGiverId();
        }
        this.availability.readFromNBT(nbttagcompound.func_74775_l("igAvailability"));
    }
    
    public NBTTagList newHashMapNBTList(final HashMap<String, Long> lines) {
        final NBTTagList nbttaglist = new NBTTagList();
        final HashMap<String, Long> lines2 = lines;
        for (final String s : lines2.keySet()) {
            final NBTTagCompound nbttagcompound = new NBTTagCompound();
            nbttagcompound.func_74778_a("Line", s);
            nbttagcompound.func_74772_a("Time", (long)lines.get(s));
            nbttaglist.func_74742_a((NBTBase)nbttagcompound);
        }
        return nbttaglist;
    }
    
    public HashMap<String, Long> getNBTLines(final NBTTagList tagList) {
        final HashMap<String, Long> map = new HashMap<String, Long>();
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            final NBTTagCompound nbttagcompound = tagList.func_150305_b(i);
            final String line = nbttagcompound.func_74779_i("Line");
            final long time = nbttagcompound.func_74763_f("Time");
            map.put(line, time);
        }
        return map;
    }
    
    private boolean giveItems(final EntityPlayer player) {
        final PlayerItemGiverData data = PlayerData.get(player).itemgiverData;
        if (!this.canPlayerInteract(data)) {
            return false;
        }
        final Vector<ItemStack> items = new Vector<ItemStack>();
        Vector<ItemStack> toGive = new Vector<ItemStack>();
        for (final ItemStack is : this.inventory.items) {
            if (!is.func_190926_b()) {
                items.add(is.func_77946_l());
            }
        }
        if (items.isEmpty()) {
            return false;
        }
        if (this.isAllGiver()) {
            toGive = items;
        }
        else if (this.isRemainingGiver()) {
            for (final ItemStack is : items) {
                if (!this.playerHasItem(player, is.func_77973_b())) {
                    toGive.add(is);
                }
            }
        }
        else if (this.isRandomGiver()) {
            toGive.add(items.get(this.npc.field_70170_p.field_73012_v.nextInt(items.size())).func_77946_l());
        }
        else if (this.isGiverWhenNotOwnedAny()) {
            boolean ownsItems = false;
            for (final ItemStack is2 : items) {
                if (this.playerHasItem(player, is2.func_77973_b())) {
                    ownsItems = true;
                    break;
                }
            }
            if (ownsItems) {
                return false;
            }
            toGive = items;
        }
        else if (this.isChainedGiver()) {
            final int itemIndex = data.getItemIndex(this);
            int i = 0;
            for (final ItemStack item : this.inventory.items) {
                if (i == itemIndex) {
                    toGive.add(item);
                    break;
                }
                ++i;
            }
        }
        if (toGive.isEmpty()) {
            return false;
        }
        if (this.givePlayerItems(player, toGive)) {
            if (!this.lines.isEmpty()) {
                this.npc.say(player, new Line(this.lines.get(this.npc.func_70681_au().nextInt(this.lines.size()))));
            }
            if (this.isDaily()) {
                data.setTime(this, this.getDay());
            }
            else {
                data.setTime(this, System.currentTimeMillis());
            }
            if (this.isChainedGiver()) {
                data.setItemIndex(this, (data.getItemIndex(this) + 1) % this.inventory.items.size());
            }
            return true;
        }
        return false;
    }
    
    private int getDay() {
        return (int)(this.npc.field_70170_p.func_82737_E() / 24000L);
    }
    
    private boolean canPlayerInteract(final PlayerItemGiverData data) {
        if (this.inventory.items.isEmpty()) {
            return false;
        }
        if (this.isOnTimer()) {
            return !data.hasInteractedBefore(this) || data.getTime(this) + this.cooldown * 1000 < System.currentTimeMillis();
        }
        if (this.isGiveOnce()) {
            return !data.hasInteractedBefore(this);
        }
        return this.isDaily() && (!data.hasInteractedBefore(this) || this.getDay() > data.getTime(this));
    }
    
    private boolean givePlayerItems(final EntityPlayer player, final Vector<ItemStack> toGive) {
        if (toGive.isEmpty()) {
            return false;
        }
        if (this.freeInventorySlots(player) < toGive.size()) {
            return false;
        }
        for (final ItemStack is : toGive) {
            this.npc.givePlayerItem(player, is);
        }
        return true;
    }
    
    private boolean playerHasItem(final EntityPlayer player, final Item item) {
        for (final ItemStack is : player.field_71071_by.field_70462_a) {
            if (!is.func_190926_b() && is.func_77973_b() == item) {
                return true;
            }
        }
        for (final ItemStack is : player.field_71071_by.field_70460_b) {
            if (!is.func_190926_b() && is.func_77973_b() == item) {
                return true;
            }
        }
        return false;
    }
    
    private int freeInventorySlots(final EntityPlayer player) {
        int i = 0;
        for (final ItemStack is : player.field_71071_by.field_70462_a) {
            if (NoppesUtilServer.IsItemStackNull(is)) {
                ++i;
            }
        }
        return i;
    }
    
    private boolean isRandomGiver() {
        return this.givingMethod == 0;
    }
    
    private boolean isAllGiver() {
        return this.givingMethod == 1;
    }
    
    private boolean isRemainingGiver() {
        return this.givingMethod == 2;
    }
    
    private boolean isGiverWhenNotOwnedAny() {
        return this.givingMethod == 3;
    }
    
    private boolean isChainedGiver() {
        return this.givingMethod == 4;
    }
    
    public boolean isOnTimer() {
        return this.cooldownType == 0;
    }
    
    private boolean isGiveOnce() {
        return this.cooldownType == 1;
    }
    
    private boolean isDaily() {
        return this.cooldownType == 2;
    }
    
    @Override
    public boolean aiShouldExecute() {
        if (this.npc.isAttacking()) {
            return false;
        }
        --this.ticks;
        if (this.ticks > 0) {
            return false;
        }
        this.ticks = 10;
        (this.toCheck = this.npc.field_70170_p.func_72872_a((Class)EntityPlayer.class, this.npc.func_174813_aQ().func_72314_b(3.0, 3.0, 3.0))).removeAll(this.recentlyChecked);
        final List<EntityPlayer> listMax = this.npc.field_70170_p.func_72872_a((Class)EntityPlayer.class, this.npc.func_174813_aQ().func_72314_b(10.0, 10.0, 10.0));
        this.recentlyChecked.retainAll(listMax);
        this.recentlyChecked.addAll(this.toCheck);
        return this.toCheck.size() > 0;
    }
    
    @Override
    public boolean aiContinueExecute() {
        return false;
    }
    
    @Override
    public void aiStartExecuting() {
        for (final EntityPlayer player : this.toCheck) {
            if (this.npc.canSee((Entity)player) && this.availability.isAvailable(player)) {
                this.recentlyChecked.add(player);
                this.interact(player);
            }
        }
    }
    
    @Override
    public void killed() {
    }
    
    private boolean interact(final EntityPlayer player) {
        if (!this.giveItems(player)) {
            this.npc.say(player, this.npc.advanced.getInteractLine());
        }
        return true;
    }
    
    @Override
    public void delete() {
    }
}
