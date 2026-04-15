// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.statements;

import java.util.Collection;
import java.util.ArrayList;
import java.util.Iterator;
import stanhebben.zenscript.compiler.EnvironmentScope;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;
import java.util.List;

public class StatementBlock extends Statement
{
    private final List<Statement> statements;
    
    public StatementBlock(final ZenPosition position, final List<Statement> statements) {
        super(position);
        this.statements = statements;
    }
    
    @Override
    public void compile(final IEnvironmentMethod environment) {
        environment.getOutput().position(this.getPosition());
        final IEnvironmentMethod local = new EnvironmentScope(environment);
        for (final Statement statement : this.statements) {
            statement.compile(local);
            if (statement.isReturn()) {
                return;
            }
        }
    }
    
    @Override
    public void compile(final IEnvironmentMethod environment, final boolean forced) {
        environment.getOutput().position(this.getPosition());
        final IEnvironmentMethod local = new EnvironmentScope(environment);
        for (final Statement statement : this.statements) {
            statement.compile(local, forced);
            if (statement.isReturn()) {
                return;
            }
        }
    }
    
    @Override
    public List<Statement> getSubStatements() {
        final List<Statement> out = new ArrayList<Statement>();
        out.add(this);
        for (final Statement statement : this.statements) {
            out.addAll(statement.getSubStatements());
        }
        return out;
    }
}
