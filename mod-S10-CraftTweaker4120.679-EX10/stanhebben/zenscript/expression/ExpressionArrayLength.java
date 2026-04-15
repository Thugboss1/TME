// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenTypeInt;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.ZenPosition;

public class ExpressionArrayLength extends Expression
{
    private final Expression value;
    
    public ExpressionArrayLength(final ZenPosition position, final Expression value) {
        super(position);
        this.value = value;
    }
    
    @Override
    public ZenType getType() {
        return ZenTypeInt.INSTANCE;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        if (result) {
            this.value.compile(true, environment);
            environment.getOutput().arrayLength();
        }
    }
}
