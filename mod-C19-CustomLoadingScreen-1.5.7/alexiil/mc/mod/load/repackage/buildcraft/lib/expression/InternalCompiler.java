// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression;

import java.util.Iterator;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncObjectObjectToBoolean;
import java.util.Objects;
import java.util.Collections;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.cast.NodeCastLongToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeStack;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Map;
import java.util.HashMap;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.condition.NodeConditionalLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.condition.NodeConditionalObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.condition.NodeConditionalDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.condition.NodeConditionalBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.cast.NodeCasting;
import java.util.Comparator;
import java.util.Collection;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantLong;
import java.util.Deque;
import java.util.ArrayDeque;
import java.util.List;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.NodeTypes;
import java.util.ArrayList;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncGenericToObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncGenericToBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncGenericToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncGenericToLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IVariableNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeFunc;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import java.util.Arrays;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import java.util.regex.Pattern;

public class InternalCompiler
{
    private static final String UNARY_NEGATION = "¬";
    private static final String FUNCTION_START = "@";
    private static final String FUNCTION_ARGS = "#";
    private static final String OPERATORS = "+-*/^%~:?& << >> >>> == <= >= && || !=¬";
    private static final String leftAssociative = "+-^*/%||&&==!=<=>=<<>>?&";
    private static final String rightAssociative = "";
    private static final String[] precedence;
    private static final String OPERATORS_SINGLE = "!~¬";
    private static final String LONG_REGEX = "[-+]?(0x[0-9a-fA-F_]+|[0-9]+)";
    private static final String DOUBLE_REGEX = "[-+]?[0-9]+(\\.[0-9]+)?";
    private static final String BOOLEAN_REGEX = "true|false";
    private static final String STRING_REGEX = "'.*'";
    private static final Pattern LONG_MATCHER;
    private static final Pattern DOUBLE_MATCHER;
    private static final Pattern BOOLEAN_MATCHER;
    private static final Pattern STRING_MATCHER;
    
    public static IExpressionNode compileExpression(final String expression, FunctionContext context) throws InvalidExpressionException {
        if (context == null) {
            context = new FunctionContext("default");
        }
        try {
            ExpressionDebugManager.debugPrintln("Compiling " + expression);
            final String[] infix = tokenize(expression, context);
            final String[] postfix = convertToPostfix(infix);
            ExpressionDebugManager.debugPrintln(Arrays.toString(postfix));
            return makeExpression(postfix, context);
        }
        catch (final InvalidExpressionException iee) {
            throw new InvalidExpressionException("Failed to compile expression " + expression, iee);
        }
    }
    
    public static INodeFunc compileFunction(final String expression, final FunctionContext context, final Argument... args) throws InvalidExpressionException {
        final FunctionContext ctxReal = new FunctionContext(context);
        final IVariableNode[] nodes = new IVariableNode[args.length];
        final Class<?>[] types = new Class[args.length];
        for (int i = 0; i < nodes.length; ++i) {
            types[i] = args[i].type;
            nodes[i] = ctxReal.putVariable(args[i].name, args[i].type);
        }
        final IExpressionNode node = compileExpression(expression, ctxReal);
        if (node instanceof IExpressionNode.INodeLong) {
            return new NodeFuncGenericToLong((IExpressionNode.INodeLong)node, types, nodes);
        }
        if (node instanceof IExpressionNode.INodeDouble) {
            return new NodeFuncGenericToDouble((IExpressionNode.INodeDouble)node, types, nodes);
        }
        if (node instanceof IExpressionNode.INodeBoolean) {
            return new NodeFuncGenericToBoolean((IExpressionNode.INodeBoolean)node, types, nodes);
        }
        if (node instanceof IExpressionNode.INodeObject) {
            return new NodeFuncGenericToObject<Object>((IExpressionNode.INodeObject<?>)node, types, nodes);
        }
        ExpressionDebugManager.debugNodeClass(node.getClass());
        throw new IllegalStateException("Unknown node " + node.getClass());
    }
    
