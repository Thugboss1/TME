// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.util.ArrayUtil;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenTypeArrayBasic;

public class ExpressionArrayAdd extends Expression
{
    private final Expression array;
    private final Expression value;
    private final ZenTypeArrayBasic type;
    
    public ExpressionArrayAdd(final ZenPosition position, final IEnvironmentGlobal environment, final Expression array, final Expression val) {
        super(position);
        this.array = array;
        this.value = val;
        this.type = (ZenTypeArrayBasic)array.getType();
    }
    
    @Override
    public ZenType getType() {
        return this.type;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        final MethodOutput output = environment.getOutput();
        this.array.compile(true, environment);
        this.value.cast(this.getPosition(), environment, this.type.getBaseType()).compile(true, environment);
        if (this.type.getBaseType().toJavaClass().isPrimitive()) {
            final Class<?> arrayType = this.getType().toJavaClass();
            output.invokeStatic(ArrayUtil.class, "add", arrayType, arrayType, this.type.getBaseType().toJavaClass());
        }
        else {
            output.invokeStatic(ArrayUtil.class, "add", Object[].class, Object[].class, Object.class);
            output.checkCast(this.type.getSignature());
        }
    }
}
