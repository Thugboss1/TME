// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.iterator;

import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.type.ZenType;
import org.objectweb.asm.Label;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.parser.expression.ParsedExpression;
import stanhebben.zenscript.type.IZenIterator;

public class IteratorWhileDo implements IZenIterator
{
    private ParsedExpression condition;
    private MethodOutput output;
    private IEnvironmentMethod environment;
    
    public IteratorWhileDo(final ParsedExpression condition, final IEnvironmentMethod environment) {
        this.condition = condition;
        this.output = environment.getOutput();
        this.environment = environment;
    }
    
    @Override
    public void compileStart(final int[] locals) {
    }
    
    @Override
    public void compilePreIterate(final int[] locals, final Label exit) {
        this.condition.compile(this.environment, ZenType.BOOL).eval(this.environment).cast(this.condition.getPosition(), this.environment, ZenType.BOOL).compile(true, this.environment);
        this.output.ifEQ(exit);
    }
    
    @Override
    public void compilePostIterate(final int[] locals, final Label exit, final Label repeat) {
        this.output.goTo(repeat);
    }
    
    @Override
    public void compileEnd() {
    }
    
    @Override
    public ZenType getType(final int i) {
        return ZenType.VOID;
    }
}
