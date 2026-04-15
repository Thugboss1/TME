// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.preprocessor;

import crafttweaker.CraftTweakerAPI;
import crafttweaker.runtime.ScriptFile;

public class DebugPreprocessor extends PreprocessorActionBase
{
    public static final String PREPROCESSOR_NAME = "debug";
    
    public DebugPreprocessor(final String fileName, final String preprocessorLine, final int lineIndex) {
        super(fileName, preprocessorLine, lineIndex);
    }
    
    @Override
    public void executeActionOnFind(final ScriptFile scriptFile) {
        CraftTweakerAPI.logInfo("Debug Preprocessor found in " + scriptFile + ", enabling debugmode");
        scriptFile.setDebugEnabled(true);
    }
    
    @Override
    public String getPreprocessorName() {
        return "debug";
    }
}
