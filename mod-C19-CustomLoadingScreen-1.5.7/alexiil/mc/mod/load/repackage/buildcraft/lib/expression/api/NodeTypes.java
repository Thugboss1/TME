// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncDoubleToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncDoubleDoubleToBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncDoubleDoubleToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncDoubleToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncLongToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncLongToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncLongLongToBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncLongLongToLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncLongToLong;
import java.util.HashMap;
import java.util.Objects;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.cast.NodeCasting;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariable;
import java.util.Collection;
import java.util.Locale;
import java.util.Map;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.VecDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.VecLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.FunctionContext;

public class NodeTypes
{
    public static final FunctionContext LONG;
    public static final FunctionContext DOUBLE;
    public static final FunctionContext BOOLEAN;
    public static final NodeType<String> STRING;
    public static final NodeType<VecLong> VEC_LONG;
    public static final NodeType<VecDouble> VEC_DOUBLE;
    public static final NodeType<IExpressionNode.INodeLong> NODE_LONG;
    public static final NodeType<IExpressionNode.INodeDouble> NODE_DOUBLE;
    public static final NodeType<IExpressionNode.INodeBoolean> NODE_BOOLEAN;
    private static final Map<String, Class<?>> typesByName;
    private static final Map<Class<?>, String> namesByType;
    public static final Map<Class<?>, NodeType<?>> typesByClass;
    
    private static String functionCharAt(final String str, final long index) {
        return functionSubstringRelative(str, index, 1L);
    }
    
    private static String functionSubstring(final String str, final long indexStart, final long indexEnd) {
        if (indexStart >= indexEnd) {
            return "";
        }
        if (indexStart < 0L) {
            return "";
        }
        if (indexEnd >= str.length()) {
            return "";
        }
        return str.substring((int)indexStart, (int)indexEnd);
    }
    
    private static String functionSubstringRelative(final String str, final long indexStart, final long length) {
        return functionSubstring(str, indexStart, indexStart + length);
    }
    
    public static Class<?> getType(final String name) {
        return NodeTypes.typesByName.get(name.toLowerCase(Locale.ROOT));
    }
    
    public static Class<?> parseType(final String type) throws InvalidExpressionException {
        final Class<?> clazz = getType(type);
        if (clazz != null) {
            return clazz;
        }
        throw new InvalidExpressionException("Unknown type " + type + ", must be one of " + NodeTypes.typesByName.keySet());
    }
    
    public static <T> NodeType<T> getType(final Class<T> clazz) {
        return (NodeType)NodeTypes.typesByClass.get(clazz);
    }
    
    public static String getName(final Class<?> clazz) {
        return NodeTypes.namesByType.get(clazz);
    }
    
    public static Collection<String> getValidTypeNames() {
        return NodeTypes.typesByName.keySet();
    }
    
    public static FunctionContext getContext(final Class<?> clazz) {
        if (clazz == Long.TYPE) {
            return NodeTypes.LONG;
        }
        if (clazz == Double.TYPE) {
            return NodeTypes.DOUBLE;
        }
        if (clazz == Boolean.TYPE) {
            return NodeTypes.BOOLEAN;
        }
        return NodeTypes.typesByClass.get(clazz);
    }
    
    public static <T> void addType(final NodeType<T> type) {
        addType(type.name, type);
    }
    
    public static <T> void addType(String key, final NodeType<T> type) {
        key = key.toLowerCase(Locale.ROOT);
        NodeTypes.namesByType.put(type.type, key);
        NodeTypes.typesByName.put(key, type.type);
        NodeTypes.typesByClass.put(type.type, type);
    }
    
    public static Class<?> getType(final IExpressionNode node) {
        if (node instanceof IExpressionNode.INodeObject) {
            return ((IExpressionNode.INodeObject)node).getType();
        }
        if (node instanceof IExpressionNode.INodeLong) {
            return Long.TYPE;
        }
        if (node instanceof IExpressionNode.INodeDouble) {
            return Double.TYPE;
        }
        if (node instanceof IExpressionNode.INodeBoolean) {
            return Boolean.TYPE;
        }
        throw new IllegalArgumentException("Illegal node " + node.getClass());
    }
    
