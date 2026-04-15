// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.preprocessors;

import crafttweaker.socket.CrTSocketHandler;
import crafttweaker.runtime.ScriptFile;
import crafttweaker.preprocessor.PreprocessorActionBase;

public class ZsLintPreprocessor extends PreprocessorActionBase
{
    private static final String PREPROCESSOR_NAME = "zslint";
    
    public ZsLintPreprocessor(final String fileName, final String preprocessorLine, final int lineIndex) {
        super(fileName, preprocessorLine, lineIndex);
    }
    
    @Override
    public void executeActionOnFinish(final ScriptFile scriptFile) {
        CrTSocketHandler.enableSocket();
    }
    
    @Override
    public String getPreprocessorName() {
        return "zslint";
    }
}
