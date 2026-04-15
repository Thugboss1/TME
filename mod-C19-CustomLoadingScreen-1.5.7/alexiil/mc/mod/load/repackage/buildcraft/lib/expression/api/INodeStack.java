// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api;

public interface INodeStack
{
    IExpressionNode.INodeLong popLong() throws InvalidExpressionException;
    
    IExpressionNode.INodeDouble popDouble() throws InvalidExpressionException;
    
    IExpressionNode.INodeBoolean popBoolean() throws InvalidExpressionException;
    
     <T> IExpressionNode.INodeObject<T> popObject(final Class<T> p0) throws InvalidExpressionException;
    
    default IExpressionNode pop(final Class<?> type) throws InvalidExpressionException {
        if (type == Long.TYPE) {
            return this.popLong();
        }
        if (type == Double.TYPE) {
            return this.popDouble();
        }
        if (type == Boolean.TYPE) {
            return this.popBoolean();
        }
        return this.popObject(type);
    }
}
