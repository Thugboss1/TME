// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.symbols;

import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.expression.partial.PartialScriptReference;

public class SymbolScriptReference implements IZenSymbol
{
    private final PartialScriptReference instance;
    
    private SymbolScriptReference() {
        this.instance = new PartialScriptReference();
    }
    
    public SymbolScriptReference(final PartialScriptReference instance) {
        this.instance = instance;
    }
    
    @Override
    public PartialScriptReference instance(final ZenPosition position) {
        return this.instance;
    }
    
    public static PartialScriptReference getOrCreateReference(final IEnvironmentGlobal environmentGlobal) {
        IPartialExpression reference = environmentGlobal.getValue("scripts", null);
        if (reference == null) {
            environmentGlobal.putValue("scripts", new SymbolScriptReference(), null);
            reference = environmentGlobal.getValue("scripts", null);
        }
        return (PartialScriptReference)reference;
    }
}
