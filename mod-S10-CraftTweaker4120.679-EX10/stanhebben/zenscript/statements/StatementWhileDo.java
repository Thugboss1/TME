// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.statements;

import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import stanhebben.zenscript.util.MethodOutput;
import org.objectweb.asm.Label;
import stanhebben.zenscript.type.iterator.IteratorWhileDo;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.parser.expression.ParsedExpression;

public class StatementWhileDo extends Statement
{
    private final Statement body;
    private final ParsedExpression condition;
    
    public StatementWhileDo(final ZenPosition position, final Statement body, final ParsedExpression condition) {
        super(position);
        this.body = body;
        this.condition = condition;
    }
    
    @Override
    public void compile(final IEnvironmentMethod environment) {
        final MethodOutput output = environment.getOutput();
        output.position(this.getPosition());
        final IteratorWhileDo iterator = new IteratorWhileDo(this.condition, environment);
        final int[] locals = new int[0];
        iterator.compileStart(locals);
        final Label repeat = new Label();
        final Label exit = new Label();
        output.label(repeat);
        iterator.compilePreIterate(locals, exit);
        for (final Statement statement : this.body.getSubStatements()) {
            if (statement instanceof StatementBreak) {
                ((StatementBreak)statement).setExit(exit);
            }
        }
        this.body.compile(environment);
        iterator.compilePostIterate(locals, exit, repeat);
        output.label(exit);
        iterator.compileEnd();
    }
    
    @Override
    public List<Statement> getSubStatements() {
        final List<Statement> out = new ArrayList<Statement>();
        out.add(this);
        out.addAll(this.body.getSubStatements());
        return out;
    }
}
