// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.coremod.patches;

import org.objectweb.asm.MethodVisitor;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import org.objectweb.asm.ClassVisitor;
import pl.asie.patchy.TransformerFunction;

public class ClassGetSimpleNamePatch implements TransformerFunction<ClassVisitor>
{
    public final Set<String> methods;
    
    public ClassGetSimpleNamePatch(final String... methods) {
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
            if (ClassGetSimpleNamePatch.this.methods.contains(name)) {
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
        
        public void visitMethodInsn(final int opcode, final String owner, final String name, final String desc, final boolean itf) {
            if (opcode == 182 && "getSimpleName".equals(name) && "java/lang/Class".equals(owner)) {
                System.out.println("Replaced getSimpleName with getName");
                super.visitMethodInsn(opcode, owner, "getName", desc, itf);
            }
            else {
                super.visitMethodInsn(opcode, owner, name, desc, itf);
            }
        }
    }
}
