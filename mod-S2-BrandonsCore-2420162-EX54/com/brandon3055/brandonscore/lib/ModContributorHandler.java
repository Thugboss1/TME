// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib;

import net.minecraftforge.fml.common.FMLCommonHandler;
import com.google.gson.JsonPrimitive;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.JsonToNBT;
import com.google.gson.internal.Streams;
import java.io.Writer;
import com.google.gson.stream.JsonWriter;
import java.io.FileWriter;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import com.brandon3055.brandonscore.network.PacketContributor;
import com.brandon3055.brandonscore.BrandonsCore;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import java.util.Iterator;
import com.google.gson.JsonObject;
import java.io.Closeable;
import org.apache.commons.io.IOUtils;
import com.google.gson.JsonElement;
import java.io.Reader;
import com.google.gson.stream.JsonReader;
import java.io.FileReader;
import com.google.gson.JsonParser;
import java.io.FileNotFoundException;
import com.brandon3055.brandonscore.utils.LogHelperBC;
import javax.annotation.Nullable;
import com.google.common.base.Charsets;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.MinecraftForge;
import com.brandon3055.brandonscore.handlers.FileHandler;
import java.util.HashMap;
import java.util.UUID;
import java.io.File;
import java.util.Map;

public class ModContributorHandler
{
    public static final Map<String, ModContributorHandler> MOD_CONTRIBUTOR_HANDLERS;
    private final String modid;
    private final String url;
    private boolean downloadComplete;
    private boolean downloadFailed;
    private ThreadFileDownloader downloader;
    private File contributorFile;
    private File fileDirectory;
    public boolean allowOfflineMode;
    private Map<String, ContributorData> nameContributorDataMap;
    private Map<UUID, ContributorData> uuidContributorDataMap;
    private Map<UUID, ContributorData> validatedUserCache;
    
    public ModContributorHandler(final String modid, final String url) {
        this.downloadComplete = false;
        this.downloadFailed = false;
        this.downloader = null;
        this.contributorFile = null;
        this.allowOfflineMode = false;
        this.nameContributorDataMap = new HashMap<String, ContributorData>();
        this.uuidContributorDataMap = new HashMap<UUID, ContributorData>();
        this.validatedUserCache = new HashMap<UUID, ContributorData>();
        this.modid = modid;
        this.url = url;
        this.fileDirectory = new File(FileHandler.brandon3055Folder, "ContributorFiles");
        ModContributorHandler.MOD_CONTRIBUTOR_HANDLERS.put(modid, this);
    }
    
    public void initialize(final File fileDirectory, final boolean registerEventHandler) {
        if (fileDirectory != null) {
            this.fileDirectory = fileDirectory;
        }
        if (registerEventHandler) {
            MinecraftForge.EVENT_BUS.register((Object)this);
        }
        this.contributorFile = new File(this.fileDirectory, this.modid + "-Contributors.json");
        this.startContributorDownload();
    }
    
    public boolean isPlayerContributor(final EntityPlayer player) {
        return this.getContributorData(player) != null;
    }
    
    @Nullable
    public ContributorData getContributorData(final EntityPlayer player) {
        if (player == null || player.func_146103_bH().getId() == null) {
            return null;
        }
        final UUID id = player.func_146103_bH().getId();
        return this.validatedUserCache.computeIfAbsent(id, uuid -> {
            final String username = player.func_70005_c_();
            if (this.allowOfflineMode && this.nameContributorDataMap.containsKey(username)) {
                return this.nameContributorDataMap.get(username);
            }
            else if (this.uuidContributorDataMap.containsKey(id)) {
                return this.uuidContributorDataMap.get(id);
            }
            else if (this.nameContributorDataMap.containsKey(username)) {
                final ContributorData data = this.nameContributorDataMap.get(username);
                final UUID offlineID = UUID.nameUUIDFromBytes(("OfflinePlayer:" + username).getBytes(Charsets.UTF_8));
                if (data.uuid == null && !offlineID.equals(uuid)) {
                    return this.nameContributorDataMap.get(username);
                }
                else {
                    return null;
                }
            }
            else {
                return null;
            }
        });
    }
    
