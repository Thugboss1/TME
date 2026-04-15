// 
// Decompiled by Procyon v0.6.0
// 

package nathan.phosphorcrashfix.core;

import java.util.Map;
import javax.annotation.Nullable;
import nathan.phosphorcrashfix.patches.PhosphorSlicePatch;
import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;

@IFMLLoadingPlugin.MCVersion("1.12.2")
@IFMLLoadingPlugin.Name("PCF Core Mod")
public class PCFCoreMod implements IFMLLoadingPlugin
{
    public String[] getASMTransformerClass() {
        final String[] transformers = { PhosphorSlicePatch.class.getName() };
        return transformers;
    }
    
    public String getModContainerClass() {
        return null;
    }
    
    @Nullable
    public String getSetupClass() {
        return null;
    }
    
    public void injectData(final Map<String, Object> data) {
    }
    
    public String getAccessTransformerClass() {
        return null;
    }
}
