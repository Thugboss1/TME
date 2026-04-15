// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.runtime.providers;

import java.util.HashSet;
import java.util.Set;
import crafttweaker.runtime.IScriptIterator;
import java.util.Iterator;
import crafttweaker.runtime.IScriptProvider;

public class ScriptProviderCascade implements IScriptProvider
{
    private final IScriptProvider[] providers;
    
    public ScriptProviderCascade(final IScriptProvider... providers) {
        this.providers = providers;
    }
    
    @Override
    public Iterator<IScriptIterator> getScripts() {
        return new MyScripterator();
    }
    
    private class MyScripterator implements Iterator<IScriptIterator>
    {
        private final Set<String> executed;
        private int currentIndex;
        private Iterator<IScriptIterator> current;
        private IScriptIterator currentValue;
        
        public MyScripterator() {
            this.executed = new HashSet<String>();
            this.currentIndex = ScriptProviderCascade.this.providers.length - 1;
            this.currentIndex = ScriptProviderCascade.this.providers.length - 1;
            this.current = ScriptProviderCascade.this.providers[this.currentIndex].getScripts();
            this.advance();
        }
        
        @Override
        public boolean hasNext() {
            return this.currentIndex >= 0;
        }
        
        @Override
        public IScriptIterator next() {
            final IScriptIterator result = this.currentValue;
            this.executed.add(result.getGroupName());
            this.advance();
            return result;
        }
        
        private void advance() {
            while (true) {
                if (!this.current.hasNext()) {
                    --this.currentIndex;
                    if (this.currentIndex < 0) {
                        return;
                    }
                    this.current = ScriptProviderCascade.this.providers[this.currentIndex].getScripts();
                }
                else {
                    if (this.currentIndex < 0) {
                        break;
                    }
                    this.currentValue = this.current.next();
                    if (!this.executed.contains(this.currentValue.getGroupName()) || !this.hasNext()) {
                        break;
                    }
                    continue;
                }
            }
        }
        
        @Override
        public void remove() {
            throw new UnsupportedOperationException("Not supported yet.");
        }
    }
}
