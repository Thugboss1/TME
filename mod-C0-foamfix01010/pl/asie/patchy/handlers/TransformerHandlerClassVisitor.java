// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.patchy.handlers;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import pl.asie.patchy.TransformerFunction;
import java.util.List;
import pl.asie.patchy.Patchy;
import org.objectweb.asm.ClassVisitor;
import pl.asie.patchy.TransformerHandler;

public class TransformerHandlerClassVisitor extends TransformerHandler<ClassVisitor>
{
    public TransformerHandlerClassVisitor(final Patchy owner) {
        super(owner);
    }
    
    @Override
    protected Class<ClassVisitor> getType() {
        return ClassVisitor.class;
    }
    
    @Override
    protected byte[] process(final byte[] data, final List<TransformerFunction<ClassVisitor>> transformerFunctions) {
        ClassVisitor visitor;
        final ClassWriter writer = (ClassWriter)(visitor = (ClassVisitor)new ClassWriter(0));
        for (int i = transformerFunctions.size() - 1; i >= 0; --i) {
            visitor = transformerFunctions.get(i).apply(visitor);
        }
        final ClassReader reader = new ClassReader(data);
        reader.accept(visitor, 0);
        return writer.toByteArray();
    }
}
