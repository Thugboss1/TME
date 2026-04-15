// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.util;

import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.util.IRandom")
@ZenRegister
public interface IRandom
{
    @ZenMethod
    int nextInt();
    
    @ZenMethod
    int nextInt(final int p0);
    
    @ZenMethod
    double nextDouble();
    
    @ZenMethod
    float nextFloat();
    
    @ZenMethod
    boolean nextBoolean();
    
    @ZenMethod
    int nextInt(final int p0, final int p1);
    
    @ZenMethod
    float nextFloat(final float p0, final float p1);
    
    @ZenMethod
    double nextDouble(final double p0, final double p1);
    
    @ZenMethod
    String getRandomUUID();
}
