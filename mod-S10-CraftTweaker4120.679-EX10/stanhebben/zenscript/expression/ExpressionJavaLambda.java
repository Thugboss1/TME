// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import java.util.Iterator;
import stanhebben.zenscript.compiler.IEnvironmentClass;
import org.objectweb.asm.ClassWriter;
import java.lang.reflect.Method;
import org.objectweb.asm.Type;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import java.util.function.Function;
import stanhebben.zenscript.symbols.SymbolCaptured;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.symbols.SymbolArgument;
import stanhebben.zenscript.compiler.EnvironmentMethodLambda;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.compiler.EnvironmentClass;
import org.objectweb.asm.ClassVisitor;
import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.compiler.ZenClassWriter;
import stanhebben.zenscript.util.ZenTypeUtil;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.statements.Statement;
import stanhebben.zenscript.definitions.ParsedFunctionArgument;
import java.util.List;

public class ExpressionJavaLambda extends Expression
{
    private final Class<?> interfaceClass;
    private final List<ParsedFunctionArgument> arguments;
    private final List<Statement> statements;
    private final ZenType type;
    
    public ExpressionJavaLambda(final ZenPosition position, final Class<?> interfaceClass, final List<ParsedFunctionArgument> arguments, final List<Statement> statements, final ZenType type) {
        super(position);
        this.interfaceClass = interfaceClass;
        this.arguments = arguments;
        this.statements = statements;
        this.type = type;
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
        cw.visit(50, 1, clsName, (String)null, "java/lang/Object", new String[] { ZenTypeUtil.internal(this.interfaceClass) });
        final MethodOutput output = new MethodOutput((ClassVisitor)cw, 1, method.getName(), ZenTypeUtil.descriptor(method), null, null);
        output.position(this.getPosition());
        final IEnvironmentClass environmentClass = new EnvironmentClass((ClassVisitor)cw, environment);
        final EnvironmentMethodLambda environmentMethod = new EnvironmentMethodLambda(output, environmentClass, clsName);
        int i = 0;
        int j = 0;
        while (i < this.arguments.size()) {
            environmentMethod.putValue(this.arguments.get(i).getName(), new SymbolArgument(i + j + 1, environment.getType(method.getGenericParameterTypes()[i])), this.getPosition());
            if (environment.getType(method.getGenericParameterTypes()[i]).isLarge()) {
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
        environment.putClass(clsName, cw.toByteArray());
        environment.getOutput().newObject(clsName);
        environment.getOutput().dup();
        final String[] arguments = environmentMethod.getCapturedVariables().stream().map((Function<? super Object, ?>)SymbolCaptured::getEvaluated).peek(expression -> expression.compile(true, environment)).map((Function<? super Object, ?>)IPartialExpression::getType).map((Function<? super Object, ?>)ZenType::toASMType).map((Function<? super Object, ?>)Type::getDescriptor).toArray(String[]::new);
        environment.getOutput().construct(clsName, arguments);
    }
}
