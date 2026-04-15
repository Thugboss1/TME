// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import crafttweaker.api.world.IBlockPos;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.entity.IEntity;
import java.util.List;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.ExplosionDetonateEvent")
@ZenRegister
public interface ExplosionDetonateEvent extends IExplosionEvent
{
    @ZenGetter("affectedEntities")
    @ZenMethod
    List<IEntity> getAffectedEntities();
    
    @ZenGetter("affectedPositions")
    @ZenMethod
    List<IBlockPos> getAffectedPositions();
}
