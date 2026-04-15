// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.zenscript;

import stanhebben.zenscript.IZenRegistry;
import stanhebben.zenscript.TypeExpansion;
import stanhebben.zenscript.compiler.TypeRegistry;
import stanhebben.zenscript.parser.Token;
import java.util.List;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.IZenErrorLogger;
import stanhebben.zenscript.IZenCompileEnvironment;

public class CrTCompileEnvironment implements IZenCompileEnvironment
{
    @Override
    public IZenErrorLogger getErrorLogger() {
        return GlobalRegistry.getErrors();
    }
    
    @Override
    public IZenSymbol getGlobal(final String name) {
        if (GlobalRegistry.getGlobals().containsKey(name)) {
            return GlobalRegistry.getGlobals().get(name);
        }
        return GlobalRegistry.getRoot().get(name);
    }
    
    @Override
    public IZenSymbol getBracketed(final IEnvironmentGlobal environment, final List<Token> tokens) {
        return GlobalRegistry.resolveBracket(environment, tokens);
    }
    
    @Override
    public TypeRegistry getTypeRegistry() {
        return GlobalRegistry.getTypes();
    }
    
    @Override
    public TypeExpansion getExpansion(final String type) {
        return GlobalRegistry.getExpansions().get(type);
    }
    
    @Override
    public void setRegistry(final IZenRegistry registry) {
        throw new UnsupportedOperationException("Registry is not local");
    }
}