    private static String[] tokenize(final String function, final FunctionContext context) throws InvalidExpressionException {
        final String[] tokens = TokenizerDefaults.createTokenizer().tokenize(function);
        final List<String> actual = new ArrayList<String>();
        boolean changed = false;
        ExpressionDebugManager.debugPrintln("Incoming = " + Arrays.toString(tokens));
        for (int i = 0; i < tokens.length; ++i) {
            String before = "";
            String token = tokens[i];
            final int start = i;
            while (true) {
                token = tokens[i];
                ExpressionDebugManager.debugPrintln("  + " + token);
                final Tokenizer.ITokenizingContext ctx = Tokenizer.ITokenizingContext.createFromString(token);
                final Tokenizer.TokenResult result = TokenizerDefaults.GOBBLER_WORD.tokenizePart(ctx);
                if (!(result instanceof Tokenizer.ResultConsume)) {
                    i = start;
                    token = tokens[start];
                    ExpressionDebugManager.debugPrintln("  - not a word!");
                    break;
                }
                if (((Tokenizer.ResultConsume)result).length != token.length()) {
                    i = start;
                    token = tokens[start];
                    ExpressionDebugManager.debugPrintln("  - different length!");
                    break;
                }
                String lookup;
                final String whole = lookup = before + token;
                if (whole.startsWith(".")) {
                    lookup = whole.substring(1);
                }
                final int index = lookup.indexOf(46);
                if (index != -1) {
                    final String type = lookup.substring(0, index);
                    final String after = lookup.substring(index + 1);
                    final FunctionContext ctx2 = NodeTypes.getContext(NodeTypes.getType(type));
                    if (ctx2 != null && (ctx2.getVariable(after) != null || !ctx2.getFunctions(after).isEmpty())) {
                        token = whole;
                        break;
                    }
                }
                if (context.getVariable(lookup) != null || !context.getFunctions(lookup).isEmpty()) {
                    token = whole;
                    break;
                }
                before += token;
                ++i;
                changed = true;
                if (i >= tokens.length) {
                    token = before;
                    ExpressionDebugManager.debugPrintln("  - too long!");
                    break;
                }
            }
            ExpressionDebugManager.debugPrintln("  -> " + token);
            actual.add(token);
        }
        return changed ? actual.toArray(new String[0]) : tokens;
    }
    
    private static int getPrecedence(final String token) {
        int p = 0;
        if (token.startsWith("@")) {
            return 0;
        }
        for (final String pre : InternalCompiler.precedence) {
            if (pre.contains(token)) {
                return p;
            }
            ++p;
        }
        return p;
    }
    
