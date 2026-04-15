// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.patchy.helpers;

import org.objectweb.asm.MethodVisitor;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import org.objectweb.asm.ClassVisitor;
import pl.asie.patchy.TransformerFunction;

public class ConstructorReplacingTransformer implements TransformerFunction<ClassVisitor>
{
    private final String from;
    private final String to;
    private final Set<String> methods;
    
    public ConstructorReplacingTransformer(final String from, final String to, final String... methods) {
        this.from = from.replace('.', '/');
        this.to = to.replace('.', '/');
        this.methods = (Set<String>)ImmutableSet.copyOf((Object[])methods);
    }
    
    @Override
    public ClassVisitor apply(final ClassVisitor visitor) {
        return new FFClassVisitor(327680, visitor);
    }
    
    private class FFClassVisitor extends ClassVisitor
    {
        public FFClassVisitor(final int api, final ClassVisitor next) {
            super(api, next);
        }
        
        public MethodVisitor visitMethod(final int access, final String name, final String desc, final String signature, final String[] exceptions) {
            if (ConstructorReplacingTransformer.this.methods.isEmpty() || ConstructorReplacingTransformer.this.methods.contains(name)) {
                return new FFMethodVisitor(this.api, this.cv.visitMethod(access, name, desc, signature, exceptions));
            }
            return this.cv.visitMethod(access, name, desc, signature, exceptions);
        }
    }
    
    private class FFMethodVisitor extends MethodVisitor
    {
        public FFMethodVisitor(final int api, final MethodVisitor next) {
            super(api, next);
        }
        
        public void visitTypeInsn(final int opcode, final String type) {
            if (opcode == 187 && ConstructorReplacingTransformer.this.from.equals(type)) {
                System.out.println("Replaced NEW for " + ConstructorReplacingTransformer.this.from + " to " + ConstructorReplacingTransformer.this.to);
                super.visitTypeInsn(opcode, ConstructorReplacingTransformer.this.to);
            }
            else {
                super.visitTypeInsn(opcode, type);
            }
        }
        
        public void visitMethodInsn(final int opcode, final String owner, final String name, final String desc, final boolean itf) {
            if (opcode == 183 && "<init>".equals(name) && ConstructorReplacingTransformer.this.from.equals(owner)) {
                System.out.println("Replaced INVOKESPECIAL for " + ConstructorReplacingTransformer.this.from + " to " + ConstructorReplacingTransformer.this.to);
                super.visitMethodInsn(opcode, ConstructorReplacingTransformer.this.to, name, desc, itf);
            }
            else {
                super.visitMethodInsn(opcode, owner, name, desc, itf);
            }
        }
    }
}
