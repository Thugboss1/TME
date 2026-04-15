// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.util.MethodOutput;
import org.objectweb.asm.Label;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.ZenPosition;

public class ExpressionAndAnd extends Expression
{
    private final Expression a;
    private final Expression b;
    
    public ExpressionAndAnd(final ZenPosition position, final Expression a, final Expression b) {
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
        final Label onFalse = new Label();
        final Label end = new Label();
        this.a.compile(true, environment);
        output.ifEQ(onFalse);
        this.b.compile(true, environment);
        output.ifEQ(onFalse);
        output.iConst1();
        output.goTo(end);
        output.label(onFalse);
        output.iConst0();
        output.label(end);
        if (!result) {
            output.pop();
        }
    }
    
    @Override
    public void compileIf(final Label onElse, final IEnvironmentMethod environment) {
        this.a.compile(true, environment);
        environment.getOutput().ifEQ(onElse);
        this.b.compile(true, environment);
        environment.getOutput().ifEQ(onElse);
    }
}
