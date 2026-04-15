// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.preprocessor;

import crafttweaker.runtime.ScriptFile;

public abstract class PreprocessorActionBase implements IPreprocessor
{
    protected String preprocessorLine;
    protected String fileName;
    protected int lineIndex;
    
    public PreprocessorActionBase(final String fileName, final String preprocessorLine, final int lineIndex) {
        this.fileName = fileName;
        this.preprocessorLine = preprocessorLine;
        this.lineIndex = lineIndex;
    }
    
    @Override
    public void executeActionOnFind(final ScriptFile scriptFile) {
    }
    
    @Override
    public void executeActionOnFinish(final ScriptFile scriptFile) {
    }
    
    @Override
    public String getPreprocessorLine() {
        return this.preprocessorLine;
    }
    
    @Override
    public String getFileName() {
        return this.fileName;
    }
    
    @Override
    public int getLineIndex() {
        return this.lineIndex;
    }
}
