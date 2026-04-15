// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.preprocessor;

import crafttweaker.runtime.ScriptFile;

public class CrTScriptLoadEvent
{
    private ScriptFile scriptFile;
    
    public CrTScriptLoadEvent(final ScriptFile scriptFile) {
        this.scriptFile = scriptFile;
    }
    
    public ScriptFile getScriptFile() {
        return this.scriptFile;
    }
}
