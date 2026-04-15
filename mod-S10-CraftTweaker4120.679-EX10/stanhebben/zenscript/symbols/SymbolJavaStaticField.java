// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.symbols;

import stanhebben.zenscript.expression.partial.ExpressionJavaStaticField;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.compiler.ITypeRegistry;
import java.lang.reflect.Field;

public class SymbolJavaStaticField implements IZenSymbol
{
    private final Class cls;
    private final Field field;
    private final ITypeRegistry types;
    
    public SymbolJavaStaticField(final Class cls, final Field field, final ITypeRegistry types) {
        this.cls = cls;
        this.field = field;
        this.types = types;
    }
    
    @Override
    public IPartialExpression instance(final ZenPosition position) {
        return new ExpressionJavaStaticField(position, this.cls, this.field, this.types);
    }
    
    @Override
    public String toString() {
        return "SymbolJavaStaticField: " + this.field.toString();
    }
}