    public boolean didDownloadFail() {
        return this.downloadFailed;
    }
    
    public boolean isDownloadComplete() {
        return this.downloadComplete;
    }
    
    public void startContributorDownload() {
        if (this.downloader != null && !this.downloader.isFinished() && !this.downloader.downloadFailed()) {
            LogHelperBC.warn((Object)("The mod " + this.modid + " attempted to re-download their contributors file while the previous download was still in progress!"));
            return;
        }
        this.downloadFailed = false;
        this.downloadComplete = false;
        (this.downloader = new ThreadFileDownloader(this.modid + " Contributor Download Thread", this.url, this.contributorFile, (dlThread, file) -> {
            if (file == null) {
                this.downloadFailed = true;
                LogHelperBC.warn((Object)("Contributor file download for " + this.modid + " failed! The reason for the failure should be contained in the stacktrace bellow."));
                if (dlThread.getException() != null) {
                    dlThread.getException().printStackTrace();
                }
                else {
                    LogHelperBC.error((Object)"No error information could be found!");
                }
            }
            else {
                try {
                    this.readContributorFile(file);
                }
                catch (final FileNotFoundException e) {
                    this.downloadFailed = true;
                    LogHelperBC.error((Object)("Something went wrong while attempting to read the contributor file for " + this.modid));
                    e.printStackTrace();
                }
            }
        })).start();
    }
    
    private void readContributorFile(final File file) throws FileNotFoundException {
        final JsonParser parser = new JsonParser();
        final JsonReader reader = new JsonReader((Reader)new FileReader(file));
        reader.setLenient(true);
        final JsonObject objectList = parser.parse(reader).getAsJsonObject();
        this.nameContributorDataMap.clear();
        for (final Map.Entry<String, JsonElement> entry : objectList.entrySet()) {
            if (entry.getValue().isJsonObject()) {
                final JsonObject object = entry.getValue().getAsJsonObject();
                final String key = entry.getKey();
                UUID uuid = null;
                if (object.has("uuid")) {
                    uuid = UUID.fromString(object.get("uuid").getAsString());
                }
                final ContributorData data = new ContributorData(object, entry.getKey(), uuid);
                this.nameContributorDataMap.put(key, data);
                if (uuid == null) {
                    continue;
                }
                this.uuidContributorDataMap.put(uuid, data);
            }
        }
        IOUtils.closeQuietly((Closeable)reader);
        this.downloadComplete = true;
        this.loadConfig();
    }
    
    @SubscribeEvent
    public void onPlayerLoggedIn(final PlayerEvent.PlayerLoggedInEvent event) {
        if (!event.player.field_70170_p.field_72995_K && event.player instanceof EntityPlayerMP) {
            for (final ContributorData data : this.nameContributorDataMap.values()) {
                BrandonsCore.network.sendTo((IMessage)new PacketContributor(this.modid, data.name, data.config), (EntityPlayerMP)event.player);
            }
        }
    }
    
    @SubscribeEvent
    public void onPlayerLoggedOut(final PlayerEvent.PlayerLoggedOutEvent event) {
        final UUID id = event.player.func_146103_bH().getId();
        if (id != null) {
            this.validatedUserCache.remove(id);
        }
    }
    
    public void handleConfigChange(final ContributorData contributor, final NBTTagCompound config) {
        contributor.config = config;
        BrandonsCore.network.sendToAll((IMessage)new PacketContributor(this.modid, contributor.name, config));
        this.saveConfig();
    }
    
    @SideOnly(Side.CLIENT)
    public void configReceivedClient(final NBTTagCompound config, final String contributor) {
        if (this.nameContributorDataMap.containsKey(contributor)) {
            this.nameContributorDataMap.get(contributor).config = config;
        }
    }
    
    public void configReceivedServer(final NBTTagCompound config, final String contributor, final EntityPlayerMP sender) {
        final ContributorData data = this.nameContributorDataMap.get(contributor);
        final ContributorData seder = this.getContributorData((EntityPlayer)sender);
        if (data != null && data == seder) {
            this.handleConfigChange(data, config);
        }
    }
    
