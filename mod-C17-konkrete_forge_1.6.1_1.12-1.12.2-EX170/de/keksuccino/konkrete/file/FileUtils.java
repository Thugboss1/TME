// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.file;

import java.util.Enumeration;
import java.util.zip.ZipFile;
import java.util.Iterator;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.apache.commons.io.IOUtils;
import java.io.BufferedOutputStream;
import java.io.BufferedInputStream;
import com.google.common.io.Files;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.io.FileOutputStream;
import java.io.File;

public class FileUtils
{
    public static void writeTextToFile(final File f, final boolean append, final String... text) throws IOException {
        final FileOutputStream fo = new FileOutputStream(f, append);
        final OutputStreamWriter os = new OutputStreamWriter(fo, StandardCharsets.UTF_8);
        final BufferedWriter writer = new BufferedWriter(os);
        if (text.length == 1) {
            writer.write(text[0]);
        }
        else if (text.length > 0) {
            for (final String s : text) {
                writer.write(s + "\n");
            }
        }
        writer.flush();
        try {
            if (writer != null) {
                writer.close();
            }
            if (fo != null) {
                fo.close();
            }
            if (os != null) {
                os.close();
            }
        }
        catch (final Exception ex) {}
    }
    
    public static List<String> getFileLines(final File f) {
        final List<String> list = new ArrayList<String>();
        try {
            final BufferedReader in = new BufferedReader(new InputStreamReader(new FileInputStream(f), StandardCharsets.UTF_8));
            for (String line = in.readLine(); line != null; line = in.readLine()) {
                list.add(line);
            }
            in.close();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    
    public static List<String> getFiles(final String path) {
        final List<String> list = new ArrayList<String>();
        final File f = new File(path);
        if (f.exists()) {
            for (final File file : f.listFiles()) {
                list.add(file.getAbsolutePath());
            }
        }
        return list;
    }
    
    public static List<String> getFilenames(final String path, final boolean includeExtension) {
        final List<String> list = new ArrayList<String>();
        final File f = new File(path);
        if (f.exists()) {
            for (final File file : f.listFiles()) {
                if (includeExtension) {
                    list.add(file.getName());
                }
                else {
                    list.add(Files.getNameWithoutExtension(file.getName()));
                }
            }
        }
        return list;
    }
    
    public static String generateAvailableFilename(final String dir, final String baseName, final String extension) {
        final File f = new File(dir);
        if (!f.exists() && f.isDirectory()) {
            f.mkdirs();
        }
        File f2 = new File(f.getPath() + "/" + baseName + "." + extension.replace(".", ""));
        for (int i = 1; f2.exists(); f2 = new File(f.getPath() + "/" + baseName + "_" + i + "." + extension.replace(".", "")), ++i) {}
        return f2.getName();
    }
    
    public static boolean copyFile(final File from, final File to) {
        if (!from.getAbsolutePath().replace("\\", "/").equals(to.getAbsolutePath().replace("\\", "/")) && from.exists() && from.isFile()) {
            final File toParent = to.getParentFile();
            if (toParent != null && !toParent.exists()) {
                toParent.mkdirs();
            }
            InputStream in = null;
            OutputStream out = null;
            try {
                in = new BufferedInputStream(new FileInputStream(from));
                out = new BufferedOutputStream(new FileOutputStream(to));
                final byte[] buffer = new byte[1024];
                int lengthRead;
                while ((lengthRead = in.read(buffer)) > 0) {
                    out.write(buffer, 0, lengthRead);
                    out.flush();
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
            IOUtils.closeQuietly(in);
            IOUtils.closeQuietly(out);
            try {
                for (int i = 0; !to.exists() && i < 200; ++i) {
                    Thread.sleep(50L);
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
            return to.exists();
        }
        return false;
    }
    
    public static boolean moveFile(final File from, final File to) throws IOException, InterruptedException {
        if (!from.getAbsolutePath().replace("\\", "/").equals(to.getAbsolutePath().replace("\\", "/")) && from.exists() && from.isFile()) {
            if (from.renameTo(to)) {
                for (int i = 0; !to.exists() && i < 200; ++i) {
                    Thread.sleep(50L);
                }
                return true;
            }
            if (copyFile(from, to)) {
                if (from.delete()) {
                    return true;
                }
                if (from.exists() && to.exists()) {
                    to.delete();
                    return false;
                }
            }
        }
        return false;
    }
    
    public static void compressToZip(final String pathToCompare, final String zipFile) {
        final byte[] buffer = new byte[1024];
        final String source = new File(pathToCompare).getName();
        FileOutputStream fos = null;
        ZipOutputStream zos = null;
        try {
            fos = new FileOutputStream(zipFile);
            zos = new ZipOutputStream(fos);
            for (final String file : getFiles(pathToCompare)) {
                final ZipEntry ze = new ZipEntry(source + File.separator + file);
                zos.putNextEntry(ze);
                try {
                    final FileInputStream in = new FileInputStream(file);
                    int len;
                    while ((len = in.read(buffer)) > 0) {
                        zos.write(buffer, 0, len);
                    }
                    in.close();
                }
                catch (final Exception e) {
                    e.printStackTrace();
                }
            }
            zos.closeEntry();
            fos.close();
        }
        catch (final Exception e2) {
            e2.printStackTrace();
            try {
                zos.close();
                fos.close();
            }
            catch (final Exception e2) {
                e2.printStackTrace();
            }
        }
        finally {
            try {
                zos.close();
                fos.close();
            }
            catch (final Exception e3) {
                e3.printStackTrace();
            }
        }
    }
    
    public static void compressToZip(final List<String> filePathsToCompare, final String zipFile) {
        final byte[] buffer = new byte[1024];
        FileOutputStream fos = null;
        ZipOutputStream zos = null;
        try {
            fos = new FileOutputStream(zipFile);
            zos = new ZipOutputStream(fos);
            for (final String file : filePathsToCompare) {
                final ZipEntry ze = new ZipEntry(Files.getNameWithoutExtension(zipFile) + "/" + file);
                zos.putNextEntry(ze);
                try {
                    final FileInputStream in = new FileInputStream(file);
                    int len;
                    while ((len = in.read(buffer)) > 0) {
                        zos.write(buffer, 0, len);
                    }
                    in.close();
                }
                catch (final Exception e) {
                    e.printStackTrace();
                }
            }
            zos.closeEntry();
        }
        catch (final IOException ex) {
            ex.printStackTrace();
            try {
                zos.close();
            }
            catch (final IOException e2) {
                e2.printStackTrace();
            }
        }
        finally {
            try {
                zos.close();
            }
            catch (final IOException e3) {
                e3.printStackTrace();
            }
        }
    }
    
    public static void unpackZip(final String zipPath, final String outputDir) throws IOException {
        final ZipFile zipFile = new ZipFile(zipPath);
        final Enumeration<? extends ZipEntry> entries = zipFile.entries();
        while (entries.hasMoreElements()) {
            final ZipEntry entry = (ZipEntry)entries.nextElement();
            final File entryDestination = new File(outputDir, entry.getName());
            if (entry.isDirectory()) {
                entryDestination.mkdirs();
            }
            else {
                entryDestination.getParentFile().mkdirs();
                final InputStream in = zipFile.getInputStream(entry);
                final OutputStream out = new FileOutputStream(entryDestination);
                IOUtils.copy(in, out);
            }
        }
        try {
            zipFile.close();
        }
        catch (final Exception ex) {}
    }
}
