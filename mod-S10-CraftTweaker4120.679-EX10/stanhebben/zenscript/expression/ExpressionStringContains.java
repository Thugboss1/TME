// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.ZenPosition;

public class ExpressionStringContains extends Expression
{
    private final Expression haystack;
    private final Expression needle;
    
    public ExpressionStringContains(final ZenPosition position, final Expression haystack, final Expression needle) {
        super(position);
        this.haystack = haystack;
        this.needle = needle;
    }
    
    @Override
    public ZenType getType() {
        return ZenType.BOOL;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        this.haystack.compile(result, environment);
        this.needle.compile(result, environment);
        if (result) {
            environment.getOutput().invokeVirtual(String.class, "contains", Boolean.TYPE, CharSequence.class);
        }
    }
}
