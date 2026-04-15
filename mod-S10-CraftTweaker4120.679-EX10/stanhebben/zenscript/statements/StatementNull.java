// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.statements;

import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;

public class StatementNull extends Statement
{
    public StatementNull(final ZenPosition position) {
        super(position);
    }
    
    @Override
    public void compile(final IEnvironmentMethod environment) {
    }
}
