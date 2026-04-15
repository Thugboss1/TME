// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.preprocessor;

import crafttweaker.runtime.ScriptFile;
import crafttweaker.api.network.NetworkSide;

public class SideOnlyPreprocessor extends PreprocessorActionBase
{
    public static final String PREPROCESSOR_NAME = "sideonly";
    private NetworkSide side;
    
    public SideOnlyPreprocessor(final String fileName, final String preprocessorLine, final int lineIndex) {
        super(fileName, preprocessorLine, lineIndex);
        final String s = preprocessorLine.substring("sideonly".length() + 1);
        final String trim;
        final String sideName = trim = s.trim();
        switch (trim) {
            case "client": {
                this.side = NetworkSide.SIDE_CLIENT;
                break;
            }
            case "server": {
                this.side = NetworkSide.SIDE_SERVER;
                break;
            }
            default: {
                this.side = NetworkSide.INVALID_SIDE;
                break;
            }
        }
    }
    
    @Override
    public void executeActionOnFind(final ScriptFile scriptFile) {
        scriptFile.setNetworkSide(this.side);
    }
    
    @Override
    public String getPreprocessorName() {
        return "sideonly";
    }
}
