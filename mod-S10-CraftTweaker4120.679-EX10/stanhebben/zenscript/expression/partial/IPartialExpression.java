// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression.partial;

import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;

public interface IPartialExpression
{
    Expression eval(final IEnvironmentGlobal p0);
    
    Expression assign(final ZenPosition p0, final IEnvironmentGlobal p1, final Expression p2);
    
    IPartialExpression getMember(final ZenPosition p0, final IEnvironmentGlobal p1, final String p2);
    
    Expression call(final ZenPosition p0, final IEnvironmentMethod p1, final Expression... p2);
    
    ZenType[] predictCallTypes(final int p0);
    
    IZenSymbol toSymbol();
    
    ZenType getType();
    
    ZenType toType(final IEnvironmentGlobal p0);
}
