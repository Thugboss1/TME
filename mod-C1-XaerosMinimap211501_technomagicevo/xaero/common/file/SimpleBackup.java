// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.file;

import java.nio.file.FileVisitor;
import java.util.Set;
import java.nio.file.FileVisitResult;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.SimpleFileVisitor;
import java.util.EnumSet;
import java.nio.file.FileVisitOption;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;

public class SimpleBackup
{
    public static Path moveToBackup(final Path directory) {
        return moveToBackup(directory.getParent(), directory);
    }
    
    public static Path moveToBackup(final Path backupFolderParent, final Path directory) {
        Path backupFolder;
        for (backupFolder = backupFolderParent.resolve("backup"); Files.exists(backupFolder, new LinkOption[0]); backupFolder = backupFolder.getParent().resolve(backupFolder.getFileName().toString() + "-")) {}
        final Path backupPath = backupFolder.resolve(directory.getFileName());
        try {
            Files.createDirectories(backupFolder, (FileAttribute<?>[])new FileAttribute[0]);
            Files.move(directory, backupPath, new CopyOption[0]);
        }
        catch (final IOException e) {
            throw new RuntimeException("Failed to backup a directory! Can't continue.", e);
        }
        return backupPath;
    }
    
    public static void copyDirectoryWithContents(final Path from, final Path to, final int maxDepth, final CopyOption... copyOptions) throws IOException {
        Files.walkFileTree(from, EnumSet.of(FileVisitOption.FOLLOW_LINKS), maxDepth, new SimpleFileVisitor<Path>() {
            @Override
            public FileVisitResult preVisitDirectory(final Path dir, final BasicFileAttributes attrs) throws IOException {
                final Path targetPath = to.resolve(from.relativize(dir));
                if (!Files.exists(targetPath, new LinkOption[0])) {
                    Files.createDirectory(targetPath, (FileAttribute<?>[])new FileAttribute[0]);
                }
                return FileVisitResult.CONTINUE;
            }
            
            @Override
            public FileVisitResult visitFile(final Path file, final BasicFileAttributes attrs) throws IOException {
                Files.copy(file, to.resolve(from.relativize(file)), copyOptions);
                return FileVisitResult.CONTINUE;
            }
        });
    }
}
