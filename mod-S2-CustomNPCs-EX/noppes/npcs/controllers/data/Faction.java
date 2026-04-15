// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers.data;

import noppes.npcs.controllers.FactionController;
import noppes.npcs.api.CustomNPCsException;
import java.util.Iterator;
import noppes.npcs.api.entity.ICustomNpc;
import noppes.npcs.api.entity.IPlayer;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTBase;
import java.util.Collection;
import noppes.npcs.NBTTags;
import net.minecraft.nbt.NBTTagCompound;
import java.util.HashSet;
import noppes.npcs.api.handler.data.IFaction;

public class Faction implements IFaction
{
    public String name;
    public int color;
    public HashSet<Integer> attackFactions;
    public int id;
    public int neutralPoints;
    public int friendlyPoints;
    public int defaultPoints;
    public boolean hideFaction;
    public boolean getsAttacked;
    
    public Faction() {
        this.name = "";
        this.color = Integer.parseInt("FF00", 16);
        this.id = -1;
        this.neutralPoints = 500;
        this.friendlyPoints = 1500;
        this.defaultPoints = 1000;
        this.hideFaction = false;
        this.getsAttacked = false;
        this.attackFactions = new HashSet<Integer>();
    }
    
    public Faction(final int id, final String name, final int color, final int defaultPoints) {
        this.name = "";
        this.color = Integer.parseInt("FF00", 16);
        this.id = -1;
        this.neutralPoints = 500;
        this.friendlyPoints = 1500;
        this.defaultPoints = 1000;
        this.hideFaction = false;
        this.getsAttacked = false;
        this.name = name;
        this.color = color;
        this.defaultPoints = defaultPoints;
        this.id = id;
        this.attackFactions = new HashSet<Integer>();
    }
    
    public static String formatName(String name) {
        name = name.toLowerCase().trim();
        return name.substring(0, 1).toUpperCase() + name.substring(1);
    }
    
    public void readNBT(final NBTTagCompound compound) {
        this.name = compound.func_74779_i("Name");
        this.color = compound.func_74762_e("Color");
        this.id = compound.func_74762_e("Slot");
        this.neutralPoints = compound.func_74762_e("NeutralPoints");
        this.friendlyPoints = compound.func_74762_e("FriendlyPoints");
        this.defaultPoints = compound.func_74762_e("DefaultPoints");
        this.hideFaction = compound.func_74767_n("HideFaction");
        this.getsAttacked = compound.func_74767_n("GetsAttacked");
        this.attackFactions = NBTTags.getIntegerSet(compound.func_150295_c("AttackFactions", 10));
    }
    
    public NBTTagCompound writeNBT(final NBTTagCompound compound) {
        compound.func_74768_a("Slot", this.id);
        compound.func_74778_a("Name", this.name);
        compound.func_74768_a("Color", this.color);
        compound.func_74768_a("NeutralPoints", this.neutralPoints);
        compound.func_74768_a("FriendlyPoints", this.friendlyPoints);
        compound.func_74768_a("DefaultPoints", this.defaultPoints);
        compound.func_74757_a("HideFaction", this.hideFaction);
        compound.func_74757_a("GetsAttacked", this.getsAttacked);
        compound.func_74782_a("AttackFactions", (NBTBase)NBTTags.nbtIntegerCollection(this.attackFactions));
        return compound;
    }
    
    public boolean isFriendlyToPlayer(final EntityPlayer player) {
        final PlayerFactionData data = PlayerData.get(player).factionData;
        return data.getFactionPoints(player, this.id) >= this.friendlyPoints;
    }
    
    public boolean isAggressiveToPlayer(final EntityPlayer player) {
        if (player.field_71075_bZ.field_75098_d) {
            return false;
        }
        final PlayerFactionData data = PlayerData.get(player).factionData;
        return data.getFactionPoints(player, this.id) < this.neutralPoints;
    }
    
    public boolean isNeutralToPlayer(final EntityPlayer player) {
        final PlayerFactionData data = PlayerData.get(player).factionData;
        final int points = data.getFactionPoints(player, this.id);
        return points >= this.neutralPoints && points < this.friendlyPoints;
    }
    
    public boolean isAggressiveToNpc(final EntityNPCInterface entity) {
        return this.attackFactions.contains(entity.faction.id);
    }
    
    @Override
    public int getId() {
        return this.id;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public int getDefaultPoints() {
        return this.defaultPoints;
    }
    
    @Override
    public int getColor() {
        return this.color;
    }
    
    @Override
    public int playerStatus(final IPlayer player) {
        final PlayerFactionData data = PlayerData.get(player.getMCEntity()).factionData;
        final int points = data.getFactionPoints(player.getMCEntity(), this.id);
        if (points >= this.friendlyPoints) {
            return 1;
        }
        if (points < this.neutralPoints) {
            return -1;
        }
        return 0;
    }
    
    @Override
    public boolean hostileToNpc(final ICustomNpc npc) {
        return this.attackFactions.contains(npc.getFaction().getId());
    }
    
    @Override
    public void setDefaultPoints(final int points) {
        this.defaultPoints = points;
    }
    
    @Override
    public boolean hostileToFaction(final int factionId) {
        return this.attackFactions.contains(factionId);
    }
    
    @Override
    public int[] getHostileList() {
        final int[] a = new int[this.attackFactions.size()];
        int i = 0;
        for (final Integer val : this.attackFactions) {
            a[i++] = val;
        }
        return a;
    }
    
    @Override
    public void addHostile(final int id) {
        if (this.attackFactions.contains(id)) {
            throw new CustomNPCsException("Faction " + this.id + " is already hostile to " + id, new Object[0]);
        }
        this.attackFactions.add(id);
    }
    
    @Override
    public void removeHostile(final int id) {
        this.attackFactions.remove(id);
    }
    
    @Override
    public boolean hasHostile(final int id) {
        return this.attackFactions.contains(id);
    }
    
    @Override
    public boolean getIsHidden() {
        return this.hideFaction;
    }
    
    @Override
    public void setIsHidden(final boolean bo) {
        this.hideFaction = bo;
    }
    
    @Override
    public boolean getAttackedByMobs() {
        return this.getsAttacked;
    }
    
    @Override
    public void setAttackedByMobs(final boolean bo) {
        this.getsAttacked = bo;
    }
    
    @Override
    public void save() {
        FactionController.instance.saveFaction(this);
    }
}