    private void saveConfig() {
        try {
            final File configFile = new File(this.fileDirectory, this.modid + "-ContributorConfig.json");
            final JsonWriter writer = new JsonWriter((Writer)new FileWriter(configFile));
            writer.setLenient(true);
            final JsonObject jsonObject = new JsonObject();
            for (final ContributorData data : this.nameContributorDataMap.values()) {
                jsonObject.addProperty(data.name, data.config.toString());
            }
            Streams.write((JsonElement)jsonObject, writer);
            IOUtils.closeQuietly((Closeable)writer);
        }
        catch (final Exception e) {
            LogHelperBC.error((Object)"Something went wrong while saving the contributor config file!");
            e.printStackTrace();
        }
    }
    
    private void loadConfig() {
        try {
            final File configFile = new File(this.fileDirectory, this.modid + "-ContributorConfig.json");
            final JsonParser parser = new JsonParser();
            final JsonReader reader = new JsonReader((Reader)new FileReader(configFile));
            reader.setLenient(true);
            final JsonObject objectList = parser.parse(reader).getAsJsonObject();
            for (final Map.Entry<String, JsonElement> entry : objectList.entrySet()) {
                if (entry.getValue().isJsonPrimitive() && entry.getValue().getAsJsonPrimitive().isString()) {
                    final String data = entry.getValue().getAsJsonPrimitive().getAsString();
                    if (data == null) {
                        continue;
                    }
                    try {
                        if (!this.nameContributorDataMap.containsKey(entry.getKey())) {
                            continue;
                        }
                        this.nameContributorDataMap.get(entry.getKey()).config = JsonToNBT.func_180713_a(data);
                    }
                    catch (final NBTException nbte) {
                        LogHelperBC.error((Object)("Something went wrong while reading the config for a contributor - " + entry.getKey()));
                        nbte.printStackTrace();
                    }
                }
            }
            IOUtils.closeQuietly((Closeable)reader);
        }
        catch (final Exception e) {
            LogHelperBC.error((Object)"Something went wrong while loading the contributor config file!");
            e.printStackTrace();
        }
    }
    
    static {
        MOD_CONTRIBUTOR_HANDLERS = new HashMap<String, ModContributorHandler>();
    }
    
    public class ContributorData
    {
        private JsonObject jsonObject;
        private NBTTagCompound config;
        public final String name;
        public final UUID uuid;
        
        public ContributorData(final JsonObject jsonObject, final String name, final UUID uuid) {
            this.config = new NBTTagCompound();
            this.jsonObject = jsonObject;
            this.name = name;
            this.uuid = uuid;
        }
        
        public JsonObject getRawData() {
            return this.jsonObject;
        }
        
        public boolean hasPrimitive(final String key) {
            return this.jsonObject.has(key) && this.jsonObject.get(key).isJsonPrimitive();
        }
        
        public JsonPrimitive getPrimitive(final String key) {
            return this.jsonObject.get(key).getAsJsonPrimitive();
        }
        
        public boolean hasBoolean(final String key) {
            return this.hasPrimitive(key) && this.getPrimitive(key).isBoolean();
        }
        
        public boolean hasNumber(final String key) {
            return this.hasPrimitive(key) && this.getPrimitive(key).isBoolean();
        }
        
        public boolean hasString(final String key) {
            return this.hasPrimitive(key) && this.getPrimitive(key).isBoolean();
        }
        
        public boolean getBoolean(final String key) {
            return this.getPrimitive(key).getAsBoolean();
        }
        
        public int getInt(final String key) {
            return this.getPrimitive(key).getAsInt();
        }
        
        public double getDouble(final String key) {
            return this.getPrimitive(key).getAsDouble();
        }
        
        public String getString(final String key) {
            return this.getPrimitive(key).getAsString();
        }
        
        public NBTTagCompound getConfigNBT() {
            return this.config;
        }
        
        public void saveAndSyncConfig() {
            if (FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT) {
                BrandonsCore.network.sendToServer((IMessage)new PacketContributor(ModContributorHandler.this.modid, this.name, this.config));
            }
            else {
                ModContributorHandler.this.handleConfigChange(this, this.config);
            }
        }
    }
}
