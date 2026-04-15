// 
// Decompiled by Procyon v0.6.0
// 

package me.jellysquid.mods.phosphor.mixins.plugins;

import org.apache.logging.log4j.LogManager;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.spongepowered.asm.lib.tree.ClassNode;
import java.util.List;
import java.util.Set;
import org.spongepowered.asm.mixin.MixinEnvironment;
import net.minecraft.launchwrapper.Launch;
import me.jellysquid.mods.phosphor.mod.PhosphorConfig;
import org.apache.logging.log4j.Logger;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;

public class LightingEnginePlugin implements IMixinConfigPlugin
{
    private static final Logger logger;
    public static boolean ENABLE_ILLEGAL_THREAD_ACCESS_WARNINGS;
    private PhosphorConfig config;
    private boolean spongePresent;
    
    @Override
    public void onLoad(final String mixinPackage) {
        LightingEnginePlugin.logger.debug("Loading configuration");
        this.config = PhosphorConfig.loadConfig();
        if (!this.config.enablePhosphor) {
            LightingEnginePlugin.logger.warn("Phosphor has been disabled through mod configuration! No patches will be applied...");
        }
        LightingEnginePlugin.ENABLE_ILLEGAL_THREAD_ACCESS_WARNINGS = this.config.enableIllegalThreadAccessWarnings;
        try {
            Class.forName("org.spongepowered.mod.SpongeCoremod");
            this.spongePresent = true;
        }
        catch (final Exception e) {
            this.spongePresent = false;
        }
        if (this.spongePresent) {
            LightingEnginePlugin.logger.info("Sponge has been detected on the classpath! Enabling Sponge specific patches...");
            LightingEnginePlugin.logger.warn("We cannot currently detect if you are using Sponge's async lighting patch. If you have not already done so, please disable it in your configuration file for SpongeForge or you will run into issues.");
        }
    }
    
    @Override
    public String getRefMapperConfig() {
        if (Launch.blackboard.get("fml.deobfuscatedEnvironment") == Boolean.TRUE) {
            return null;
        }
        return "mixins.phosphor.refmap.json";
    }
    
    @Override
    public boolean shouldApplyMixin(final String targetClassName, final String mixinClassName) {
        if (!this.config.enablePhosphor) {
            return false;
        }
        if (this.spongePresent) {
            if (mixinClassName.endsWith("$Vanilla")) {
                LightingEnginePlugin.logger.debug("Disabled mixin '{}' because we are in a SpongeForge environment", (Object)mixinClassName);
                return false;
            }
        }
        else if (mixinClassName.endsWith("$Sponge")) {
            LightingEnginePlugin.logger.debug("Disabled patch '{}' because we are in a standard Vanilla/Forge environment", (Object)mixinClassName);
            return false;
        }
        if (targetClassName.startsWith("net.minecraft.client") && MixinEnvironment.getCurrentEnvironment().getSide() != MixinEnvironment.Side.CLIENT) {
            LightingEnginePlugin.logger.debug("Disabled patch '{}' because it targets an client-side class unavailable in the current environment", (Object)mixinClassName);
            return false;
        }
        return true;
    }
    
    @Override
    public void acceptTargets(final Set<String> myTargets, final Set<String> otherTargets) {
    }
    
    @Override
    public List<String> getMixins() {
        return null;
    }
    
    @Override
    public void preApply(final String targetClassName, final ClassNode targetClass, final String mixinClassName, final IMixinInfo mixinInfo) {
    }
    
    @Override
    public void postApply(final String targetClassName, final ClassNode targetClass, final String mixinClassName, final IMixinInfo mixinInfo) {
    }
    
    static {
        logger = LogManager.getLogger("Phosphor Plugin");
        LightingEnginePlugin.ENABLE_ILLEGAL_THREAD_ACCESS_WARNINGS = false;
    }
}
