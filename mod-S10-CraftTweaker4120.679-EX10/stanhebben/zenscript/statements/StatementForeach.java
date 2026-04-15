// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.statements;

import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.type.IZenIterator;
import stanhebben.zenscript.expression.Expression;
import org.objectweb.asm.Label;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.symbols.SymbolLocal;
import stanhebben.zenscript.compiler.EnvironmentScope;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.parser.expression.ParsedExpression;

public class StatementForeach extends Statement
{
    private final String[] varnames;
    private final ParsedExpression list;
    private final Statement body;
    
    public StatementForeach(final ZenPosition position, final String[] varnames, final ParsedExpression list, final Statement body) {
        super(position);
        this.varnames = varnames;
        this.list = list;
        this.body = body;
    }
    
    @Override
    public void compile(final IEnvironmentMethod environment) {
        final Expression cList = this.list.compile(environment, ZenType.ANYARRAY).eval(environment);
        final ZenType listType = cList.getType();
        final IZenIterator iterator = listType.makeIterator(this.varnames.length, environment);
        if (iterator == null) {
            environment.error(this.getPosition(), "No iterator with " + this.varnames.length + " variables");
            return;
        }
        final MethodOutput methodOutput = environment.getOutput();
        environment.getOutput().position(this.getPosition());
        final IEnvironmentMethod local = new EnvironmentScope(environment);
        final int[] localVariables = new int[this.varnames.length];
        for (int i = 0; i < localVariables.length; ++i) {
            final SymbolLocal localVar = new SymbolLocal(iterator.getType(i), true);
            local.putValue(this.varnames[i], localVar, this.getPosition());
            localVariables[i] = local.getLocal(localVar);
        }
        cList.compile(true, environment);
        iterator.compileStart(localVariables);
        final Label repeat = new Label();
        final Label exit = new Label();
        final Label postIterate = new Label();
        for (final Statement statement : this.body.getSubStatements()) {
            if (statement instanceof StatementBreak) {
                ((StatementBreak)statement).setExit(exit);
            }
            else {
                if (!(statement instanceof StatementContinue)) {
                    continue;
                }
                ((StatementContinue)statement).setExit(postIterate);
            }
        }
        methodOutput.label(repeat);
        iterator.compilePreIterate(localVariables, exit);
        this.body.compile(local);
        methodOutput.label(postIterate);
        iterator.compilePostIterate(localVariables, exit, repeat);
        methodOutput.label(exit);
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
