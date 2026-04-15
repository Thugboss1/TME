// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.definitions;

import stanhebben.zenscript.parser.expression.ParsedExpression;
import stanhebben.zenscript.type.ZenType;

public class ParsedFunctionArgument
{
    private final String name;
    private final ZenType type;
    private final ParsedExpression defaultExpression;
    
    public ParsedFunctionArgument(final String name, final ZenType type, final ParsedExpression defaultExpression) {
        this.name = name;
        this.type = type;
        this.defaultExpression = defaultExpression;
    }
    
    @Deprecated
    public ParsedFunctionArgument(final String name, final ZenType type) {
        this(name, type, null);
    }
    
    public String getName() {
        return this.name;
    }
    
    public ZenType getType() {
        return this.type;
    }
    
    public ParsedExpression getDefaultExpression() {
        return this.defaultExpression;
    }
}
