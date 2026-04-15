// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression.partial;

import stanhebben.zenscript.symbols.SymbolJavaStaticMethod;
import stanhebben.zenscript.symbols.IZenSymbol;
import java.util.Arrays;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.expression.ExpressionCallStatic;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.type.natives.IJavaMethod;
import stanhebben.zenscript.util.ZenPosition;

public class PartialStaticMethod implements IPartialExpression
{
    private final ZenPosition position;
    private final IJavaMethod method;
    
    public PartialStaticMethod(final ZenPosition position, final IJavaMethod method) {
        this.position = position;
        this.method = method;
    }
    
    @Override
    public Expression eval(final IEnvironmentGlobal environment) {
        environment.error(this.position, "not a valid expression");
        return new ExpressionInvalid(this.position);
    }
    
    @Override
    public Expression assign(final ZenPosition position, final IEnvironmentGlobal environment, final Expression other) {
        environment.error(position, "cannot alter this final");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        environment.error(position, "methods have no members");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentMethod environment, final Expression... values) {
        if (this.method.accepts(environment, values)) {
            return new ExpressionCallStatic(position, environment, this.method, values);
        }
        environment.error(position, "parameter count mismatch: got " + values.length + " arguments");
        return new ExpressionInvalid(position, this.method.getReturnType());
    }
    
    @Override
    public ZenType[] predictCallTypes(final int numArguments) {
        return Arrays.copyOf(this.method.getParameterTypes(), numArguments);
    }
    
    @Override
    public IZenSymbol toSymbol() {
        return new SymbolJavaStaticMethod(this.method);
    }
    
    @Override
    public ZenType getType() {
        return this.method.getReturnType();
    }
    
    @Override
    public ZenType toType(final IEnvironmentGlobal environment) {
        return ZenType.ANY;
    }
}
