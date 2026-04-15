// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectObjectToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectLongLongToLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectLongToLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectToLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectToBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncDoubleToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncLongToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncToObject;
import java.util.function.Supplier;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncToBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncToLong;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Set;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IVariableNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.NodeTypes;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeStack;
import java.util.Collections;
import java.util.Locale;
import java.util.HashMap;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeFunc;
import java.util.List;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import java.util.Map;

public class FunctionContext extends FunctionContextBase
{
    public static final String FUNCTION_ARG_SEPARATOR = "@";
    public final String name;
    private final FunctionContext[] parents;
    private final Map<String, IExpressionNode> variables;
    private final Map<String, Map<List<Class<?>>, INodeFunc>> functions;
    
    @Deprecated
    public FunctionContext() {
        this("");
    }
    
    @Deprecated
    public FunctionContext(final FunctionContext parent) {
        this("", parent);
    }
    
    @Deprecated
    public FunctionContext(final FunctionContext... parents) {
        this("", parents);
    }
    
    public FunctionContext(final String name) {
        this.variables = new HashMap<String, IExpressionNode>();
        this.functions = new HashMap<String, Map<List<Class<?>>, INodeFunc>>();
        this.name = name;
        this.parents = new FunctionContext[0];
    }
    
    public FunctionContext(final String name, final FunctionContext parent) {
        this.variables = new HashMap<String, IExpressionNode>();
        this.functions = new HashMap<String, Map<List<Class<?>>, INodeFunc>>();
        this.name = name;
        this.parents = new FunctionContext[] { parent };
    }
    
    public FunctionContext(final String name, final FunctionContext... parents) {
        this.variables = new HashMap<String, IExpressionNode>();
        this.functions = new HashMap<String, Map<List<Class<?>>, INodeFunc>>();
        this.name = name;
        this.parents = parents.clone();
    }
    
    public FunctionContext[] getParents() {
        return this.parents;
    }
    
    public IExpressionNode getVariable(String name) {
        name = name.toLowerCase(Locale.ROOT);
        final IExpressionNode current = this.variables.get(name);
        if (current != null) {
            return current;
        }
        for (final FunctionContext parent : this.parents) {
            final IExpressionNode node = parent.getVariable(name);
            if (node != null) {
                return node;
            }
        }
        final INodeFunc func = this.getFunction(name, Collections.emptyList());
        if (func != null) {
            try {
                return func.getNode(new NodeStack());
            }
            catch (final InvalidExpressionException e) {
                throw new IllegalStateException("Found a 0-args function that didn't allow us to get a node for it!", e);
            }
        }
        return null;
    }
    
    public boolean hasLocalVariable(String name) {
        name = name.toLowerCase(Locale.ROOT);
        return this.variables.containsKey(name);
    }
    
    public <E extends IExpressionNode> E putVariable(String name, final E node) {
        name = name.toLowerCase(Locale.ROOT);
        if (NodeTypes.getType(name) != null) {
            throw new IllegalArgumentException("Cannot add a variable that clashes with a type! (Name = '" + name + "', Types = " + NodeTypes.getValidTypeNames() + ")");
        }
        this.variables.put(name, node);
        return node;
    }
    
    public IVariableNode putVariable(final String name, final Class<?> type) {
        if (type == Boolean.TYPE) {
            return this.putVariableBoolean(name);
        }
        if (type == Long.TYPE) {
            return this.putVariableLong(name);
        }
        if (type == Double.TYPE) {
            return this.putVariableDouble(name);
        }
        return this.putVariableObject(name, type);
    }
    
    public NodeVariableLong putVariableLong(final String name) {
        final NodeVariableLong node = new NodeVariableLong(name);
        return this.putVariable(name, node);
    }
    
    public NodeVariableDouble putVariableDouble(final String name) {
        final NodeVariableDouble node = new NodeVariableDouble(name);
        return this.putVariable(name, node);
    }
    
