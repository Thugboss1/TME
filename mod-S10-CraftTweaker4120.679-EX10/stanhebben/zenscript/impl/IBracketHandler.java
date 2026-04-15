// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.impl;

import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.parser.Token;
import java.util.List;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;

public interface IBracketHandler
{
    IZenSymbol resolve(final IEnvironmentGlobal p0, final List<Token> p1);
    
    default String getRegexMatchingString() {
        return ".*";
    }
    
    default Class<?> getReturnedClass() {
        return null;
    }
}
