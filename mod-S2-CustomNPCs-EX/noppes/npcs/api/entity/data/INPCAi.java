// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.entity.data;

public interface INPCAi
{
    int getAnimation();
    
    void setAnimation(final int p0);
    
    int getCurrentAnimation();
    
    void setReturnsHome(final boolean p0);
    
    boolean getReturnsHome();
    
    int getRetaliateType();
    
    void setRetaliateType(final int p0);
    
    int getMovingType();
    
    void setMovingType(final int p0);
    
    int getNavigationType();
    
    void setNavigationType(final int p0);
    
    int getStandingType();
    
    void setStandingType(final int p0);
    
    boolean getAttackInvisible();
    
    void setAttackInvisible(final boolean p0);
    
    int getWanderingRange();
    
    void setWanderingRange(final int p0);
    
    boolean getInteractWithNPCs();
    
    void setInteractWithNPCs(final boolean p0);
    
    boolean getStopOnInteract();
    
    void setStopOnInteract(final boolean p0);
    
    int getWalkingSpeed();
    
    void setWalkingSpeed(final int p0);
    
    int getMovingPathType();
    
    boolean getMovingPathPauses();
    
    void setMovingPathType(final int p0, final boolean p1);
    
    int getDoorInteract();
    
    void setDoorInteract(final int p0);
    
    boolean getCanSwim();
    
    void setCanSwim(final boolean p0);
    
    int getSheltersFrom();
    
    void setSheltersFrom(final int p0);
    
    boolean getAttackLOS();
    
    void setAttackLOS(final boolean p0);
    
    boolean getAvoidsWater();
    
    void setAvoidsWater(final boolean p0);
    
    boolean getLeapAtTarget();
    
    void setLeapAtTarget(final boolean p0);
    
    int getTacticalType();
    
    void setTacticalType(final int p0);
    
    int getTacticalRange();
    
    void setTacticalRange(final int p0);
}
