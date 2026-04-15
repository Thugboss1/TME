// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.preprocessor;

import crafttweaker.CraftTweakerAPI;
import crafttweaker.runtime.ScriptFile;

public class SearchTreePreprocessor extends PreprocessorActionBase
{
    public static final String PREPROCESSOR_NAME = "disable_search_tree";
    
    public SearchTreePreprocessor(final String fileName, final String preprocessorLine, final int lineIndex) {
        super(fileName, preprocessorLine, lineIndex);
    }
    
    @Override
    public void executeActionOnFind(final ScriptFile scriptFile) {
        CraftTweakerAPI.logInfo("disable_search_tree Preprocessor found in " + scriptFile + ", disabling the search_tree");
        CraftTweakerAPI.ENABLE_SEARCH_TREE_RECALCULATION = false;
    }
    
    @Override
    public String getPreprocessorName() {
        return "disable_search_tree";
    }
}
