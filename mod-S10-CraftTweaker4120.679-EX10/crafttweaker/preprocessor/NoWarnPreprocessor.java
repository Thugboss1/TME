// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.preprocessor;

import crafttweaker.util.SuppressErrorFlag;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.runtime.ScriptFile;

public class NoWarnPreprocessor extends PreprocessorActionBase
{
    public static final String PREPROCESSOR_NAME = "nowarn";
    
    public NoWarnPreprocessor(final String fileName, final String preprocessorLine, final int lineIndex) {
        super(fileName, preprocessorLine, lineIndex);
    }
    
    @Override
    public void executeActionOnFind(final ScriptFile scriptFile) {
        CraftTweakerAPI.logInfo("nowarn preprocessor is found in " + scriptFile.getEffectiveName() + ", warnings aren't printed to the players' chat.");
        CraftTweakerAPI.setSuppressErrorFlag(SuppressErrorFlag.ONLY_WARNINGS);
    }
    
    @Override
    public String getPreprocessorName() {
        return "nowarn";
    }
}
