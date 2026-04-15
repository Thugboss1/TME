// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.runtime.providers;

import java.io.IOException;
import crafttweaker.CraftTweakerAPI;
import java.util.List;
import java.util.ArrayList;
import crafttweaker.runtime.IScriptIterator;
import java.util.Iterator;
import java.io.File;
import crafttweaker.runtime.IScriptProvider;

public class ScriptProviderDirectory implements IScriptProvider
{
    private final File directory;
    
    public ScriptProviderDirectory(final File directory) {
        if (directory == null) {
            throw new IllegalArgumentException("directory cannot be null");
        }
        this.directory = directory;
    }
    
    @Override
    public Iterator<IScriptIterator> getScripts() {
        final List<IScriptIterator> scripts = new ArrayList<IScriptIterator>();
        if (this.directory.exists()) {
            this.iterate(this.directory, scripts);
        }
        if (scripts.size() > 1) {
            scripts.sort((sc, sc1) -> {
                if (sc == null || sc1 == null) {
                    return -1;
                }
                else {
                    return sc.getName().compareTo(sc1.getName());
                }
            });
        }
        return scripts.iterator();
    }
    
    private void iterate(final File directoryIterated, final List<IScriptIterator> scripts) {
        final File[] files = directoryIterated.listFiles();
        if (files == null) {
            return;
        }
        for (final File file : files) {
            if (file.isDirectory()) {
                this.iterate(file, scripts);
            }
            else if (file.isFile() && file.getName().endsWith(".zs")) {
                scripts.add(new ScriptIteratorSingle(file, this.directory));
            }
            else if (file.isFile() && file.getName().endsWith(".zip")) {
                try {
                    scripts.add(new ScriptIteratorZip(file, this.directory));
                }
                catch (final IOException ex) {
                    CraftTweakerAPI.logError("Could not load " + file.getName() + ": " + ex.getMessage());
                }
            }
        }
    }
}
