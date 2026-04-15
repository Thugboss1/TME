// 
// Decompiled by Procyon v0.6.0
// 

package nathan.phosphorcrashfix.patches;

import org.apache.logging.log4j.LogManager;
import java.util.ListIterator;
import java.util.Iterator;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.ClassNode;
import org.apache.logging.log4j.Logger;
import net.minecraft.launchwrapper.IClassTransformer;

public class PhosphorSlicePatch implements IClassTransformer
{
    private static final Logger LOGGER;
    
    public byte[] transform(final String name, final String transformedName, final byte[] basicClass) {
        if (basicClass == null) {
            return null;
        }
        if ("me.jellysquid.mods.phosphor.mixins.lighting.common.MixinChunk$Vanilla".equals(name)) {
            final ClassNode node = new ClassNode();
            final ClassReader reader = new ClassReader(basicClass);
            reader.accept((ClassVisitor)node, 0);
            for (final MethodNode method : node.methods) {
                if (method.visibleAnnotations != null) {
                    for (final AnnotationNode annotation : method.visibleAnnotations) {
                        if ("Lorg/spongepowered/asm/mixin/injection/ModifyVariable;".equals(annotation.desc)) {
                            final ListIterator<Object> it = annotation.values.listIterator();
                            while (it.hasNext()) {
                                final Object value = it.next();
                                if ("slice".equals(value)) {
                                    PhosphorSlicePatch.LOGGER.info("Patching " + method.name + " in MixinChunk$Vanilla");
                                    it.remove();
                                    it.next();
                                    it.remove();
                                }
                            }
                        }
                    }
                }
            }
            final ClassWriter writer = new ClassWriter(0);
            node.accept((ClassVisitor)writer);
            return writer.toByteArray();
        }
        return basicClass;
    }
    
    static {
        LOGGER = LogManager.getLogger("Phosphor Crash Fix");
    }
}