    private static String[] convertToPostfix(final String[] infix) throws InvalidExpressionException {
        final Deque<String> stack = new ArrayDeque<String>();
        final List<String> postfix = new ArrayList<String>();
        int index = 0;
        ExpressionDebugManager.debugPrintln("Converting " + Arrays.toString(infix));
        ExpressionDebugManager.debugPrintln("         Stack=" + stack + ", postfix=" + postfix);
        boolean justPushedFunc = false;
        for (index = 0; index < infix.length; ++index) {
            String token = infix[index];
            ExpressionDebugManager.debugPrintln("  - Token \"" + token + "\"");
            if (justPushedFunc && !")".equals(token) && stack.peek() != null && stack.peek().startsWith("@")) {
                stack.push(",");
            }
            justPushedFunc = false;
            if (",".equals(token)) {
                int commas = 1;
                boolean found = false;
                while (!stack.isEmpty()) {
                    final String fromStack = stack.pop();
                    if ("(".equals(fromStack) || fromStack.startsWith("@")) {
                        found = true;
                        stack.push(fromStack);
                        break;
                    }
                    if (",".equals(fromStack)) {
                        ++commas;
                    }
                    else {
                        postfix.add(fromStack);
                    }
                }
                for (int i = 0; i < commas; ++i) {
                    stack.push(",");
                }
                if (!found) {
                    throw new InvalidExpressionException("Did not find an opening parenthesis for the comma!");
                }
            }
            else if ("(".equals(token)) {
                stack.push(token);
            }
            else if (")".equals(token)) {
                int commas = 0;
                boolean found = false;
                while (!stack.isEmpty()) {
                    String fromStack = stack.pop();
                    if ("(".equals(fromStack)) {
                        found = true;
                        break;
                    }
                    if (fromStack.startsWith("@")) {
                        found = true;
                        fromStack = fromStack + "#" + commas;
                        postfix.add(fromStack);
                        break;
                    }
                    if (",".equals(fromStack)) {
                        ++commas;
                    }
                    else {
                        postfix.add(fromStack);
                    }
                }
                if (!found) {
                    throw new InvalidExpressionException("Too many closing parenthesis!");
                }
            }
            else if (":".equals(token)) {
                String s;
                while ((s = stack.peek()) != null && !"?".equals(s)) {
                    postfix.add(stack.pop());
                }
            }
            else if ("+-*/^%~:?& << >> >>> == <= >= && || !=¬".contains(token)) {
                if ("-".equals(token) && (index == 0 || "+-*/^%~:?& << >> >>> == <= >= && || !=¬(,".contains(infix[index - 1]))) {
                    token = "¬";
                }
                String s;
                while ((s = stack.peek()) != null) {
                    final int tokenPrec = getPrecedence(token);
                    final int stackPrec = getPrecedence(s);
                    final boolean continueIfEqual = !"?".contains(token);
                    boolean shouldContinue = "+-^*/%||&&==!=<=>=<<>>?&".contains(token) && (continueIfEqual ? (tokenPrec <= stackPrec) : (tokenPrec < stackPrec));
                    if (!shouldContinue && "".contains(token) && tokenPrec > stackPrec) {
                        shouldContinue = true;
                    }
                    if (!shouldContinue) {
                        break;
                    }
                    postfix.add(stack.pop());
                }
                stack.push(token);
            }
            else if (index + 1 < infix.length && "(".equals(infix[index + 1])) {
                justPushedFunc = true;
                stack.push("@" + token);
                ++index;
            }
            else {
                postfix.add(token);
            }
            ExpressionDebugManager.debugPrintln("         Stack=" + stack + ", postfix=" + postfix);
        }
        while (!stack.isEmpty()) {
            final String operator = stack.pop();
            ExpressionDebugManager.debugPrintln("  - Operator \"" + operator + "\"");
            if ("(".equals(operator)) {
                throw new InvalidExpressionException("Too many opening parenthesis!");
            }
            if (")".equals(operator)) {
                throw new InvalidExpressionException("Too many closing parenthesis!");
            }
            postfix.add(operator);
            ExpressionDebugManager.debugPrintln("         Stack=" + stack + ", postfix=" + postfix);
        }
        return postfix.toArray(new String[postfix.size()]);
    }
    
