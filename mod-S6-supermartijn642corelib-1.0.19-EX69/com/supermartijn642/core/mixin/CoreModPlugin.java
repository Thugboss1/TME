// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core.mixin;

import java.util.Map;
import org.spongepowered.asm.mixin.Mixins;
import org.spongepowered.asm.launch.MixinBootstrap;
import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;

@IFMLLoadingPlugin.MCVersion("1.12.2")
@IFMLLoadingPlugin.Name("SuperMartijn642's Core Lib Plugin")
public class CoreModPlugin implements IFMLLoadingPlugin
{
    public CoreModPlugin() {
        MixinBootstrap.init();
        Mixins.addConfiguration("supermartijn642corelib.mixins.json");
    }
    
    public String[] getASMTransformerClass() {
        return new String[0];
    }
    
    public String getModContainerClass() {
        return null;
    }
    
    public String getSetupClass() {
        return null;
    }
    
    public void injectData(final Map<String, Object> data) {
    }
    
    public String getAccessTransformerClass() {
        return null;
    }
}
