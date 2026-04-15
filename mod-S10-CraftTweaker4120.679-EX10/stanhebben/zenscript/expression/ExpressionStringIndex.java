// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.ZenPosition;

public class ExpressionStringIndex extends Expression
{
    private final Expression source;
    private final Expression index;
    
    public ExpressionStringIndex(final ZenPosition position, final Expression source, final Expression index) {
        super(position);
        this.source = source;
        this.index = index;
    }
    
    @Override
    public ZenType getType() {
        return ZenType.STRING;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        this.source.compile(result, environment);
        this.index.compile(result, environment);
        if (result) {
            environment.getOutput().dup();
            environment.getOutput().iConst1();
            environment.getOutput().iAdd();
            environment.getOutput().invokeVirtual(String.class, "substring", String.class, Integer.TYPE, Integer.TYPE);
        }
    }
}