    private static IExpressionNode makeExpression(final String[] postfix, final FunctionContext context) throws InvalidExpressionException {
        final NodeStack stack = new NodeStack();
        for (int i = 0; i < postfix.length; ++i) {
            String op = postfix[i];
            if ("+-*/^%~:?& << >> >>> == <= >= && || !=¬".contains(op) && !"?".equals(op) && !":".equals(op)) {
                final boolean isNegation = "¬".equals(op);
                int count = 2;
                if (isNegation || "!~¬".contains(op)) {
                    op = (isNegation ? "-" : op);
                    count = 1;
                }
                final String function = op + "#" + count;
                pushFunctionNode(stack, function, context);
            }
            else if (!":".equals(op)) {
                if ("?".equals(op)) {
                    pushConditional(stack);
                }
                else if (isValidLong(op)) {
                    final long val = parseValidLong(op);
                    stack.push(new NodeConstantLong(val));
                }
                else if (isValidDouble(op)) {
                    stack.push(new NodeConstantDouble(Double.parseDouble(op)));
                }
                else if (InternalCompiler.BOOLEAN_MATCHER.matcher(op).matches()) {
                    stack.push(NodeConstantBoolean.of(Boolean.parseBoolean(op)));
                }
                else if (InternalCompiler.STRING_MATCHER.matcher(op).matches()) {
                    stack.push(new NodeConstantObject(String.class, op.substring(1, op.length() - 1)));
                }
                else if (op.startsWith("@")) {
                    final String function2 = op.substring(1);
                    pushFunctionNode(stack, function2, context);
                }
                else {
                    IExpressionNode node = (context == null) ? null : context.getVariable(op);
                    if (node == null && op.contains(".")) {
                        final int index = op.indexOf(46);
                        final String type = op.substring(0, index);
                        final FunctionContext ctx = getContext(type);
                        if (ctx != null) {
                            node = ctx.getVariable(op);
                            if (node == null) {
                                node = ctx.getVariable(op.substring(index + 1));
                            }
                        }
                    }
                    if (node == null) {
                        final String vars = getValidVariablesErrorString(context);
                        throw new InvalidExpressionException("Unknown variable '" + op + "'" + vars);
                    }
                    stack.push(node);
                }
            }
        }
        final IExpressionNode node2 = stack.pop().inline();
        if (!stack.isEmpty()) {
            throw new InvalidExpressionException("Tried to make an expression with too many nodes! (" + stack + ")");
        }
        return node2;
    }
    
    private static String getValidVariablesErrorString(final FunctionContext context) {
        if (context == null) {
            return " (No context to get variables from)";
        }
        String vars = "\nList of valid variables:";
        vars += addParentVariables(context);
        return vars + "\n";
    }
    
    private static String addParentVariables(final FunctionContext context) {
        String vars = "";
        final List<String> allVariables = new ArrayList<String>();
        allVariables.addAll(context.getAllVariables());
        allVariables.sort(Comparator.naturalOrder());
        if (!allVariables.isEmpty()) {
            if (!context.name.isEmpty()) {
                vars = vars + "\n" + context.name + ":";
            }
            vars = vars + "\n  " + allVariables.toString().replace("[", "").replace("]", "");
        }
        for (final FunctionContext parent : context.getParents()) {
            vars += addParentVariables(parent);
        }
        return vars;
    }
    
    public static boolean isValidDouble(final String op) {
        return InternalCompiler.DOUBLE_MATCHER.matcher(op).matches();
    }
    
    public static boolean isValidLong(final String value) {
        return InternalCompiler.LONG_MATCHER.matcher(value).matches();
    }
    
    public static long parseValidLong(final String value) {
        long val;
        if (value.startsWith("0x")) {
            final String v = value.substring(2).replace("_", "");
            val = Long.parseLong(v, 16);
        }
        else {
            val = Long.parseLong(value);
        }
        return val;
    }
    
    public static IExpressionNode convertBinary(final IExpressionNode convert, final IExpressionNode compare) throws InvalidExpressionException {
        final Class<?> convertClass = NodeTypes.getType(convert);
        final Class<?> compareClass = NodeTypes.getType(compare);
        if (convertClass == compareClass) {
            return convert;
        }
        try {
            return NodeCasting.castToType(convert, compareClass);
        }
        catch (final InvalidExpressionException iee) {
            try {
                NodeCasting.castToType(compare, convertClass);
                return convert;
            }
            catch (final InvalidExpressionException iee2) {
                throw iee2;
            }
        }
    }
    
