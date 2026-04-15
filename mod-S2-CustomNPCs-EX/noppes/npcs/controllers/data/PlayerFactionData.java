// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers.data;

import noppes.npcs.EventHooks;
import noppes.npcs.api.handler.data.IFaction;
import noppes.npcs.api.entity.IPlayer;
import noppes.npcs.api.event.PlayerEvent;
import net.minecraft.entity.Entity;
import noppes.npcs.api.NpcAPI;
import noppes.npcs.api.wrapper.PlayerWrapper;
import noppes.npcs.controllers.FactionController;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.HashMap;

public class PlayerFactionData
{
    public HashMap<Integer, Integer> factionData;
    
    public PlayerFactionData() {
        this.factionData = new HashMap<Integer, Integer>();
    }
    
    public void loadNBTData(final NBTTagCompound compound) {
        final HashMap<Integer, Integer> factionData = new HashMap<Integer, Integer>();
        if (compound == null) {
            return;
        }
        final NBTTagList list = compound.func_150295_c("FactionData", 10);
        if (list == null) {
            return;
        }
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound nbttagcompound = list.func_150305_b(i);
            factionData.put(nbttagcompound.func_74762_e("Faction"), nbttagcompound.func_74762_e("Points"));
        }
        this.factionData = factionData;
    }
    
    public void saveNBTData(final NBTTagCompound compound) {
        final NBTTagList list = new NBTTagList();
        for (final int faction : this.factionData.keySet()) {
            final NBTTagCompound nbttagcompound = new NBTTagCompound();
            nbttagcompound.func_74768_a("Faction", faction);
            nbttagcompound.func_74768_a("Points", (int)this.factionData.get(faction));
            list.func_74742_a((NBTBase)nbttagcompound);
        }
        compound.func_74782_a("FactionData", (NBTBase)list);
    }
    
    public int getFactionPoints(final EntityPlayer player, final int factionId) {
        final Faction faction = FactionController.instance.getFaction(factionId);
        if (faction == null) {
            return 0;
        }
        if (!this.factionData.containsKey(factionId)) {
            if (player.field_70170_p.field_72995_K) {
                return faction.defaultPoints;
            }
            final PlayerScriptData handler = PlayerData.get(player).scriptData;
            final PlayerWrapper wrapper = (PlayerWrapper)NpcAPI.Instance().getIEntity((Entity)player);
            final PlayerEvent.FactionUpdateEvent event = new PlayerEvent.FactionUpdateEvent(wrapper, faction, faction.defaultPoints, true);
            EventHooks.OnPlayerFactionChange(handler, event);
            this.factionData.put(factionId, event.points);
        }
        return this.factionData.get(factionId);
    }
    
    public void increasePoints(final EntityPlayer player, final int factionId, final int points) {
        final Faction faction = FactionController.instance.getFaction(factionId);
        if (faction == null || player == null || player.field_70170_p.field_72995_K) {
            return;
        }
        final PlayerScriptData handler = PlayerData.get(player).scriptData;
        final PlayerWrapper wrapper = (PlayerWrapper)NpcAPI.Instance().getIEntity((Entity)player);
        if (!this.factionData.containsKey(factionId)) {
            final PlayerEvent.FactionUpdateEvent event = new PlayerEvent.FactionUpdateEvent(wrapper, faction, faction.defaultPoints, true);
            EventHooks.OnPlayerFactionChange(handler, event);
            this.factionData.put(factionId, event.points);
        }
        final PlayerEvent.FactionUpdateEvent event = new PlayerEvent.FactionUpdateEvent(wrapper, faction, points, false);
        EventHooks.OnPlayerFactionChange(handler, event);
        this.factionData.put(factionId, this.factionData.get(factionId) + points);
    }
    
    public NBTTagCompound getPlayerGuiData() {
        final NBTTagCompound compound = new NBTTagCompound();
        this.saveNBTData(compound);
        final NBTTagList list = new NBTTagList();
        for (final int id : this.factionData.keySet()) {
            final Faction faction = FactionController.instance.getFaction(id);
            if (faction != null) {
                if (faction.hideFaction) {
                    continue;
                }
                final NBTTagCompound com = new NBTTagCompound();
                faction.writeNBT(com);
                list.func_74742_a((NBTBase)com);
            }
        }
        compound.func_74782_a("FactionList", (NBTBase)list);
        return compound;
    }
}
