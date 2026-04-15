// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.cast;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.FunctionContext;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.NodeStack;
import java.util.Collections;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.NodeTypes;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeStack;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeFunc;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;

public class NodeCasting
{
    public static IExpressionNode.INodeObject<String> castToString(final IExpressionNode node) {
        if (node instanceof IExpressionNode.INodeObject && ((IExpressionNode.INodeObject)node).getType() == String.class) {
            return (IExpressionNode.INodeObject)node;
        }
        return new NodeCastToString(node);
    }
    
    public static INodeFunc.INodeFuncObject<String> castToString(final INodeFunc func) {
        if (func instanceof INodeFunc.INodeFuncObject && ((INodeFunc.INodeFuncObject)func).getType() == String.class) {
            return (INodeFunc.INodeFuncObject)func;
        }
        return new INodeFunc.INodeFuncObject<String>() {
            @Override
            public Class<String> getType() {
                return String.class;
            }
            
            @Override
            public IExpressionNode.INodeObject<String> getNode(final INodeStack stack) throws InvalidExpressionException {
                return new NodeCastToString(func.getNode(stack));
            }
        };
    }
    
    public static IExpressionNode.INodeDouble castToDouble(final IExpressionNode node) throws InvalidExpressionException {
        if (node instanceof IExpressionNode.INodeDouble) {
            return (IExpressionNode.INodeDouble)node;
        }
        final Class<?> type = NodeTypes.getType(node);
        final FunctionContext ctx = NodeTypes.getContext(type);
        if (ctx == null) {
            throw new InvalidExpressionException("Cannot cast " + node + " to a double!");
        }
        final INodeFunc func = ctx.getFunction("(double)", Collections.singletonList(type));
        if (func == null || NodeTypes.getType(func) != Double.TYPE) {
            throw new InvalidExpressionException("Cannot cast " + node + " to a double!");
        }
        return (IExpressionNode.INodeDouble)func.getNode(new NodeStack(new IExpressionNode[] { node }));
    }
    
    public static INodeFunc.INodeFuncDouble castToDouble(final INodeFunc func) throws InvalidExpressionException {
        if (func instanceof INodeFunc.INodeFuncDouble) {
            return (INodeFunc.INodeFuncDouble)func;
        }
        final Class<?> type = NodeTypes.getType(func);
        final FunctionContext ctx = NodeTypes.getContext(type);
        if (ctx == null) {
            throw new InvalidExpressionException("Cannot cast " + func + " to a double!");
        }
        final INodeFunc caster = ctx.getFunction("(double)", Collections.singletonList(type));
        if (caster == null || NodeTypes.getType(caster) != Double.TYPE) {
            throw new InvalidExpressionException("Cannot cast " + func + " to a double!");
        }
        return stack -> {
            new NodeStack(new IExpressionNode[] { func.getNode(stack) });
            final NodeStack nodeStack2;
            return (IExpressionNode.INodeDouble)caster.getNode(nodeStack2);
        };
    }
    
    public static IExpressionNode castToType(final IExpressionNode node, final Class<?> to) throws InvalidExpressionException {
        final Class<?> from = NodeTypes.getType(node);
        if (from == to) {
            return node;
        }
        final FunctionContext castingContext = new FunctionContext(new FunctionContext[] { NodeTypes.getContext(from), NodeTypes.getContext(to) });
        final INodeFunc caster = castingContext.getFunction("(" + NodeTypes.getName(to) + ")", Collections.singletonList(from));
        if (caster == null) {
            if (to == String.class) {
                return new NodeCastToString(node);
            }
            throw new InvalidExpressionException("Cannot cast from " + NodeTypes.getName(from) + " to " + NodeTypes.getName(to));
        }
        else {
            final NodeStack stack = new NodeStack(new IExpressionNode[] { node });
            stack.setRecorder(Collections.singletonList(from), caster);
            final IExpressionNode casted = caster.getNode(stack);
            stack.checkAndRemoveRecorder();
            final Class<?> actual = NodeTypes.getType(casted);
            if (actual != to) {
                throw new IllegalStateException("The caster " + caster + " didn't produce the correct result! (Expected " + to + ", but got " + actual + ")");
            }
            return casted;
        }
    }
    
    public static <T> IExpressionNode.INodeObject<T> castToObject(final IExpressionNode node, final Class<T> clazz) throws InvalidExpressionException {
        return (IExpressionNode.INodeObject)castToType(node, clazz);
    }
    
    public static <T> INodeFunc.INodeFuncObject<T> castToObject(final INodeFunc func, final Class<T> to) throws InvalidExpressionException {
        final Class<?> from = NodeTypes.getType(func);
        if (from == to) {
            return (INodeFunc.INodeFuncObject)func;
        }
        final FunctionContext castingContext = new FunctionContext(new FunctionContext[] { NodeTypes.getContext(from), NodeTypes.getContext(to) });
        final INodeFunc caster = castingContext.getFunction("(" + NodeTypes.getName(to) + ")", Collections.singletonList(from));
        if (caster != null) {
            return new INodeFunc.INodeFuncObject<T>() {
                @Override
                public IExpressionNode.INodeObject<T> getNode(final INodeStack stack) throws InvalidExpressionException {
                    return (IExpressionNode.INodeObject)caster.getNode(new NodeStack(new IExpressionNode[] { func.getNode(stack) }));
                }
                
                @Override
                public Class<T> getType() {
                    return to;
                }
            };
        }
        if (to == String.class) {
            return (INodeFunc.INodeFuncObject<T>)castToString(func);
        }
        throw new InvalidExpressionException("Cannot cast from " + NodeTypes.getName(from) + " to " + NodeTypes.getName(to));
    }
}
