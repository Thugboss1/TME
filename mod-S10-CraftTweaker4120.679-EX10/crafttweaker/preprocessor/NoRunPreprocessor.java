// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.preprocessor;

import crafttweaker.runtime.ScriptFile;

public class NoRunPreprocessor extends PreprocessorActionBase
{
    private static final String PREPROCESSOR_NAME = "norun";
    
    public NoRunPreprocessor(final String fileName, final String preprocessorLine, final int lineIndex) {
        super(fileName, preprocessorLine, lineIndex);
    }
    
    @Override
    public void executeActionOnFind(final ScriptFile scriptFile) {
        scriptFile.setParsingBlocked(true);
        scriptFile.setCompileBlocked(true);
        scriptFile.setExecutionBlocked(true);
    }
    
    @Override
    public String getPreprocessorName() {
        return "norun";
    }
}
