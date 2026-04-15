// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.config.event;

import com.creativemd.creativecore.common.config.holder.ConfigKey;
import com.google.gson.JsonSyntaxException;
import java.io.FileNotFoundException;
import java.util.Collections;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.io.Reader;
import java.io.FileReader;
import java.util.Iterator;
import com.google.gson.JsonObject;
import java.io.Writer;
import com.google.gson.stream.JsonWriter;
import com.creativemd.creativecore.common.utils.mc.JsonUtils;
import java.util.List;
import java.io.IOException;
import com.google.gson.JsonElement;
import java.io.FileWriter;
import com.google.gson.JsonArray;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.player.EntityPlayer;
import com.creativemd.creativecore.common.config.sync.ConfigurationPacket;
import com.creativemd.creativecore.common.packet.CreativeCorePacket;
import com.creativemd.creativecore.common.packet.PacketHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import com.creativemd.creativecore.common.config.holder.ICreativeConfigHolder;
import com.creativemd.creativecore.common.config.sync.ConfigurationClientPacket;
import com.creativemd.creativecore.common.config.holder.CreativeConfigRegistry;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import net.minecraftforge.common.MinecraftForge;
import com.google.gson.GsonBuilder;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import com.google.gson.Gson;
import org.apache.logging.log4j.Logger;
import java.io.File;
import java.text.DecimalFormat;

public class ConfigEventHandler
{
    private final DecimalFormat df;
    private final File CONFIG_DIRECTORY;
    private final Logger LOGGER;
    private final Gson GSON;
    
    private DecimalFormat generateFormat() {
        final DecimalFormat df = new DecimalFormat("0", DecimalFormatSymbols.getInstance(Locale.ENGLISH));
        df.setMaximumFractionDigits(340);
        return df;
    }
    
