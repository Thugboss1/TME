// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.NodeType;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.NodeTypes;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import java.util.ArrayList;
import java.util.List;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeStack;

public class NodeStackRecording implements INodeStack
{
    public final List<Class<?>> types;
    
    public NodeStackRecording() {
        this.types = new ArrayList<Class<?>>();
    }
    
    public Class<?>[] toArray() {
        return this.types.toArray(new Class[0]);
    }
    
    @Override
    public IExpressionNode.INodeLong popLong() throws InvalidExpressionException {
        this.types.add(Long.TYPE);
        return NodeConstantLong.ZERO;
    }
    
    @Override
    public IExpressionNode.INodeDouble popDouble() throws InvalidExpressionException {
        this.types.add(Double.TYPE);
        return NodeConstantDouble.ZERO;
    }
    
    @Override
    public IExpressionNode.INodeBoolean popBoolean() throws InvalidExpressionException {
        this.types.add(Boolean.TYPE);
        return NodeConstantBoolean.FALSE;
    }
    
    @Override
    public <T> IExpressionNode.INodeObject<T> popObject(final Class<T> type) throws InvalidExpressionException {
        this.types.add(type);
        final NodeType<T> nodeType = NodeTypes.getType(type);
        if (nodeType == null) {
            throw new IllegalStateException("Unknown " + type);
        }
        return new NodeConstantObject<T>(type, nodeType.defaultValue);
    }
}
