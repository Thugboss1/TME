// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.io;

import java.util.function.Supplier;
import com.zeitheron.hammercore.lib.zlib.io.cache.VoidCacher;
import java.net.HttpURLConnection;
import com.zeitheron.hammercore.lib.zlib.tuple.TwoTuple;
import java.util.zip.InflaterInputStream;
import java.util.zip.Inflater;
import java.io.ByteArrayInputStream;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Deflater;
import java.net.URL;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import javax.imageio.ImageIO;
import com.zeitheron.hammercore.lib.zlib.web.HttpRequest;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import com.zeitheron.hammercore.lib.zlib.utils.Joiner;
import com.zeitheron.hammercore.utils.classes.ClassWrapper;
import com.zeitheron.hammercore.lib.zlib.error.JSONException;
import com.zeitheron.hammercore.lib.zlib.json.JSONTokener;
import java.io.File;
import java.text.DecimalFormat;
import com.zeitheron.hammercore.lib.zlib.io.cache.ICacher;

public class IOUtils
{
    public static final ICacher cache;
    public static final DecimalFormat lenform;
    public static int heapLimit;
    public static final byte[] ZERO_ARRAY;
    private static final ThreadLocal<byte[]> buf;
    
    public static Object jsonparse(final File file) throws JSONException {
        return new JSONTokener(ioget(file)).nextValue();
    }
    
    public static Object downloadjson(final String url) throws JSONException {
        return new JSONTokener(ioget(url)).nextValue();
    }
    
    public static Object downloadjsonOrLoadFromInternal(final String url, final String path) throws JSONException {
        String data = ioget(url);
        if (data.isEmpty()) {
            data = new String(pipeOut(ClassWrapper.getCallerClass().getResourceAsStream(path)));
        }
        return data.isEmpty() ? null : new JSONTokener(data).nextValue();
    }
    
