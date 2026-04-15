// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import java.util.Iterator;
import stanhebben.zenscript.compiler.IEnvironmentClass;
import org.objectweb.asm.ClassWriter;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import java.util.function.Function;
import stanhebben.zenscript.symbols.SymbolCaptured;
import java.util.Objects;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.symbols.SymbolArgument;
import java.lang.reflect.Type;
import stanhebben.zenscript.compiler.EnvironmentMethodLambda;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.compiler.EnvironmentClass;
import org.objectweb.asm.ClassVisitor;
import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.compiler.ZenClassWriter;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import java.lang.reflect.Method;
import stanhebben.zenscript.util.ZenTypeUtil;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.statements.Statement;
import stanhebben.zenscript.definitions.ParsedFunctionArgument;
import java.util.List;

public class ExpressionJavaLambdaSimpleGeneric extends Expression
{
    private final Class interfaceClass;
    public Class genericClass;
    private final List<ParsedFunctionArgument> arguments;
    private final List<Statement> statements;
    private final String descriptor;
    private final ZenType type;
    
    public ExpressionJavaLambdaSimpleGeneric(final ZenPosition position, final Class<?> interfaceClass, final List<ParsedFunctionArgument> arguments, final List<Statement> statements, final ZenType type) {
        super(position);
        this.interfaceClass = interfaceClass;
        this.arguments = arguments;
        this.statements = statements;
        this.type = type;
        final ZenType genericType = arguments.get(0).getType();
        this.genericClass = (genericType.equals(ZenType.ANY) ? Object.class : genericType.toJavaClass());
        final Method method = ZenTypeUtil.findFunctionalInterfaceMethod(interfaceClass);
        if (method == null) {
            throw new IllegalArgumentException("Internal error: Cannot create function for " + interfaceClass + " because it is not a functional interface!");
        }
        final StringBuilder sb = new StringBuilder();
        sb.append("(");
        for (int i = 0; i < arguments.size(); ++i) {
            final ZenType t = arguments.get(i).getType();
            if (t.equals(ZenType.ANY)) {
                sb.append(ZenTypeUtil.signature(method.getParameterTypes()[i]));
            }
            else {
                sb.append(t.getSignature());
            }
        }
        sb.append(")").append(ZenTypeUtil.signature(interfaceClass.getDeclaredMethods()[0].getReturnType()));
        this.descriptor = sb.toString();
    }
    
    @Override
    public ZenType getType() {
        return this.type;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        if (!result) {
            return;
        }
        final Method method = ZenTypeUtil.findFunctionalInterfaceMethod(this.interfaceClass);
        if (method == null) {
            environment.error("Internal error: Cannot create function for " + this.interfaceClass + " because it is not a functional interface!");
            return;
        }
        final String clsName = environment.makeClassNameWithMiddleName(this.getPosition().getFile().getClassName());
        final ClassWriter cw = new ZenClassWriter(2);
        cw.visitSource(this.getPosition().getFileName(), (String)null);
        cw.visit(50, 1, clsName, this.createMethodSignature(), "java/lang/Object", new String[] { ZenTypeUtil.internal(this.interfaceClass) });
        final MethodOutput output = new MethodOutput((ClassVisitor)cw, 1, method.getName(), this.descriptor, null, null);
        output.position(this.getPosition());
        final IEnvironmentClass environmentClass = new EnvironmentClass((ClassVisitor)cw, environment);
        final EnvironmentMethodLambda environmentMethod = new EnvironmentMethodLambda(output, environmentClass, clsName);
        int i = 0;
        int j = 0;
        while (i < this.arguments.size()) {
            ZenType typeToPut = this.arguments.get(i).getType();
            if (typeToPut.equals(ZenType.ANY)) {
                typeToPut = environment.getType(method.getGenericParameterTypes()[i]);
            }
            if (typeToPut == null) {
                typeToPut = environment.getType(method.getParameterTypes()[i]);
            }
            environmentMethod.putValue(this.arguments.get(i).getName(), new SymbolArgument(i + 1 + j, typeToPut), this.getPosition());
            if (typeToPut.isLarge()) {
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
        if (!Objects.equals(this.genericClass, Object.class)) {
            final MethodOutput bridge = new MethodOutput((ClassVisitor)cw, 4161, method.getName(), ZenTypeUtil.descriptor(method), null, null);
            bridge.loadObject(0);
            bridge.loadObject(1);
            bridge.checkCast(ZenTypeUtil.internal(this.genericClass));
            if (this.arguments.size() > 1) {
                int k = 1;
                while (k < this.arguments.size()) {
                    bridge.load(org.objectweb.asm.Type.getType((Class)method.getParameterTypes()[k]), ++k);
                }
            }
            bridge.invokeVirtual(clsName, method.getName(), this.descriptor);
            bridge.returnType(org.objectweb.asm.Type.getReturnType(method));
            bridge.end();
        }
        environmentMethod.createConstructor(cw);
        environment.putClass(clsName, cw.toByteArray());
        environment.getOutput().newObject(clsName);
        environment.getOutput().dup();
        final String[] arguments = environmentMethod.getCapturedVariables().stream().map((Function<? super Object, ?>)SymbolCaptured::getEvaluated).peek(expression -> expression.compile(true, environment)).map((Function<? super Object, ?>)IPartialExpression::getType).map((Function<? super Object, ?>)ZenType::toASMType).map((Function<? super Object, ?>)org.objectweb.asm.Type::getDescriptor).toArray(String[]::new);
        environment.getOutput().construct(clsName, arguments);
    }
    
    private String createMethodSignature() {
        final StringBuilder sb = new StringBuilder();
        sb.append("Ljava/lang/Object;");
        sb.append(ZenTypeUtil.signature(this.interfaceClass));
        sb.deleteCharAt(sb.length() - 1);
        sb.append("<").append(ZenTypeUtil.signature(this.genericClass)).append(">").append(";");
        return sb.toString();
    }
}
