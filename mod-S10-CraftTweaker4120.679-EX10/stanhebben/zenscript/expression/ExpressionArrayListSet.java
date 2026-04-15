// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import java.util.List;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenTypeVoid;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenType;

public class ExpressionArrayListSet extends Expression
{
    private final Expression array;
    private final Expression index;
    private final Expression value;
    private final ZenType type;
    private final ZenPosition position;
    
    public ExpressionArrayListSet(final ZenPosition position, final Expression array, final Expression index, final Expression value) {
        super(position);
        this.array = array;
        this.index = index;
        this.value = value;
        this.type = ZenTypeVoid.INSTANCE;
        this.position = position;
    }
    
    @Override
    public ZenType getType() {
        return this.type;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        this.array.compile(result, environment);
        this.index.compile(result, environment);
        this.value.compile(result, environment);
        if (result) {
            environment.getOutput().invokeInterface(List.class, "set", Object.class, Integer.TYPE, Object.class);
        }
    }
}
