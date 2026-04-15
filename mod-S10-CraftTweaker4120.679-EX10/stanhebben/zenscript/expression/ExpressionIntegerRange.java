// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.value.IntRange;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.ZenPosition;

public class ExpressionIntegerRange extends Expression
{
    private final Expression from;
    private final Expression to;
    
    public ExpressionIntegerRange(final ZenPosition position, final Expression from, final Expression to) {
        super(position);
        this.from = from;
        this.to = to;
    }
    
    @Override
    public ZenType getType() {
        return ZenType.INTRANGE;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        final MethodOutput output = environment.getOutput();
        output.newObject(IntRange.class);
        output.dup();
        this.from.compile(true, environment);
        this.to.compile(true, environment);
        output.construct(IntRange.class, Integer.TYPE, Integer.TYPE);
    }
}