    public static Class<?> getType(final INodeFunc node) {
        if (node instanceof INodeFunc.INodeFuncObject) {
            return ((INodeFunc.INodeFuncObject)node).getType();
        }
        if (node instanceof INodeFunc.INodeFuncLong) {
            return Long.TYPE;
        }
        if (node instanceof INodeFunc.INodeFuncDouble) {
            return Double.TYPE;
        }
        if (node instanceof INodeFunc.INodeFuncBoolean) {
            return Boolean.TYPE;
        }
        throw new IllegalArgumentException("Illegal node " + node.getClass());
    }
    
    public static NodeVariable makeVariableNode(final Class<?> type, final String name) {
        if (type == Long.TYPE) {
            return new NodeVariableLong(name);
        }
        if (type == Double.TYPE) {
            return new NodeVariableDouble(name);
        }
        if (type == Boolean.TYPE) {
            return new NodeVariableBoolean(name);
        }
        return new NodeVariableObject<Object>(name, type);
    }
    
    public static IConstantNode createConstantNode(final IExpressionNode node) {
        if (node instanceof IExpressionNode.INodeLong) {
            return new NodeConstantLong(((IExpressionNode.INodeLong)node).evaluate());
        }
        if (node instanceof IExpressionNode.INodeDouble) {
            return new NodeConstantDouble(((IExpressionNode.INodeDouble)node).evaluate());
        }
        if (node instanceof IExpressionNode.INodeBoolean) {
            return NodeConstantBoolean.of(((IExpressionNode.INodeBoolean)node).evaluate());
        }
        if (node instanceof IExpressionNode.INodeObject) {
            final IExpressionNode.INodeObject<?> nodeObj = (IExpressionNode.INodeObject<?>)node;
            return createConstantObject(nodeObj);
        }
        throw new IllegalArgumentException("Illegal node " + node.getClass());
    }
    
    private static <T> IConstantNode createConstantObject(final IExpressionNode.INodeObject<T> nodeObj) {
        return new NodeConstantObject<Object>(nodeObj.getType(), nodeObj.evaluate());
    }
    
    public static IExpressionNode cast(final IExpressionNode node, final Class<?> to) throws InvalidExpressionException {
        if (to == Double.TYPE) {
            return NodeCasting.castToDouble(node);
        }
        if (to == String.class) {
            return NodeCasting.castToString(node);
        }
        if (to == Long.TYPE) {
            if (node instanceof IExpressionNode.INodeLong) {
                return node;
            }
            throw new InvalidExpressionException("Cannot cast " + getType(node) + " to a long");
        }
        else {
            if (to != Boolean.TYPE) {
                throw new IllegalStateException("Unknown node type '" + to + "'");
            }
            if (node instanceof IExpressionNode.INodeBoolean) {
                return node;
            }
            throw new InvalidExpressionException("Cannot cast " + getType(node) + " to a boolean");
        }
    }
    
