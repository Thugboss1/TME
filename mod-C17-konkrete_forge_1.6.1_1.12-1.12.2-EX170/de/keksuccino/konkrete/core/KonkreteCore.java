// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.core;

import java.util.Map;
import javax.annotation.Nullable;
import org.spongepowered.asm.mixin.Mixins;
import org.spongepowered.asm.launch.MixinBootstrap;
import org.apache.logging.log4j.LogManager;
import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;

@IFMLLoadingPlugin.SortingIndex(1)
public class KonkreteCore implements IFMLLoadingPlugin
{
    public KonkreteCore() {
        LogManager.getLogger().info("[KONKRETE] LOADING CORE PLUGIN!");
        MixinBootstrap.init();
        Mixins.addConfiguration("konkrete.mixin.json");
        MixinConfigLoader.loadConfigs();
    }
    
    public String[] getASMTransformerClass() {
        return new String[0];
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
