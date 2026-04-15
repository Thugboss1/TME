// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.world;

import crafttweaker.api.player.IPlayer;
import java.util.Map;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenSetter;
import java.util.List;
import crafttweaker.api.util.Position3f;
import crafttweaker.api.entity.IEntityLivingBase;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.world.IExplosion")
@ZenRegister
public interface IExplosion
{
    @ZenGetter("world")
    IWorld getWorld();
    
    @ZenGetter("placedBy")
    IEntityLivingBase getExplosivePlacedBy();
    
    @ZenGetter("position")
    Position3f getPosition();
    
    @ZenGetter("affectedBlockPositions")
    List<IBlockPos> getAffectedBlockPositions();
    
    @ZenSetter("affectedBlockPositions")
    void setAffectedBlockPositions(final List<IBlockPos> p0);
    
    @ZenMethod
    void clearAffectedBlockPositions();
    
    @ZenGetter("playerKnockbackMap")
    Map<IPlayer, IVector3d> getPlayerKnockbackMap();
    
    @ZenMethod
    boolean onExplosionStart(final IWorld p0);
    
    @ZenMethod
    void doExplosionA();
    
    @ZenMethod
    void doExplosionB(final boolean p0);
    
    Object getInternal();
}