    public NodeVariableBoolean putVariableBoolean(final String name) {
        final NodeVariableBoolean node = new NodeVariableBoolean(name);
        return this.putVariable(name, node);
    }
    
    public NodeVariableObject<String> putVariableString(final String name) {
        return this.putVariableObject(name, String.class);
    }
    
    public <T> NodeVariableObject<T> putVariableObject(final String name, final Class<T> type) {
        final NodeVariableObject<T> node = new NodeVariableObject<T>(name, type);
        return this.putVariable(name, node);
    }
    
    public void putConstantLong(final String name, final long value) {
        this.putVariable(name, new IExpressionNode.INodeLong() {
            @Override
            public String toString() {
                return name + " = " + value + "L";
            }
            
            @Override
            public long evaluate() {
                return value;
            }
            
            @Override
            public IExpressionNode.INodeLong inline() {
                return new NodeConstantLong(value);
            }
        });
    }
    
    public void putConstantDouble(final String name, final double value) {
        this.putVariable(name, new IExpressionNode.INodeDouble() {
            @Override
            public String toString() {
                return name + " = " + value + "D";
            }
            
            @Override
            public double evaluate() {
                return value;
            }
            
            @Override
            public IExpressionNode.INodeDouble inline() {
                return new NodeConstantDouble(value);
            }
        });
    }
    
    public void putConstantBoolean(final String name, final boolean value) {
        this.putVariable(name, new IExpressionNode.INodeBoolean() {
            @Override
            public boolean evaluate() {
                return value;
            }
            
            @Override
            public IExpressionNode.INodeBoolean inline() {
                return NodeConstantBoolean.of(value);
            }
            
            @Override
            public String toString() {
                return name + " = " + value;
            }
        });
    }
    
    public <T> void putConstant(final String name, final Class<T> type, final T value) {
        this.putVariable(name, new IExpressionNode.INodeObject<T>() {
            @Override
            public T evaluate() {
                return value;
            }
            
            @Override
            public Class<T> getType() {
                return type;
            }
            
            @Override
            public IExpressionNode.INodeObject<T> inline() {
                return new NodeConstantObject<T>(type, value);
            }
            
            @Override
            public String toString() {
                return name + " = " + value;
            }
        });
    }
    
    public void putParsedConstant(final String name, final String value) {
        if (InternalCompiler.isValidLong(value)) {
            this.putConstantLong(name, InternalCompiler.parseValidLong(value));
        }
        else if (InternalCompiler.isValidDouble(value)) {
            this.putConstantDouble(name, Double.parseDouble(value));
        }
        else if ("true".equalsIgnoreCase(value) || "false".equalsIgnoreCase(value)) {
            this.putConstantBoolean(name, "true".equalsIgnoreCase(value));
        }
        else {
            this.putConstant(name, String.class, value);
        }
    }
    
    public Set<String> getAllVariables() {
        return this.variables.keySet();
    }
    
    public INodeFunc getFunction(final String name, final List<Class<?>> args) {
        final Map<List<Class<?>>, INodeFunc> map = this.functions.get(name);
        if (map != null) {
            final INodeFunc func = map.get(args);
            if (func != null) {
                return func;
            }
        }
        for (final FunctionContext parent : this.parents) {
            final INodeFunc func2 = parent.getFunction(name, args);
            if (func2 != null) {
                return func2;
            }
        }
        return null;
    }
    
    public Map<List<Class<?>>, INodeFunc> getFunctions(String name) {
        name = name.toLowerCase(Locale.ROOT);
        final Map<List<Class<?>>, INodeFunc> map = new HashMap<List<Class<?>>, INodeFunc>();
        this.getFunctions0(name, map);
        return map;
    }
    
    public Map<String, Map<List<Class<?>>, INodeFunc>> getAllFunctions() {
        return this.functions;
    }
    
    private void getFunctions0(final String name, final Map<List<Class<?>>, INodeFunc> map) {
        for (final FunctionContext parent : this.parents) {
            parent.getFunctions0(name, map);
        }
        final Map<List<Class<?>>, INodeFunc> all = this.functions.get(name);
        if (all != null) {
            map.putAll(all);
        }
    }
    