    static {
        LONG = LongFunctions.LONG;
        DOUBLE = DoubleFunctions.DOUBLE;
        typesByName = new HashMap<String, Class<?>>();
        namesByType = new HashMap<Class<?>, String>();
        typesByClass = new HashMap<Class<?>, NodeType<?>>();
        BOOLEAN = new FunctionContext("Type: Boolean");
        STRING = new NodeType<String>("String", "");
        VEC_LONG = new NodeType<VecLong>("Long Vector", VecLong.ZERO);
        VEC_DOUBLE = new NodeType<VecDouble>("Double Vector", VecDouble.ZERO);
        NODE_LONG = new NodeType<IExpressionNode.INodeLong>("Long Node", IExpressionNode.INodeLong.class, NodeConstantLong.ZERO);
        NODE_DOUBLE = new NodeType<IExpressionNode.INodeDouble>("Double Node", IExpressionNode.INodeDouble.class, NodeConstantDouble.ZERO);
        NODE_BOOLEAN = new NodeType<IExpressionNode.INodeBoolean>("Boolean Node", IExpressionNode.INodeBoolean.class, NodeConstantBoolean.FALSE);
        NodeTypes.typesByName.put("long", Long.TYPE);
        NodeTypes.typesByName.put("int", Long.TYPE);
        NodeTypes.typesByName.put("double", Double.TYPE);
        NodeTypes.typesByName.put("float", Double.TYPE);
        NodeTypes.typesByName.put("boolean", Boolean.TYPE);
        NodeTypes.typesByName.put("bool", Boolean.TYPE);
        NodeTypes.namesByType.put(Long.TYPE, "long");
        NodeTypes.namesByType.put(Double.TYPE, "double");
        NodeTypes.namesByType.put(Boolean.TYPE, "boolean");
        addType("String", NodeTypes.STRING);
        addType("VecLong", NodeTypes.VEC_LONG);
        addType("VecDouble", NodeTypes.VEC_DOUBLE);
        addType("NodeLong", NodeTypes.NODE_LONG);
        addType("NodeDouble", NodeTypes.NODE_DOUBLE);
        addType("NodeBoolean", NodeTypes.NODE_BOOLEAN);
        NodeTypes.BOOLEAN.put_b_b("!", a -> !a, a -> "!" + a);
        NodeTypes.BOOLEAN.put_bb_b("^", (a, b) -> a ^ b, (a, b) -> "(" + a + "^" + b + ")");
        NodeTypes.BOOLEAN.put_bb_b("&", (a, b) -> a & b, (a, b) -> "(" + a + "&" + b + ")");
        NodeTypes.BOOLEAN.put_bb_b("|", (a, b) -> a | b, (a, b) -> "(" + a + "|" + b + ")");
        NodeTypes.BOOLEAN.put_bb_b("&&", (a, b) -> a && b, (a, b) -> "(" + a + "&&" + b + ")");
        NodeTypes.BOOLEAN.put_bb_b("||", (a, b) -> a || b, (a, b) -> "(" + a + "||" + b + ")");
        NodeTypes.BOOLEAN.put_bb_b("==", (a, b) -> a == b, (a, b) -> "(" + a + "==" + b + ")");
        NodeTypes.BOOLEAN.put_bb_b("!=", (a, b) -> a != b, (a, b) -> "(" + a + "!=" + b + ")");
        NodeTypes.BOOLEAN.put_b_o("(string)", String.class, a -> "" + a, a -> "((string) " + a + ")");
        NodeTypes.STRING.put_tt_t("+", (a, b) -> a + b, (a, b) -> "(" + a + " + " + b + ")");
        NodeTypes.STRING.put_tt_t("&", (a, b) -> a + b, (a, b) -> "(" + a + " + " + b + ")");
        NodeTypes.STRING.put_tt_b("<", (a, b) -> a.compareTo(b) < 0, (a, b) -> "(" + a + " < " + b + ")");
        NodeTypes.STRING.put_tt_b(">", (a, b) -> a.compareTo(b) > 0, (a, b) -> "(" + a + " > " + b + ")");
        NodeTypes.STRING.put_tt_b("==", (a, b) -> Objects.equals(a, b), (a, b) -> "(" + a + " == " + b + ")");
        NodeTypes.STRING.put_tt_b("!=", (a, b) -> !Objects.equals(a, b), (a, b) -> "(" + a + " != " + b + ")");
        NodeTypes.STRING.put_tt_b("<=", (a, b) -> a.compareTo(b) <= 0, (a, b) -> "(" + a + " <= " + b + ")");
        NodeTypes.STRING.put_tt_b(">=", (a, b) -> a.compareTo(b) >= 0, (a, b) -> "(" + a + " >= " + b + ")");
        NodeTypes.STRING.put_t_l("length", String::length, a -> a + ".length()");
        NodeTypes.STRING.put_t_t("toLowerCase", a -> a.toLowerCase(Locale.ROOT), a -> a + ".toLowerCase()");
        NodeTypes.STRING.put_t_t("toUpperCase", a -> a.toUpperCase(Locale.ROOT), a -> a + ".toUpperCase()");
        NodeTypes.STRING.put_tl_t("char_at", NodeTypes::functionCharAt);
        NodeTypes.STRING.put_tll_t("substring", NodeTypes::functionSubstring);
        NodeTypes.STRING.put_tll_t("substring_rel", NodeTypes::functionSubstringRelative);
        NodeTypes.VEC_LONG.putConstant("ZERO", VecLong.ZERO);
        NodeTypes.VEC_LONG.put_l_t("vec", VecLong::new);
        NodeTypes.VEC_LONG.put_ll_t("vec", VecLong::new);
        NodeTypes.VEC_LONG.put_lll_t("vec", VecLong::new);
        NodeTypes.VEC_LONG.put_llll_t("vec", VecLong::new);
        NodeTypes.VEC_LONG.put_t_o("(VecDouble)", VecDouble.class, VecLong::castToDouble);
        NodeTypes.VEC_LONG.put_tt_t("+", VecLong::add);
        NodeTypes.VEC_LONG.put_tt_t("-", VecLong::sub);
        NodeTypes.VEC_LONG.put_tt_t("*", VecLong::scale);
        NodeTypes.VEC_LONG.put_tt_t("/", VecLong::div);
        NodeTypes.VEC_LONG.put_tt_t("cross", VecLong::crossProduct);
        NodeTypes.VEC_LONG.put_tt_d("distanceTo", VecLong::distance);
        NodeTypes.VEC_LONG.put_tt_l("dot2", VecLong::dotProduct2);
        NodeTypes.VEC_LONG.put_tt_l("dot3", VecLong::dotProduct3);
        NodeTypes.VEC_LONG.put_tt_l("dot4", VecLong::dotProduct4);
        NodeTypes.VEC_LONG.put_t_d("length", VecLong::length);
        NodeTypes.VEC_LONG.put_t_o("(string)", String.class, VecLong::toString);
        NodeTypes.VEC_DOUBLE.put_d_t("vec", VecDouble::new);
        NodeTypes.VEC_DOUBLE.put_dd_t("vec", VecDouble::new);
        NodeTypes.VEC_DOUBLE.put_ddd_t("vec", VecDouble::new);
        NodeTypes.VEC_DOUBLE.put_dddd_t("vec", VecDouble::new);
        NodeTypes.VEC_DOUBLE.put_tt_t("+", VecDouble::add);
        NodeTypes.VEC_DOUBLE.put_tt_t("-", VecDouble::sub);
        NodeTypes.VEC_DOUBLE.put_tt_t("*", VecDouble::scale);
        NodeTypes.VEC_DOUBLE.put_tt_t("/", VecDouble::div);
        NodeTypes.VEC_DOUBLE.put_tt_t("cross", VecDouble::crossProduct);
        NodeTypes.VEC_DOUBLE.put_tt_d("distanceTo", VecDouble::distance);
        NodeTypes.VEC_DOUBLE.put_tt_d("dot2", VecDouble::dotProduct2);
        NodeTypes.VEC_DOUBLE.put_tt_d("dot3", VecDouble::dotProduct3);
        NodeTypes.VEC_DOUBLE.put_tt_d("dot4", VecDouble::dotProduct4);
        NodeTypes.VEC_DOUBLE.put_t_d("length", VecDouble::length);
        NodeTypes.VEC_DOUBLE.put_t_o("(string)", String.class, Object::toString);
    }
    
