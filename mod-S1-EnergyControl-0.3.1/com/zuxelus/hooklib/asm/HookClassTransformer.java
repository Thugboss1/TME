// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.hooklib.asm;

import java.util.Iterator;
import org.objectweb.asm.ClassWriter;
import java.util.Collection;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassReader;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

public class HookClassTransformer
{
    public static HookLogger logger;
    protected HashMap<String, List<AsmHook>> hooksMap;
    private HookContainerParser containerParser;
    protected ClassMetadataReader classMetadataReader;
    
    public HookClassTransformer() {
        this.hooksMap = new HashMap<String, List<AsmHook>>();
        this.containerParser = new HookContainerParser(this);
        this.classMetadataReader = new ClassMetadataReader();
    }
    
    public void registerHook(final AsmHook hook) {
        if (this.hooksMap.containsKey(hook.getTargetClassName())) {
            this.hooksMap.get(hook.getTargetClassName()).add(hook);
        }
        else {
            final List<AsmHook> list = new ArrayList<AsmHook>(2);
            list.add(hook);
            this.hooksMap.put(hook.getTargetClassName(), list);
        }
    }
    
    public void registerHookContainer(final String className) {
        this.containerParser.parseHooks(className);
    }
    
    public void registerHookContainer(final byte[] classData) {
        this.containerParser.parseHooks(classData);
    }
    
    public byte[] transform(final String className, byte[] bytecode) {
        final List<AsmHook> hooks = this.hooksMap.get(className);
        if (hooks != null) {
            Collections.sort(hooks);
            HookClassTransformer.logger.debug("Injecting hooks into class " + className);
            try {
                final int majorVersion = (bytecode[6] & 0xFF) << 8 | (bytecode[7] & 0xFF);
                final boolean java7 = majorVersion > 50;
                final ClassReader cr = new ClassReader(bytecode);
                final ClassWriter cw = this.createClassWriter(java7 ? 2 : 1);
                final HookInjectorClassVisitor hooksWriter = this.createInjectorClassVisitor(cw, hooks);
                cr.accept((ClassVisitor)hooksWriter, java7 ? 4 : 8);
                bytecode = cw.toByteArray();
                for (final AsmHook hook : hooksWriter.injectedHooks) {
                    HookClassTransformer.logger.debug("Patching method " + hook.getPatchedMethodName());
                }
                hooks.removeAll(hooksWriter.injectedHooks);
            }
            catch (final Exception e) {
                HookClassTransformer.logger.severe("A problem has occurred during transformation of class " + className + ".");
                HookClassTransformer.logger.severe("Attached hooks:");
                for (final AsmHook hook2 : hooks) {
                    HookClassTransformer.logger.severe(hook2.toString());
                }
                HookClassTransformer.logger.severe("Stack trace:", e);
            }
            for (final AsmHook notInjected : hooks) {
                if (notInjected.isMandatory()) {
                    throw new RuntimeException("Can not find target method of mandatory hook " + notInjected);
                }
                HookClassTransformer.logger.warning("Can not find target method of hook " + notInjected);
            }
        }
        return bytecode;
    }
    
    protected HookInjectorClassVisitor createInjectorClassVisitor(final ClassWriter cw, final List<AsmHook> hooks) {
        return new HookInjectorClassVisitor(this, cw, hooks);
    }
    
    protected ClassWriter createClassWriter(final int flags) {
        return new SafeClassWriter(this.classMetadataReader, flags);
    }
    
    static {
        HookClassTransformer.logger = new HookLogger.SystemOutLogger();
    }
}
