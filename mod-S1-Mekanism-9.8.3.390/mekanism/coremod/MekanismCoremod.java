// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.coremod;

import java.util.Map;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;

@IFMLLoadingPlugin.SortingIndex(9999)
public class MekanismCoremod implements IFMLLoadingPlugin
{
    private static final String[] transformers;
    
    public String[] getASMTransformerClass() {
        return MekanismCoremod.transformers;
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
    
    static {
        transformers = new String[] { "mekanism.coremod.KeybindingMigrationHelper" };
    }
}
