// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.MethodOutput;
import java.util.Collection;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.util.ZenTypeUtil;
import java.util.ArrayList;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenTypeArrayList;

public class ExpressionArrayList extends Expression
{
    private final Expression[] contents;
    private final ZenTypeArrayList type;
    
    public ExpressionArrayList(final ZenPosition position, final ZenTypeArrayList type, final Expression[] contents) {
        super(position);
        this.contents = contents;
        this.type = type;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        if (!result) {
            return;
        }
        final MethodOutput methodOutput = environment.getOutput();
        methodOutput.newObject(ArrayList.class);
        methodOutput.dup();
        methodOutput.invokeSpecial("java/util/ArrayList", "<init>", "()V");
        for (final Expression content : this.contents) {
            methodOutput.dup();
            content.cast(this.getPosition(), environment, ZenTypeUtil.checkPrimitive(content.getType())).compile(true, environment);
            methodOutput.invokeInterface(Collection.class, "add", Boolean.TYPE, Object.class);
            methodOutput.pop();
        }
    }
    
    @Override
    public ZenType getType() {
        return this.type;
    }
}