    public static class LongFunctions
    {
        public static final FunctionContext LONG;
        public static final NodeFuncLongToLong NEGATE;
        public static final NodeFuncLongToLong BITWISE_INVERT;
        public static final NodeFuncLongLongToLong ADD;
        public static final NodeFuncLongLongToLong SUB;
        public static final NodeFuncLongLongToLong MUL;
        public static final NodeFuncLongLongToLong DIV;
        public static final NodeFuncLongLongToLong MOD;
        public static final NodeFuncLongLongToLong BITWISE_XOR;
        public static final NodeFuncLongLongToLong BITWISE_AND;
        public static final NodeFuncLongLongToLong BITWISE_OR;
        public static NodeFuncLongLongToBoolean LT;
        public static NodeFuncLongLongToBoolean GT;
        public static NodeFuncLongLongToBoolean LE;
        public static NodeFuncLongLongToBoolean GE;
        public static NodeFuncLongLongToBoolean EQ;
        public static NodeFuncLongLongToBoolean NE;
        public static NodeFuncLongLongToLong BITSHIFT_UP;
        public static NodeFuncLongLongToLong BITSHIFT_DOWN;
        public static NodeFuncLongLongToLong BITSHIFT_DOWN_HARD;
        public static NodeFuncLongToDouble CVT_DOUBLE;
        public static NodeFuncLongToObject<String> CVT_STRING;
        
