// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.preprocessor;

import crafttweaker.util.SuppressErrorFlag;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.runtime.ScriptFile;

public class IKWIDPreprocessor extends PreprocessorActionBase
{
    private static final String PREPROCESSOR_NAME = "ikwid";
    
    public IKWIDPreprocessor(final String fileName, final String preprocessorLine, final int lineIndex) {
        super(fileName, preprocessorLine, lineIndex);
    }
    
    @Override
    public void executeActionOnFind(final ScriptFile scriptFile) {
        CraftTweakerAPI.logInfo("ikwid preprocessor is found in " + scriptFile.getEffectiveName() + ", warnings and errors aren't printed to the players' chat.");
        CraftTweakerAPI.setSuppressErrorFlag(SuppressErrorFlag.ALL);
    }
    
    @Override
    public String getPreprocessorName() {
        return "ikwid";
    }
}
