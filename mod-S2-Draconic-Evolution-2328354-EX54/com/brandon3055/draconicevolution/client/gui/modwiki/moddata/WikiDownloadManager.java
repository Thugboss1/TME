// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki.moddata;

import java.io.OutputStream;
import java.io.InputStream;
import java.io.IOException;
import java.io.FileOutputStream;
import java.net.URL;
import java.util.Map;
import java.util.HashMap;
import java.io.Reader;
import com.google.gson.stream.JsonReader;
import java.io.FileReader;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Iterator;
import java.io.File;
import com.brandon3055.brandonscore.handlers.IProcess;
import com.brandon3055.brandonscore.client.ProcessHandlerClient;
import com.brandon3055.draconicevolution.utils.LogHelper;
import com.brandon3055.draconicevolution.client.gui.modwiki.WikiConfig;
import java.util.List;

public class WikiDownloadManager
{
    public static List<ManifestEntry> manifest;
    public static List<DownloadThread> dlThreads;
    public static DLMonitor monitor;
    
    public static void downloadManifest() {
        if (WikiConfig.editMode) {
            LogHelper.info((Object)"Wiki is in edit mode. Canceling update check!");
            return;
        }
        if (!WikiConfig.docLocation.equals("[CONFIG]")) {
            LogHelper.info((Object)"Wiki document home location has been changed! Canceling update check!");
            return;
        }
        LogHelper.info((Object)"Downloading Project Intelligence Mod Manifest...");
        final DownloadThread thread = new DownloadThread("https://raw.githubusercontent.com/brandon3055/Project-Intelligence-Docs/master/ModDocs/manifest.json", WikiDocManager.wikiFolder.getAbsolutePath() + "/manifest.json");
        thread.setDaemon(true);
        thread.start();
        ProcessHandlerClient.addProcess((IProcess)new ManifestDLMonitor(thread));
    }
    
