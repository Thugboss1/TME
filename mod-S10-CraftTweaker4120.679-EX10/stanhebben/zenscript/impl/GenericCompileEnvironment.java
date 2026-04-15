// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.impl;

import stanhebben.zenscript.TypeExpansion;
import stanhebben.zenscript.compiler.TypeRegistry;
import stanhebben.zenscript.parser.Token;
import java.util.List;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.IZenErrorLogger;
import stanhebben.zenscript.IZenRegistry;
import stanhebben.zenscript.IZenCompileEnvironment;

public class GenericCompileEnvironment implements IZenCompileEnvironment
{
    private IZenRegistry registry;
    
    @Override
    public IZenErrorLogger getErrorLogger() {
        return this.registry.getErrorLogger();
    }
    
    @Override
    public IZenSymbol getGlobal(final String name) {
        final IZenSymbol symbol = this.registry.getGlobals().get(name);
        if (symbol != null) {
            return symbol;
        }
        return this.registry.getRoot().get(name);
    }
    
    @Override
    public IZenSymbol getBracketed(final IEnvironmentGlobal environment, final List<Token> tokens) {
        return this.registry.resolveBracket(environment, tokens);
    }
    
    @Override
    public TypeRegistry getTypeRegistry() {
        return this.registry.getTypes();
    }
    
    @Override
    public TypeExpansion getExpansion(final String type) {
        return this.registry.getExpansions().get(type);
    }
    
    public IZenRegistry getRegistry() {
        return this.registry;
    }
    
    @Override
    public void setRegistry(final IZenRegistry registry) {
        this.registry = registry;
    }
}
