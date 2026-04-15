// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.parser.expression;

import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;

public class ParsedExpressionMember extends ParsedExpression
{
    private final ParsedExpression value;
    private final String member;
    
    public ParsedExpressionMember(final ZenPosition position, final ParsedExpression value, final String member) {
        super(position);
        this.value = value;
        this.member = member;
    }
    
    @Override
    public IPartialExpression compile(final IEnvironmentMethod environment, final ZenType predictedType) {
        return this.value.compile(environment, null).getMember(this.getPosition(), environment, this.member);
    }
}
