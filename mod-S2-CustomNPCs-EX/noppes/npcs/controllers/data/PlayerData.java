// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers.data;

import java.io.InputStream;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.FileInputStream;
import noppes.npcs.util.CustomNPCsScheduler;
import noppes.npcs.LogWriter;
import noppes.npcs.util.NBTJsonUtil;
import java.io.File;
import noppes.npcs.CustomNpcs;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTBase;
import net.minecraft.entity.Entity;
import noppes.npcs.roles.RoleCompanion;
import noppes.npcs.entity.EntityCustomNpc;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.entity.data.DataTimers;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;

public class PlayerData implements ICapabilityProvider
{
    @CapabilityInject(PlayerData.class)
    public static Capability<PlayerData> PLAYERDATA_CAPABILITY;
    public PlayerDialogData dialogData;
    public PlayerBankData bankData;
    public PlayerQuestData questData;
    public PlayerTransportData transportData;
    public PlayerFactionData factionData;
    public PlayerItemGiverData itemgiverData;
    public PlayerMailData mailData;
    public PlayerScriptData scriptData;
    public DataTimers timers;
    public EntityNPCInterface editingNpc;
    public NBTTagCompound cloned;
    public NBTTagCompound scriptStoreddata;
    public EntityPlayer player;
    public String playername;
    public String uuid;
    private EntityNPCInterface activeCompanion;
    public int companionID;
    public int playerLevel;
    public boolean updateClient;
    public int dialogId;
    private static final ResourceLocation key;
    
    public PlayerData() {
        this.dialogData = new PlayerDialogData();
        this.bankData = new PlayerBankData();
        this.questData = new PlayerQuestData();
        this.transportData = new PlayerTransportData();
        this.factionData = new PlayerFactionData();
        this.itemgiverData = new PlayerItemGiverData();
        this.mailData = new PlayerMailData();
        this.timers = new DataTimers(this);
        this.scriptStoreddata = new NBTTagCompound();
        this.playername = "";
        this.uuid = "";
        this.activeCompanion = null;
        this.companionID = 0;
        this.playerLevel = 0;
        this.updateClient = false;
        this.dialogId = -1;
    }
    
    public void setNBT(final NBTTagCompound data) {
        this.dialogData.loadNBTData(data);
        this.bankData.loadNBTData(data);
        this.questData.loadNBTData(data);
        this.transportData.loadNBTData(data);
        this.factionData.loadNBTData(data);
        this.itemgiverData.loadNBTData(data);
        this.mailData.loadNBTData(data);
        this.timers.readFromNBT(data);
        if (this.player != null) {
            this.playername = this.player.func_70005_c_();
            this.uuid = this.player.getPersistentID().toString();
        }
        else {
            this.playername = data.func_74779_i("PlayerName");
            this.uuid = data.func_74779_i("UUID");
        }
        this.companionID = data.func_74762_e("PlayerCompanionId");
        if (data.func_74764_b("PlayerCompanion") && !this.hasCompanion()) {
            final EntityCustomNpc npc = new EntityCustomNpc(this.player.field_70170_p);
            npc.func_70037_a(data.func_74775_l("PlayerCompanion"));
            npc.func_70107_b(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v);
            if (npc.advanced.role == 6) {
                this.setCompanion(npc);
                ((RoleCompanion)npc.roleInterface).setSitting(false);
                this.player.field_70170_p.func_72838_d((Entity)npc);
            }
        }
        this.scriptStoreddata = data.func_74775_l("ScriptStoreddata");
    }
    
    public NBTTagCompound getSyncNBT() {
        final NBTTagCompound compound = new NBTTagCompound();
        this.dialogData.saveNBTData(compound);
        this.questData.saveNBTData(compound);
        this.factionData.saveNBTData(compound);
        return compound;
    }
    
    public NBTTagCompound getNBT() {
        if (this.player != null) {
            this.playername = this.player.func_70005_c_();
            this.uuid = this.player.getPersistentID().toString();
        }
        final NBTTagCompound compound = new NBTTagCompound();
        this.dialogData.saveNBTData(compound);
        this.bankData.saveNBTData(compound);
        this.questData.saveNBTData(compound);
        this.transportData.saveNBTData(compound);
        this.factionData.saveNBTData(compound);
        this.itemgiverData.saveNBTData(compound);
        this.mailData.saveNBTData(compound);
        this.timers.writeToNBT(compound);
        compound.func_74778_a("PlayerName", this.playername);
        compound.func_74778_a("UUID", this.uuid);
        compound.func_74768_a("PlayerCompanionId", this.companionID);
        compound.func_74782_a("ScriptStoreddata", (NBTBase)this.scriptStoreddata);
        if (this.hasCompanion()) {
            final NBTTagCompound nbt = new NBTTagCompound();
            if (this.activeCompanion.func_184198_c(nbt)) {
                compound.func_74782_a("PlayerCompanion", (NBTBase)nbt);
            }
        }
        return compound;
    }
    
