// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api;

public interface IDependancyVisitor
{
    void dependOn(final IExpressionNode p0);
    
    void dependOn(final IExpressionNode... p0);
    
    void dependOnNodes(final Iterable<? extends IExpressionNode> p0);
    
    void dependOn(final IDependantNode p0);
    
    void dependOn(final IDependantNode... p0);
    
    void dependOnChildren(final Iterable<? extends IDependantNode> p0);
    
    void dependOnExplictly(final IExpressionNode p0);
    
    void dependOnUnknown();
}