    public static String ioget(final File file) {
        if (file.isFile()) {
            try {
                return Joiner.NEW_LINE.join(Files.readAllLines(file.toPath()));
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
        return "";
    }
    
    public static String ioget(final String url) {
        return new String(downloadData(url));
    }
    
    public static BufferedImage downloadPicture(final String url) {
        try (final InputStream in = HttpRequest.get(url).userAgent("HammerCore/2.0.6.28").stream()) {
            return ImageIO.read(in);
        }
        catch (final Throwable throwable) {
            return null;
        }
    }
    
    public static byte[] downloadData(final String url) {
        try {
            final ByteArrayOutputStream baos = new ByteArrayOutputStream();
            downloadAndWriteData(url, baos);
            final byte[] buf = baos.toByteArray();
            return buf;
        }
        catch (final Throwable baos2) {
            return IOUtils.ZERO_ARRAY;
        }
    }
    
    public static void downloadAndWriteData(final String url, final OutputStream o) {
        InputStream internet = null;
        boolean live = false;
        if (!IOUtils.cache.preventLiveConnection(url)) {
            try {
                final URL u = new URL(url);
                internet = u.openStream();
                live = true;
            }
            catch (final Throwable t) {}
        }
        if (internet == null && IOUtils.cache.isActuallyWorking()) {
            internet = IOUtils.cache.pull(url);
        }
        if (internet != null) {
            try {
                if (live) {
                    final OutputStream ao = IOUtils.cache.isActuallyWorking() ? IOUtils.cache.put(url) : null;
                    if (ao == null) {
                        pipeData(internet, o);
                    }
                    else {
                        pipeData(internet, new MultiOutputStream(new OutputStream[] { o, ao }));
                        ao.close();
                    }
                }
                else {
                    pipeData(internet, o);
                }
                internet.close();
            }
            catch (final Throwable t2) {}
        }
    }
    
    public static void pipeData(final InputStream from, final OutputStream to) {
        try {
            final byte[] buf = IOUtils.buf.get();
            int read = 0;
            while ((read = from.read(buf)) > 0) {
                to.write(buf, 0, read);
            }
        }
        catch (final Throwable t) {}
    }
    
    public static byte[] pipeOut(final InputStream from) {
        final ByteArrayOutputStream to = new ByteArrayOutputStream();
        pipeData(from, to);
        return to.toByteArray();
    }
    
    public static byte[] pipeOutAvaliable(final InputStream from) {
        try {
            final byte[] buf = new byte[from.available()];
            from.read(buf);
            return buf;
        }
        catch (final Throwable buf2) {
            return IOUtils.ZERO_ARRAY;
        }
    }
    
    public static byte[] deflaterCompress(final byte[] data) {
        try {
            final ByteArrayOutputStream baos = new ByteArrayOutputStream();
            final DeflaterOutputStream o = new DeflaterOutputStream(baos, new Deflater(9));
            o.write(data);
            o.close();
            return baos.toByteArray();
        }
        catch (final Throwable baos2) {
            return IOUtils.ZERO_ARRAY;
        }
    }
    
    public static byte[] deflaterUncompress(byte[] data) {
        try {
            final InflaterInputStream i = new InflaterInputStream(new ByteArrayInputStream(data), new Inflater());
            data = pipeOut(i);
            i.close();
            return data;
        }
        catch (final Throwable j) {
            return IOUtils.ZERO_ARRAY;
        }
    }
    
    public static TwoTuple<InputStream, Boolean> getInput(final String url) {
        InputStream internet = null;
        boolean live = false;
        if (!IOUtils.cache.preventLiveConnection(url)) {
            try {
                final URL u = new URL(url);
                internet = u.openStream();
                live = true;
            }
            catch (final Throwable t) {}
        }
        if (internet == null) {
            internet = IOUtils.cache.pull(url);
        }
        return new TwoTuple<InputStream, Boolean>(internet, live);
    }
    
    public static long size(final File file) {
        if (file.isFile()) {
            try {
                return Files.size(file.toPath());
            }
            catch (final Throwable t) {}
        }
        long size = 0L;
        if (file.isDirectory()) {
            for (final File f : file.listFiles()) {
                size += size(f);
            }
        }
        return size;
    }
    
    public static String getFormattedFileSize(final long size) {
        if (size == -1L) {
            return "?";
        }
        final long B = size;
        final double KB = size / 1024.0;
        final double MB = KB / 1024.0;
        final double GB = MB / 1024.0;
        final double TB = GB / 1024.0;
        return (B < 1024L) ? (B + " B") : ((KB < 1024.0) ? (IOUtils.lenform.format(KB) + " KB") : ((MB < 1024.0) ? (IOUtils.lenform.format(MB) + " MB") : ((GB < 1024.0) ? (IOUtils.lenform.format(GB) + " GB") : (IOUtils.lenform.format(TB) + " TB"))));
    }
    
    public static String followRedirects(final String url) throws IOException {
        final URL obj = new URL(url);
        HttpURLConnection conn = (HttpURLConnection)obj.openConnection();
        conn.setReadTimeout(5000);
        conn.addRequestProperty("Accept-Language", "en-US,en;q=0.8");
        conn.addRequestProperty("User-Agent", "Mozilla");
        conn.addRequestProperty("Referer", "google.com");
        boolean redirect = false;
        final int status = conn.getResponseCode();
        if (status != 200 && (status == 302 || status == 301 || status == 303)) {
            redirect = true;
        }
        if (redirect) {
            final String newUrl = conn.getHeaderField("Location");
            final String cookies = conn.getHeaderField("Set-Cookie");
            conn = (HttpURLConnection)new URL(newUrl).openConnection();
            conn.setRequestProperty("Cookie", cookies);
            conn.addRequestProperty("Accept-Language", "en-US,en;q=0.8");
            conn.addRequestProperty("User-Agent", "Mozilla");
            conn.addRequestProperty("Referer", "google.com");
        }
        final String u = conn.getHeaderField("Location");
        return (u != null) ? u : url;
    }
    
    public static File pickFile(final File f) {
        if (f.isFile()) {
            final String ext = f.getName().contains(".") ? f.getName().substring(f.getName().lastIndexOf(".")) : "";
            final String name = f.getName().contains(".") ? f.getAbsolutePath().substring(0, f.getAbsolutePath().lastIndexOf(".")) : f.getAbsolutePath();
            int i = 1;
            File nf;
            while (true) {
                nf = new File(name + " (" + i + ")" + ext);
                if (!nf.isFile()) {
                    break;
                }
                ++i;
            }
            return nf;
        }
        if (f.isDirectory()) {
            final String name2 = f.getAbsolutePath();
            int j = 1;
            File nf2;
            while (true) {
                nf2 = new File(name2 + " (" + j + ")");
                if (!nf2.isDirectory()) {
                    break;
                }
                ++j;
            }
            return nf2;
        }
        return f;
    }
    
    static {
        cache = new VoidCacher();
        lenform = new DecimalFormat("#0.00");
        IOUtils.heapLimit = 4096;
        ZERO_ARRAY = new byte[0];
        buf = ThreadLocal.withInitial((Supplier<? extends byte[]>)new Supplier<byte[]>() {
            @Override
            public byte[] get() {
                return new byte[IOUtils.heapLimit];
            }
        });
    }
}
