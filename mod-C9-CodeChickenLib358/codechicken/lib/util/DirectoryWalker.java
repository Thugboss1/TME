// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.util;

import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.io.File;
import java.util.function.Predicate;

public class DirectoryWalker
{
    private final Predicate<File> folder_filter;
    private final Predicate<File> file_filter;
    public static final Predicate<File> TRUE;
    public static final Predicate<File> FALSE;
    
    public DirectoryWalker(final Predicate<File> folder_filter, final Predicate<File> file_filter) {
        this.folder_filter = folder_filter;
        this.file_filter = file_filter;
    }
    
    public List<File> walk(final File folder) {
        final List<File> files = new LinkedList<File>();
        if (folder.isDirectory()) {
            final File[] list = folder.listFiles();
            if (list != null) {
                for (final File file : list) {
                    if (file.isDirectory() && this.folder_filter.test(file)) {
                        files.addAll(this.walk(file));
                    }
                    else if (file.isFile() && this.file_filter.test(file)) {
                        files.add(file);
                    }
                }
            }
            return files;
        }
        throw new IllegalArgumentException("Input was not a directory.");
    }
    
    static {
        TRUE = (file -> true);
        FALSE = (file -> false);
    }
}