    public ConfigEventHandler(final File CONFIG_DIRECTORY, final Logger LOGGER) {
        this.df = this.generateFormat();
        this.GSON = new GsonBuilder().setPrettyPrinting().create();
        this.CONFIG_DIRECTORY = CONFIG_DIRECTORY;
        this.LOGGER = LOGGER;
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void playerLoggedIn(final FMLNetworkEvent.ServerConnectionFromClientEvent event) {
        final EntityPlayer player = (EntityPlayer)((NetHandlerPlayServer)event.getHandler()).field_147369_b;
        if (!event.isLocal()) {
            PacketHandler.sendPacketToPlayer(new ConfigurationClientPacket(CreativeConfigRegistry.ROOT), (EntityPlayerMP)player);
            PacketHandler.sendPacketToPlayer(new ConfigurationPacket(CreativeConfigRegistry.ROOT, false), (EntityPlayerMP)player);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public boolean isOwner(final MinecraftServer server) {
        return server.func_71214_G().equals(Minecraft.func_71410_x().func_110432_I().func_111285_a());
    }
    
    @SubscribeEvent
    public void loadWorld(final WorldEvent.Load event) {
        if (event.getWorld().field_72995_K) {
            this.load(Side.CLIENT);
        }
    }
    
    public void serverStarting() {
        this.load(Side.SERVER);
    }
    
    public void sync(final ICreativeConfigHolder holder) {
        PacketHandler.sendPacketToAllPlayers(new ConfigurationPacket(holder, true));
    }
    
    public void sync(final ICreativeConfigHolder holder, final EntityPlayerMP player) {
        PacketHandler.sendPacketToPlayer(new ConfigurationPacket(holder, true), player);
    }
    
    public void syncAll() {
        this.sync(CreativeConfigRegistry.ROOT);
    }
    
    public void syncAll(final EntityPlayerMP player) {
        this.sync(CreativeConfigRegistry.ROOT, player);
    }
    
    public void saveClientFields() {
        final File config = new File(this.CONFIG_DIRECTORY, "client-fields.json");
        final List<String> enabled = loadClientFieldList(CreativeConfigRegistry.ROOT);
        if (enabled.isEmpty()) {
            config.delete();
            return;
        }
        final JsonArray array = new JsonArray();
        for (int i = 0; i < enabled.size(); ++i) {
            array.add((String)enabled.get(i));
        }
        try {
            final FileWriter writer = new FileWriter(config);
            try {
                this.GSON.toJson((JsonElement)array, (Appendable)writer);
            }
            finally {
                writer.close();
            }
        }
        catch (final IOException e) {
            this.LOGGER.error("Failed to save client field config file {0}", (Throwable)e);
        }
    }
    
    public void save(final String modid, final Side side) {
        try {
            final Object object = CreativeConfigRegistry.ROOT.get(modid);
            final File config = new File(this.CONFIG_DIRECTORY, modid + (side.isClient() ? "-client" : "") + ".json");
            if (object instanceof ICreativeConfigHolder || object == null) {
                final ICreativeConfigHolder holder = (ICreativeConfigHolder)object;
                final JsonObject json = holder.save(true, false, side);
                JsonUtils.cleanUp(json);
                if (json.size() > 0) {
                    final FileWriter writer = new FileWriter(config);
                    final JsonWriter jsonWriter = new JsonWriter(writer) {
                        public JsonWriter value(final double value) throws IOException {
                            if (Double.isNaN(value) || Double.isInfinite(value)) {
                                throw new IllegalArgumentException("Numeric values must be finite, but was " + value);
                            }
                            return this.jsonValue(ConfigEventHandler.this.df.format(value));
                        }
                        
                        public JsonWriter value(final Number value) throws IOException {
                            if (value instanceof Double || value.getClass() == Double.TYPE) {
                                return this.value((double)value);
                            }
                            return super.value(value);
                        }
                    };
                    jsonWriter.setIndent("  ");
                    try {
                        this.GSON.toJson((JsonElement)json, jsonWriter);
                    }
                    finally {
                        writer.close();
                    }
                }
            }
            else if (config.exists()) {
                config.delete();
            }
        }
        catch (final IOException e) {
            this.LOGGER.error("Failed to save config file of '{0}', {1}", (Object)modid, (Object)e);
        }
    }
    
    public void save(final Side side) {
        for (final String modid : CreativeConfigRegistry.ROOT.names()) {
            this.save(modid, side);
        }
    }
    
    public void loadClientFields() {
        final File config = new File(this.CONFIG_DIRECTORY, "client-fields.json");
        List<String> list;
        if (config.exists()) {
            try {
                final FileReader reader = new FileReader(config);
                final JsonArray array = (JsonArray)this.GSON.fromJson((Reader)reader, (Class)JsonArray.class);
                if (array != null) {
                    list = new ArrayList<String>(array.size());
                    for (int i = 0; i < array.size(); ++i) {
                        final JsonElement element = array.get(i);
                        if (element.isJsonPrimitive() && ((JsonPrimitive)element).isString()) {
                            list.add(element.getAsString());
                        }
                    }
                }
                else {
                    list = Collections.EMPTY_LIST;
                }
            }
            catch (final FileNotFoundException e) {
                list = Collections.EMPTY_LIST;
                this.LOGGER.error("Failed to load client fields config file, {0}", (Throwable)e);
            }
        }
        else {
            list = Collections.EMPTY_LIST;
        }
        saveClientFieldList(CreativeConfigRegistry.ROOT, list);
    }
    
    public void load(final String modid, final Side side) {
        final Object object = CreativeConfigRegistry.ROOT.get(modid);
        if (object instanceof ICreativeConfigHolder) {
            final ICreativeConfigHolder holder = (ICreativeConfigHolder)object;
            final File config = new File(this.CONFIG_DIRECTORY, modid + (side.isClient() ? "-client" : "") + ".json");
            if (config.exists()) {
                try {
                    final FileReader reader = new FileReader(config);
                    JsonObject json = null;
                    try {
                        json = (JsonObject)this.GSON.fromJson((Reader)reader, (Class)JsonObject.class);
                    }
                    catch (final JsonSyntaxException e) {
                        e.printStackTrace();
                    }
                    if (json == null) {
                        json = new JsonObject();
                    }
                    holder.load(true, false, json, side);
                }
                catch (final FileNotFoundException e2) {
                    this.LOGGER.error("Failed to load config file of '{0}', {1}", (Object)modid, (Object)e2);
                }
            }
            else {
                holder.restoreDefault(side, false);
            }
        }
    }
    
    public void load(final Side side) {
        this.loadClientFields();
        for (final String modid : CreativeConfigRegistry.ROOT.names()) {
            this.load(modid, side);
        }
        this.save(side);
    }
    
    public static List<String> loadClientFieldList(final ICreativeConfigHolder holder) {
        final List<String> enabled = new ArrayList<String>();
        for (final ConfigKey key : holder.fields()) {
            if (key.isWithoutForce(Side.CLIENT)) {
                loadClientFieldList(holder, key, enabled);
            }
        }
        return enabled;
    }
    
    private static List<String> loadClientFieldList(final ICreativeConfigHolder parent, final ConfigKey field, final List<String> list) {
        if (field.forceSynchronization) {
            list.add(((parent.path().length > 0) ? (String.join(".", (CharSequence[])parent.path()) + ".") : "") + field.name);
            return list;
        }
        if (field.get() instanceof ICreativeConfigHolder) {
            final ICreativeConfigHolder holder = (ICreativeConfigHolder)field.get();
            for (final ConfigKey key : holder.fields()) {
                if (key.isWithoutForce(Side.CLIENT)) {
                    loadClientFieldList(holder, key, list);
                }
            }
        }
        return list;
    }
    
    public static void saveClientFieldList(final ICreativeConfigHolder holder, final List<String> enabled) {
        for (final ConfigKey key : holder.fields()) {
            if (key.isWithoutForce(Side.CLIENT)) {
                saveClientFieldList(String.join(".", (CharSequence[])holder.path()), key, enabled);
            }
        }
    }
    
    private static void saveClientFieldList(String path, final ConfigKey field, final List<String> enabled) {
        if (!path.isEmpty()) {
            path += ".";
        }
        path += field.name;
        if (enabled.contains(path)) {
            enable(field);
        }
        else {
            field.forceSynchronization = false;
            final Object object = field.get();
            if (object instanceof ICreativeConfigHolder) {
                for (final ConfigKey key : ((ICreativeConfigHolder)object).fields()) {
                    if (key.isWithoutForce(Side.CLIENT)) {
                        saveClientFieldList(path, key, enabled);
                    }
                }
            }
        }
    }
    
    private static void enable(final ConfigKey field) {
        field.forceSynchronization = true;
        final Object object = field.get();
        if (object instanceof ICreativeConfigHolder) {
            for (final ConfigKey key : ((ICreativeConfigHolder)object).fields()) {
                if (key.isWithoutForce(Side.CLIENT)) {
                    enable(key);
                }
            }
        }
    }
    
    public boolean modFileExist(final String modid, final Side side) {
        final File config = new File(this.CONFIG_DIRECTORY, modid + (side.isClient() ? "-client" : "") + ".json");
        return config.exists();
    }
}
