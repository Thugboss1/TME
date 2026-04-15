// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.parser.expression;

import java.lang.reflect.Method;
import stanhebben.zenscript.expression.ExpressionFunction;
import stanhebben.zenscript.type.ZenTypeFunctionCallable;
import stanhebben.zenscript.expression.ExpressionJavaLambda;
import stanhebben.zenscript.expression.ExpressionJavaLambdaSimpleGeneric;
import java.lang.reflect.Type;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.type.ZenTypeAny;
import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.util.ZenTypeUtil;
import stanhebben.zenscript.type.ZenTypeNative;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.statements.Statement;
import stanhebben.zenscript.definitions.ParsedFunctionArgument;
import java.util.List;
import stanhebben.zenscript.type.ZenType;

public class ParsedExpressionFunction extends ParsedExpression
{
    private final ZenType returnType;
    private final List<ParsedFunctionArgument> arguments;
    private final List<Statement> statements;
    
    public ParsedExpressionFunction(final ZenPosition position, final ZenType returnType, final List<ParsedFunctionArgument> arguments, final List<Statement> statements) {
        super(position);
        this.returnType = returnType;
        this.arguments = arguments;
        this.statements = statements;
    }
    
    @Override
    public IPartialExpression compile(final IEnvironmentMethod environment, final ZenType predictedType) {
        if (predictedType instanceof ZenTypeNative) {
            System.out.println("Known predicted function type: " + predictedType);
            final ZenTypeNative nativeType = (ZenTypeNative)predictedType;
            final Class<?> nativeClass = nativeType.getNativeClass();
            final Method method = ZenTypeUtil.findFunctionalInterfaceMethod(nativeClass);
            if (method == null) {
                environment.error(this.getPosition(), predictedType.toString() + " is not a functional interface");
                return new ExpressionInvalid(this.getPosition());
            }
            if (this.returnType != ZenTypeAny.INSTANCE && !this.returnType.canCastImplicit(environment.getType(method.getGenericReturnType()), environment)) {
                environment.error(this.getPosition(), "return type not compatible");
                return new ExpressionInvalid(this.getPosition());
            }
            if (this.arguments.size() != method.getParameterTypes().length) {
                environment.error(this.getPosition(), String.format("Expected %s arguments, received %s arguments", method.getParameterTypes().length, this.arguments.size()));
                return new ExpressionInvalid(this.getPosition());
            }
            for (int i = 0; i < this.arguments.size(); ++i) {
                final ZenType argumentType = environment.getType(method.getParameterTypes()[i]);
                if (this.arguments.get(i).getType() != ZenTypeAny.INSTANCE && !this.arguments.get(i).getType().canCastImplicit(argumentType, environment)) {
                    environment.error(this.getPosition(), "argument " + i + " doesn't match");
                    return new ExpressionInvalid(this.getPosition());
                }
            }
            return this.isGeneric(method) ? new ExpressionJavaLambdaSimpleGeneric(this.getPosition(), nativeClass, this.arguments, this.statements, environment.getType(nativeClass)) : new ExpressionJavaLambda(this.getPosition(), nativeClass, this.arguments, this.statements, environment.getType(nativeClass));
        }
        else {
            if (predictedType instanceof ZenTypeFunctionCallable) {
                return new ExpressionFunction(this.getPosition(), this.arguments, this.returnType, this.statements, ((ZenTypeFunctionCallable)predictedType).getClassName());
            }
            System.out.println("No known predicted type");
            return new ExpressionFunction(this.getPosition(), this.arguments, this.returnType, this.statements, environment.makeClassNameWithMiddleName(this.getPosition().getFile().getClassName()));
        }
    }
    
    private boolean isGeneric(final Method method) {
        for (final Type type : method.getGenericParameterTypes()) {
            if (type.getTypeName().equals("T")) {
                return true;
            }
        }
        return false;
    }
}