    public static void downloadDocs() {
        LogHelper.info((Object)"Checking Doc Versions");
        final File modDocs = new File(WikiDocManager.wikiFolder, "ModDocs");
        if (!modDocs.exists() && !modDocs.mkdirs()) {
            LogHelper.error((Object)("Can not download mod documentation because could not create the ModDocs folder: " + modDocs));
            return;
        }
        for (final ManifestEntry entry : WikiDownloadManager.manifest) {
            final File mod = new File(modDocs, entry.modName);
            if (!mod.exists() && !mod.mkdirs()) {
                LogHelper.error((Object)("Can not download mod documentation because could not create the mod folder: " + mod));
                return;
            }
            LogHelper.dev((Object)("Checking Manifest: " + WikiDownloadManager.manifest));
            for (final String url : entry.downloadToVersion.keySet()) {
                try {
                    final String lang = url.substring(url.lastIndexOf("-") + 1).replace(".xml", "");
                    if (WikiDocManager.modDocMap.containsKey(entry.modid) && WikiDocManager.modDocMap.get(entry.modid).langToVersion.containsKey(lang)) {
                        LogHelper.dev((Object)("Version : " + WikiDocManager.modDocMap.get(entry.modid).langToVersion.get(lang)));
                    }
                    if (WikiDocManager.modDocMap.containsKey(entry.modid) && WikiDocManager.modDocMap.get(entry.modid).langToVersion.containsKey(lang) && WikiDocManager.modDocMap.get(entry.modid).langToVersion.get(lang) >= entry.downloadToVersion.get(url)) {
                        LogHelper.dev((Object)(entry.modName + ": Current Doc Version Up To Date."));
                    }
                    else {
                        LogHelper.info("Found Doc update for %s downloading updated documentation.", entry.modName);
                        final DownloadThread thread = new DownloadThread(url, new File(mod, entry.modid + "-" + lang + ".xml").getAbsolutePath());
                        thread.start();
                        WikiDownloadManager.dlThreads.add(thread);
                        if (WikiDownloadManager.monitor != null) {
                            continue;
                        }
                        ProcessHandlerClient.addProcess((IProcess)(WikiDownloadManager.monitor = new DLMonitor()));
                    }
                }
                catch (final Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    static {
        WikiDownloadManager.manifest = new ArrayList<ManifestEntry>();
        WikiDownloadManager.dlThreads = Collections.synchronizedList(new ArrayList<DownloadThread>());
        WikiDownloadManager.monitor = null;
    }
    
    public static class DLMonitor implements IProcess
    {
        public boolean isDead;
        
        public DLMonitor() {
            this.isDead = false;
        }
        
        public void updateProcess() {
            boolean foundActive = false;
            for (final DownloadThread thread : WikiDownloadManager.dlThreads) {
                if (thread.failed) {
                    LogHelper.dev((Object)("Download Failed: " + thread.url));
                    thread.failed = false;
                }
                else {
                    if (thread.finished) {
                        continue;
                    }
                    foundActive = true;
                }
            }
            if (!foundActive) {
                this.isDead = true;
                WikiDownloadManager.monitor = null;
                LogHelper.dev((Object)("All " + WikiDownloadManager.dlThreads.size() + " Downloads Complete."));
                WikiDownloadManager.dlThreads.clear();
                WikiDocManager.reload(true, true, true);
            }
        }
        
        public boolean isDead() {
            return this.isDead;
        }
    }
    
    public static class ManifestDLMonitor implements IProcess
    {
        private DownloadThread thread;
        private boolean isDead;
        
        public ManifestDLMonitor(final DownloadThread thread) {
            this.isDead = false;
            this.thread = thread;
        }
        
        public void updateProcess() {
            if (this.thread.failed) {
                LogHelper.error((Object)"Failed to download mod manifest.");
                this.isDead = true;
            }
            else if (this.thread.finished) {
                try {
                    final JsonReader reader = new JsonReader((Reader)new FileReader(this.thread.file));
                    WikiDownloadManager.manifest.clear();
                    reader.beginArray();
                    while (reader.hasNext()) {
                        reader.beginObject();
                        String modName = "";
                        String modId = "";
                        final Map<String, Integer> map = new HashMap<String, Integer>();
                        while (reader.hasNext()) {
                            final String nextName;
                            final String name = nextName = reader.nextName();
                            switch (nextName) {
                                case "name": {
                                    modName = reader.nextString();
                                    continue;
                                }
                                case "modid": {
                                    modId = reader.nextString();
                                    continue;
                                }
                                case "downloads": {
                                    reader.beginObject();
                                    while (reader.hasNext()) {
                                        final String url = reader.nextName();
                                        final int revision = reader.nextInt();
                                        map.put(url, revision);
                                    }
                                    reader.endObject();
                                    continue;
                                }
                            }
                        }
                        WikiDownloadManager.manifest.add(new ManifestEntry(modName, modId, map));
                        reader.endObject();
                    }
                    reader.endArray();
                    WikiDownloadManager.downloadDocs();
                }
                catch (final Exception e) {
                    LogHelper.error((Object)"Failed to load manifest!");
                    e.printStackTrace();
                }
                finally {
                    this.isDead = true;
                }
            }
        }
        
        public boolean isDead() {
            return this.isDead;
        }
    }
    
    public static class DownloadThread extends Thread
    {
        public final String url;
        public final String file;
        public volatile boolean finished;
        public volatile boolean failed;
        public volatile double progress;
        
        public DownloadThread(final String url, final String file) {
            super("Wiki Download Thread");
            this.finished = false;
            this.failed = false;
            this.progress = 0.0;
            this.url = url;
            this.file = file;
            LogHelper.dev((Object)String.format("Download: %s -> %s", url, file));
            final DLWatcher watcher = new DLWatcher(this);
            watcher.setDaemon(true);
            watcher.start();
        }
        
        @Override
        public void run() {
            try {
                final URL url = new URL(this.url);
                final File outputFile = new File(this.file);
                if (!outputFile.exists()) {
                    outputFile.createNewFile();
                }
                LogHelper.dev((Object)("Got URL: " + url));
                final InputStream is = url.openStream();
                final OutputStream os = new FileOutputStream(outputFile);
                LogHelper.dev((Object)"Starting Copy...");
                final byte[] buffer = new byte[4096];
                final long size = is.available();
                long count = 0L;
                int n;
                while (-1 != (n = is.read(buffer))) {
                    os.write(buffer, 0, n);
                    count += n;
                    this.progress = count / (double)size;
                }
                is.close();
                os.close();
                LogHelper.dev((Object)"Download Complete");
            }
            catch (final IOException e) {
                e.printStackTrace();
                this.failed = true;
                LogHelper.dev((Object)"Download Failed");
            }
            this.finished = true;
        }
    }
    
    private static class DLWatcher extends Thread
    {
        private DownloadThread targetThread;
        private double lastCheckProgress;
        
        public DLWatcher(final DownloadThread targetThread) {
            this.lastCheckProgress = 0.0;
            this.targetThread = targetThread;
        }
        
        @Override
        public void run() {
            try {
                while (!this.targetThread.finished) {
                    Thread.sleep(30000L);
                    if (this.targetThread.progress <= this.lastCheckProgress) {
                        this.targetThread.finished = true;
                        this.targetThread.failed = true;
                        this.targetThread.interrupt();
                        LogHelper.error((Object)("Download Timed Out: " + this.targetThread.url));
                        break;
                    }
                    this.lastCheckProgress = this.targetThread.progress;
                }
            }
            catch (final InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    
    public static class ManifestEntry
    {
        public final String modName;
        public final String modid;
        public final Map<String, Integer> downloadToVersion;
        
        public ManifestEntry(final String modName, final String modid, final Map<String, Integer> downloadToVersion) {
            this.modName = modName;
            this.modid = modid;
            this.downloadToVersion = downloadToVersion;
        }
        
        @Override
        public String toString() {
            return String.format("Name: %s, ModId: %s, Downloads: %s", this.modName, this.modid, this.downloadToVersion);
        }
    }
}
