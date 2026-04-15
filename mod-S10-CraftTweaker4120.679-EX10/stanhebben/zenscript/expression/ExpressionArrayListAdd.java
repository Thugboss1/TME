// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.util.MethodOutput;
import java.util.List;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenTypeArrayList;

public class ExpressionArrayListAdd extends Expression
{
    private final Expression array;
    private final Expression value;
    private final ZenTypeArrayList type;
    
    public ExpressionArrayListAdd(final ZenPosition position, final IEnvironmentGlobal environment, final Expression array, final Expression val) {
        super(position);
        this.array = array;
        this.value = val;
        this.type = (ZenTypeArrayList)array.getType();
    }
    
    @Override
    public ZenType getType() {
        return this.type;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        final MethodOutput output = environment.getOutput();
        this.array.compile(true, environment);
        output.dup();
        this.value.compile(true, environment);
        output.invokeInterface(List.class, "add", Boolean.TYPE, Object.class);
        output.pop();
    }
}
