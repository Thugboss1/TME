// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.entity;

import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.entity.IProjectile")
@ZenRegister
public interface IProjectile
{
    @ZenMethod
    void shoot(final double p0, final double p1, final double p2, final float p3, final float p4);
}