    public boolean hasCompanion() {
        return this.activeCompanion != null && !this.activeCompanion.field_70128_L;
    }
    
    public void setCompanion(final EntityNPCInterface npc) {
        if (npc != null && npc.advanced.role != 6) {
            return;
        }
        ++this.companionID;
        if ((this.activeCompanion = npc) != null) {
            ((RoleCompanion)npc.roleInterface).companionID = this.companionID;
        }
        this.save(false);
    }
    
    public void updateCompanion(final World world) {
        if (!this.hasCompanion() || world == this.activeCompanion.field_70170_p) {
            return;
        }
        final RoleCompanion role = (RoleCompanion)this.activeCompanion.roleInterface;
        role.owner = this.player;
        if (!role.isFollowing()) {
            return;
        }
        final NBTTagCompound nbt = new NBTTagCompound();
        this.activeCompanion.func_184198_c(nbt);
        this.activeCompanion.field_70128_L = true;
        final EntityCustomNpc npc = new EntityCustomNpc(world);
        npc.func_70037_a(nbt);
        npc.func_70107_b(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v);
        this.setCompanion(npc);
        ((RoleCompanion)npc.roleInterface).setSitting(false);
        world.func_72838_d((Entity)npc);
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return capability == PlayerData.PLAYERDATA_CAPABILITY;
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (this.hasCapability(capability, facing)) {
            return (T)this;
        }
        return null;
    }
    
    public static void register(final AttachCapabilitiesEvent<Entity> event) {
        if (event.getObject() instanceof EntityPlayer) {
            event.addCapability(PlayerData.key, (ICapabilityProvider)new PlayerData());
        }
    }
    
    public synchronized void save(final boolean update) {
        final NBTTagCompound compound = this.getNBT();
        final String filename = this.uuid + ".json";
        CustomNPCsScheduler.runTack(() -> {
            try {
                final File saveDir = CustomNpcs.getWorldSaveDirectory("playerdata");
                new File(saveDir, filename + "_new");
                final File file3;
                final File file = file3;
                final File file2 = new File(saveDir, filename);
                NBTJsonUtil.SaveFile(file, compound);
                if (file2.exists()) {
                    file2.delete();
                }
                file.renameTo(file2);
            }
            catch (final Exception e) {
                LogWriter.except(e);
            }
            return;
        });
        if (update) {
            this.updateClient = true;
        }
    }
    
    public static NBTTagCompound loadPlayerDataOld(final String player) {
        final File saveDir = CustomNpcs.getWorldSaveDirectory("playerdata");
        String filename = player;
        if (filename.isEmpty()) {
            filename = "noplayername";
        }
        filename += ".dat";
        try {
            File file = new File(saveDir, filename);
            if (file.exists()) {
                final NBTTagCompound comp = CompressedStreamTools.func_74796_a((InputStream)new FileInputStream(file));
                file.delete();
                file = new File(saveDir, filename + "_old");
                if (file.exists()) {
                    file.delete();
                }
                return comp;
            }
        }
        catch (final Exception e) {
            LogWriter.except(e);
        }
        try {
            final File file = new File(saveDir, filename + "_old");
            if (file.exists()) {
                return CompressedStreamTools.func_74796_a((InputStream)new FileInputStream(file));
            }
        }
        catch (final Exception e) {
            LogWriter.except(e);
        }
        return new NBTTagCompound();
    }
    
    public static NBTTagCompound loadPlayerData(final String player) {
        final File saveDir = CustomNpcs.getWorldSaveDirectory("playerdata");
        String filename = player;
        if (filename.isEmpty()) {
            filename = "noplayername";
        }
        filename += ".json";
        File file = null;
        try {
            file = new File(saveDir, filename);
            if (file.exists()) {
                return NBTJsonUtil.LoadFile(file);
            }
        }
        catch (final Exception e) {
            LogWriter.error("Error loading: " + file.getAbsolutePath(), e);
        }
        return new NBTTagCompound();
    }
    
    public static PlayerData get(final EntityPlayer player) {
        if (player.field_70170_p.field_72995_K) {
            return CustomNpcs.proxy.getPlayerData(player);
        }
        final PlayerData data = (PlayerData)player.getCapability((Capability)PlayerData.PLAYERDATA_CAPABILITY, (EnumFacing)null);
        if (data.player == null) {
            data.player = player;
            data.playerLevel = player.field_71068_ca;
            data.scriptData = new PlayerScriptData(player);
            NBTTagCompound compound = loadPlayerData(player.getPersistentID().toString());
            if (compound.func_82582_d()) {
                compound = loadPlayerDataOld(player.func_70005_c_());
            }
            data.setNBT(compound);
        }
        return data;
    }
    
    static {
        PlayerData.PLAYERDATA_CAPABILITY = null;
        key = new ResourceLocation("customnpcs", "playerdata");
    }
}
