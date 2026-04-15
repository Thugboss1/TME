// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib;

import java.io.OutputStream;
import java.io.InputStream;
import com.brandon3055.brandonscore.BCConfig;
import com.brandon3055.brandonscore.utils.LogHelperBC;
import org.apache.commons.io.IOUtils;
import java.io.FileOutputStream;
import com.brandon3055.brandonscore.handlers.FileHandler;
import java.io.IOException;
import java.net.URL;
import com.brandon3055.brandonscore.BrandonsCore;
import java.util.function.BiConsumer;
import java.io.File;
import com.brandon3055.brandonscore.handlers.IProcess;

public class ThreadFileDownloader extends Thread implements IProcess
{
    public final String sourceURL;
    public final File outputFile;
    private volatile double progress;
    private volatile boolean finished;
    private volatile boolean failed;
    private volatile boolean running;
    private boolean processComplete;
    private Exception exception;
    private BiConsumer<ThreadFileDownloader, File> downloadCompleteHandler;
    
    public ThreadFileDownloader(final String threadName, final String sourceURL, final File outputFile, final BiConsumer<ThreadFileDownloader, File> completionCallBack) {
        super(threadName);
        this.progress = 0.0;
        this.finished = false;
        this.failed = false;
        this.running = false;
        this.processComplete = false;
        this.exception = null;
        this.downloadCompleteHandler = null;
        this.sourceURL = sourceURL;
        this.outputFile = outputFile;
        this.downloadCompleteHandler = completionCallBack;
    }
    
    public ThreadFileDownloader(final String threadName, final String sourceURL, final File outputFile) {
        this(threadName, sourceURL, outputFile, null);
    }
    
    @Override
    public synchronized void start() {
        if (this.downloadCompleteHandler != null) {
            BrandonsCore.proxy.addProcess(this);
        }
        this.running = true;
        super.start();
    }
    
    @Override
    public void run() {
        try {
            final URL url = new URL(this.sourceURL);
            if (!this.outputFile.getParentFile().exists() && !this.outputFile.getParentFile().mkdirs()) {
                throw new IOException("Could not create parent folder, Reason unknown");
            }
            if (!this.outputFile.exists() && !this.outputFile.createNewFile()) {
                throw new IOException("Could not create file, Reason unknown");
            }
            final InputStream is = FileHandler.openURLStream(url);
            final OutputStream os = new FileOutputStream(this.outputFile);
            final int size = is.available();
            final byte[] buffer = new byte[8192];
            long count = 0L;
            int n;
            while (-1 != (n = is.read(buffer))) {
                os.write(buffer, 0, n);
                count += n;
                this.progress = count / (double)size;
            }
            IOUtils.closeQuietly(is);
            IOUtils.closeQuietly(os);
            this.finished = true;
        }
        catch (final Exception e) {
            LogHelperBC.warn((Object)("ThreadFileDownloader: DL Failed " + e.getMessage()));
            if (BCConfig.devLog) {
                e.printStackTrace();
            }
            this.exception = e;
            this.failed = true;
        }
        this.running = false;
    }
    
    public boolean isFinished() {
        return this.finished;
    }
    
    public boolean isRunning() {
        return this.running;
    }
    
    public boolean downloadFailed() {
        return this.failed;
    }
    
    public Exception getException() {
        return this.exception;
    }
    
    public double getProgress() {
        return this.progress;
    }
    
    @Override
    public void updateProcess() {
        if (this.isFinished()) {
            this.downloadCompleteHandler.accept(this, this.outputFile);
            this.processComplete = true;
        }
        else if (this.downloadFailed()) {
            this.downloadCompleteHandler.accept(this, null);
            this.processComplete = true;
        }
    }
    
    @Override
    public boolean isDead() {
        return this.processComplete;
    }
}
