// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.entity;

import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.entity.IEntityThrowable")
@ZenRegister
public interface IEntityThrowable extends IEntity, IProjectile
{
    @ZenMethod
    @ZenGetter("thrower")
    IEntityLivingBase getThrower();
    
    @ZenMethod
    @ZenGetter("shake")
    int getThrowableShake();
}
