// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.cast.NodeCasting;
import java.util.Collection;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import java.util.ArrayList;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeFunc;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import java.util.List;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeStack;

public class NodeStack implements INodeStack
{
    private final List<IExpressionNode> stack;
    private INodeFunc currentlyPopping;
    private List<Class<?>> recordingTypes;
    private int index;
    
    public NodeStack() {
        this.stack = new ArrayList<IExpressionNode>();
        this.index = 0;
    }
    
    public NodeStack(final IExpressionNode... nodes) {
        this.stack = new ArrayList<IExpressionNode>();
        this.index = 0;
        for (final IExpressionNode node : nodes) {
            this.push(node);
        }
    }
    
    public <T extends IExpressionNode> T push(final T node) {
        this.stack.add(node);
        ExpressionDebugManager.debugPrintln("Pushed " + node);
        return node;
    }
    
    public IExpressionNode pop() throws InvalidExpressionException {
        if (this.stack.isEmpty()) {
            throw new InvalidExpressionException("No more nodes to pop!");
        }
        final IExpressionNode node = this.stack.remove(this.stack.size() - 1);
        ExpressionDebugManager.debugPrintln("Popped " + node);
        return node;
    }
    
    public IExpressionNode peek() throws InvalidExpressionException {
        if (this.stack.isEmpty()) {
            throw new InvalidExpressionException("No more nodes to peek!");
        }
        return this.stack.get(this.stack.size() - 1);
    }
    
    public List<IExpressionNode> peek(final int count) throws InvalidExpressionException {
        if (this.stack.size() < count) {
            throw new InvalidExpressionException("Not enough nodes to peek!");
        }
        final List<IExpressionNode> nodes = new ArrayList<IExpressionNode>(count);
        int i2 = this.stack.size() - 1;
        for (int j = count; j > 0; --j) {
            nodes.add(this.stack.get(i2));
            --i2;
        }
        return nodes;
    }
    
    public boolean isEmpty() {
        return this.stack.isEmpty();
    }
    
    public void setRecorder(final List<Class<?>> expected, final INodeFunc toTest) throws InvalidExpressionException {
        this.checkAndRemoveRecorder();
        ExpressionDebugManager.debugStart("Recording " + toTest + ", expecting " + expected);
        this.recordingTypes = new ArrayList<Class<?>>(expected);
        this.currentlyPopping = toTest;
        this.index = 0;
    }
    
    public void checkAndRemoveRecorder() throws InvalidExpressionException {
        if (this.recordingTypes == null) {
            return;
        }
        if (this.index != this.recordingTypes.size()) {
            throw new InvalidExpressionException("Only removed " + this.recordingTypes.subList(0, this.index) + ", expected to remove " + this.recordingTypes + " for " + this.currentlyPopping);
        }
        ExpressionDebugManager.debugEnd("Record was correct");
        this.recordingTypes = null;
        this.currentlyPopping = null;
        this.index = 0;
    }
    
    private void checkTypeMatch(final Class<?> type) throws InvalidExpressionException {
        if (this.recordingTypes == null) {
            return;
        }
        if (this.index >= this.recordingTypes.size()) {
            throw new InvalidExpressionException("Attempted to pop off " + type + ", but the function was not allowed to!");
        }
        final Class<?> said = this.recordingTypes.get(this.index);
        if (said != type) {
            throw new InvalidExpressionException("Attempted to pop off " + type + ", but the function previously popped off !");
        }
        ++this.index;
    }
    
    @Override
    public String toString() {
        return this.stack.toString();
    }
    
    @Override
    public IExpressionNode.INodeLong popLong() throws InvalidExpressionException {
        this.checkTypeMatch(Long.TYPE);
        final IExpressionNode node = this.pop();
        if (node instanceof IExpressionNode.INodeLong) {
            return (IExpressionNode.INodeLong)node;
        }
        throw new InvalidExpressionException("Cannot cast " + node + " to a long!");
    }
    
    @Override
    public IExpressionNode.INodeDouble popDouble() throws InvalidExpressionException {
        this.checkTypeMatch(Double.TYPE);
        return NodeCasting.castToDouble(this.pop());
    }
    
    @Override
    public IExpressionNode.INodeBoolean popBoolean() throws InvalidExpressionException {
        this.checkTypeMatch(Boolean.TYPE);
        final IExpressionNode node = this.pop();
        if (node instanceof IExpressionNode.INodeBoolean) {
            return (IExpressionNode.INodeBoolean)node;
        }
        throw new InvalidExpressionException("Cannot cast " + node + " to a boolean!");
    }
    
    @Override
    public <T> IExpressionNode.INodeObject<T> popObject(final Class<T> type) throws InvalidExpressionException {
        this.checkTypeMatch(type);
        final IExpressionNode node = this.pop();
        if (!(node instanceof IExpressionNode.INodeObject)) {
            throw new InvalidExpressionException("Cannot cast " + node + " to " + type.getSimpleName() + "!");
        }
        final IExpressionNode.INodeObject<?> nodeObj = (IExpressionNode.INodeObject<?>)node;
        if (nodeObj.getType() == type) {
            return (IExpressionNode.INodeObject<T>)nodeObj;
        }
        throw new InvalidExpressionException("Cannot cast " + nodeObj.getType().getSimpleName() + " to " + type.getSimpleName() + "!");
    }
}
