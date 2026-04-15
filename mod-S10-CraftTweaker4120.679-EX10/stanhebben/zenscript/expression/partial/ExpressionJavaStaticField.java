// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression.partial;

import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.compiler.ITypeRegistry;
import java.lang.reflect.Field;
import stanhebben.zenscript.expression.Expression;

public class ExpressionJavaStaticField extends Expression
{
    private final Class cls;
    private final Field field;
    private final ITypeRegistry types;
    
    public ExpressionJavaStaticField(final ZenPosition position, final Class cls, final Field field, final ITypeRegistry types) {
        super(position);
        this.cls = cls;
        this.field = field;
        this.types = types;
    }
    
    @Override
    public ZenType getType() {
        return this.types.getType(this.field.getGenericType());
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        if (result) {
            environment.getOutput().getStaticField(this.cls, this.field);
        }
    }
}
