// 
// Decompiled by Procyon v0.6.0
// 

package me.jellysquid.mods.phosphor.core;

import org.apache.logging.log4j.LogManager;
import org.spongepowered.asm.mixin.Mixins;
import org.spongepowered.asm.launch.MixinBootstrap;
import java.util.Map;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.relauncher.IFMLCallHook;

public class PhosphorFMLSetupHook implements IFMLCallHook
{
    private static final Logger logger;
    
    public void injectData(final Map<String, Object> data) {
    }
    
    public Void call() {
        PhosphorFMLSetupHook.logger.debug("Success! Phosphor has been called into from Forge... initializing Mixin environment and configurations");
        MixinBootstrap.init();
        Mixins.addConfiguration("mixins.phosphor.json");
        return null;
    }
    
    static {
        logger = LogManager.getLogger("Phosphor Forge Core");
    }
}