    private static void pushConditional(final NodeStack stack) throws InvalidExpressionException {
        IExpressionNode right = stack.pop();
        IExpressionNode left = stack.pop();
        final IExpressionNode conditional = stack.pop();
        right = convertBinary(right, left);
        left = convertBinary(left, right);
        if (conditional instanceof IExpressionNode.INodeBoolean) {
            final IExpressionNode.INodeBoolean condition = (IExpressionNode.INodeBoolean)conditional;
            if (right instanceof IExpressionNode.INodeBoolean) {
                stack.push(new NodeConditionalBoolean(condition, (IExpressionNode.INodeBoolean)left, (IExpressionNode.INodeBoolean)right));
            }
            else if (right instanceof IExpressionNode.INodeDouble) {
                stack.push(new NodeConditionalDouble(condition, (IExpressionNode.INodeDouble)left, (IExpressionNode.INodeDouble)right));
            }
            else if (right instanceof IExpressionNode.INodeObject) {
                stack.push(new NodeConditionalObject(condition, (IExpressionNode.INodeObject)left, (IExpressionNode.INodeObject)right));
            }
            else {
                if (!(right instanceof IExpressionNode.INodeLong)) {
                    throw new InvalidExpressionException("Unknown node " + left);
                }
                stack.push(new NodeConditionalLong(condition, (IExpressionNode.INodeLong)left, (IExpressionNode.INodeLong)right));
            }
            return;
        }
        throw new InvalidExpressionException("Required a boolean node, but got '" + conditional + "' of " + conditional.getClass());
    }
    
