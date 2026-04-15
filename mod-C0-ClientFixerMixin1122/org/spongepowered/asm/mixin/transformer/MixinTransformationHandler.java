// 
// Decompiled by Procyon v0.6.0
// 

package org.spongepowered.asm.mixin.transformer;

import org.spongepowered.asm.mixin.MixinEnvironment;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.service.ISyntheticClassInfo;
import org.spongepowered.asm.launch.Phases;
import cpw.mods.modlauncher.serviceapi.ILaunchPluginService;
import java.util.EnumSet;
import org.objectweb.asm.Type;
import org.spongepowered.asm.service.ISyntheticClassRegistry;
import org.spongepowered.asm.launch.IClassProcessor;

public class MixinTransformationHandler implements IClassProcessor
{
    private final Object initialisationLock;
    private MixinTransformer transformer;
    private ISyntheticClassRegistry registry;
    
    public MixinTransformationHandler() {
        this.initialisationLock = new Object();
    }
    
    @Override
    public EnumSet<ILaunchPluginService.Phase> handlesClass(final Type classType, final boolean isEmpty, final String reason) {
        if (!isEmpty) {
            return Phases.AFTER_ONLY;
        }
        if (this.registry == null) {
            return null;
        }
        final ISyntheticClassInfo syntheticClass = this.registry.findSyntheticClass(classType.getClassName());
        return (syntheticClass != null) ? Phases.AFTER_ONLY : null;
    }
    
    @Override
    public synchronized boolean processClass(final ILaunchPluginService.Phase phase, final ClassNode classNode, final Type classType, final String reason) {
        if (phase == ILaunchPluginService.Phase.BEFORE) {
            return false;
        }
        MixinTransformer transformer = null;
        if (this.transformer == null) {
            synchronized (this.initialisationLock) {
                transformer = this.transformer;
                if (transformer == null) {
                    final MixinTransformer transformer2 = new MixinTransformer();
                    this.transformer = transformer2;
                    transformer = transformer2;
                    this.registry = transformer.getExtensions().getSyntheticClassRegistry();
                }
            }
        }
        else {
            transformer = this.transformer;
        }
        if ("mixin".equals(reason)) {
            return false;
        }
        final MixinEnvironment environment = MixinEnvironment.getCurrentEnvironment();
        final ISyntheticClassInfo syntheticClass = this.registry.findSyntheticClass(classType.getClassName());
        if (syntheticClass != null) {
            return transformer.generateClass(environment, classType.getClassName(), classNode);
        }
        if ("computing_frames".equals(reason)) {
            return transformer.computeFramesForClass(environment, classType.getClassName(), classNode);
        }
        return transformer.transformClass(environment, classType.getClassName(), classNode);
    }
}
