// 
// Decompiled by Procyon v0.6.0
// 

package org.spongepowered.asm.mixin.transformer;

import org.objectweb.asm.AnnotationVisitor;
import org.spongepowered.asm.util.asm.ASM;
import org.objectweb.asm.commons.ClassRemapper;
import java.io.IOException;
import org.spongepowered.asm.service.MixinService;
import org.objectweb.asm.commons.Remapper;
import org.apache.logging.log4j.LogManager;
import java.util.UUID;
import org.spongepowered.asm.mixin.transformer.throwables.InvalidMixinException;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import java.util.HashMap;
import java.util.Map;
import org.spongepowered.asm.service.ISyntheticClassInfo;
import org.spongepowered.asm.util.IConsumer;
import org.apache.logging.log4j.Logger;
import org.spongepowered.asm.mixin.transformer.ext.IClassGenerator;

final class InnerClassGenerator implements IClassGenerator
{
    private static final Logger logger;
    private final IConsumer<ISyntheticClassInfo> registry;
    private final Map<String, String> innerClassNames;
    private final Map<String, InnerClassInfo> innerClasses;
    
    public InnerClassGenerator(final IConsumer<ISyntheticClassInfo> registry) {
        this.innerClassNames = new HashMap<String, String>();
        this.innerClasses = new HashMap<String, InnerClassInfo>();
        this.registry = registry;
    }
    
    @Override
    public String getName() {
        return "inner";
    }
    
    public String registerInnerClass(final MixinInfo owner, final String originalName, final MixinTargetContext context) {
        final String id = String.format("%s%s", originalName, context);
        String ref = this.innerClassNames.get(id);
        if (ref == null) {
            ref = getUniqueReference(originalName, context);
            final InnerClassInfo info = new InnerClassInfo(owner, ref, originalName, owner, context);
            this.innerClassNames.put(id, ref);
            this.innerClasses.put(ref, info);
            this.registry.accept(info);
            InnerClassGenerator.logger.debug("Inner class {} in {} on {} gets unique name {}", new Object[] { originalName, owner.getClassRef(), context.getTargetClassRef(), ref });
        }
        return ref;
    }
    
    @Override
    public boolean generate(final String name, final ClassNode classNode) {
        final String ref = name.replace('.', '/');
        final InnerClassInfo info = this.innerClasses.get(ref);
        return info != null && this.generate(info, classNode);
    }
    
    private boolean generate(final InnerClassInfo info, final ClassNode classNode) {
        try {
            InnerClassGenerator.logger.debug("Generating mapped inner class {} (originally {})", new Object[] { info.getName(), info.getOriginalName() });
            info.accept((ClassVisitor)new InnerClassAdapter((ClassVisitor)classNode, info));
            return true;
        }
        catch (final InvalidMixinException ex) {
            throw ex;
        }
        catch (final Exception ex2) {
            InnerClassGenerator.logger.catching((Throwable)ex2);
            return false;
        }
    }
    
    private static String getUniqueReference(final String originalName, final MixinTargetContext context) {
        String name = originalName.substring(originalName.lastIndexOf(36) + 1);
        if (name.matches("^[0-9]+$")) {
            name = "Anonymous";
        }
        return String.format("%s$%s$%s", context.getTargetClassRef(), name, UUID.randomUUID().toString().replace("-", ""));
    }
    
    static {
        logger = LogManager.getLogger("mixin");
    }
    
    static class InnerClassInfo extends Remapper implements ISyntheticClassInfo
    {
        private final IMixinInfo mixin;
        private final String name;
        private final String originalName;
        private final MixinInfo owner;
        private final MixinTargetContext target;
        private final String ownerName;
        private final String targetName;
        private int loadCounter;
        
        InnerClassInfo(final IMixinInfo mixin, final String name, final String originalName, final MixinInfo owner, final MixinTargetContext target) {
            this.mixin = mixin;
            this.name = name;
            this.originalName = originalName;
            this.owner = owner;
            this.ownerName = owner.getClassRef();
            this.target = target;
            this.targetName = target.getTargetClassRef();
        }
        
        public IMixinInfo getMixin() {
            return this.mixin;
        }
        
        public boolean isLoaded() {
            return this.loadCounter > 0;
        }
        
        public String getName() {
            return this.name;
        }
        
        public String getClassName() {
            return this.name.replace('/', '.');
        }
        
        String getOriginalName() {
            return this.originalName;
        }
        
        MixinInfo getOwner() {
            return this.owner;
        }
        
        MixinTargetContext getTarget() {
            return this.target;
        }
        
        String getOwnerName() {
            return this.ownerName;
        }
        
        String getTargetName() {
            return this.targetName;
        }
        
        void accept(final ClassVisitor classVisitor) throws ClassNotFoundException, IOException {
            final ClassNode classNode = MixinService.getService().getBytecodeProvider().getClassNode(this.originalName);
            classNode.accept(classVisitor);
            ++this.loadCounter;
        }
        
        public String mapMethodName(final String owner, final String name, final String desc) {
            if (this.ownerName.equalsIgnoreCase(owner)) {
                final ClassInfo.Method method = this.owner.getClassInfo().findMethod(name, desc, 10);
                if (method != null) {
                    return method.getName();
                }
            }
            return super.mapMethodName(owner, name, desc);
        }
        
        public String map(final String key) {
            if (this.originalName.equals(key)) {
                return this.name;
            }
            if (this.ownerName.equals(key)) {
                return this.targetName;
            }
            return key;
        }
        
        public String toString() {
            return this.name;
        }
    }
    
    static class InnerClassAdapter extends ClassRemapper
    {
        private final InnerClassInfo info;
        
        public InnerClassAdapter(final ClassVisitor cv, final InnerClassInfo info) {
            super(ASM.API_VERSION, cv, (Remapper)info);
            this.info = info;
        }
        
        public void visitSource(final String source, final String debug) {
            super.visitSource(source, debug);
            final AnnotationVisitor av = this.cv.visitAnnotation("Lorg/spongepowered/asm/mixin/transformer/meta/MixinInner;", false);
            av.visit("mixin", (Object)this.info.getOwner().toString());
            av.visit("name", (Object)this.info.getOriginalName().substring(this.info.getOriginalName().lastIndexOf(47) + 1));
            av.visitEnd();
        }
        
        public void visitInnerClass(final String name, final String outerName, final String innerName, final int access) {
            if (name.startsWith(this.info.getOriginalName() + "$")) {
                throw new InvalidMixinException(this.info.getOwner(), "Found unsupported nested inner class " + name + " in " + this.info.getOriginalName());
            }
            super.visitInnerClass(name, outerName, innerName, access);
        }
    }
}
