// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util;

import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.io.FileInputStream;
import java.util.ArrayList;
import net.minecraft.world.storage.ThreadedFileIOBase;
import java.util.Iterator;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.io.FileOutputStream;
import java.util.List;
import java.io.File;

public class FileUtils
{
    public static final int KB = 1024;
    public static final int MB = 1048576;
    public static final int GB = 1073741824;
    public static final double KB_D = 1024.0;
    public static final double MB_D = 1048576.0;
    public static final double GB_D = 1.073741824E9;
    
    public static File newFile(final File file) {
        if (!file.exists()) {
            try {
                final File parent = file.getParentFile();
                if (!parent.exists()) {
                    parent.mkdirs();
                }
                file.createNewFile();
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        return file;
    }
    
    public static void save(final File file, final List<String> list) throws Exception {
        final OutputStreamWriter fw = new OutputStreamWriter(new FileOutputStream(newFile(file)), StandardCharsets.UTF_8);
        final BufferedWriter br = new BufferedWriter(fw);
        for (final String s : list) {
            br.write(s);
            br.write(10);
        }
        br.close();
        fw.close();
    }
    
    public static void save(final File file, final String string) throws Exception {
        final OutputStreamWriter fw = new OutputStreamWriter(new FileOutputStream(newFile(file)), StandardCharsets.UTF_8);
        final BufferedWriter br = new BufferedWriter(fw);
        br.write(string);
        br.close();
        fw.close();
    }
    
    public static void saveSafe(final File file, final List<String> list) {
        ThreadedFileIOBase.func_178779_a().func_75735_a(() -> {
            try {
                save(file, list);
            }
            catch (final Exception ex) {
                ex.printStackTrace();
            }
            return false;
        });
    }
    
    public static void saveSafe(final File file, final String string) {
        ThreadedFileIOBase.func_178779_a().func_75735_a(() -> {
            try {
                save(file, string);
            }
            catch (final Exception ex) {
                ex.printStackTrace();
            }
            return false;
        });
    }
    
    public static List<File> listTree(final File file) {
        final List<File> l = new ArrayList<File>();
        listTree0(l, file);
        return l;
    }
    
    public static void listTree0(final List<File> list, final File file) {
        if (file.isDirectory()) {
            final File[] fl = file.listFiles();
            if (fl != null && fl.length > 0) {
                for (final File aFl : fl) {
                    listTree0(list, aFl);
                }
            }
        }
        else if (file.isFile()) {
            list.add(file);
        }
    }
    
    public static long getSize(final File file) {
        if (!file.exists()) {
            return 0L;
        }
        if (file.isFile()) {
            return file.length();
        }
        if (file.isDirectory()) {
            long length = 0L;
            final File[] f1 = file.listFiles();
            if (f1 != null && f1.length > 0) {
                for (final File aF1 : f1) {
                    length += getSize(aF1);
                }
            }
            return length;
        }
        return 0L;
    }
    
    public static String getSizeString(final double b) {
        if (b >= 1.073741824E9) {
            return String.format("%.1fGB", b / 1.073741824E9);
        }
        if (b >= 1048576.0) {
            return String.format("%.1fMB", b / 1048576.0);
        }
        if (b >= 1024.0) {
            return String.format("%.1fKB", b / 1024.0);
        }
        return (long)b + "B";
    }
    
    public static String getSizeString(final File file) {
        return getSizeString((double)getSize(file));
    }
    
    public static void copyFile(final File src, File dst) throws Exception {
        if (src.exists() && !src.equals(dst)) {
            if (src.isDirectory() && dst.isDirectory()) {
                for (final File f : listTree(src)) {
                    final File dst2 = new File(dst.getAbsolutePath() + File.separatorChar + f.getAbsolutePath().replace(src.getAbsolutePath(), ""));
                    copyFile(f, dst2);
                }
            }
            else {
                dst = newFile(dst);
                try (final FileInputStream fis = new FileInputStream(src);
                     final FileOutputStream fos = new FileOutputStream(dst);
                     final FileChannel srcC = fis.getChannel();
                     final FileChannel dstC = fos.getChannel()) {
                    dstC.transferFrom(srcC, 0L, srcC.size());
                }
            }
        }
    }
    
    public static boolean delete(final File file) {
        if (!file.exists()) {
            return false;
        }
        if (file.isFile()) {
            return file.delete();
        }
        final String[] files = file.list();
        if (files != null) {
            for (final String s : files) {
                delete(new File(file, s));
            }
        }
        return file.delete();
    }
    
    public static void deleteSafe(final File file) {
        ThreadedFileIOBase.func_178779_a().func_75735_a(() -> {
            try {
                if (file.exists() && !delete(file)) {
                    System.err.println("Failed to safely delete " + file.getAbsolutePath());
                }
            }
            catch (final Exception ex) {
                ex.printStackTrace();
            }
            return false;
        });
    }
    
    public static String getBaseName(final File file) {
        if (file.isDirectory()) {
            return file.getName();
        }
        final String name = file.getName();
        final int index = name.lastIndexOf(46);
        return (index == -1) ? name : name.substring(0, index);
    }
}
