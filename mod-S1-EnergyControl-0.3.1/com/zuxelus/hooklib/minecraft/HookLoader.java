// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.hooklib.minecraft;

import java.util.Map;
import com.zuxelus.hooklib.asm.AsmHook;
import com.zuxelus.hooklib.asm.HookClassTransformer;
import com.zuxelus.hooklib.asm.ClassMetadataReader;
import net.minecraftforge.fml.common.asm.transformers.DeobfuscationTransformer;
import java.util.Optional;
import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;

public abstract class HookLoader implements IFMLLoadingPlugin
{
    private static Optional<DeobfuscationTransformer> deobfuscationTransformer;
    private static ClassMetadataReader deobfuscationMetadataReader;
    
    static Optional<DeobfuscationTransformer> deobfuscationTransformer() {
        if (HookLibPlugin.getObfuscated() && !HookLoader.deobfuscationTransformer.isPresent()) {
            HookLoader.deobfuscationTransformer = Optional.of(new DeobfuscationTransformer());
        }
        return HookLoader.deobfuscationTransformer;
    }
    
    public static HookClassTransformer getTransformer() {
        return PrimaryClassTransformer.instance.registeredSecondTransformer ? MinecraftClassTransformer.instance : PrimaryClassTransformer.instance;
    }
    
    public static void registerHook(final AsmHook hook) {
        getTransformer().registerHook(hook);
    }
    
    public static void registerHookContainer(final String className) {
        getTransformer().registerHookContainer(className);
    }
    
    public static ClassMetadataReader getDeobfuscationMetadataReader() {
        return HookLoader.deobfuscationMetadataReader;
    }
    
    public String[] getLibraryRequestClass() {
        return null;
    }
    
    public String getAccessTransformerClass() {
        return null;
    }
    
    public String[] getASMTransformerClass() {
        return null;
    }
    
    public String getModContainerClass() {
        return null;
    }
    
    public String getSetupClass() {
        return null;
    }
    
    public void injectData(final Map<String, Object> data) {
        this.registerHooks();
    }
    
    protected abstract void registerHooks();
    
    static {
        HookLoader.deobfuscationTransformer = Optional.empty();
        HookLoader.deobfuscationMetadataReader = new DeobfuscationMetadataReader();
    }
}
