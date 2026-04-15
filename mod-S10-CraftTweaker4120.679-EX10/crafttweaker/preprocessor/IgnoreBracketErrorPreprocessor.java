// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.preprocessor;

import crafttweaker.CraftTweakerAPI;
import crafttweaker.runtime.ScriptFile;

public class IgnoreBracketErrorPreprocessor extends PreprocessorActionBase
{
    public static final String PREPROCESSOR_NAME = "ignoreBracketError";
    
    public IgnoreBracketErrorPreprocessor(final String fileName, final String preprocessorLine, final int lineIndex) {
        super(fileName, preprocessorLine, lineIndex);
    }
    
    @Override
    public void executeActionOnFind(final ScriptFile scriptFile) {
        CraftTweakerAPI.logInfo("IgnoreBracketErrorPreprocessor found in " + scriptFile + ", ignoring errors in that file");
        scriptFile.setIgnoreBracketErrors(true);
    }
    
    @Override
    public String getPreprocessorName() {
        return "ignoreBracketError";
    }
}