    private static void pushFunctionNode(final NodeStack stack, final String function, final FunctionContext context) throws InvalidExpressionException {
        String name = function.substring(0, function.indexOf("#"));
        final String argCount = function.substring(function.indexOf("#") + 1);
        int count = Integer.parseInt(argCount);
        if (name.startsWith(".")) {
            name = name.substring(1);
            ++count;
        }
        final List<IExpressionNode> popOrder = stack.peek(count);
        final List<Class<?>> functionOrder = new ArrayList<Class<?>>(popOrder.size());
        final Map<List<Class<?>>, INodeFunc> functions = new HashMap<List<Class<?>>, INodeFunc>();
        if (name.contains(".")) {
            final int index = name.indexOf(46);
            final String type = name.substring(0, index);
            final FunctionContext ctx = getContext(type);
            if (ctx != null) {
                functions.putAll(ctx.getFunctions(name.substring(index + 1)));
            }
        }
        final FunctionContext[] ctxs = new FunctionContext[count + 1];
        ctxs[0] = context;
        int n = 1;
        for (final IExpressionNode node : popOrder) {
            final Class<?> nodeType = NodeTypes.getType(node);
            functionOrder.add(0, nodeType);
            ctxs[n++] = NodeTypes.getContext(nodeType);
        }
        final FunctionContext typeAwareContext = new FunctionContext(ctxs);
        functions.putAll(typeAwareContext.getFunctions(name));
        INodeFunc bestFunction = null;
        int bestCastCount = Integer.MAX_VALUE;
        List<INodeFunc> bestCasters = null;
        List<Class<?>> bestClassesTo = null;
        final List<String> fnOrderNames = functionOrder.stream().map((Function<? super Object, ?>)NodeTypes::getName).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        ExpressionDebugManager.debugStart("Finding best function called '" + name + "' for " + fnOrderNames);
        for (final Map.Entry<List<Class<?>>, INodeFunc> func : functions.entrySet()) {
            final List<Class<?>> functionClasses = func.getKey();
            final List<String> fnClassNames = functionClasses.stream().map((Function<? super Object, ?>)NodeTypes::getName).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
            ExpressionDebugManager.debugPrintln("Found " + fnClassNames);
            if (functionClasses.size() != functionOrder.size()) {
                continue;
            }
            int casts = 0;
            boolean canCast = true;
            final List<INodeFunc> casters = new ArrayList<INodeFunc>();
            ExpressionDebugManager.debugStart("Finding casters...");
            for (int i = 0; i < functionClasses.size(); ++i) {
                final Class<?> from = functionOrder.get(i);
                final Class<?> to = functionClasses.get(i);
                ExpressionDebugManager.debugPrintln("  - " + NodeTypes.getName(from) + " -> " + NodeTypes.getName(to));
                if (from == to) {
                    casters.add(a -> a.pop(from));
                    ExpressionDebugManager.debugPrintln("    - Equal types, no cast needed.");
                }
                else {
                    INodeFunc caster;
                    if (from == Long.TYPE && to == IExpressionNode.INodeLong.class) {
                        caster = new NodeFuncWrapper() {
                            @Override
                            public IExpressionNode getNode(final INodeStack s) throws InvalidExpressionException {
                                return new NodeConstantObject<Object>(IExpressionNode.INodeLong.class, s.popLong());
                            }
                        };
                    }
                    else if (from == Double.TYPE && to == IExpressionNode.INodeDouble.class) {
                        caster = new NodeFuncWrapper() {
                            @Override
                            public IExpressionNode getNode(final INodeStack s) throws InvalidExpressionException {
                                return new NodeConstantObject<Object>(IExpressionNode.INodeDouble.class, s.popDouble());
                            }
                        };
                    }
                    else if (from == Long.TYPE && to == IExpressionNode.INodeDouble.class) {
                        caster = new NodeFuncWrapper() {
                            @Override
                            public IExpressionNode getNode(final INodeStack s) throws InvalidExpressionException {
                                final IExpressionNode.INodeLong node = s.popLong();
                                final IExpressionNode.INodeDouble nodeD = new NodeCastLongToDouble(node);
                                return new NodeConstantObject<Object>(IExpressionNode.INodeDouble.class, nodeD.inline());
                            }
                        };
                    }
                    else if (from == Boolean.TYPE && to == IExpressionNode.INodeBoolean.class) {
                        caster = new NodeFuncWrapper() {
                            @Override
                            public IExpressionNode getNode(final INodeStack s) throws InvalidExpressionException {
                                return new NodeConstantObject<Object>(IExpressionNode.INodeBoolean.class, s.popBoolean());
                            }
                        };
                    }
                    else {
                        final FunctionContext castingCtx = new FunctionContext(new FunctionContext[] { NodeTypes.getContext(from), NodeTypes.getContext(to) });
                        caster = castingCtx.getFunction("(" + NodeTypes.getName(to) + ")", Collections.singletonList(from));
                        if (caster == null) {
                            ExpressionDebugManager.debugPrintln("    - No cast found!");
                            canCast = false;
                            break;
                        }
                    }
                    ++casts;
                    casters.add(caster);
                    ExpressionDebugManager.debugPrintln("    - Caster = " + caster);
                }
            }
            ExpressionDebugManager.debugEnd("");
            if (!canCast) {
                continue;
            }
            if (casts >= bestCastCount) {
                continue;
            }
            bestCastCount = casts;
            bestFunction = func.getValue();
            bestCasters = casters;
            bestClassesTo = functionClasses;
        }
        ExpressionDebugManager.debugEnd("Best = " + bestFunction);
        if (bestFunction == null || bestCasters == null) {
            final boolean isEq = "==".equals(name);
            final boolean isNE = "!=".equals(name);
            if (count != 2 || !(isEq | isNE) || functionOrder.get(0) != functionOrder.get(1)) {
                throw new InvalidExpressionException("No viable function called '" + name + "' found for " + fnOrderNames + getValidFunctionsErrorString(typeAwareContext));
            }
            final Class<?> cls = functionOrder.get(0);
            final NodeFuncObjectObjectToBoolean.IFuncObjectObjectToBoolean<?, ?> func2 = isEq ? Objects::equals : ((a, b) -> !Objects.equals(a, b));
            bestFunction = new NodeFuncObjectObjectToBoolean<Object, Object>(name, cls, cls, func2);
            bestCastCount = 0;
            bestCasters = Collections.emptyList();
            bestClassesTo = new ArrayList<Class<?>>(functionOrder);
            ExpressionDebugManager.debugPrintln("Using implicit object equality comparison.");
        }
        NodeStack realStack;
        if (bestCastCount == 0) {
            realStack = stack;
        }
        else {
            final IExpressionNode[] nodes = new IExpressionNode[count];
            for (int j = count - 1; j >= 0; --j) {
                final INodeFunc caster2 = bestCasters.get(j);
                final Class<?> from2 = functionOrder.get(j);
                final Class<?> to2 = bestClassesTo.get(j);
                stack.setRecorder(Collections.singletonList(from2), caster2);
                final IExpressionNode node2 = caster2.getNode(stack);
                stack.checkAndRemoveRecorder();
                final Class<?> actual = NodeTypes.getType(node2);
                if (actual != to2) {
                    throw new IllegalStateException("The caster " + caster2 + " didn't produce the correct result! (Expected " + to2 + ", but got " + actual + ")");
                }
                nodes[j] = node2;
            }
            ExpressionDebugManager.debugPrintln("Nodes = " + nodes);
            realStack = new NodeStack(nodes);
        }
        final INodeFunc func3 = bestFunction;
        bestClassesTo = new ArrayList<Class<?>>(bestClassesTo);
        Collections.reverse(bestClassesTo);
        realStack.setRecorder(bestClassesTo, func3);
        final IExpressionNode node3 = func3.getNode(realStack);
        realStack.checkAndRemoveRecorder();
        stack.push(node3);
    }
    
