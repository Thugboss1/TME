// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.entity.expand;

import crafttweaker.api.world.IFacing;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.world.IVector3d;
import net.minecraft.scoreboard.Scoreboard;
import crafttweaker.api.game.ITeam;
import stanhebben.zenscript.annotations.ZenSetter;
import crafttweaker.api.util.IAxisAlignedBB;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.entity.Entity;
import crafttweaker.api.entity.IEntity;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.entity.IEntity")
@ZenRegister
public class ExpandEntity
{
    private static Entity getInternal(final IEntity expanded) {
        return CraftTweakerMC.getEntity(expanded);
    }
    
    @ZenGetter("uuid")
    @ZenMethod
    public static String getUUID(final IEntity internal) {
        return getInternal(internal).func_189512_bd();
    }
    
    @ZenGetter("boundingBox")
    @ZenMethod
    public static IAxisAlignedBB getBoundingBox(final IEntity internal) {
        return CraftTweakerMC.getIAxisAlignedBB(getInternal(internal).func_174813_aQ());
    }
    
    @ZenSetter("boundingBox")
    @ZenMethod
    public static void setBoundingBox(final IEntity internal, final IAxisAlignedBB aabb) {
        getInternal(internal).func_174826_a(CraftTweakerMC.getAxisAlignedBB(aabb));
    }
    
    @ZenGetter("stepHeight")
    @ZenMethod
    public static float getStepHeight(final IEntity internal) {
        return getInternal(internal).field_70138_W;
    }
    
    @ZenSetter("stepHeight")
    @ZenMethod
    public static void setStepHeight(final IEntity internal, final float stepHeight) {
        getInternal(internal).field_70138_W = stepHeight;
    }
    
    @ZenSetter("team")
    @ZenMethod
    public static void setTeam(final IEntity internal, final ITeam team) {
        final Scoreboard sb = getInternal(internal).field_70170_p.func_96441_U();
        sb.func_96524_g(getUUID(internal));
        final String teamName = CraftTweakerMC.getTeam(team).func_96661_b();
        if (sb.func_96508_e(teamName) == null) {
            sb.func_96527_f(teamName);
        }
        sb.func_151392_a(getUUID(internal), teamName);
    }
    
    @ZenMethod
    public static void removeFromWorld(final IEntity internal) {
        final Entity entity = getInternal(internal);
        entity.field_70170_p.func_72900_e(entity);
    }
    
    @ZenMethod
    public static void doWaterSplashEffect(final IEntity internal) {
        getInternal(internal).func_71061_d_();
    }
    
    @ZenGetter("updateBlocked")
    @ZenMethod
    public static boolean getUpdateBlocked(final IEntity internal) {
        return getInternal(internal).updateBlocked;
    }
    
    @ZenSetter("updateBlocked")
    @ZenMethod
    public static void setUpdateBlocked(final IEntity internal, final boolean updateBlocked) {
        getInternal(internal).updateBlocked = updateBlocked;
    }
    
    @ZenGetter("inPortal")
    @ZenMethod
    public static boolean getInPortal(final IEntity internal) {
        return getInternal(internal).field_71087_bX;
    }
    
    @ZenSetter("inPortal")
    @ZenMethod
    public static void setInPortal(final IEntity internal, final boolean inPortal) {
        getInternal(internal).field_71087_bX = inPortal;
    }
    
    @ZenGetter("portalCounter")
    @ZenMethod
    public static int getPortalCounter(final IEntity internal) {
        return getInternal(internal).field_82153_h;
    }
    
    @ZenSetter("portalCounter")
    @ZenMethod
    public static void setPortalCounter(final IEntity internal, final int portalCounter) {
        getInternal(internal).field_82153_h = portalCounter;
    }
    
    @ZenGetter("lastPortalVec")
    @ZenMethod
    public static IVector3d getLastPortalVec(final IEntity internal) {
        return CraftTweakerMC.getIVector3d(getInternal(internal).field_181017_ao);
    }
    
    @ZenSetter("lastPortalVec")
    @ZenMethod
    public static void setLastPortalVec(final IEntity internal, final IVector3d lastPortalVec) {
        getInternal(internal).field_181017_ao = CraftTweakerMC.getVec3d(lastPortalVec);
    }
    
    @ZenGetter("lastPortalPos")
    @ZenMethod
    public static IBlockPos getLastPortalPos(final IEntity internal) {
        return CraftTweakerMC.getIBlockPos(getInternal(internal).field_181016_an);
    }
    
    @ZenSetter("lastPortalPos")
    @ZenMethod
    public static void setLastPortalPos(final IEntity internal, final IBlockPos lastPortalPos) {
        getInternal(internal).field_181016_an = CraftTweakerMC.getBlockPos(lastPortalPos);
    }
    
    @ZenGetter("lastPortalDirection")
    @ZenMethod
    public static IFacing getLastPortalDirection(final IEntity internal) {
        return CraftTweakerMC.getIFacing(getInternal(internal).field_181018_ap);
    }
    
    @ZenSetter("lastPortalDirection")
    @ZenMethod
    public static void setLastPortalDirection(final IEntity internal, final IFacing teleportDirection) {
        getInternal(internal).field_181018_ap = CraftTweakerMC.getFacing(teleportDirection);
    }
    
    @ZenGetter("horizontalFacing")
    @ZenMethod
    public static IFacing getHorizontalFacing(final IEntity internal) {
        return CraftTweakerMC.getIFacing(getInternal(internal).func_174811_aO());
    }
}
