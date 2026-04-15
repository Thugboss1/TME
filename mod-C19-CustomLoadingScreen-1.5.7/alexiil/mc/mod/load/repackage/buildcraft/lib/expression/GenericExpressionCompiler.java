// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.cast.NodeCasting;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeFunc;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;

public class GenericExpressionCompiler
{
    public static IExpressionNode.INodeLong compileExpressionLong(final String function) throws InvalidExpressionException {
        return compileExpressionLong(function, DefaultContexts.createWithAll());
    }
    
    public static IExpressionNode.INodeLong compileExpressionLong(final String function, final FunctionContext context) throws InvalidExpressionException {
        final IExpressionNode node = InternalCompiler.compileExpression(function, context);
        if (node instanceof IExpressionNode.INodeLong) {
            return (IExpressionNode.INodeLong)node;
        }
        throw new InvalidExpressionException("Not a long " + node);
    }
    
    public static INodeFunc.INodeFuncLong compileFunctionLong(final String function, final Argument... args) throws InvalidExpressionException {
        return compileFunctionLong(function, DefaultContexts.createWithAll(), args);
    }
    
    public static INodeFunc.INodeFuncLong compileFunctionLong(final String function, final FunctionContext context, final Argument... args) throws InvalidExpressionException {
        final INodeFunc func = InternalCompiler.compileFunction(function, context, args);
        if (func instanceof INodeFunc.INodeFuncLong) {
            return (INodeFunc.INodeFuncLong)func;
        }
        throw new InvalidExpressionException("Not a long " + func);
    }
    
    public static IExpressionNode.INodeDouble compileExpressionDouble(final String function) throws InvalidExpressionException {
        return compileExpressionDouble(function, DefaultContexts.createWithAll());
    }
    
    public static IExpressionNode.INodeDouble compileExpressionDouble(final String function, final FunctionContext context) throws InvalidExpressionException {
        return NodeCasting.castToDouble(InternalCompiler.compileExpression(function, context)).inline();
    }
    
    public static INodeFunc.INodeFuncDouble compileFunctionDouble(final String function, final Argument... args) throws InvalidExpressionException {
        return compileFunctionDouble(function, DefaultContexts.createWithAll(), args);
    }
    
    public static INodeFunc.INodeFuncDouble compileFunctionDouble(final String function, final FunctionContext context, final Argument... args) throws InvalidExpressionException {
        return NodeCasting.castToDouble(InternalCompiler.compileFunction(function, context, args));
    }
    
    public static IExpressionNode.INodeBoolean compileExpressionBoolean(final String function) throws InvalidExpressionException {
        return compileExpressionBoolean(function, DefaultContexts.createWithAll());
    }
    
    public static IExpressionNode.INodeBoolean compileExpressionBoolean(final String function, final FunctionContext context) throws InvalidExpressionException {
        final IExpressionNode node = InternalCompiler.compileExpression(function, context);
        if (node instanceof IExpressionNode.INodeBoolean) {
            return (IExpressionNode.INodeBoolean)node;
        }
        throw new InvalidExpressionException("Not a boolean " + node);
    }
    
    public static INodeFunc.INodeFuncBoolean compileFunctionBoolean(final String function, final Argument... args) throws InvalidExpressionException {
        return compileFunctionBoolean(function, DefaultContexts.createWithAll(), args);
    }
    
    public static INodeFunc.INodeFuncBoolean compileFunctionBoolean(final String function, final FunctionContext context, final Argument... args) throws InvalidExpressionException {
        final INodeFunc func = InternalCompiler.compileFunction(function, context, args);
        if (func instanceof INodeFunc.INodeFuncBoolean) {
            return (INodeFunc.INodeFuncBoolean)func;
        }
        throw new InvalidExpressionException("Not a boolean " + func);
    }
    
    public static <T> IExpressionNode.INodeObject<T> compileExpressionObject(final Class<T> clazz, final String function) throws InvalidExpressionException {
        return compileExpressionObject(clazz, function, DefaultContexts.createWithAll());
    }
    
    public static <T> IExpressionNode.INodeObject<T> compileExpressionObject(final Class<T> clazz, final String function, final FunctionContext context) throws InvalidExpressionException {
        return NodeCasting.castToObject(InternalCompiler.compileExpression(function, context), clazz);
    }
    
    public static <T> INodeFunc.INodeFuncObject<T> compileFunctionObject(final Class<T> clazz, final String function, final Argument... args) throws InvalidExpressionException {
        return compileFunctionObject(clazz, function, DefaultContexts.createWithAll(), args);
    }
    
    public static <T> INodeFunc.INodeFuncObject<T> compileFunctionObject(final Class<T> clazz, final String function, final FunctionContext context, final Argument... args) throws InvalidExpressionException {
        return NodeCasting.castToObject(InternalCompiler.compileFunction(function, context, args), clazz);
    }
    
    public static IExpressionNode.INodeObject<String> compileExpressionString(final String function) throws InvalidExpressionException {
        return compileExpressionString(function, DefaultContexts.createWithAll());
    }
    
    public static IExpressionNode.INodeObject<String> compileExpressionString(final String function, final FunctionContext context) throws InvalidExpressionException {
        return NodeCasting.castToString(InternalCompiler.compileExpression(function, context)).inline();
    }
    
    public static INodeFunc.INodeFuncObject<String> compileFunctionString(final String function, final Argument... args) throws InvalidExpressionException {
        return compileFunctionString(function, DefaultContexts.createWithAll(), args);
    }
    
    public static INodeFunc.INodeFuncObject<String> compileFunctionString(final String function, final FunctionContext context, final Argument... args) throws InvalidExpressionException {
        return NodeCasting.castToString(InternalCompiler.compileFunction(function, context, args));
    }
}
