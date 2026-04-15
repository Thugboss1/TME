// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenTypeArray;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenType;

public class ExpressionArrayGet extends Expression
{
    private final Expression array;
    private final Expression index;
    private final ZenType baseType;
    
    public ExpressionArrayGet(final ZenPosition position, final Expression array, final Expression index) {
        super(position);
        this.array = array;
        this.index = index;
        this.baseType = ((ZenTypeArray)array.getType()).getBaseType();
    }
    
    @Override
    public ZenType getType() {
        return this.baseType;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        this.array.compile(result, environment);
        this.index.compile(result, environment);
        if (result) {
            environment.getOutput().arrayLoad(this.baseType.toASMType());
        }
    }
    
    @Override
    public Expression assign(final ZenPosition position, final IEnvironmentGlobal environment, final Expression other) {
        return new ExpressionArraySet(position, this.array, this.index, other);
    }
}
