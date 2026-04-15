// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.preprocessor;

import crafttweaker.runtime.ScriptFile;

public class PriorityPreprocessor extends PreprocessorActionBase
{
    private static final String PREPROCESSOR_NAME = "priority";
    private Integer priority;
    
    public PriorityPreprocessor(final String fileName, final String preprocessorLine, final int lineIndex) {
        super(fileName, preprocessorLine, lineIndex);
        final String s = preprocessorLine.substring(9).trim();
        try {
            this.priority = Integer.parseInt(s);
        }
        catch (final NumberFormatException e) {
            this.priority = null;
        }
    }
    
    @Override
    public void executeActionOnFind(final ScriptFile scriptFile) {
        if (this.priority != null) {
            scriptFile.setPriority(this.priority);
        }
    }
    
    @Override
    public String getPreprocessorName() {
        return "priority";
    }
}
