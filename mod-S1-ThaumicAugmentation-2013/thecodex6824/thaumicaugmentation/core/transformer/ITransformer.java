// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.core.transformer;

import org.objectweb.asm.tree.ClassNode;

public interface ITransformer
{
    boolean isTransformationNeeded(final String p0);
    
    boolean transform(final ClassNode p0, final String p1, final String p2);
    
    RuntimeException getRaisedException();
    
    boolean needToComputeFrames();
}
