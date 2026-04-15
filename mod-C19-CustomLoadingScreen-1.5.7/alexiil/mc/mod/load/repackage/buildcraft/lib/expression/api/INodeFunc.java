// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api;

public interface INodeFunc
{
    IExpressionNode getNode(final INodeStack p0) throws InvalidExpressionException;
    
    public interface INodeFuncLong extends INodeFunc
    {
        IExpressionNode.INodeLong getNode(final INodeStack p0) throws InvalidExpressionException;
    }
    
    public interface INodeFuncDouble extends INodeFunc
    {
        IExpressionNode.INodeDouble getNode(final INodeStack p0) throws InvalidExpressionException;
    }
    
    public interface INodeFuncBoolean extends INodeFunc
    {
        IExpressionNode.INodeBoolean getNode(final INodeStack p0) throws InvalidExpressionException;
    }
    
    public interface INodeFuncObject<T> extends INodeFunc
    {
        IExpressionNode.INodeObject<T> getNode(final INodeStack p0) throws InvalidExpressionException;
        
        Class<T> getType();
    }
}
