// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.preprocessors;

import java.util.Iterator;
import net.minecraftforge.fml.common.Loader;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.runtime.ScriptFile;
import java.util.ArrayList;
import java.util.List;
import crafttweaker.preprocessor.PreprocessorActionBase;

public class ModLoadedPreprocessor extends PreprocessorActionBase
{
    private static final String PREPROCESSOR_NAME = "modloaded";
    private List<LoadedMod> modNames;
    
    public ModLoadedPreprocessor(final String fileName, final String preprocessorLine, final int lineIndex) {
        super(fileName, preprocessorLine, lineIndex);
        this.modNames = new ArrayList<LoadedMod>();
        final String s = preprocessorLine.substring(10);
        final String[] split;
        final String[] names = split = s.split(" ");
        for (final String name : split) {
            String n = name.trim();
            if (n.length() > 0) {
                boolean shouldBeLoaded = true;
                if (n.startsWith("!")) {
                    n = n.substring(1);
                    shouldBeLoaded = false;
                }
                this.modNames.add(new LoadedMod(n, shouldBeLoaded));
            }
        }
    }
    
    @Override
    public void executeActionOnFind(final ScriptFile scriptFile) {
        if (!this.checkAreLoaded(this.modNames)) {
            CraftTweakerAPI.logInfo("Ignoring script " + scriptFile + " due to the following #modloaded preprocessor settings: " + this.modNames);
            scriptFile.setParsingBlocked(true);
            scriptFile.setCompileBlocked(true);
            scriptFile.setExecutionBlocked(true);
        }
    }
    
    @Override
    public String getPreprocessorName() {
        return "modloaded";
    }
    
    private boolean checkAreLoaded(final List<LoadedMod> modNames) {
        for (final LoadedMod mod : modNames) {
            if (Loader.isModLoaded(mod.modName) != mod.shouldBeLoaded) {
                return false;
            }
        }
        return true;
    }
    
    private static class LoadedMod
    {
        String modName;
        boolean shouldBeLoaded;
        
        LoadedMod(final String modName, final boolean shouldBeLoaded) {
            this.modName = modName;
            this.shouldBeLoaded = shouldBeLoaded;
        }
        
        @Override
        public String toString() {
            return "{" + (this.shouldBeLoaded ? "" : "!") + this.modName + "}";
        }
    }
}
