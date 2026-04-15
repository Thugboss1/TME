// 
// Decompiled by Procyon v0.6.0
// 

package org.spongepowered.asm.launch.platform;

import java.util.Collection;
import cpw.mods.modlauncher.Environment;
import java.util.Locale;
import cpw.mods.modlauncher.api.IEnvironment;
import cpw.mods.modlauncher.api.TypesafeMap;
import cpw.mods.modlauncher.Launcher;
import org.spongepowered.asm.launch.platform.container.IContainerHandle;

public class MixinPlatformAgentMinecraftForge extends MixinPlatformAgentAbstract implements IMixinPlatformServiceAgent
{
    @Override
    public void init() {
    }
    
    @Override
    public IMixinPlatformAgent.AcceptResult accept(final MixinPlatformManager manager, final IContainerHandle handle) {
        return IMixinPlatformAgent.AcceptResult.REJECTED;
    }
    
    @Override
    public String getSideName() {
        final Environment environment = Launcher.INSTANCE.environment();
        final String launchTarget = environment.getProperty((TypesafeMap.Key)IEnvironment.Keys.LAUNCHTARGET.get()).orElse("missing").toLowerCase(Locale.ROOT);
        if (launchTarget.contains("server")) {
            return "SERVER";
        }
        if (launchTarget.contains("client")) {
            return "CLIENT";
        }
        return null;
    }
    
    @Override
    public Collection<IContainerHandle> getMixinContainers() {
        return null;
    }
}
