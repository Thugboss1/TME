// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.definitions;

import stanhebben.zenscript.parser.Token;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.ZenTokener;
import stanhebben.zenscript.parser.expression.ParsedExpression;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.ZenPosition;

public class ParsedGlobalValue
{
    private final ZenPosition position;
    private final String name;
    private final ZenType type;
    private final ParsedExpression value;
    private final String owner;
    private final boolean global;
    
    ParsedGlobalValue(final ZenPosition position, final String name, final ZenType type, final ParsedExpression value, final String owner, final boolean global) {
        this.position = position;
        this.name = name;
        this.type = type;
        this.value = value;
        this.owner = owner;
        this.global = global;
    }
    
    public String getName() {
        return this.name;
    }
    
    public ZenPosition getPosition() {
        return this.position;
    }
    
    public ZenType getType() {
        return this.type;
    }
    
    public ParsedExpression getValue() {
        return this.value;
    }
    
    public String getOwner() {
        return this.owner;
    }
    
    public static ParsedGlobalValue parse(final ZenTokener parser, final IEnvironmentGlobal environment, final String owner, final boolean global) {
        final Token startingPoint = parser.next();
        final String name = parser.required(1, "Global value requires a name!").getValue();
        ZenType type = ZenType.ANY;
        final Token nee = parser.optional(120);
        if (nee != null) {
            type = ZenType.read(parser, environment);
        }
        parser.required(39, "Global values have to be initialized!");
        final ParsedExpression value = ParsedExpression.read(parser, environment);
        parser.required(33, "; expected");
        return new ParsedGlobalValue(startingPoint.getPosition(), name, type, value, owner, global);
    }
    
    public boolean isGlobal() {
        return this.global;
    }
}
