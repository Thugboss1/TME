// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.entity;

import noppes.npcs.api.IRayTrace;
import noppes.npcs.api.IWorld;
import noppes.npcs.api.INbt;
import noppes.npcs.api.entity.data.IData;
import noppes.npcs.api.item.IItemStack;
import noppes.npcs.api.IPos;
import net.minecraft.entity.Entity;

public interface IEntity<T extends Entity>
{
    double getX();
    
    void setX(final double p0);
    
    double getY();
    
    void setY(final double p0);
    
    double getZ();
    
    void setZ(final double p0);
    
    int getBlockX();
    
    int getBlockY();
    
    int getBlockZ();
    
    IPos getPos();
    
    void setPos(final IPos p0);
    
    void setPosition(final double p0, final double p1, final double p2);
    
    void setRotation(final float p0);
    
    float getRotation();
    
    float getHeight();
    
    float getEyeHeight();
    
    float getWidth();
    
    void setPitch(final float p0);
    
    float getPitch();
    
    IEntity getMount();
    
    void setMount(final IEntity p0);
    
    IEntity[] getRiders();
    
    IEntity[] getAllRiders();
    
    void addRider(final IEntity p0);
    
    void clearRiders();
    
    void knockback(final int p0, final float p1);
    
    boolean isSneaking();
    
    boolean isSprinting();
    
    IEntityItem dropItem(final IItemStack p0);
    
    boolean inWater();
    
    boolean inFire();
    
    boolean inLava();
    
    IData getTempdata();
    
    IData getStoreddata();
    
    INbt getNbt();
    
    boolean isAlive();
    
    long getAge();
    
    void despawn();
    
    void spawn();
    
    void kill();
    
    boolean isBurning();
    
    void setBurning(final int p0);
    
    void extinguish();
    
    IWorld getWorld();
    
    String getTypeName();
    
    int getType();
    
    boolean typeOf(final int p0);
    
    T getMCEntity();
    
    String getUUID();
    
    String generateNewUUID();
    
    void storeAsClone(final int p0, final String p1);
    
    INbt getEntityNbt();
    
    void setEntityNbt(final INbt p0);
    
    IRayTrace rayTraceBlock(final double p0, final boolean p1, final boolean p2);
    
    IEntity[] rayTraceEntities(final double p0, final boolean p1, final boolean p2);
    
    String[] getTags();
    
    void addTag(final String p0);
    
    boolean hasTag(final String p0);
    
    void removeTag(final String p0);
    
    void playAnimation(final int p0);
    
    void damage(final float p0);
    
    double getMotionX();
    
    double getMotionY();
    
    double getMotionZ();
    
    void setMotionX(final double p0);
    
    void setMotionY(final double p0);
    
    void setMotionZ(final double p0);
    
    String getName();
    
    void setName(final String p0);
    
    boolean hasCustomName();
    
    String getEntityName();
}
