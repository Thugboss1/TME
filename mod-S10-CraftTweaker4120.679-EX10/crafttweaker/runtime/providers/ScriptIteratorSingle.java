// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.runtime.providers;

import java.io.IOException;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.File;
import crafttweaker.runtime.IScriptIterator;

public class ScriptIteratorSingle implements IScriptIterator
{
    private final File file;
    private File directory;
    private boolean first;
    
    public ScriptIteratorSingle(final File file) {
        this.first = true;
        this.file = file;
    }
    
    public ScriptIteratorSingle(final File file, final File directory) {
        this.first = true;
        this.file = file;
        this.directory = directory;
    }
    
    @Override
    public String getGroupName() {
        if (this.file != null && this.directory != null) {
            return this.file.getAbsolutePath().substring(this.directory.getAbsolutePath().length() + 1);
        }
        if (this.file != null && this.file.getAbsolutePath().contains("scripts")) {
            return this.file.getAbsolutePath().split("scripts")[1];
        }
        if (this.file != null) {
            return this.file.getAbsolutePath();
        }
        return "invalid_group_name";
    }
    
    @Override
    public boolean next() {
        if (this.first) {
            this.first = false;
            return true;
        }
        return false;
    }
    
    @Override
    public String getName() {
        return this.file.getName();
    }
    
    @Override
    public InputStream open() throws IOException {
        return new BufferedInputStream(new FileInputStream(this.file));
    }
    
    @Override
    public IScriptIterator copyCurrent() {
        return new ScriptIteratorSingle(this.file, this.directory);
    }
}