    private static String getValidFunctionsErrorString(final FunctionContext context) {
        if (context == null) {
            return " (No context to get functions from)";
        }
        String vars = "\nList of valid functions:";
        vars += addParentFunctions(context);
        return vars + "\n";
    }
    
    private static String addParentFunctions(final FunctionContext context) {
        String vars = "";
        final List<String> allFunctions = new ArrayList<String>();
        allFunctions.addAll(context.getAllFunctions().keySet());
        allFunctions.sort(Comparator.naturalOrder());
        if (!allFunctions.isEmpty()) {
            if (!context.name.isEmpty()) {
                vars = vars + "\n" + context.name + ":";
            }
            for (final String fnName : allFunctions) {
                final Map<List<Class<?>>, INodeFunc> functions = context.getFunctions(fnName);
                for (final Map.Entry<List<Class<?>>, INodeFunc> entry : functions.entrySet()) {
                    String args = "";
                    for (final Class<?> arg : entry.getKey()) {
                        if (args.length() > 0) {
                            args += ", ";
                        }
                        args += NodeTypes.getName(arg);
                    }
                    final INodeFunc function = entry.getValue();
                    String ret;
                    if (function instanceof INodeFunc.INodeFuncBoolean) {
                        ret = NodeTypes.getName(Boolean.TYPE);
                    }
                    else if (function instanceof INodeFunc.INodeFuncDouble) {
                        ret = NodeTypes.getName(Double.TYPE);
                    }
                    else if (function instanceof INodeFunc.INodeFuncLong) {
                        ret = NodeTypes.getName(Long.TYPE);
                    }
                    else {
                        ret = NodeTypes.getName(((INodeFunc.INodeFuncObject)function).getType());
                    }
                    vars = vars + "\n  " + fnName + "(" + args + ") -> " + ret;
                }
            }
        }
        for (final FunctionContext parent : context.getParents()) {
            vars += addParentFunctions(parent);
        }
        return vars;
    }
    
    private static FunctionContext getContext(final String type) throws InvalidExpressionException {
        final Class<?> clazz = NodeTypes.getType(type);
        return NodeTypes.getType(clazz);
    }
    
    static {
        precedence = new String[] { "(),", "?", "&& ||", "!= == <= >=", "<< >>", "+-", "%", "*/", "^", "~¬" };
        LONG_MATCHER = Pattern.compile("[-+]?(0x[0-9a-fA-F_]+|[0-9]+)");
        DOUBLE_MATCHER = Pattern.compile("[-+]?[0-9]+(\\.[0-9]+)?");
        BOOLEAN_MATCHER = Pattern.compile("true|false");
        STRING_MATCHER = Pattern.compile("'.*'");
    }
    
    private abstract static class NodeFuncWrapper implements INodeFunc
    {
        @Override
        public String toString() {
            return "[Internal Type Wrapper]";
        }
    }
}
