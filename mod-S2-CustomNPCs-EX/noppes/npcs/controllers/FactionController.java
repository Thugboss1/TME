// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers;

import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import noppes.npcs.api.handler.data.IFaction;
import noppes.npcs.Server;
import noppes.npcs.constants.EnumPacketClient;
import noppes.npcs.LogWriter;
import java.io.OutputStream;
import java.io.FileOutputStream;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.IOException;
import java.io.DataInputStream;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import java.io.FileInputStream;
import noppes.npcs.EventHooks;
import java.io.File;
import noppes.npcs.CustomNpcs;
import noppes.npcs.controllers.data.Faction;
import java.util.HashMap;
import noppes.npcs.api.handler.IFactionHandler;

public class FactionController implements IFactionHandler
{
    public HashMap<Integer, Faction> factionsSync;
    public HashMap<Integer, Faction> factions;
    public static FactionController instance;
    private int lastUsedID;
    
    public FactionController() {
        this.factionsSync = new HashMap<Integer, Faction>();
        this.factions = new HashMap<Integer, Faction>();
        this.lastUsedID = 0;
        FactionController.instance = this;
        this.factions.put(0, new Faction(0, "Friendly", 56576, 2000));
        this.factions.put(1, new Faction(1, "Neutral", 15916288, 1000));
        this.factions.put(2, new Faction(2, "Aggressive", 14483456, 0));
    }
    
    public void load() {
        this.factions = new HashMap<Integer, Faction>();
        this.lastUsedID = 0;
        try {
            final File saveDir = CustomNpcs.getWorldSaveDirectory();
            if (saveDir == null) {
                return;
            }
            try {
                final File file = new File(saveDir, "factions.dat");
                if (file.exists()) {
                    this.loadFactionsFile(file);
                }
            }
            catch (final Exception e) {
                try {
                    final File file2 = new File(saveDir, "factions.dat_old");
                    if (file2.exists()) {
                        this.loadFactionsFile(file2);
                    }
                }
                catch (final Exception ex) {}
            }
        }
        finally {
            EventHooks.onGlobalFactionsLoaded(this);
            if (this.factions.isEmpty()) {
                this.factions.put(0, new Faction(0, "Friendly", 56576, 2000));
                this.factions.put(1, new Faction(1, "Neutral", 15916288, 1000));
                this.factions.put(2, new Faction(2, "Aggressive", 14483456, 0));
            }
        }
    }
    
    private void loadFactionsFile(final File file) throws IOException {
        final DataInputStream var1 = new DataInputStream(new BufferedInputStream(new GZIPInputStream(new FileInputStream(file))));
        this.loadFactions(var1);
        var1.close();
    }
    
    public void loadFactions(final DataInputStream stream) throws IOException {
        final HashMap<Integer, Faction> factions = new HashMap<Integer, Faction>();
        final NBTTagCompound nbttagcompound1 = CompressedStreamTools.func_74794_a(stream);
        this.lastUsedID = nbttagcompound1.func_74762_e("lastID");
        final NBTTagList list = nbttagcompound1.func_150295_c("NPCFactions", 10);
        if (list != null) {
            for (int i = 0; i < list.func_74745_c(); ++i) {
                final NBTTagCompound nbttagcompound2 = list.func_150305_b(i);
                final Faction faction = new Faction();
                faction.readNBT(nbttagcompound2);
                factions.put(faction.id, faction);
            }
        }
        this.factions = factions;
    }
    
    public NBTTagCompound getNBT() {
        final NBTTagList list = new NBTTagList();
        for (final int slot : this.factions.keySet()) {
            final Faction faction = this.factions.get(slot);
            final NBTTagCompound nbtfactions = new NBTTagCompound();
            faction.writeNBT(nbtfactions);
            list.func_74742_a((NBTBase)nbtfactions);
        }
        final NBTTagCompound nbttagcompound = new NBTTagCompound();
        nbttagcompound.func_74768_a("lastID", this.lastUsedID);
        nbttagcompound.func_74782_a("NPCFactions", (NBTBase)list);
        return nbttagcompound;
    }
    