        static {
            LONG = new FunctionContext("Type: Long");
            NEGATE = LongFunctions.LONG.put_l_l("-", a -> -a, a -> "-(" + a + ")");
            BITWISE_INVERT = LongFunctions.LONG.put_l_l("~", a -> ~a, a -> "~(" + a + ")");
            ADD = LongFunctions.LONG.put_ll_l("+", (a, b) -> a + b, (a, b) -> "(" + a + " + " + b + ")");
            SUB = LongFunctions.LONG.put_ll_l("-", (a, b) -> a - b, (a, b) -> "(" + a + " - " + b + ")");
            MUL = LongFunctions.LONG.put_ll_l("*", (a, b) -> a * b, (a, b) -> "(" + a + " * " + b + ")");
            DIV = LongFunctions.LONG.put_ll_l("/", (a, b) -> a / b, (a, b) -> "(" + a + " / " + b + ")");
            MOD = LongFunctions.LONG.put_ll_l("%", (a, b) -> a % b, (a, b) -> "(" + a + " % " + b + ")");
            BITWISE_XOR = LongFunctions.LONG.put_ll_l("^", (a, b) -> a ^ b, (a, b) -> "(" + a + " ^ " + b + ")");
            BITWISE_AND = LongFunctions.LONG.put_ll_l("&", (a, b) -> a & b, (a, b) -> "(" + a + " & " + b + ")");
            BITWISE_OR = LongFunctions.LONG.put_ll_l("|", (a, b) -> a | b, (a, b) -> "(" + a + " | " + b + ")");
            LongFunctions.LT = LongFunctions.LONG.put_ll_b("<", (a, b) -> a < b, (a, b) -> "(" + a + " < " + b + ")");
            LongFunctions.GT = LongFunctions.LONG.put_ll_b(">", (a, b) -> a > b, (a, b) -> "(" + a + " > " + b + ")");
            LongFunctions.LE = LongFunctions.LONG.put_ll_b("<=", (a, b) -> a <= b, (a, b) -> "(" + a + " <= " + b + ")");
            LongFunctions.GE = LongFunctions.LONG.put_ll_b(">=", (a, b) -> a >= b, (a, b) -> "(" + a + " >= " + b + ")");
            LongFunctions.EQ = LongFunctions.LONG.put_ll_b("==", (a, b) -> a == b, (a, b) -> "(" + a + " == " + b + ")");
            LongFunctions.NE = LongFunctions.LONG.put_ll_b("!=", (a, b) -> a != b, (a, b) -> "(" + a + " != " + b + ")");
            LongFunctions.BITSHIFT_UP = LongFunctions.LONG.put_ll_l("<<", (a, b) -> a << (int)b, (a, b) -> "(" + a + " << " + b + ")");
            LongFunctions.BITSHIFT_DOWN = LongFunctions.LONG.put_ll_l(">>", (a, b) -> a >> (int)b, (a, b) -> "(" + a + " >> " + b + ")");
            LongFunctions.BITSHIFT_DOWN_HARD = LongFunctions.LONG.put_ll_l(">>>", (a, b) -> a >>> (int)b, (a, b) -> a + " >>> " + b);
            LongFunctions.CVT_DOUBLE = LongFunctions.LONG.put_l_d("(double)", a -> (double)a, a -> "((double) " + a + ")");
            LongFunctions.CVT_STRING = LongFunctions.LONG.put_l_o("(string)", String.class, a -> "" + a, a -> "((string) " + a + ")");
        }
    }
    
