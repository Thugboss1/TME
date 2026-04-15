// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.symbols;

import stanhebben.zenscript.expression.partial.PartialStaticGenerated;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.definitions.ParsedFunctionArgument;
import java.util.List;

public class SymbolZenStaticMethod implements IZenSymbol
{
    private final String className;
    private final String methodName;
    private final String signature;
    private final List<ParsedFunctionArgument> arguments;
    private final ZenType returnType;
    
    public SymbolZenStaticMethod(final String className, final String methodName, final String signature, final List<ParsedFunctionArgument> arguments, final ZenType returnType) {
        this.className = className;
        this.methodName = methodName;
        this.signature = signature;
        this.arguments = arguments;
        this.returnType = returnType;
    }
    
    @Override
    public IPartialExpression instance(final ZenPosition position) {
        return new PartialStaticGenerated(position, this.className, this.methodName, this.signature, this.arguments, this.returnType);
    }
}
