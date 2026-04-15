// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.coremod;

import net.minecraft.launchwrapper.LaunchClassLoader;
import java.io.IOException;
import com.google.common.io.Files;
import com.google.common.base.Charsets;
import java.io.File;
import pl.asie.foamfix.shared.FoamFixShared;
import java.util.Map;
import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;

@IFMLLoadingPlugin.Name("Do not report to Forge! (If you haven't disabled the FoamFix coremod, try disabling it in the config! Note that this bit of text will still appear.)")
@IFMLLoadingPlugin.SortingIndex(1001)
@IFMLLoadingPlugin.TransformerExclusions({ "pl.asie.foamfix" })
public class FoamFixCore implements IFMLLoadingPlugin
{
    public String[] getASMTransformerClass() {
        return new String[] { "pl.asie.foamfix.coremod.FoamFixTransformer" };
    }
    
    public String getModContainerClass() {
        return "pl.asie.foamfix.coremod.FoamFixCoreContainer";
    }
    
    public String getSetupClass() {
        return null;
    }
    
    public void injectData(final Map<String, Object> data) {
        FoamFixShared.config.init(new File(new File("config"), "foamfix.cfg"), true);
        if (FoamFixShared.isCoremod) {
            if (FoamFixShared.config.clInitOptions) {
                try {
                    final File optionsFile = new File("options.txt");
                    if (!optionsFile.exists()) {
                        Files.write((CharSequence)"mipmapLevels:0\n", optionsFile, Charsets.UTF_8);
                    }
                    final File forgeCfgFile = new File(new File("config"), "forge.cfg");
                    if (!forgeCfgFile.exists()) {
                        Files.write((CharSequence)"client {\nB:alwaysSetupTerrainOffThread=true\n}\n", forgeCfgFile, Charsets.UTF_8);
                    }
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
            }
            if (this.getClass().getClassLoader() instanceof LaunchClassLoader) {
                if (FoamFixShared.config.geBlacklistLibraryTransformers) {
                    final LaunchClassLoader classLoader = (LaunchClassLoader)this.getClass().getClassLoader();
                    classLoader.addTransformerExclusion("com.ibm.icu.");
                    classLoader.addTransformerExclusion("com.sun.");
                    classLoader.addTransformerExclusion("gnu.trove.");
                    classLoader.addTransformerExclusion("io.netty.");
                    classLoader.addTransformerExclusion("it.unimi.dsi.fastutil.");
                    classLoader.addTransformerExclusion("joptsimple.");
                    classLoader.addTransformerExclusion("org.apache.");
                    classLoader.addTransformerExclusion("oshi.");
                    classLoader.addTransformerExclusion("scala.");
                }
                final LaunchClassLoader launchClassLoader = (LaunchClassLoader)this.getClass().getClassLoader();
            }
            FoamFixTransformer.init();
        }
    }
    
    public String getAccessTransformerClass() {
        return "pl.asie.foamfix.coremod.FoamFixAT";
    }
}