    public void saveFactions() {
        try {
            final File saveDir = CustomNpcs.getWorldSaveDirectory();
            final File file = new File(saveDir, "factions.dat_new");
            final File file2 = new File(saveDir, "factions.dat_old");
            final File file3 = new File(saveDir, "factions.dat");
            CompressedStreamTools.func_74799_a(this.getNBT(), (OutputStream)new FileOutputStream(file));
            if (file2.exists()) {
                file2.delete();
            }
            file3.renameTo(file2);
            if (file3.exists()) {
                file3.delete();
            }
            file.renameTo(file3);
            if (file.exists()) {
                file.delete();
            }
        }
        catch (final Exception e) {
            LogWriter.except(e);
        }
    }
    
    public Faction getFaction(final int faction) {
        return this.factions.get(faction);
    }
    
    public void saveFaction(final Faction faction) {
        if (faction.id < 0) {
            faction.id = this.getUnusedId();
            while (this.hasName(faction.name)) {
                faction.name += "_";
            }
        }
        else {
            final Faction existing = this.factions.get(faction.id);
            if (existing != null && !existing.name.equals(faction.name)) {
                while (this.hasName(faction.name)) {
                    faction.name += "_";
                }
            }
        }
        this.factions.remove(faction.id);
        this.factions.put(faction.id, faction);
        Server.sendToAll(CustomNpcs.Server, EnumPacketClient.SYNC_UPDATE, 1, faction.writeNBT(new NBTTagCompound()));
        this.saveFactions();
    }
    
    public int getUnusedId() {
        if (this.lastUsedID == 0) {
            for (final int catid : this.factions.keySet()) {
                if (catid > this.lastUsedID) {
                    this.lastUsedID = catid;
                }
            }
        }
        return ++this.lastUsedID;
    }
    
    @Override
    public IFaction delete(final int id) {
        if (id < 0 || this.factions.size() <= 1) {
            return null;
        }
        final Faction faction = this.factions.remove(id);
        if (faction == null) {
            return null;
        }
        this.saveFactions();
        faction.id = -1;
        Server.sendToAll(CustomNpcs.Server, EnumPacketClient.SYNC_REMOVE, 1, id);
        return faction;
    }
    
    public int getFirstFactionId() {
        return this.factions.keySet().iterator().next();
    }
    
    public Faction getFirstFaction() {
        return this.factions.values().iterator().next();
    }
    
    public boolean hasName(final String newName) {
        if (newName.trim().isEmpty()) {
            return true;
        }
        for (final Faction faction : this.factions.values()) {
            if (faction.name.equals(newName)) {
                return true;
            }
        }
        return false;
    }
    
    public Faction getFactionFromName(final String factioname) {
        for (final Map.Entry<Integer, Faction> entryfaction : this.factions.entrySet()) {
            if (entryfaction.getValue().name.equalsIgnoreCase(factioname)) {
                return entryfaction.getValue();
            }
        }
        return null;
    }
    
    public String[] getNames() {
        final String[] names = new String[this.factions.size()];
        int i = 0;
        for (final Faction faction : this.factions.values()) {
            names[i] = faction.name.toLowerCase();
            ++i;
        }
        return names;
    }
    
    @Override
    public List<IFaction> list() {
        return new ArrayList<IFaction>(this.factions.values());
    }
    
    @Override
    public IFaction create(String name, final int color) {
        final Faction faction = new Faction();
        while (this.hasName(name)) {
            name += "_";
        }
        faction.name = name;
        faction.color = color;
        this.saveFaction(faction);
        return faction;
    }
    
    @Override
    public IFaction get(final int id) {
        return this.factions.get(id);
    }
    
    static {
        FactionController.instance = new FactionController();
    }
}
