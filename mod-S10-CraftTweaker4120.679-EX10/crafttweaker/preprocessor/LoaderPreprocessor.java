// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.preprocessor;

import crafttweaker.runtime.ScriptFile;
import java.util.Set;
import java.util.HashSet;

public class LoaderPreprocessor extends PreprocessorActionBase
{
    private static final String PREPROCESSOR_NAME = "loader";
    private String[] loaderNames;
    
    public LoaderPreprocessor(final String fileName, final String preprocessorLine, final int lineIndex) {
        super(fileName, preprocessorLine, lineIndex);
        final String substring = preprocessorLine.substring(7).trim();
        final String[] arr = substring.split("\\s+");
        final Set<String> set = new HashSet<String>();
        for (final String s : arr) {
            final String trim = s.trim();
            if (!trim.isEmpty()) {
                set.add(trim);
            }
        }
        this.loaderNames = set.toArray(new String[set.size()]);
    }
    
    @Override
    public void executeActionOnFind(final ScriptFile scriptFile) {
        scriptFile.setLoaderNames(this.loaderNames);
    }
    
    @Override
    public String getPreprocessorName() {
        return "loader";
    }
}
