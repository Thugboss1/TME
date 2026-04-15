// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.integration.buildcraft;

import buildcraft.api.statements.IStatementParameter;
import buildcraft.api.statements.IStatement;

public abstract class StatementBase implements IStatement
{
    public int maxParameters() {
        return 0;
    }
    
    public int minParameters() {
        return 0;
    }
    
    public IStatementParameter createParameter(final int index) {
        return null;
    }
    
    public IStatement rotateLeft() {
        return (IStatement)this;
    }
    
    public IStatement[] getPossible() {
        return new IStatement[] { (IStatement)this };
    }
}
