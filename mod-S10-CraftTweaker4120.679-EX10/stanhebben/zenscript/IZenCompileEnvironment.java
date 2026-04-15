// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript;

import stanhebben.zenscript.compiler.TypeRegistry;
import stanhebben.zenscript.parser.Token;
import java.util.List;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.symbols.IZenSymbol;

public interface IZenCompileEnvironment
{
    IZenErrorLogger getErrorLogger();
    
    IZenSymbol getGlobal(final String p0);
    
    IZenSymbol getBracketed(final IEnvironmentGlobal p0, final List<Token> p1);
    
    TypeRegistry getTypeRegistry();
    
    TypeExpansion getExpansion(final String p0);
    
    void setRegistry(final IZenRegistry p0);
}
