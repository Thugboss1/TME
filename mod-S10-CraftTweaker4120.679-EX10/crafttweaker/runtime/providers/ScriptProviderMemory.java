// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.runtime.providers;

import java.util.Iterator;
import java.util.Set;
import crafttweaker.util.FileUtil;
import crafttweaker.runtime.IScriptIterator;
import java.util.HashSet;
import java.io.DataOutputStream;
import java.io.OutputStream;
import java.util.zip.DeflaterOutputStream;
import java.io.ByteArrayOutputStream;
import java.util.List;
import java.io.IOException;
import crafttweaker.CraftTweakerAPI;
import java.util.ArrayList;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.zip.InflaterInputStream;
import java.io.ByteArrayInputStream;
import java.util.HashMap;
import java.util.Map;
import crafttweaker.runtime.IScriptProvider;

public class ScriptProviderMemory implements IScriptProvider
{
    private final Map<String, MemoryModule> modules;
    
    public ScriptProviderMemory(final byte[] scripts) {
        this.modules = new HashMap<String, MemoryModule>();
        try {
            final InflaterInputStream inflater = new InflaterInputStream(new ByteArrayInputStream(scripts));
            final DataInputStream inflaterData = new DataInputStream(inflater);
            for (String moduleName = inflaterData.readUTF(); moduleName.length() > 0; moduleName = inflaterData.readUTF()) {
                final List<MemoryFile> files = new ArrayList<MemoryFile>();
                for (String fileName = inflaterData.readUTF(); fileName.length() > 0; fileName = inflaterData.readUTF()) {
                    final byte[] data = new byte[inflaterData.readInt()];
                    inflaterData.readFully(data);
                    files.add(new MemoryFile(fileName, data));
                }
                this.modules.put(moduleName, new MemoryModule(moduleName, files));
            }
            inflaterData.close();
        }
        catch (final IOException ex) {
            CraftTweakerAPI.logError("Could not load transmitted scripts: " + ex.getMessage());
        }
    }
    
    public static byte[] collect(final IScriptProvider provider) {
        final ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            final DeflaterOutputStream deflater = new DeflaterOutputStream(output);
            final DataOutputStream deflaterData = new DataOutputStream(deflater);
            final Set<String> executed = new HashSet<String>();
            final Iterator<IScriptIterator> scripts = provider.getScripts();
            while (scripts.hasNext()) {
                final IScriptIterator script = scripts.next();
                if (!executed.contains(script.getGroupName())) {
                    executed.add(script.getGroupName());
                    deflaterData.writeUTF(script.getGroupName());
                    while (script.next()) {
                        final String name = script.getName();
                        final byte[] data = FileUtil.read(script.open());
                        if (data.length == 0) {
                            continue;
                        }
                        deflaterData.writeUTF(name);
                        deflaterData.writeInt(data.length);
                        deflaterData.write(data);
                    }
                    deflaterData.writeUTF("");
                }
            }
            deflaterData.writeUTF("");
            deflater.close();
        }
        catch (final IOException ex) {
            CraftTweakerAPI.logError("Could not collect scripts: " + ex.getMessage());
        }
        return output.toByteArray();
    }
    
    @Override
    public Iterator<IScriptIterator> getScripts() {
        return new ProviderIterator();
    }
    
    private class ProviderIterator implements Iterator<IScriptIterator>
    {
        private final Iterator<MemoryModule> baseIterator;
        
        private ProviderIterator() {
            this.baseIterator = ScriptProviderMemory.this.modules.values().iterator();
        }
        
        @Override
        public boolean hasNext() {
            return this.baseIterator.hasNext();
        }
        
        @Override
        public IScriptIterator next() {
            return new ScriptIterator(this.baseIterator.next());
        }
        
        @Override
        public void remove() {
            throw new UnsupportedOperationException("Not supported yet.");
        }
    }
    
    private static class ScriptIterator implements IScriptIterator
    {
        private final MemoryModule module;
        private final Iterator<MemoryFile> files;
        private MemoryFile current;
        
        public ScriptIterator(final MemoryModule module) {
            this.module = module;
            this.files = module.data.iterator();
            this.current = null;
        }
        
        private ScriptIterator(final MemoryModule module, final Iterator<MemoryFile> files, final MemoryFile current) {
            this.module = module;
            this.files = files;
            this.current = current;
        }
        
        @Override
        public String getGroupName() {
            return this.module.name;
        }
        
        @Override
        public boolean next() {
            if (this.files.hasNext()) {
                this.current = this.files.next();
                return true;
            }
            return false;
        }
        
        @Override
        public String getName() {
            return this.current.name;
        }
        
        @Override
        public InputStream open() {
            return new ByteArrayInputStream(this.current.data);
        }
        
        @Override
        public IScriptIterator copyCurrent() {
            return new ScriptIterator(this.module, this.files, this.current);
        }
    }
    
    private static class MemoryModule
    {
        private final String name;
        private final List<MemoryFile> data;
        
        public MemoryModule(final String name, final List<MemoryFile> data) {
            this.name = name;
            this.data = data;
        }
    }
    
    private static class MemoryFile
    {
        private final String name;
        private final byte[] data;
        
        public MemoryFile(final String name, final byte[] data) {
            this.name = name;
            this.data = data;
        }
    }
}
