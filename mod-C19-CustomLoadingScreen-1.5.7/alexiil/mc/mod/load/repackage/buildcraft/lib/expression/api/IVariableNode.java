// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api;

public interface IVariableNode extends IExpressionNode
{
    void set(final IExpressionNode p0);
    
    void setConstant(final boolean p0);
    
    boolean isConstant();
    
    public interface IVariableNodeLong extends IVariableNode, INodeLong
    {
        void set(final long p0);
        
        default void set(final IExpressionNode from) {
            this.set(((INodeLong)from).evaluate());
        }
    }
    
    public interface IVariableNodeDouble extends IVariableNode, INodeDouble
    {
        void set(final double p0);
        
        default void set(final IExpressionNode from) {
            this.set(((INodeDouble)from).evaluate());
        }
    }
    
    public interface IVariableNodeBoolean extends IVariableNode, INodeBoolean
    {
        void set(final boolean p0);
        
        default void set(final IExpressionNode from) {
            this.set(((INodeBoolean)from).evaluate());
        }
    }
    
    public interface IVariableNodeObject<T> extends IVariableNode, INodeObject<T>
    {
        void set(final T p0);
        
        default void setUnchecked(final Object to) {
            if (to.getClass() != this.getType()) {
                throw new ClassCastException(to.getClass() + " cannot be cast to " + this.getType());
            }
            this.set(to);
        }
        
        default void set(final IExpressionNode from) {
            this.setUnchecked(((INodeObject)from).evaluate());
        }
    }
}
