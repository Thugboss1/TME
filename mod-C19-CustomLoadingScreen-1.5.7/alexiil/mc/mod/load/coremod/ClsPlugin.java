// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.coremod;

import java.io.File;
import alexiil.mc.mod.load.Translation;
import java.util.Map;
import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;

@IFMLLoadingPlugin.MCVersion("1.12.2")
@IFMLLoadingPlugin.TransformerExclusions({ "alexiil.mc.mod.load.coremod" })
@IFMLLoadingPlugin.SortingIndex(2147483567)
public class ClsPlugin implements IFMLLoadingPlugin
{
    public String[] getASMTransformerClass() {
        return new String[] { ClsTransformer.class.getName() };
    }
    
    public String getModContainerClass() {
        return null;
    }
    
    public String getSetupClass() {
        return null;
    }
    
    public void injectData(final Map<String, Object> data) {
        if (!Translation.scanUrlsForTranslations()) {
            File coremodLocation = data.get("coremodLocation");
            if (coremodLocation == null) {
                coremodLocation = new File("./../bin/");
            }
            Translation.scanFileForTranslations(coremodLocation);
        }
        Translation.setTranslator();
    }
    
    public String getAccessTransformerClass() {
        return null;
    }
}
