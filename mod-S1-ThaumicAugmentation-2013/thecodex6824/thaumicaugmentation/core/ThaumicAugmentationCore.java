// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.core;

import org.apache.logging.log4j.LogManager;
import thecodex6824.thaumicaugmentation.api.ThaumicAugmentationAPI;
import java.util.Map;
import java.util.Set;
import java.io.File;
import com.google.common.collect.ImmutableSet;
import net.minecraftforge.common.config.Configuration;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;

@IFMLLoadingPlugin.Name("Thaumic Augmentation Core Plugin")
@IFMLLoadingPlugin.MCVersion("1.12.2")
@IFMLLoadingPlugin.SortingIndex(1005)
@IFMLLoadingPlugin.TransformerExclusions({ "thecodex6824.thaumicaugmentation.core" })
public class ThaumicAugmentationCore implements IFMLLoadingPlugin
{
    private static Logger log;
    private static Configuration config;
    private static boolean enabled;
    private static ImmutableSet<String> excludedTransformers;
    
    public ThaumicAugmentationCore() {
        if (ThaumicAugmentationCore.config != null) {
            throw new RuntimeException("Coremod loading twice (?)");
        }
        ThaumicAugmentationCore.config = new Configuration(new File("config", "thaumicaugmentation.cfg"));
        ThaumicAugmentationCore.enabled = !ThaumicAugmentationCore.config.getBoolean("DisableCoremod", "general", false, "");
        ThaumicAugmentationCore.excludedTransformers = (ImmutableSet<String>)ImmutableSet.copyOf((Object[])ThaumicAugmentationCore.config.getStringList("DisabledTransformers", "general", new String[0], ""));
    }
    
    public static Logger getLogger() {
        return ThaumicAugmentationCore.log;
    }
    
    public static boolean isEnabled() {
        return ThaumicAugmentationCore.enabled;
    }
    
    public static Configuration getConfig() {
        return ThaumicAugmentationCore.config;
    }
    
    public static Set<String> getExcludedTransformers() {
        return (Set<String>)ThaumicAugmentationCore.excludedTransformers;
    }
    
    public String getAccessTransformerClass() {
        return null;
    }
    
    public String[] getASMTransformerClass() {
        return new String[] { "thecodex6824.thaumicaugmentation.core.TATransformer" };
    }
    
    public String getModContainerClass() {
        return null;
    }
    
    public String getSetupClass() {
        return null;
    }
    
    public void injectData(final Map<String, Object> data) {
        if (ThaumicAugmentationCore.enabled) {
            ThaumicAugmentationAPI.setCoremodAvailable();
        }
        else {
            ThaumicAugmentationCore.log.info("Thaumic Augmentation coremod disabled by config request");
        }
    }
    
    static {
        ThaumicAugmentationCore.log = LogManager.getLogger("thaumicaugmentationcore");
    }
}
