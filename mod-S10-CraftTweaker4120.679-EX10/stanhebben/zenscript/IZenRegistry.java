// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript;

import stanhebben.zenscript.symbols.SymbolPackage;
import stanhebben.zenscript.compiler.TypeRegistry;
import stanhebben.zenscript.util.Pair;
import java.util.Set;
import java.util.Map;
import stanhebben.zenscript.parser.Token;
import java.util.List;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.impl.IBracketHandler;
import stanhebben.zenscript.symbols.IZenSymbol;

public interface IZenRegistry
{
    void registerGlobal(final String p0, final IZenSymbol p1);
    
    void registerExpansion(final Class<?> p0);
    
    void registerBracketHandler(final IBracketHandler p0);
    
    void removeBracketHandler(final IBracketHandler p0);
    
    void registerNativeClass(final Class<?> p0);
    
    IZenSymbol getStaticFunction(final Class p0, final String p1, final Class... p2);
    
    IZenSymbol getStaticField(final Class p0, final String p1);
    
    IZenSymbol resolveBracket(final IEnvironmentGlobal p0, final List<Token> p1);
    
    IEnvironmentGlobal makeGlobalEnvironment(final Map<String, byte[]> p0);
    
    IZenCompileEnvironment getCompileEnvironment();
    
    Map<String, IZenSymbol> getGlobals();
    
    Set<Pair<Integer, IBracketHandler>> getBracketHandlers();
    
    TypeRegistry getTypes();
    
    SymbolPackage getRoot();
    
    Map<String, TypeExpansion> getExpansions();
    
    void setCompileEnvironment(final IZenCompileEnvironment p0);
    
    void setGlobals(final Map<String, IZenSymbol> p0);
    
    void setBracketHandlers(final Set<Pair<Integer, IBracketHandler>> p0);
    
    void setTypes(final TypeRegistry p0);
    
    void setRoot(final SymbolPackage p0);
    
    void setExpansions(final Map<String, TypeExpansion> p0);
    
    IZenErrorLogger getErrorLogger();
    
    void setErrorLogger(final IZenErrorLogger p0);
    
    IZenLogger getLogger();
    
    void setLogger(final IZenLogger p0);
}
