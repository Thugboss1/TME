// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.statements;

import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;
import org.objectweb.asm.Label;

public class StatementContinue extends Statement
{
    private Label exit;
    
    public StatementContinue(final ZenPosition position) {
        super(position);
    }
    
    public void setExit(final Label exit) {
        this.exit = exit;
    }
    
    @Override
    public void compile(final IEnvironmentMethod environment) {
        environment.getOutput().position(this.getPosition());
        if (this.exit != null) {
            environment.getOutput().goTo(this.exit);
        }
        else {
            environment.error(this.getPosition(), "Skipping continue statement as it has no proper label. Only use them in loops!");
        }
    }
}
