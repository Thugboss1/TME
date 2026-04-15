// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.util;

import java.util.concurrent.ExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.InputStream;
import javax.imageio.ImageIO;
import java.io.BufferedInputStream;
import java.awt.image.BufferedImage;
import java.io.IOException;
import net.ilexiconn.llibrary.LLibrary;
import org.apache.commons.io.IOUtils;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.List;
import com.google.common.util.concurrent.ListeningExecutorService;

public class WebUtils
{
    public static final String PASTEBIN_URL_PREFIX = "http://pastebin.com/raw.php?i=";
    private static final ListeningExecutorService EXECUTOR;
    
    public static String readPastebin(final String pasteID) {
        return readURL("http://pastebin.com/raw.php?i=" + pasteID);
    }
    
    public static List<String> readPastebinAsList(final String pasteID) {
        return readURLAsList("http://pastebin.com/raw.php?i=" + pasteID);
    }
    
    public static String readURL(final String url) {
        try (final BufferedReader reader = new BufferedReader(new InputStreamReader(new URL(url).openStream()))) {
            return IOUtils.toString((Reader)reader);
        }
        catch (final IOException e) {
            LLibrary.LOGGER.error("Failed to receive data from URL: {}", (Object)url, (Object)e);
            return null;
        }
    }
    
    public static List<String> readURLAsList(final String url) {
        try (final BufferedReader reader = new BufferedReader(new InputStreamReader(new URL(url).openStream()))) {
            return IOUtils.readLines((Reader)reader);
        }
        catch (final IOException e) {
            LLibrary.LOGGER.error("Failed to receive data from URL: {}", (Object)url, (Object)e);
            return null;
        }
    }
    
    public static BufferedImage downloadImage(final String url) {
        try (final BufferedInputStream in = new BufferedInputStream(new URL(url).openStream())) {
            return ImageIO.read(in);
        }
        catch (final IOException e) {
            LLibrary.LOGGER.error("Failed to receive data from URL: {}", (Object)url, (Object)e);
            return null;
        }
    }
    
    public static ListenableFuture<String> readURLAsync(final String url) {
        return (ListenableFuture<String>)WebUtils.EXECUTOR.submit(() -> readURL(url));
    }
    
    public static ListenableFuture<List<String>> readURLAsListAsync(final String url) {
        return (ListenableFuture<List<String>>)WebUtils.EXECUTOR.submit(() -> readURLAsList(url));
    }
    
    public static ListenableFuture<String> readPastebinAsync(final String pasteID) {
        return (ListenableFuture<String>)WebUtils.EXECUTOR.submit(() -> readPastebin(pasteID));
    }
    
    public static ListenableFuture<List<String>> readPastebinAsListAsync(final String pasteID) {
        return (ListenableFuture<List<String>>)WebUtils.EXECUTOR.submit(() -> readURLAsList(pasteID));
    }
    
    static {
        EXECUTOR = MoreExecutors.listeningDecorator((ExecutorService)new ThreadPoolExecutor(1, 1, 5L, TimeUnit.SECONDS, new LinkedBlockingQueue<Runnable>()));
    }
}
