// 
// Decompiled by Procyon v0.6.0
// 

package org.spongepowered.asm.mixin.injection.selectors;

import org.objectweb.asm.tree.AbstractInsnNode;
import org.spongepowered.asm.util.asm.ElementNode;
import org.spongepowered.asm.mixin.refmap.IMixinContext;

public interface ITargetSelector
{
    ITargetSelector next();
    
    ITargetSelector configure(final String... p0);
    
    ITargetSelector validate() throws InvalidSelectorException;
    
    ITargetSelector attach(final IMixinContext p0) throws InvalidSelectorException;
    
    int getMatchCount();
    
     <TNode> MatchResult match(final ElementNode<TNode> p0);
    
    MatchResult match(final AbstractInsnNode p0);
}
