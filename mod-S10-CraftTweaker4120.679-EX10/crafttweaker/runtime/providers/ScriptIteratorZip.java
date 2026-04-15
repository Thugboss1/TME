// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.runtime.providers;

import java.io.InputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.List;
import java.util.ArrayList;
import java.util.zip.ZipEntry;
import java.util.Iterator;
import java.util.zip.ZipFile;
import java.io.File;
import crafttweaker.runtime.IScriptIterator;

public class ScriptIteratorZip implements IScriptIterator
{
    private final File file;
    private final ZipFile zipFile;
    private final Iterator<ZipEntry> entries;
    private final File directory;
    private ZipEntry current;
    
    private ScriptIteratorZip(final File file, final ZipFile zipFile, final Iterator<ZipEntry> entries, final File directory, final ZipEntry current) {
        this.file = file;
        this.zipFile = zipFile;
        this.entries = entries;
        this.directory = directory;
        this.current = current;
    }
    
    public ScriptIteratorZip(final File file) throws IOException {
        this.file = file;
        this.directory = null;
        this.zipFile = new ZipFile(file);
        final List<ZipEntry> entriesList = new ArrayList<ZipEntry>();
        final Enumeration<? extends ZipEntry> original = this.zipFile.entries();
        while (original.hasMoreElements()) {
            final ZipEntry entry = (ZipEntry)original.nextElement();
            if (entry.getName().toLowerCase().endsWith(".zs")) {
                entriesList.add(entry);
            }
        }
        this.entries = entriesList.iterator();
    }
    
    public ScriptIteratorZip(final File file, final File directory) throws IOException {
        this.file = file;
        this.directory = directory;
        this.zipFile = new ZipFile(file);
        final List<ZipEntry> entriesList = new ArrayList<ZipEntry>();
        final Enumeration<? extends ZipEntry> original = this.zipFile.entries();
        while (original.hasMoreElements()) {
            final ZipEntry entry = (ZipEntry)original.nextElement();
            if (entry.getName().toLowerCase().endsWith(".zs")) {
                entriesList.add(entry);
            }
        }
        this.entries = entriesList.iterator();
    }
    
    public String getCurrentName() {
        return this.current.getName();
    }
    
    @Override
    public String getGroupName() {
        if (this.file != null && this.directory != null) {
            return this.file.getAbsolutePath().substring(this.directory.getAbsolutePath().length() + 1);
        }
        return (this.file != null) ? this.file.getName() : "invalid_group_name";
    }
    
    @Override
    public boolean next() {
        if (this.entries.hasNext()) {
            this.current = this.entries.next();
            return true;
        }
        return false;
    }
    
    @Override
    public String getName() {
        if (this.current == null || this.zipFile == null) {
            return "zzNullzz";
        }
        return this.current.getName().split("/")[this.current.getName().split("/").length - 1];
    }
    
    @Override
    public InputStream open() throws IOException {
        return this.zipFile.getInputStream(this.current);
    }
    
    @Override
    public IScriptIterator copyCurrent() {
        return new ScriptIteratorZip(this.file, this.zipFile, this.entries, this.directory, this.current);
    }
}
