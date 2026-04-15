// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.util;

import java.util.zip.ZipEntry;
import java.io.OutputStream;
import java.io.FileOutputStream;
import java.util.zip.ZipOutputStream;
import java.io.InputStream;
import java.io.FileInputStream;
import java.util.zip.ZipInputStream;
import java.io.IOException;
import java.io.File;

public final class FileUtil
{
    private FileUtil() {
    }
    
    public static boolean writeFileSafely(final File file, final FileOperation fileOperation) {
        final File fileNew = new File(file.getAbsolutePath());
        final File fileBackup = new File(file.getAbsolutePath() + ".bak");
        final File fileTemp = new File(file.getAbsolutePath() + ".tmp");
        try {
            if (fileTemp.exists() && !fileTemp.delete()) {
                throw new IOException("Could not delete old temp file");
            }
            fileOperation.handle(fileTemp);
            if (file.exists()) {
                if (fileBackup.exists() && !fileBackup.delete()) {
                    throw new IOException("Could not delete old backup");
                }
                if (!file.renameTo(fileBackup)) {
                    throw new IOException("Could not backup file");
                }
            }
            if (!fileTemp.renameTo(fileNew)) {
                throw new IOException("Could not rename temp file");
            }
            if (fileBackup.exists() && !fileBackup.delete()) {
                Log.get().error("Could not delete old backup file {}", (Object)fileBackup.getAbsoluteFile());
            }
            return true;
        }
        catch (final IOException e) {
            Log.get().error("Failed to save file {}.", (Object)fileNew, (Object)e);
            if (fileBackup.exists()) {
                if ((!fileNew.exists() || fileNew.delete()) && fileBackup.renameTo(fileNew)) {
                    Log.get().info("Restored file from backup.");
                    return false;
                }
                Log.get().error("Failed to restore file from backup file {}", (Object)fileBackup.getAbsoluteFile());
            }
            return false;
        }
    }
    
    public static void readFileSafely(final File file, final FileOperation fileOperation) {
        if (!file.exists()) {
            final File fileBackup = new File(file.getAbsolutePath() + ".bak");
            if (fileBackup.exists() && fileBackup.renameTo(file)) {
                Log.get().info("Restored file from backup.");
            }
        }
        if (file.exists()) {
            try {
                fileOperation.handle(file);
            }
            catch (final IOException e) {
                Log.get().error("Failed to read file {}.", (Object)file, (Object)e);
            }
        }
    }
    
    public static void readZipFileSafely(final File file, final String zipEntryName, final ZipInputFileOperation fileOperation) {
        readFileSafely(file, file1 -> {
            new ZipInputStream(new FileInputStream(file1));
            final ZipInputStream zipInputStream;
            final ZipInputStream zipInput = zipInputStream;
            if (getZipEntry(zipInput, zipEntryName)) {
                fileOperation.handle(zipInput);
                zipInput.close();
            }
        });
    }
    
    public static boolean writeZipFileSafely(final File file, final String zipEntryName, final ZipOutputFileOperation fileOperation) {
        return writeFileSafely(file, file1 -> {
            new ZipOutputStream(new FileOutputStream(file1));
            final ZipOutputStream zipOutputStream;
            final ZipOutputStream zipOutput = zipOutputStream;
            zipOutput.putNextEntry(new ZipEntry(zipEntryName));
            fileOperation.handle(zipOutput);
            zipOutput.closeEntry();
            zipOutput.close();
        });
    }
    
    public static boolean getZipEntry(final ZipInputStream zipInputStream, final String zipEntryName) throws IOException {
        while (true) {
            final ZipEntry zipEntry = zipInputStream.getNextEntry();
            if (zipEntry == null) {
                return false;
            }
            if (zipEntry.getName().equals(zipEntryName)) {
                return true;
            }
        }
    }
    
    @FunctionalInterface
    public interface ZipOutputFileOperation
    {
        void handle(final ZipOutputStream p0);
    }
    
    @FunctionalInterface
    public interface ZipInputFileOperation
    {
        void handle(final ZipInputStream p0);
    }
    
    @FunctionalInterface
    public interface FileOperation
    {
        void handle(final File p0) throws IOException;
    }
}
