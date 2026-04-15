// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers;

import net.minecraft.entity.EntityList;
import net.minecraft.entity.Entity;
import noppes.npcs.api.NpcAPI;
import net.minecraft.world.World;
import noppes.npcs.NoppesUtilServer;
import noppes.npcs.api.CustomNPCsException;
import noppes.npcs.api.entity.IEntity;
import noppes.npcs.api.IWorld;
import net.minecraft.nbt.NBTBase;
import java.util.ArrayList;
import java.util.List;
import noppes.npcs.util.NBTJsonUtil;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.command.ICommandSender;
import net.minecraft.nbt.NBTTagList;
import java.io.InputStream;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.FileInputStream;
import java.util.HashMap;
import noppes.npcs.CustomNpcs;
import java.util.Iterator;
import noppes.npcs.LogWriter;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Map;
import java.io.File;
import noppes.npcs.api.handler.ICloneHandler;

public class ServerCloneController implements ICloneHandler
{
    public static ServerCloneController Instance;
    
    public ServerCloneController() {
        this.loadClones();
    }
    
    private void loadClones() {
        try {
            final File dir = new File(this.getDir(), "..");
            File file = new File(dir, "clonednpcs.dat");
            if (file.exists()) {
                final Map<Integer, Map<String, NBTTagCompound>> clones = this.loadOldClones(file);
                file.delete();
                file = new File(dir, "clonednpcs.dat_old");
                if (file.exists()) {
                    file.delete();
                }
                for (final int tab : clones.keySet()) {
                    final Map<String, NBTTagCompound> map = clones.get(tab);
                    for (final String name : map.keySet()) {
                        this.saveClone(tab, name, map.get(name));
                    }
                }
            }
        }
        catch (final Exception e) {
            LogWriter.except(e);
        }
    }
    
    public File getDir() {
        final File dir = new File(CustomNpcs.getWorldSaveDirectory(), "clones");
        if (!dir.exists()) {
            dir.mkdir();
        }
        return dir;
    }
    
