// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.util;

import java.io.OutputStream;
import java.io.InputStream;
import java.io.FileOutputStream;
import java.util.Iterator;
import java.util.stream.Stream;
import java.nio.file.LinkOption;
import java.nio.file.Files;
import java.nio.file.FileVisitOption;
import java.nio.file.Path;
import java.nio.file.FileSystem;
import java.io.UnsupportedEncodingException;
import java.nio.file.FileSystems;
import java.nio.file.Paths;
import org.apache.commons.lang3.SystemUtils;
import java.net.URLDecoder;
import com.bloodnbonesgaming.lib.BNBGamingLib;
import java.io.IOException;
import java.io.Writer;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.Reader;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.File;

public class FileHelper
{
    public static BufferedReader openReader(final File file) throws FileNotFoundException {
        return new BufferedReader(new FileReader(file));
    }
    
    public static BufferedWriter openWriter(final File file) throws IOException {
        return new BufferedWriter(new FileWriter(file));
    }
    
    public static void writeText(final String fileName, final String text) {
        writeText(new File(fileName), text);
    }
    
    public static void writeText(final File file, final String text) {
        file.getParentFile().mkdirs();
        try (final BufferedWriter writer = openWriter(file)) {
            writer.write(text);
        }
        catch (final Exception e1) {
            BNBGamingLib.libInstance.getLog().error("Failed to write file " + file.getName());
            e1.printStackTrace();
        }
    }
    
    public static void copyDirectoryFromJar(final Class<?> classInJar, final String jarDirectory, final String destinationFolder) {
        final String path = classInJar.getProtectionDomain().getCodeSource().getLocation().getPath();
        try {
            final String decodedPath = URLDecoder.decode(path, "UTF-8");
            final String[] split = decodedPath.split("!");
            try (final FileSystem fileSystem = FileSystems.newFileSystem(Paths.get(split[0].substring(SystemUtils.IS_OS_WINDOWS ? 6 : 5), new String[0]), classInJar.getClassLoader())) {
                final Path jarPath = fileSystem.getPath(jarDirectory, new String[0]);
                iteratePath(classInJar, jarPath, jarDirectory, destinationFolder);
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
        catch (final UnsupportedEncodingException e2) {
            e2.printStackTrace();
        }
    }
    
    private static void iteratePath(final Class<?> classInJar, final Path jarPath, final String jarDirectory, final String destinationFolder) {
        try (final Stream<Path> walk = Files.walk(jarPath, Integer.MAX_VALUE, new FileVisitOption[0])) {
            for (final Path path : walk) {
                if (!Files.isDirectory(path, new LinkOption[0])) {
                    readWrite(classInJar, path.toString(), jarDirectory, destinationFolder);
                }
            }
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    private static void readWrite(final Class<?> classInJar, final String jarPosition, final String jarDirectory, final String destinationFolder) {
        final File end = new File(destinationFolder.concat(jarPosition.substring(jarDirectory.length())));
        try {
            end.getParentFile().mkdirs();
            end.createNewFile();
            final byte[] buffer = new byte[4096];
            try (final InputStream stream = classInJar.getResourceAsStream(jarPosition);
                 final OutputStream outStream = new FileOutputStream(end)) {
                int readBytes;
                while ((readBytes = stream.read(buffer)) > 0) {
                    outStream.write(buffer, 0, readBytes);
                }
            }
        }
        catch (final IOException e1) {
            e1.printStackTrace();
        }
    }
}
