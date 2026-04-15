// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.compiler;

import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import java.util.Set;
import stanhebben.zenscript.TypeExpansion;
import stanhebben.zenscript.IZenCompileEnvironment;
import stanhebben.zenscript.IZenErrorLogger;

public interface IEnvironmentGlobal extends ITypeRegistry, IZenErrorLogger
{
    IZenCompileEnvironment getEnvironment();
    
    TypeExpansion getExpansion(final String p0);
    
    ClassNameGenerator getClassNameGenerator();
    
    String makeClassName();
    
    String makeClassNameWithMiddleName(final String p0);
    
    boolean containsClass(final String p0);
    
    Set<String> getClassNames();
    
    byte[] getClass(final String p0);
    
    void putClass(final String p0, final byte[] p1);
    
    IPartialExpression getValue(final String p0, final ZenPosition p1);
    
    void putValue(final String p0, final IZenSymbol p1, final ZenPosition p2);
}
