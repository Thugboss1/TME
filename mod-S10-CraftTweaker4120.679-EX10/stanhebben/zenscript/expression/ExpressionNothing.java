// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;

public class ExpressionNothing extends Expression
{
    public ExpressionNothing(final ZenPosition position) {
        super(position);
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
    }
    
    @Override
    public ZenType getType() {
        return ZenType.NULL;
    }
}
