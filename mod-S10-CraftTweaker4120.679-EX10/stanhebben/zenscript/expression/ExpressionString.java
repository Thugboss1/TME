// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenTypeString;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.ZenPosition;

public class ExpressionString extends Expression
{
    private final String value;
    
    public ExpressionString(final ZenPosition position, final String value) {
        super(position);
        this.value = value;
    }
    
    @Override
    public ZenType getType() {
        return ZenTypeString.INSTANCE;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        if (result) {
            environment.getOutput().constant(this.value);
        }
    }
}
