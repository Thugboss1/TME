// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression.partial;

import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.expression.ExpressionNothing;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.type.ZenTypeZenClass;

public class PartialZSClass implements IPartialExpression
{
    private final ZenTypeZenClass type;
    
    public PartialZSClass(final ZenTypeZenClass type) {
        this.type = type;
    }
    
    @Override
    public Expression eval(final IEnvironmentGlobal environment) {
        return new ExpressionNothing(this.type.zenClass.position);
    }
    
    @Override
    public Expression assign(final ZenPosition position, final IEnvironmentGlobal environment, final Expression other) {
        throw new UnsupportedOperationException("Cannot assign to a class");
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        return this.type.getMember(position, environment, this, name);
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentMethod environment, final Expression... values) {
        return this.type.call(position, environment, this.eval(environment), values);
    }
    
    @Override
    public ZenType[] predictCallTypes(final int numArguments) {
        return this.type.predictCallTypes(numArguments);
    }
    
    @Override
    public IZenSymbol toSymbol() {
        return position -> this;
    }
    
    @Override
    public ZenType getType() {
        return this.type;
    }
    
    @Override
    public ZenType toType(final IEnvironmentGlobal environment) {
        return this.type;
    }
}
