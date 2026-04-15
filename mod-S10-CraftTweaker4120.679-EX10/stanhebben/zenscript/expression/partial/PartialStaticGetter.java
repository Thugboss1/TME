// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression.partial;

import stanhebben.zenscript.symbols.SymbolJavaStaticGetter;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.expression.ExpressionCallStatic;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.type.natives.IJavaMethod;
import stanhebben.zenscript.util.ZenPosition;

public class PartialStaticGetter implements IPartialExpression
{
    private final ZenPosition position;
    private final IJavaMethod method;
    
    public PartialStaticGetter(final ZenPosition position, final IJavaMethod method) {
        this.position = position;
        this.method = method;
    }
    
    @Override
    public Expression eval(final IEnvironmentGlobal environment) {
        return new ExpressionCallStatic(this.position, environment, this.method, new Expression[0]);
    }
    
    @Override
    public Expression assign(final ZenPosition position, final IEnvironmentGlobal environment, final Expression other) {
        environment.error(position, "cannot alter this final");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        return this.method.getReturnType().getMember(position, environment, this, name);
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentMethod environment, final Expression... values) {
        environment.error(position, "value cannot be called");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public ZenType[] predictCallTypes(final int numArguments) {
        return new ZenType[numArguments];
    }
    
    @Override
    public IZenSymbol toSymbol() {
        return new SymbolJavaStaticGetter(this.method);
    }
    
    @Override
    public ZenType getType() {
        return this.method.getReturnType();
    }
    
    @Override
    public ZenType toType(final IEnvironmentGlobal environment) {
        environment.error(this.position, "not a valid type");
        return ZenType.ANY;
    }
}
