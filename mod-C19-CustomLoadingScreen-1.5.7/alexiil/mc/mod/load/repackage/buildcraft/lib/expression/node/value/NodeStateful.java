// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.GenericExpressionCompiler;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.FunctionContext;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.DefaultContexts;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.NodeTypes;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IVariableNode;

public class NodeStateful implements ITickableNode.Source
{
    public final String name;
    public final IVariableNode getter;
    public final IVariableNode variable;
    public final IVariableNode last;
    public final IVariableNode rounderValue;
    final IExpressionNode getterReal;
    final Class<?> nodeType;
    private IExpressionNode source;
    private IExpressionNode rounder;
    
    public NodeStateful(final String name, final Class<?> nodeType, final IGetterFunc func) throws InvalidExpressionException {
        this.name = name;
        this.nodeType = nodeType;
        this.variable = NodeTypes.makeVariableNode(nodeType, name);
        this.last = NodeTypes.makeVariableNode(nodeType, name);
        this.rounderValue = NodeTypes.makeVariableNode(nodeType, name);
        this.getter = NodeTypes.makeVariableNode(nodeType, name);
        this.getterReal = func.createGetter(this.variable, this.last);
    }
    
    @Override
    public void setSource(final IExpressionNode source) {
        this.source = source;
    }
    
    public void setRounder(final IExpressionNode rounder) throws InvalidExpressionException {
        this.rounder = NodeTypes.cast(rounder, this.nodeType);
    }
    
    @Override
    public Instance createTickable() {
        if (this.source == null) {
            throw new IllegalStateException("source has not been set yet!");
        }
        return new Instance();
    }
    
    public class Instance implements ITickableNode
    {
        public final IVariableNode storedVar;
        public final IVariableNode storedLast;
        
        private Instance() {
            this.storedVar = NodeTypes.makeVariableNode(NodeStateful.this.nodeType, NodeStateful.this.name);
            this.storedLast = NodeTypes.makeVariableNode(NodeStateful.this.nodeType, NodeStateful.this.name);
        }
        
        public NodeStateful getContainer() {
            return NodeStateful.this;
        }
        
        @Override
        public void refresh() {
            NodeStateful.this.last.set(this.storedLast);
            NodeStateful.this.variable.set(this.storedVar);
            NodeStateful.this.getter.set(NodeStateful.this.getterReal);
        }
        
        @Override
        public void tick() {
            this.refresh();
            this.storedLast.set(this.storedVar);
            this.storedVar.set(NodeStateful.this.source);
            if (NodeStateful.this.rounder != null) {
                NodeStateful.this.last.set(this.storedLast);
                NodeStateful.this.variable.set(this.storedVar);
                NodeStateful.this.rounderValue.set(NodeStateful.this.last);
                this.storedLast.set(NodeStateful.this.rounder);
                NodeStateful.this.rounderValue.set(NodeStateful.this.variable);
                this.storedVar.set(NodeStateful.this.rounder);
            }
        }
    }
    
    public enum GetterType implements IGetterFunc
    {
        USE_VAR {
            @Override
            public IExpressionNode createGetter(final IVariableNode variable, final IVariableNode last) throws InvalidExpressionException {
                return variable;
            }
        }, 
        USE_LAST {
            @Override
            public IExpressionNode createGetter(final IVariableNode variable, final IVariableNode last) throws InvalidExpressionException {
                return last;
            }
        }, 
        INTERPOLATE_PARTIAL_TICKS {
            @Override
            public IExpressionNode createGetter(final IVariableNode variable, final IVariableNode last) throws InvalidExpressionException {
                final Class<?> type = NodeTypes.getType(variable);
                if (type == Double.TYPE) {
                    final IExpressionNode.INodeDouble v = (IExpressionNode.INodeDouble)variable;
                    final IExpressionNode.INodeDouble l = (IExpressionNode.INodeDouble)last;
                    final IExpressionNode.INodeDouble p = DefaultContexts.RENDER_PARTIAL_TICKS;
                    final FunctionContext ctx = new FunctionContext();
                    ctx.putVariable("v", v);
                    ctx.putVariable("l", l);
                    ctx.putVariable("p", p);
                    return GenericExpressionCompiler.compileExpressionDouble("l * (1 - p) + (v * p)", ctx);
                }
                if (type == Long.TYPE) {
                    final IExpressionNode.INodeLong v2 = (IExpressionNode.INodeLong)variable;
                    final IExpressionNode.INodeLong i = (IExpressionNode.INodeLong)last;
                    final IExpressionNode.INodeDouble p = DefaultContexts.RENDER_PARTIAL_TICKS;
                    final FunctionContext ctx = new FunctionContext();
                    ctx.putVariable("v", v2);
                    ctx.putVariable("l", i);
                    ctx.putVariable("p", p);
                    return GenericExpressionCompiler.compileExpressionLong("l + ( round( (v - l) * p ) )", ctx);
                }
                throw new InvalidExpressionException("Cannot create an interpolated value for " + type);
            }
        };
    }
    
    public interface IGetterFunc
    {
        IExpressionNode createGetter(final IVariableNode p0, final IVariableNode p1) throws InvalidExpressionException;
    }
}
