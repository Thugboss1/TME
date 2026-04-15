// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression.partial;

import stanhebben.zenscript.symbols.SymbolType;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.type.ZenTypeZenClass;
import stanhebben.zenscript.type.ZenTypeNative;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.ZenPosition;

public class PartialType implements IPartialExpression
{
    private final ZenPosition position;
    private final ZenType type;
    
    public PartialType(final ZenPosition position, final ZenType type) {
        this.position = position;
        this.type = type;
    }
    
    @Override
    public Expression eval(final IEnvironmentGlobal environment) {
        environment.error(this.position, "cannot use type as expression");
        return new ExpressionInvalid(this.position, this.type);
    }
    
    @Override
    public Expression assign(final ZenPosition position, final IEnvironmentGlobal environment, final Expression other) {
        environment.error(position, "cannot assign to a type");
        return new ExpressionInvalid(position, this.type);
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        return this.type.getStaticMember(position, environment, name);
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentMethod environment, final Expression... values) {
        if (this.type instanceof ZenTypeNative || this.type instanceof ZenTypeZenClass) {
            return this.type.call(position, environment, null, values);
        }
        environment.error(position, "cannot call a type");
        return new ExpressionInvalid(position, this.type);
    }
    
    @Override
    public IZenSymbol toSymbol() {
        return new SymbolType(this.type);
    }
    
    @Override
    public ZenType getType() {
        return null;
    }
    
    @Override
    public ZenType[] predictCallTypes(final int numArguments) {
        return new ZenType[numArguments];
    }
    
    @Override
    public ZenType toType(final IEnvironmentGlobal environment) {
        return this.type;
    }
}
