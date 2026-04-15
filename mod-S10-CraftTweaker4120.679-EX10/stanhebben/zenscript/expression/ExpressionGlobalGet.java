// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import org.objectweb.asm.Type;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.symbols.SymbolGlobalValue;

public class ExpressionGlobalGet extends Expression
{
    private final SymbolGlobalValue global;
    
    public ExpressionGlobalGet(final SymbolGlobalValue value) {
        super(value.getPosition());
        this.global = value;
    }
    
    @Override
    public ZenType getType() {
        return this.global.getType();
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        environment.getOutput().getStaticField(this.getOwner(), this.getName(), this.getASMDescriptor());
        if (this.getType().toASMType().equals((Object)Type.getType((Class)Object.class))) {
            environment.getOutput().checkCast(this.getType().getSignature());
        }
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
