// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.world.expand;

import crafttweaker.mc1120.util.MCRandom;
import crafttweaker.api.util.IRandom;
import java.util.function.Function;
import crafttweaker.api.util.IAxisAlignedBB;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.EntityLightningBolt;
import crafttweaker.api.entity.IEntity;
import stanhebben.zenscript.annotations.Optional;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.world.IFacing;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.player.IPlayer;
import stanhebben.zenscript.annotations.ZenMethodStatic;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.world.IWorld;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.world.IWorld")
@ZenRegister
public class ExpandWorld
{
    @ZenMethodStatic
    public static IWorld getFromID(final int id) {
        return CraftTweakerMC.getWorldByID(id);
    }
    
    @ZenMethod
    public static boolean extinguishFire(final IWorld world, final IPlayer player, final IBlockPos pos, final IFacing side) {
        return CraftTweakerMC.getWorld(world).func_175719_a(CraftTweakerMC.getPlayer(player), CraftTweakerMC.getBlockPos(pos), CraftTweakerMC.getFacing(side));
    }
    
    @ZenMethod
    public static boolean isSpawnChunk(final IWorld world, final int x, final int z) {
        return CraftTweakerMC.getWorld(world).func_72916_c(x, z);
    }
    
    @ZenMethod
    @ZenGetter("seaLevel")
    public static int getSeaLevel(final IWorld world) {
        return CraftTweakerMC.getWorld(world).func_181545_F();
    }
    
    @ZenMethod
    public static IEntity createLightningBolt(final IWorld world, final double x, final double y, final double z, @Optional final boolean effectOnly) {
        return CraftTweakerMC.getIEntity((Entity)new EntityLightningBolt(CraftTweakerMC.getWorld(world), x, y, z, effectOnly));
    }
    
    @ZenMethod
    public static boolean addWeatherEffect(final IWorld world, final IEntity entity) {
        return CraftTweakerMC.getWorld(world).func_72942_c(CraftTweakerMC.getEntity(entity));
    }
    
    @ZenMethod
    public static IEntity summonLightningBolt(final IWorld world, final double x, final double y, final double z, @Optional final boolean effectOnly) {
        final EntityLightningBolt bolt = new EntityLightningBolt(CraftTweakerMC.getWorld(world), x, y, z, effectOnly);
        CraftTweakerMC.getWorld(world).func_72942_c((Entity)bolt);
        return CraftTweakerMC.getIEntity((Entity)bolt);
    }
    
    @ZenMethod
    public static IEntity[] getEntitiesWithinAABB(final IWorld world, final IAxisAlignedBB aabb) {
        return (IEntity[])CraftTweakerMC.getWorld(world).func_72872_a((Class)Entity.class, CraftTweakerMC.getAxisAlignedBB(aabb)).stream().map(CraftTweakerMC::getIEntity).toArray(IEntity[]::new);
    }
    
    @ZenMethod
    public static IEntity[] getEntitiesWithinAABBExcludingEntity(final IWorld world, final IAxisAlignedBB aabb, final IEntity entity) {
        return (IEntity[])CraftTweakerMC.getWorld(world).func_72839_b(CraftTweakerMC.getEntity(entity), CraftTweakerMC.getAxisAlignedBB(aabb)).stream().map(CraftTweakerMC::getIEntity).toArray(IEntity[]::new);
    }
    
    @ZenMethod
    public static IEntity findNearestEntityWithinAABB(final IWorld world, final IAxisAlignedBB aabb, final IEntity closestTo) {
        return CraftTweakerMC.getIEntity(CraftTweakerMC.getWorld(world).func_72857_a((Class)Entity.class, CraftTweakerMC.getAxisAlignedBB(aabb), CraftTweakerMC.getEntity(closestTo)));
    }
    
    @ZenGetter("random")
    @ZenMethod
    public static IRandom getRandom(final IWorld world) {
        return new MCRandom(CraftTweakerMC.getWorld(world).field_73012_v);
    }
}
