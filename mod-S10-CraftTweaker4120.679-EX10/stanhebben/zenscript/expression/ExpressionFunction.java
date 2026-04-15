// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import java.util.function.Consumer;
import java.util.Iterator;
import stanhebben.zenscript.compiler.IEnvironmentClass;
import org.objectweb.asm.ClassWriter;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import java.util.function.Function;
import stanhebben.zenscript.symbols.SymbolCaptured;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.symbols.SymbolArgument;
import stanhebben.zenscript.compiler.EnvironmentMethodLambda;
import stanhebben.zenscript.compiler.EnvironmentClass;
import org.objectweb.asm.ClassVisitor;
import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.compiler.ZenClassWriter;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import java.lang.reflect.Method;
import stanhebben.zenscript.type.ZenTypeFunction;
import java.lang.reflect.Type;
import stanhebben.zenscript.type.ZenTypeAny;
import stanhebben.zenscript.util.ZenTypeUtil;
import stanhebben.zenscript.type.ZenTypeNative;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenTypeFunctionCallable;
import stanhebben.zenscript.statements.Statement;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.definitions.ParsedFunctionArgument;
import java.util.List;

public class ExpressionFunction extends Expression
{
    private final List<ParsedFunctionArgument> arguments;
    private final ZenType returnType;
    private final List<Statement> statements;
    private final ZenTypeFunctionCallable functionType;
    private final String className;
    
    public ExpressionFunction(final ZenPosition position, final List<ParsedFunctionArgument> arguments, final ZenType returnType, final List<Statement> statements, final String className) {
        super(position);
        System.out.println("Function expression: " + arguments.size() + " arguments");
        this.arguments = arguments;
        this.returnType = returnType;
        this.statements = statements;
        final ZenType[] argumentTypes = new ZenType[arguments.size()];
        for (int i = 0; i < arguments.size(); ++i) {
            argumentTypes[i] = arguments.get(i).getType();
        }
        this.className = className;
        this.functionType = new ZenTypeFunctionCallable(returnType, argumentTypes, className, this.makeDescriptor());
    }
    
    @Override
    public Expression cast(final ZenPosition position, final IEnvironmentGlobal environment, final ZenType type) {
        if (type instanceof ZenTypeNative) {
            final ZenTypeNative nativeType = (ZenTypeNative)type;
            final Class<?> nativeClass = nativeType.getNativeClass();
            final Method method = ZenTypeUtil.findFunctionalInterfaceMethod(nativeClass);
            if (method == null) {
                environment.error(position, type.toString() + " is not a functional interface");
                return new ExpressionInvalid(position);
            }
            if (this.returnType != ZenTypeAny.INSTANCE && !this.returnType.canCastImplicit(environment.getType(method.getGenericReturnType()), environment)) {
                environment.error(position, "return type not compatible");
                return new ExpressionInvalid(position);
            }
            if (this.arguments.size() != method.getParameterTypes().length) {
                environment.error(this.getPosition(), String.format("Expected %s arguments, received %s arguments", method.getParameterTypes().length, this.arguments.size()));
                return new ExpressionInvalid(position);
            }
            for (int i = 0; i < this.arguments.size(); ++i) {
                final ZenType argumentType = environment.getType(method.getGenericParameterTypes()[i]);
                if (this.arguments.get(i).getType() != ZenTypeAny.INSTANCE && !argumentType.canCastImplicit(this.arguments.get(i).getType(), environment)) {
                    environment.error(position, "argument " + i + " doesn't match");
                    return new ExpressionInvalid(position);
                }
            }
            return new ExpressionJavaLambda(position, nativeClass, this.arguments, this.statements, environment.getType(nativeClass));
        }
        else {
            if (!(type instanceof ZenTypeFunction)) {
                environment.error(position, "Cannot cast a function literal to " + type.toString());
                return new ExpressionInvalid(position);
            }
            boolean matches = this.returnType.equals(((ZenTypeFunction)type).getReturnType());
            final ZenType[] args = ((ZenTypeFunction)type).getArgumentTypes();
            if (matches) {
                for (int j = 0; j < this.arguments.size(); ++j) {
                    matches &= this.arguments.get(j).getType().equals(args[j]);
                }
            }
            if (matches) {
                return this;
            }
            environment.error(position, "Cannot cast a function literal to " + type.toString());
            return new ExpressionInvalid(position);
        }
    }
    
    @Override
    public ZenType getType() {
        return this.functionType;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        if (!result) {
            return;
        }
        this.functionType.writeInterfaceClass(environment);
        final ClassWriter cw = new ZenClassWriter(2);
        cw.visit(50, 1, this.className, (String)null, "java/lang/Object", new String[] { this.functionType.getInterfaceName() });
        cw.visitSource(this.getPosition().getFileName(), (String)null);
        final MethodOutput output = new MethodOutput((ClassVisitor)cw, 1, "accept", this.functionType.getDescriptor(), null, null);
        final IEnvironmentClass environmentClass = new EnvironmentClass((ClassVisitor)cw, environment);
        final EnvironmentMethodLambda environmentMethod = new EnvironmentMethodLambda(output, environmentClass, this.className);
        int i = 0;
        int j = 0;
        while (i < this.arguments.size()) {
            environmentMethod.putValue(this.arguments.get(i).getName(), new SymbolArgument(i + 1 + j, this.arguments.get(i).getType()), this.getPosition());
            if (this.arguments.get(i).getType().isLarge()) {
                ++j;
            }
            ++i;
        }
        output.start();
        for (final Statement statement : this.statements) {
            statement.compile(environmentMethod);
        }
        output.ret();
        output.end();
        environmentMethod.createConstructor(cw);
        environment.putClass(this.className, cw.toByteArray());
        environment.getOutput().newObject(this.className);
        environment.getOutput().dup();
        final String[] arguments = environmentMethod.getCapturedVariables().stream().map((Function<? super Object, ?>)SymbolCaptured::getEvaluated).peek(expression -> expression.compile(true, environment)).map((Function<? super Object, ?>)IPartialExpression::getType).map((Function<? super Object, ?>)ZenType::toASMType).map((Function<? super Object, ?>)org.objectweb.asm.Type::getDescriptor).toArray(String[]::new);
        environment.getOutput().construct(this.className, arguments);
    }
    
    private String makeDescriptor() {
        final StringBuilder sb = new StringBuilder("(");
        this.arguments.stream().map((Function<? super Object, ?>)ParsedFunctionArgument::getType).map((Function<? super Object, ?>)ZenType::getSignature).forEach((Consumer<? super Object>)sb::append);
        sb.append(")").append(this.returnType.getSignature());
        return sb.toString();
    }
    
    public String getClassName() {
        return this.className;
    }
    
    public String getDescriptor() {
        return this.functionType.getDescriptor();
    }
}
