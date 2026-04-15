// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.patchy.handlers;

import java.util.Iterator;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassReader;
import pl.asie.patchy.TransformerFunction;
import java.util.List;
import pl.asie.patchy.Patchy;
import org.objectweb.asm.tree.ClassNode;
import pl.asie.patchy.TransformerHandler;

public class TransformerHandlerClassNode extends TransformerHandler<ClassNode>
{
    public static final int RECOMPUTE_FRAMES = 4194304;
    
    public TransformerHandlerClassNode(final Patchy owner) {
        super(owner);
    }
    
    @Override
    protected Class<ClassNode> getType() {
        return ClassNode.class;
    }
    
    @Override
    protected byte[] process(final byte[] data, final List<TransformerFunction<ClassNode>> transformerFunctions) {
        final ClassReader reader = new ClassReader(data);
        ClassNode node = new ClassNode();
        reader.accept((ClassVisitor)node, 0);
        for (final TransformerFunction<ClassNode> func : transformerFunctions) {
            node = func.apply(node);
        }
        final ClassWriter writer = new ClassWriter(((node.access & 0x400000) != 0x0) ? 2 : 0);
        final ClassNode classNode = node;
        classNode.access &= 0xFFBFFFFF;
        node.accept((ClassVisitor)writer);
        return writer.toByteArray();
    }
}