    public static class DoubleFunctions
    {
        public static final FunctionContext DOUBLE;
        public static final NodeFuncDoubleToDouble NEGATE;
        public static final NodeFuncDoubleDoubleToDouble ADD;
        public static final NodeFuncDoubleDoubleToDouble SUB;
        public static final NodeFuncDoubleDoubleToDouble MUL;
        public static final NodeFuncDoubleDoubleToDouble DIV;
        public static final NodeFuncDoubleDoubleToDouble MOD;
        public static NodeFuncDoubleDoubleToBoolean LT;
        public static NodeFuncDoubleDoubleToBoolean GT;
        public static NodeFuncDoubleDoubleToBoolean LE;
        public static NodeFuncDoubleDoubleToBoolean GE;
        public static NodeFuncDoubleDoubleToBoolean EQ;
        public static NodeFuncDoubleDoubleToBoolean NE;
        public static NodeFuncDoubleToObject<String> CVT_STRING;
        
        static {
            DOUBLE = new FunctionContext("Type: Double");
            NEGATE = DoubleFunctions.DOUBLE.put_d_d("-", a -> -a, a -> "-(" + a + ")");
            ADD = DoubleFunctions.DOUBLE.put_dd_d("+", (a, b) -> a + b, (a, b) -> "(" + a + " + " + b + ")");
            SUB = DoubleFunctions.DOUBLE.put_dd_d("-", (a, b) -> a - b, (a, b) -> "(" + a + " - " + b + ")");
            MUL = DoubleFunctions.DOUBLE.put_dd_d("*", (a, b) -> a * b, (a, b) -> "(" + a + " * " + b + ")");
            DIV = DoubleFunctions.DOUBLE.put_dd_d("/", (a, b) -> a / b, (a, b) -> "(" + a + " / " + b + ")");
            MOD = DoubleFunctions.DOUBLE.put_dd_d("%", (a, b) -> a % b, (a, b) -> "(" + a + " % " + b + ")");
            DoubleFunctions.LT = DoubleFunctions.DOUBLE.put_dd_b("<", (a, b) -> a < b, (a, b) -> "(" + a + " < " + b + ")");
            DoubleFunctions.GT = DoubleFunctions.DOUBLE.put_dd_b(">", (a, b) -> a > b, (a, b) -> "(" + a + " > " + b + ")");
            DoubleFunctions.LE = DoubleFunctions.DOUBLE.put_dd_b("<=", (a, b) -> a <= b, (a, b) -> "(" + a + " <= " + b + ")");
            DoubleFunctions.GE = DoubleFunctions.DOUBLE.put_dd_b(">=", (a, b) -> a >= b, (a, b) -> "(" + a + " >= " + b + ")");
            DoubleFunctions.EQ = DoubleFunctions.DOUBLE.put_dd_b("==", (a, b) -> a == b, (a, b) -> "(" + a + " == " + b + ")");
            DoubleFunctions.NE = DoubleFunctions.DOUBLE.put_dd_b("!=", (a, b) -> a != b, (a, b) -> "(" + a + " != " + b + ")");
            DoubleFunctions.CVT_STRING = DoubleFunctions.DOUBLE.put_d_o("(string)", String.class, a -> "" + a, a -> "((string) " + a + ")");
        }
    }
}
