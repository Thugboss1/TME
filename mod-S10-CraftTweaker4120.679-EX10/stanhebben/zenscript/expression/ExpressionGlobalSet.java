// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import org.objectweb.asm.Type;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.symbols.SymbolGlobalValue;

public class ExpressionGlobalSet extends Expression
{
    private final SymbolGlobalValue global;
    private Expression newVal;
    
    public ExpressionGlobalSet(final SymbolGlobalValue value, final Expression newVal) {
        super(value.getPosition());
        this.global = value;
        this.newVal = newVal;
    }
    
    @Override
    public ZenType getType() {
        return ZenType.VOID;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        this.newVal.compile(true, environment);
        if (this.getType().toASMType().equals((Object)Type.getType((Class)Object.class))) {
            environment.getOutput().checkCast(this.getType().getSignature());
        }
        environment.getOutput().putStaticField(this.getOwner(), this.getName(), this.getASMDescriptor());
    }
    
    public String getOwner() {
        return this.global.getOwner();
    }
    
    public String getName() {
        return this.global.getName();
    }
    
    public String getASMDescriptor() {
        return this.global.getASMDescriptor();
    }
}
