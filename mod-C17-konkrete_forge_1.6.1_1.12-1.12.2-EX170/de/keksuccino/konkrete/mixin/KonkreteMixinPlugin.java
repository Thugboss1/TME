// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.mixin;

import org.apache.logging.log4j.LogManager;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.objectweb.asm.tree.ClassNode;
import java.util.List;
import java.util.Set;
import org.apache.logging.log4j.Logger;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;

public class KonkreteMixinPlugin implements IMixinConfigPlugin
{
    private static final Logger LOGGER;
    
    public void onLoad(final String mixinPackage) {
    }
    
    public String getRefMapperConfig() {
        return null;
    }
    
    public boolean shouldApplyMixin(final String targetClassName, final String mixinClassName) {
        KonkreteMixinPlugin.LOGGER.info("[KONKRETE] APPLYING MIXIN: " + mixinClassName + " | TO TARGET: " + targetClassName);
        return true;
    }
    
    public void acceptTargets(final Set<String> myTargets, final Set<String> otherTargets) {
    }
    
    public List<String> getMixins() {
        return null;
    }
    
    public void preApply(final String targetClassName, final ClassNode targetClass, final String mixinClassName, final IMixinInfo mixinInfo) {
    }
    
    public void postApply(final String targetClassName, final ClassNode targetClass, final String mixinClassName, final IMixinInfo mixinInfo) {
    }
    
    static {
        LOGGER = LogManager.getLogger();
    }
}
