// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.util.MethodOutput;
import org.objectweb.asm.Label;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.ZenPosition;

public class ExpressionOrOr extends Expression
{
    private final Expression a;
    private final Expression b;
    
    public ExpressionOrOr(final ZenPosition position, final Expression a, final Expression b) {
        super(position);
        this.a = a;
        this.b = b;
    }
    
    @Override
    public ZenType getType() {
        return this.a.getType();
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        final MethodOutput output = environment.getOutput();
        final Label onTrue = new Label();
        final Label end = new Label();
        this.a.compile(true, environment);
        output.ifNE(onTrue);
        this.b.compile(true, environment);
        output.ifNE(onTrue);
        output.iConst0();
        output.goTo(end);
        output.label(onTrue);
        output.iConst1();
        output.label(end);
        if (!result) {
            output.pop();
        }
    }
}
