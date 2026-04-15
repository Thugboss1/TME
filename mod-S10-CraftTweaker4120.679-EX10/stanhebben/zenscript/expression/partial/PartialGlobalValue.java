// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression.partial;

import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.expression.ExpressionGlobalSet;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.expression.ExpressionGlobalGet;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.symbols.SymbolGlobalValue;

public class PartialGlobalValue implements IPartialExpression
{
    private final SymbolGlobalValue value;
    
    public PartialGlobalValue(final SymbolGlobalValue symbolGlobalValue) {
        this.value = symbolGlobalValue;
    }
    
    @Override
    public Expression eval(final IEnvironmentGlobal environment) {
        return new ExpressionGlobalGet(this.value);
    }
    
    @Override
    public Expression assign(final ZenPosition position, final IEnvironmentGlobal environment, final Expression other) {
        return new ExpressionGlobalSet(this.value, other);
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        return this.value.getType().getMember(position, environment, this, name);
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentMethod environment, final Expression... values) {
        return this.value.getType().call(position, environment, this.eval(environment), values);
    }
    
    @Override
    public ZenType[] predictCallTypes(final int numArguments) {
        return this.value.getType().predictCallTypes(numArguments);
    }
    
    @Override
    public IZenSymbol toSymbol() {
        return this.value;
    }
    
    @Override
    public ZenType getType() {
        return this.value.getType();
    }
    
    @Override
    public ZenType toType(final IEnvironmentGlobal environment) {
        return this.value.getType();
    }
    
    public String getName() {
        return this.value.getName();
    }
}
