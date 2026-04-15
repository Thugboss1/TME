// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.preprocessor;

import crafttweaker.CraftTweakerAPI;
import crafttweaker.runtime.ScriptFile;

public class ProfilePreprocessor extends PreprocessorActionBase
{
    private static final String PREPROCESSOR_NAME = "profile";
    
    public ProfilePreprocessor(final String fileName, final String preprocessorLine, final int lineIndex) {
        super(fileName, preprocessorLine, lineIndex);
    }
    
    @Override
    public void executeActionOnFind(final ScriptFile scriptFile) {
        CraftTweakerAPI.profile = true;
    }
    
    @Override
    public String getPreprocessorName() {
        return "profile";
    }
}
