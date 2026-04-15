// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.runtime.providers;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collections;
import crafttweaker.runtime.IScriptIterator;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.nio.charset.Charset;
import crafttweaker.runtime.IScriptProvider;

public class ScriptProviderCustom implements IScriptProvider
{
    private static final Charset UTF8;
    private final String moduleName;
    private final List<CustomScript> scripts;
    
    public ScriptProviderCustom(final String moduleName) {
        this.moduleName = moduleName;
        this.scripts = new ArrayList<CustomScript>();
    }
    
    public void add(final String name, final byte[] content) {
        this.scripts.add(new CustomScript(name, content));
    }
    
    public void add(final String name, final String content) {
        this.add(name, content.getBytes(ScriptProviderCustom.UTF8));
    }
    
    @Override
    public Iterator<IScriptIterator> getScripts() {
        return (Iterator<IScriptIterator>)Collections.singleton(new CustomScriptIterator()).iterator();
    }
    
    static {
        UTF8 = Charset.forName("UTF-8");
    }
    
    private static class CustomScript
    {
        private final String name;
        private final byte[] content;
        
        public CustomScript(final String name, final byte[] content) {
            this.name = name;
            this.content = content;
        }
    }
    
    private class CustomScriptIterator implements IScriptIterator
    {
        private final Iterator<CustomScript> iterator;
        private CustomScript current;
        
        public CustomScriptIterator() {
            this.iterator = ScriptProviderCustom.this.scripts.iterator();
        }
        
        private CustomScriptIterator(final CustomScript current) {
            this.iterator = ScriptProviderCustom.this.scripts.iterator();
            this.current = current;
        }
        
        @Override
        public String getGroupName() {
            return ScriptProviderCustom.this.moduleName;
        }
        
        @Override
        public boolean next() {
            if (this.iterator.hasNext()) {
                this.current = this.iterator.next();
                return true;
            }
            return false;
        }
        
        @Override
        public String getName() {
            if (this.current == null) {
                return "zzNullzz";
            }
            return this.current.name;
        }
        
        @Override
        public InputStream open() {
            return new ByteArrayInputStream(this.current.content);
        }
        
        @Override
        public IScriptIterator copyCurrent() {
            return new CustomScriptIterator(this.current);
        }
    }
}
