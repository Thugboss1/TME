// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.lib;

import java.io.OutputStream;
import java.io.InputStream;
import com.google.common.io.ByteStreams;
import java.io.FileOutputStream;
import java.awt.image.BufferedImage;
import java.util.Iterator;
import java.net.MalformedURLException;
import javax.imageio.ImageIO;
import org.apache.commons.io.FilenameUtils;
import java.net.URL;
import java.util.Collection;
import java.util.ArrayList;
import java.util.HashMap;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.FolderResourcePack;
import codechicken.lib.reflect.ReflectionManager;
import net.minecraft.client.Minecraft;
import java.util.List;
import java.io.IOException;
import java.io.Writer;
import com.google.gson.stream.JsonWriter;
import java.io.FileWriter;
import java.util.Arrays;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.MinecraftForge;
import com.brandon3055.brandonscore.utils.LogHelperBC;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import java.io.File;
import codechicken.lib.reflect.ObfMapping;
import java.util.Map;

@Deprecated
public class DEImageHandler
{
    public static DEImageHandler instance;
    public static Map<String, ManualImageLocation> downloadedImages;
    public static ObfMapping defaultResourcePacksMapping;
    private static String savePath;
    private static File saveFolder;
    private static File imagesFolder;
    private static DownloadThread downloadThread;
    public static int downloadStatus;
    
    @SubscribeEvent
    public void tick(final TickEvent.ClientTickEvent event) {
        if (DEImageHandler.downloadThread != null && DEImageHandler.downloadThread.isFinished) {
            if (DEImageHandler.downloadThread.isReloadRequired()) {
                LogHelperBC.info((Object)"Image Download Finished");
            }
            DEImageHandler.downloadStatus = (DEImageHandler.downloadThread.wasSuccessful ? 1 : 2);
            MinecraftForge.EVENT_BUS.unregister((Object)this);
            addRSPack(event != null);
            DEImageHandler.downloadThread = null;
        }
    }
    
    public static void init(final FMLPreInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register((Object)DEImageHandler.instance);
        if (event != null) {
            DEImageHandler.savePath = event.getModConfigurationDirectory().getParentFile().getAbsolutePath() + "/config/draconicevolution";
        }
    }
    
    private static void addRSPack(final boolean refreash) {
        final File rspack = new File(getConfigFolder(), "/resources");
        if (!rspack.exists()) {
            return;
        }
        if (!Arrays.asList(rspack.list()).contains("pack.mcmeta")) {
            try {
                final JsonWriter writer = new JsonWriter((Writer)new FileWriter(new File(rspack, "pack.mcmeta")));
                writer.beginObject();
                writer.name("pack");
                writer.beginObject();
                writer.name("pack_format").value(1L);
                writer.name("description").value("Draconic Evolution GUI Images");
                writer.endObject();
                writer.endObject();
                writer.close();
            }
            catch (final IOException e) {
                LogHelperBC.error((Object)"Error creating pack.mcmeta");
                e.printStackTrace();
            }
        }
        try {
            final List<IResourcePack> defaultResourcePacks = (List<IResourcePack>)ReflectionManager.getField(DEImageHandler.defaultResourcePacksMapping, (Object)Minecraft.func_71410_x(), (Class)List.class);
            defaultResourcePacks.add((IResourcePack)new FolderResourcePack(rspack));
            LogHelperBC.info((Object)"RS Added");
            if (refreash) {
                Minecraft.func_71410_x().func_110436_a();
            }
        }
        catch (final Throwable e2) {
            e2.printStackTrace();
        }
    }
    
    public static File getConfigFolder() {
        if (DEImageHandler.saveFolder == null) {
            DEImageHandler.saveFolder = new File(DEImageHandler.savePath);
        }
        if (!DEImageHandler.saveFolder.exists()) {
            DEImageHandler.saveFolder.mkdir();
        }
        return DEImageHandler.saveFolder;
    }
    
    public static File getImagesFolder() {
        if (DEImageHandler.imagesFolder == null) {
            DEImageHandler.imagesFolder = new File(getConfigFolder(), "/resources/assets/draconicevolution/textures/gui/manualimages");
        }
        if (!DEImageHandler.imagesFolder.exists()) {
            DEImageHandler.imagesFolder.mkdirs();
        }
        return DEImageHandler.imagesFolder;
    }
    
    static {
        DEImageHandler.instance = new DEImageHandler();
        DEImageHandler.downloadedImages = new HashMap<String, ManualImageLocation>();
        DEImageHandler.defaultResourcePacksMapping = new ObfMapping("net/minecraft/client/Minecraft", "field_110449_ao");
        DEImageHandler.downloadStatus = 0;
    }
    
    public static class DownloadThread extends Thread
    {
        private List<String> imageURLs;
        private boolean isFinished;
        private boolean wasSuccessful;
        private boolean reloadRequired;
        
        public DownloadThread(final List<String> imageURLs) {
            this.isFinished = false;
            this.wasSuccessful = true;
            this.reloadRequired = false;
            this.imageURLs = new ArrayList<String>(imageURLs);
        }
        
        @Override
        public void run() {
            for (final String s : this.imageURLs) {
                if (!checkExistence(s) && downloadImage(s)) {
                    this.reloadRequired = true;
                }
                if (checkExistence(s)) {
                    try {
                        final URL url = new URL(s);
                        final String fileName = url.getFile();
                        final BufferedImage bi = ImageIO.read(new File(DEImageHandler.getImagesFolder(), FilenameUtils.getName(fileName)));
                        DEImageHandler.downloadedImages.put(FilenameUtils.getName(fileName), new ManualImageLocation(FilenameUtils.getName(fileName), bi.getWidth(), bi.getHeight()));
                    }
                    catch (final MalformedURLException e) {
                        LogHelperBC.error((Object)"Image Read Failed");
                        e.printStackTrace();
                    }
                    catch (final IOException e2) {
                        LogHelperBC.error((Object)"Image Read Failed");
                        e2.printStackTrace();
                    }
                }
            }
            this.isFinished = true;
        }
        
        private static boolean downloadImage(final String urlString) {
            try {
                final URL url = new URL(urlString);
                final String fileName = url.getFile();
                LogHelperBC.info((Object)("Downloading Image " + FilenameUtils.getName(fileName)));
                final File dll = new File(DEImageHandler.getImagesFolder(), FilenameUtils.getName(fileName));
                final InputStream is = url.openStream();
                final OutputStream os = new FileOutputStream(dll);
                ByteStreams.copy(is, os);
                is.close();
                os.close();
            }
            catch (final IOException e) {
                LogHelperBC.error((Object)"Download Failed");
                e.printStackTrace();
                return false;
            }
            return true;
        }
        
        private static boolean checkExistence(final String urlS) {
            try {
                final URL url = new URL(urlS);
                final String fileName = url.getFile();
                return Arrays.asList(DEImageHandler.getImagesFolder().list()).contains(FilenameUtils.getName(fileName));
            }
            catch (final MalformedURLException e) {
                LogHelperBC.error((Object)("Unable to check files existence. Invalid URL: " + urlS));
                e.printStackTrace();
                return false;
            }
        }
        
        public boolean isFinished() {
            return this.isFinished;
        }
        
        public boolean wasSuccessful() {
            return this.wasSuccessful;
        }
        
        public boolean isReloadRequired() {
            return this.reloadRequired;
        }
    }
}
