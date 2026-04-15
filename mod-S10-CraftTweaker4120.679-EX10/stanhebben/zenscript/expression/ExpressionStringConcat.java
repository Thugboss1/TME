// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import java.util.Iterator;
import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenTypeString;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.ZenPosition;
import java.util.List;

public class ExpressionStringConcat extends Expression
{
    private final List<Expression> values;
    
    public ExpressionStringConcat(final ZenPosition position, final List<Expression> values) {
        super(position);
        this.values = values;
    }
    
    public void add(final Expression value) {
        this.values.add(value);
    }
    
    @Override
    public ZenType getType() {
        return ZenTypeString.INSTANCE;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        if (result) {
            final MethodOutput output = environment.getOutput();
            output.newObject(StringBuilder.class);
            output.dup();
            output.construct(StringBuilder.class, new Class[0]);
            for (final Expression value : this.values) {
                value.compile(true, environment);
                output.invoke(StringBuilder.class, "append", StringBuilder.class, String.class);
            }
            output.invoke(StringBuilder.class, "toString", String.class, new Class[0]);
        }
        else {
            for (final Expression value2 : this.values) {
                value2.compile(false, environment);
            }
        }
    }
}
