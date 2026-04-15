// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib;

import java.util.Iterator;
import com.brandon3055.brandonscore.utils.LogHelperBC;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Queue;
import java.io.File;
import java.util.Map;

public class FileDownloadManager implements Runnable
{
    public volatile int totalFiles;
    public volatile int filesDownloaded;
    public volatile boolean running;
    public volatile boolean downloadsComplete;
    public Map<String, File> failedFiles;
    private String name;
    private boolean resetOnFinish;
    private Runnable queCompeteCallback;
    private final ThreadFileDownloader[] workers;
    private volatile boolean stopDownload;
    private Queue<PairKV<String, File>> downloadQue;
    
    public FileDownloadManager(final String name, final int maxWorkers, final boolean resetOnFinish) {
        this.totalFiles = 0;
        this.filesDownloaded = 0;
        this.running = false;
        this.downloadsComplete = false;
        this.failedFiles = Collections.synchronizedMap(new HashMap<String, File>());
        this.queCompeteCallback = null;
        this.stopDownload = false;
        this.downloadQue = new ConcurrentLinkedDeque<PairKV<String, File>>();
        this.name = name;
        this.workers = new ThreadFileDownloader[maxWorkers];
        this.resetOnFinish = resetOnFinish;
    }
    
    public void startDownload() {
        if (this.running) {
            return;
        }
        this.running = true;
        this.downloadsComplete = false;
        new Thread(this, this.name).start();
    }
    
    @Override
    public void run() {
        while (!this.downloadsComplete) {
            synchronized (this.workers) {
                if (this.stopDownload) {
                    for (int i = 0; i < this.workers.length; ++i) {
                        if (!this.workers[i].isRunning()) {
                            this.workers[i].interrupt();
                            this.downloadQue.add(new PairKV<String, File>(this.workers[i].sourceURL, this.workers[i].outputFile));
                            this.workers[i] = null;
                        }
                    }
                    this.stopDownload = false;
                    break;
                }
                this.downloadsComplete = this.downloadQue.isEmpty();
                for (int i = 0; i < this.workers.length; ++i) {
                    ThreadFileDownloader worker = this.workers[i];
                    if (worker != null && worker.downloadFailed()) {
                        this.failedFiles.put(worker.sourceURL, worker.outputFile);
                    }
                    if (worker != null && worker.isRunning()) {
                        this.downloadsComplete = false;
                    }
                    else if (this.downloadQue.size() > 0) {
                        ++this.filesDownloaded;
                        final PairKV<String, File> file = this.downloadQue.poll();
                        worker = new ThreadFileDownloader(this.name + ":worker-" + i, file.getKey(), file.getValue());
                        LogHelperBC.dev((Object)("FileDownloadHandler: Starting Download: " + file.getKey() + " -> " + file.getValue()));
                        (this.workers[i] = worker).start();
                    }
                }
            }
            try {
                Thread.sleep(1L);
            }
            catch (final InterruptedException ex) {}
        }
        this.running = false;
        if (this.queCompeteCallback != null) {
            this.queCompeteCallback.run();
        }
        if (this.resetOnFinish) {
            this.reset();
        }
    }
    
    public boolean addFileToQue(final String url, final File file, final boolean startIfStopped) {
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        this.downloadQue.add(new PairKV<String, File>(url, file));
        if (startIfStopped) {
            this.startDownload();
        }
        ++this.totalFiles;
        return this.running;
    }
    
    public void addFileToQue(final String url, final File file) {
        this.addFileToQue(url, file, true);
    }
    
    public void stopDownloads() {
        this.stopDownload = true;
    }
    
    public void reset() {
        if (this.running) {
            return;
        }
        this.totalFiles = 0;
        this.filesDownloaded = 0;
        this.failedFiles.clear();
        this.downloadQue.clear();
    }
    
    public Map<File, Double> getActiveProgress() {
        final Map<File, Double> map = new HashMap<File, Double>();
        synchronized (this.workers) {
            for (final ThreadFileDownloader thread : this.workers) {
                if (thread != null && thread.isRunning()) {
                    map.put(thread.outputFile, thread.getProgress());
                }
            }
        }
        return map;
    }
    
    public double getDownloadProgressTotal() {
        double total = this.filesDownloaded;
        for (final Double d : this.getActiveProgress().values()) {
            total += d;
        }
        return total / this.totalFiles;
    }
    
    public void setQueCompeteCallback(final Runnable queCompeteCallback) {
        this.queCompeteCallback = queCompeteCallback;
    }
}
