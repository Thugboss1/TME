// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type;

import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.ClassWriter;
import stanhebben.zenscript.compiler.ZenClassWriter;
import stanhebben.zenscript.expression.ExpressionNull;
import org.objectweb.asm.Type;
import stanhebben.zenscript.expression.ExpressionFunctionCall;
import stanhebben.zenscript.util.Pair;
import java.util.ArrayList;
import stanhebben.zenscript.expression.ExpressionInvalid;
import java.util.function.Predicate;
import java.util.Objects;
import stanhebben.zenscript.parser.expression.ParsedExpression;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.util.ZenPosition;
import java.util.StringJoiner;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.Arrays;
import stanhebben.zenscript.definitions.ParsedFunctionArgument;
import java.util.List;

public class ZenTypeFunctionCallable extends ZenTypeFunction
{
    private final String className;
    private final String descriptor;
    private final String interfaceName;
    
    public ZenTypeFunctionCallable(final ZenType returnType, final List<ParsedFunctionArgument> arguments, final String className, final String descriptor) {
        super(returnType, arguments);
        this.className = className;
        this.descriptor = descriptor;
        this.interfaceName = makeInterfaceName(returnType, this.argumentTypes);
    }
    
    public ZenTypeFunctionCallable(final ZenType returnType, final ZenType[] argumentTypes, final String className, final String descriptor) {
        super(returnType, argumentTypes);
        this.className = className;
        this.descriptor = descriptor;
        this.interfaceName = makeInterfaceName(returnType, argumentTypes);
    }
    
    public ZenTypeFunctionCallable(final ZenType returnType, final ZenType[] argumentTypes, final String className) {
        super(returnType, argumentTypes);
        this.className = className;
        final StringBuilder sb = new StringBuilder("(");
        Arrays.stream(argumentTypes).map((Function<? super ZenType, ?>)ZenType::getSignature).forEach((Consumer<? super Object>)sb::append);
        sb.append(")").append(returnType.getSignature());
        this.descriptor = sb.toString();
        this.interfaceName = makeInterfaceName(returnType, argumentTypes);
    }
    
    public static String makeInterfaceName(final ZenType returnType, final ZenType[] argumentTypes) {
        final StringJoiner stringJoiner = new StringJoiner("_");
        for (final ZenType argumentType : argumentTypes) {
            stringJoiner.add(argumentType.getNameForInterfaceSignature());
        }
        stringJoiner.add("to");
        stringJoiner.add(returnType.getNameForInterfaceSignature());
        stringJoiner.add("generated_interface");
        return stringJoiner.toString();
    }
    
    public String getClassName() {
        return this.className;
    }
    
    @Override
    public String getSignature() {
        return "L" + this.getInterfaceName() + ";";
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentGlobal environment, final Expression receiver, final Expression... arguments) {
        final ParsedExpression[] filledDefaultExpressions = Arrays.copyOfRange(this.defaultExpressions, arguments.length, this.argumentTypes.length);
        if (Arrays.stream(filledDefaultExpressions).anyMatch(Objects::isNull)) {
            environment.error(position, "Expected " + this.argumentTypes.length + " parameters but got " + arguments.length);
            return new ExpressionInvalid(position, this.returnType);
        }
        final Expression[] expressions = new Expression[this.argumentTypes.length];
        for (int i = 0; i < arguments.length; ++i) {
            expressions[i] = arguments[i].cast(position, environment, this.argumentTypes[i]);
        }
        final ZenType[] filledDefaultExpressionTypes = Arrays.copyOfRange(this.argumentTypes, arguments.length, this.argumentTypes.length);
        final List<Pair<ZenType, ParsedExpression>> collect = new ArrayList<Pair<ZenType, ParsedExpression>>();
        for (int j = 0; j < filledDefaultExpressions.length; ++j) {
            collect.add(new Pair<ZenType, ParsedExpression>(filledDefaultExpressionTypes[j], filledDefaultExpressions[j]));
        }
        return new ExpressionFunctionCall(position, expressions, collect, this.returnType, receiver, this.interfaceName, this.descriptor);
    }
    
    @Override
    public ZenType[] predictCallTypes(final int numArguments) {
        return Arrays.copyOf(this.argumentTypes, numArguments);
    }
    
    @Override
    public Class toJavaClass() {
        return null;
    }
    
    @Override
    public Type toASMType() {
        return Type.getType(this.getSignature());
    }
    
    public String getInterfaceName() {
        return this.interfaceName;
    }
    
    @Override
    public Expression defaultValue(final ZenPosition position) {
        return new ExpressionNull(position);
    }
    
    public void writeInterfaceClass(final IEnvironmentGlobal environment) {
        if (environment.containsClass(this.interfaceName)) {
            return;
        }
        final ClassWriter cw = new ZenClassWriter(2);
        cw.visit(50, 5633, this.interfaceName, (String)null, "java/lang/Object", new String[0]);
        cw.visitSource("generated_interface", (String)null);
        final MethodVisitor accept = cw.visitMethod(1025, "accept", this.descriptor, (String)null, (String[])null);
        accept.visitEnd();
        cw.visitEnd();
        environment.putClass(this.interfaceName, cw.toByteArray());
    }
    
    public String getDescriptor() {
        return this.descriptor;
    }
    
    @Override
    public String getNameForInterfaceSignature() {
        return this.interfaceName;
    }
}
