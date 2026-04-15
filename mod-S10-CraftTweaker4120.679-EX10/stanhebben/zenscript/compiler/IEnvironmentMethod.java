// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.compiler;

import stanhebben.zenscript.symbols.SymbolLocal;
import stanhebben.zenscript.util.MethodOutput;

public interface IEnvironmentMethod extends IEnvironmentClass
{
    MethodOutput getOutput();
    
    int getLocal(final SymbolLocal p0);
}