    private Map<Integer, Map<String, NBTTagCompound>> loadOldClones(final File file) throws Exception {
        final Map<Integer, Map<String, NBTTagCompound>> clones = new HashMap<Integer, Map<String, NBTTagCompound>>();
        final NBTTagCompound nbttagcompound1 = CompressedStreamTools.func_74796_a((InputStream)new FileInputStream(file));
        final NBTTagList list = nbttagcompound1.func_150295_c("Data", 10);
        if (list == null) {
            return clones;
        }
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound compound = list.func_150305_b(i);
            if (!compound.func_74764_b("ClonedTab")) {
                compound.func_74768_a("ClonedTab", 1);
            }
            Map<String, NBTTagCompound> tab = clones.get(compound.func_74762_e("ClonedTab"));
            if (tab == null) {
                clones.put(compound.func_74762_e("ClonedTab"), tab = new HashMap<String, NBTTagCompound>());
            }
            String name = compound.func_74779_i("ClonedName");
            for (int number = 1; tab.containsKey(name); name = String.format("%s%s", compound.func_74779_i("ClonedName"), number)) {
                ++number;
            }
            compound.func_82580_o("ClonedName");
            compound.func_82580_o("ClonedTab");
            compound.func_82580_o("ClonedDate");
            this.cleanTags(compound);
            tab.put(name, compound);
        }
        return clones;
    }
    
    public NBTTagCompound getCloneData(final ICommandSender player, final String name, final int tab) {
        final File file = new File(new File(this.getDir(), tab + ""), name + ".json");
        if (!file.exists()) {
            if (player != null) {
                player.func_145747_a((ITextComponent)new TextComponentString("Could not find clone file"));
            }
            return null;
        }
        try {
            return NBTJsonUtil.LoadFile(file);
        }
        catch (final Exception e) {
            LogWriter.error("Error loading: " + file.getAbsolutePath(), e);
            if (player != null) {
                player.func_145747_a((ITextComponent)new TextComponentString(e.getMessage()));
            }
            return null;
        }
    }
    
    public void saveClone(final int tab, final String name, final NBTTagCompound compound) {
        try {
            final File dir = new File(this.getDir(), tab + "");
            if (!dir.exists()) {
                dir.mkdir();
            }
            final String filename = name + ".json";
            final File file = new File(dir, filename + "_new");
            final File file2 = new File(dir, filename);
            NBTJsonUtil.SaveFile(file, compound);
            if (file2.exists()) {
                file2.delete();
            }
            file.renameTo(file2);
        }
        catch (final Exception e) {
            LogWriter.except(e);
        }
    }
    
    public List<String> getClones(final int tab) {
        final List<String> list = new ArrayList<String>();
        final File dir = new File(this.getDir(), tab + "");
        if (!dir.exists() || !dir.isDirectory()) {
            return list;
        }
        for (final String file : dir.list()) {
            if (file.endsWith(".json")) {
                list.add(file.substring(0, file.length() - 5));
            }
        }
        return list;
    }
    
    public boolean removeClone(final String name, final int tab) {
        final File file = new File(new File(this.getDir(), tab + ""), name + ".json");
        if (!file.exists()) {
            return false;
        }
        file.delete();
        return true;
    }
    
    public String addClone(final NBTTagCompound nbttagcompound, final String name, final int tab) {
        this.cleanTags(nbttagcompound);
        this.saveClone(tab, name, nbttagcompound);
        return name;
    }
    
    public void cleanTags(final NBTTagCompound nbttagcompound) {
        if (nbttagcompound.func_74764_b("ItemGiverId")) {
            nbttagcompound.func_74768_a("ItemGiverId", 0);
        }
        if (nbttagcompound.func_74764_b("TransporterId")) {
            nbttagcompound.func_74768_a("TransporterId", -1);
        }
        nbttagcompound.func_82580_o("StartPosNew");
        nbttagcompound.func_82580_o("StartPos");
        nbttagcompound.func_82580_o("MovingPathNew");
        nbttagcompound.func_82580_o("Pos");
        nbttagcompound.func_82580_o("Riding");
        nbttagcompound.func_82580_o("UUID");
        nbttagcompound.func_82580_o("UUIDMost");
        nbttagcompound.func_82580_o("UUIDLeast");
        if (!nbttagcompound.func_74764_b("ModRev")) {
            nbttagcompound.func_74768_a("ModRev", 1);
        }
        if (nbttagcompound.func_74764_b("TransformRole")) {
            final NBTTagCompound adv = nbttagcompound.func_74775_l("TransformRole");
            adv.func_74768_a("TransporterId", -1);
            nbttagcompound.func_74782_a("TransformRole", (NBTBase)adv);
        }
        if (nbttagcompound.func_74764_b("TransformJob")) {
            final NBTTagCompound adv = nbttagcompound.func_74775_l("TransformJob");
            adv.func_74768_a("ItemGiverId", 0);
            nbttagcompound.func_74782_a("TransformJob", (NBTBase)adv);
        }
        if (nbttagcompound.func_74764_b("TransformAI")) {
            final NBTTagCompound adv = nbttagcompound.func_74775_l("TransformAI");
            adv.func_82580_o("StartPosNew");
            adv.func_82580_o("StartPos");
            adv.func_82580_o("MovingPathNew");
            nbttagcompound.func_74782_a("TransformAI", (NBTBase)adv);
        }
        if (nbttagcompound.func_74764_b("id")) {
            String id = nbttagcompound.func_74779_i("id");
            id = id.replace("customnpcs.", "customnpcs:");
            nbttagcompound.func_74778_a("id", id);
        }
    }
    
    @Override
    public IEntity spawn(final double x, final double y, final double z, final int tab, final String name, final IWorld world) {
        final NBTTagCompound compound = this.getCloneData(null, name, tab);
        if (compound == null) {
            throw new CustomNPCsException("Unknown clone tab:" + tab + " name:" + name, new Object[0]);
        }
        final Entity entity = NoppesUtilServer.spawnClone(compound, x, y, z, (World)world.getMCWorld());
        if (entity == null) {
            return null;
        }
        return NpcAPI.Instance().getIEntity(entity);
    }
    
    @Override
    public IEntity get(final int tab, final String name, final IWorld world) {
        final NBTTagCompound compound = this.getCloneData(null, name, tab);
        if (compound == null) {
            throw new CustomNPCsException("Unknown clone tab:" + tab + " name:" + name, new Object[0]);
        }
        ServerCloneController.Instance.cleanTags(compound);
        final Entity entity = EntityList.func_75615_a(compound, (World)world.getMCWorld());
        if (entity == null) {
            return null;
        }
        return NpcAPI.Instance().getIEntity(entity);
    }
    
    @Override
    public void set(final int tab, final String name, final IEntity entity) {
        final NBTTagCompound compound = new NBTTagCompound();
        if (!entity.getMCEntity().func_184198_c(compound)) {
            throw new CustomNPCsException("Cannot save dead entities", new Object[0]);
        }
        this.cleanTags(compound);
        this.saveClone(tab, name, compound);
    }
    
    @Override
    public void remove(final int tab, final String name) {
        this.removeClone(name, tab);
    }
}
