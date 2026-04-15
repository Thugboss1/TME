// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.preprocessor;

import crafttweaker.runtime.ScriptFile;

public interface IPreprocessor
{
    String getPreprocessorName();
    
    void executeActionOnFind(final ScriptFile p0);
    
    void executeActionOnFinish(final ScriptFile p0);
    
    String getPreprocessorLine();
    
    String getFileName();
    
    int getLineIndex();
}