    private static List<Class<?>> getArgTypes(final INodeFunc function) {
        final NodeStackRecording recorder = new NodeStackRecording();
        try {
            function.getNode(recorder);
        }
        catch (final InvalidExpressionException e) {
            throw new IllegalStateException("This should never happen!", e);
        }
        final List<Class<?>> types = new ArrayList<Class<?>>(recorder.types);
        Collections.reverse(types);
        return types;
    }
    
    public <F extends INodeFunc> F putFunction(String name, final F function) {
        name = name.toLowerCase(Locale.ROOT);
        final Map<List<Class<?>>, INodeFunc> map = this.functions.computeIfAbsent(name, k -> new HashMap());
        map.put(getArgTypes(function), function);
        return function;
    }
    
    public INodeFunc.INodeFuncLong put_l(final String name, final NodeFuncToLong.IFuncToLong func) {
        return this.putFunction(name, new NodeFuncToLong(name, func));
    }
    
    public INodeFunc.INodeFuncDouble put_d(final String name, final NodeFuncToDouble.IFuncToDouble func) {
        return this.putFunction(name, new NodeFuncToDouble(name, func));
    }
    
    public INodeFunc.INodeFuncBoolean put_b(final String name, final NodeFuncToBoolean.IFuncToBoolean func) {
        return this.putFunction(name, new NodeFuncToBoolean(name, func));
    }
    
    public INodeFunc.INodeFuncObject<String> put_s(final String name, final Supplier<String> func) {
        return this.put_o(name, String.class, func);
    }
    
    public <T> INodeFunc.INodeFuncObject<T> put_o(final String name, final Class<T> type, final Supplier<T> func) {
        return this.putFunction(name, new NodeFuncToObject(name, type, func));
    }
    
    public INodeFunc.INodeFuncObject<String> put_l_s(final String name, final NodeFuncLongToObject.IFuncLongToObject<String> func) {
        return this.put_l_o(name, String.class, func);
    }
    
    public INodeFunc.INodeFuncObject<String> put_d_s(final String name, final NodeFuncDoubleToObject.IFuncDoubleToObject<String> func) {
        return this.put_d_o(name, String.class, func);
    }
    
    public INodeFunc.INodeFuncBoolean put_s_b(final String name, final NodeFuncObjectToBoolean.IFuncObjectToBoolean<String> func) {
        return this.put_o_b(name, String.class, func);
    }
    
    public INodeFunc.INodeFuncLong put_s_l(final String name, final NodeFuncObjectToLong.IFuncObjectToLong<String> func) {
        return this.put_o_l(name, String.class, func);
    }
    
    public INodeFunc.INodeFuncLong put_sl_l(final String name, final NodeFuncObjectLongToLong.IFuncObjectLongToLong<String> func) {
        return this.put_ol_l(name, String.class, func);
    }
    
    public INodeFunc.INodeFuncLong put_sl_l(final String name, final NodeFuncObjectLongLongToLong.IFuncObjectLongLongToLong<String> func) {
        return this.put_oll_l(name, String.class, func);
    }
    
    public <A> INodeFunc.INodeFuncObject<String> put_o_s(final String name, final Class<A> argA, final NodeFuncObjectToObject.IFuncObjectToObject<A, String> func) {
        return this.put_o_o(name, argA, String.class, func);
    }
    
    public INodeFunc.INodeFuncObject<String> put_s_s(final String name, final NodeFuncObjectToObject.IFuncObjectToObject<String, String> func) {
        return this.put_o_o(name, String.class, String.class, func);
    }
    
    public INodeFunc.INodeFuncObject<String> put_ss_s(final String name, final NodeFuncObjectObjectToObject.IFuncObjectObjectToObject<String, String, String> func) {
        return this.put_oo_o(name, String.class, String.class, String.class, func);
    }
}
