// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.handlers;

import java.io.IOException;
import java.util.Enumeration;
import java.io.OutputStream;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.BufferedInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.io.File;

public class ZipHelper
{
    public static void unzip(final File zipFile, final File destination) throws IOException {
        final ZipFile zip = new ZipFile(zipFile);
        destination.mkdir();
        final Enumeration zipFileEntries = zip.entries();
        while (zipFileEntries.hasMoreElements()) {
            final ZipEntry entry = zipFileEntries.nextElement();
            final String currentEntry = entry.getName();
            final File destFile = new File(destination, currentEntry);
            final File destinationParent = destFile.getParentFile();
            destinationParent.mkdirs();
            if (!entry.isDirectory()) {
                final BufferedInputStream is = new BufferedInputStream(zip.getInputStream(entry));
                final byte[] data = new byte[2048];
                final FileOutputStream fos = new FileOutputStream(destFile);
                final BufferedOutputStream dest = new BufferedOutputStream(fos, 2048);
                int currentByte;
                while ((currentByte = is.read(data, 0, 2048)) != -1) {
                    dest.write(data, 0, currentByte);
                }
                dest.flush();
                dest.close();
                is.close();
            }
        }
    }
}
