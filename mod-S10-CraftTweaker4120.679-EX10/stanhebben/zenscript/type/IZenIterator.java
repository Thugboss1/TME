// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type;

import org.objectweb.asm.Label;

public interface IZenIterator
{
    void compileStart(final int[] p0);
    
    void compilePreIterate(final int[] p0, final Label p1);
    
    void compilePostIterate(final int[] p0, final Label p1, final Label p2);
    
    void compileEnd();
    
    ZenType getType(final int p0);
}
