// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.world.IRayTraceResult;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.ProjectileImpactEvent")
@ZenRegister
public interface IProjectileImpactEvent extends IEntityEvent
{
    @ZenGetter("rayTrace")
    IRayTraceResult getRayTraceResult();
}
