// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.entity;

import crafttweaker.api.world.IRayTraceResult;
import crafttweaker.api.world.IVector3d;
import crafttweaker.api.game.ITeam;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.data.IData;
import crafttweaker.api.damage.IDamageSource;
import crafttweaker.api.block.IMaterial;
import crafttweaker.api.block.IBlockDefinition;
import crafttweaker.api.item.IItemStack;
import java.util.List;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.util.Position3f;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenSetter;
import crafttweaker.api.world.IWorld;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.api.command.ICommandSender;

@ZenClass("crafttweaker.entity.IEntity")
@ZenRegister
public interface IEntity extends ICommandSender
{
    @ZenGetter("definition")
    IEntityDefinition getDefinition();
    
    @ZenSetter("world")
    void setWorld(final IWorld p0);
    
    @ZenGetter("dimension")
    @ZenMethod
    int getDimension();
    
    @ZenSetter("dimension")
    @ZenMethod
    void setDimension(final int p0);
    
    @ZenMethod
    @ZenGetter("x")
    double getX();
    
    @ZenMethod
    @ZenGetter("y")
    double getY();
    
    @ZenMethod
    @ZenGetter("z")
    double getZ();
    
    @ZenMethod
    @ZenGetter("position3f")
    Position3f getPosition3f();
    
    @ZenMethod
    @ZenSetter("position3f")
    default void setPosition3f(final Position3f position3f) {
        CraftTweakerAPI.logWarning(String.format("Class %s does not seem to override IEntity#setPosition3f, please report to the mod author!", this.getClass().getCanonicalName()));
        this.setPosX(position3f.getX());
        this.setPosY(position3f.getY());
        this.setPosZ(position3f.getZ());
    }
    
    @ZenMethod
    @ZenSetter("position")
    void setPosition(final IBlockPos p0);
    
    @ZenMethod
    void setDead();
    
    @ZenMethod
    @ZenSetter("fire")
    void setFire(final int p0);
    
    @ZenMethod
    void extinguish();
    
    @ZenMethod
    @ZenGetter("wet")
    boolean isWet();
    
    @ZenMethod
    @ZenGetter("passengers")
    List<IEntity> getPassengers();
    
    @ZenMethod
    double getDistanceSqToEntity(final IEntity p0);
    
    @ZenMethod
    @ZenGetter("alive")
    boolean isAlive();
    
    @ZenMethod
    @ZenGetter("ridingEntity")
    IEntity getRidingEntity();
    
    @ZenMethod
    IItemStack getPickedResult();
    
    @ZenMethod
    @ZenGetter("customName")
    String getCustomName();
    
    @ZenMethod
    @ZenSetter("customName")
    void setCustomName(final String p0);
    
    @ZenMethod
    @ZenGetter("immuneToFire")
    boolean isImmuneToFire();
    
    @ZenMethod
    @ZenGetter("air")
    int getAir();
    
    @ZenMethod
    @ZenSetter("air")
    void setAir(final int p0);
    
    Object getInternal();
    
    @ZenMethod
    boolean canTrample(final IWorld p0, final IBlockDefinition p1, final IBlockPos p2, final float p3);
    
    @ZenMethod
    void onEntityUpdate();
    
    @ZenMethod
    void onUpdate();
    
    @ZenGetter
    boolean isSprinting();
    
    @ZenSetter("isSprinting")
    void setSprinting(final boolean p0);
    
    @ZenGetter
    boolean isGlowing();
    
    @ZenSetter("isGlowing")
    void setGlowing(final boolean p0);
    
    @ZenGetter("id")
    int getID();
    
    @ZenSetter("id")
    void setID(final int p0);
    
    @ZenGetter("tags")
    List<String> getTags();
    
    @ZenMethod
    void addTag(final String p0);
    
    @ZenMethod
    void removeTag(final String p0);
    
    @ZenMethod
    void onKillCommand();
    
    @ZenGetter("maxInPortalTime")
    int getMaxInPortalTime();
    
    @ZenGetter("portalCooldown")
    int getPortalCooldown();
    
    @ZenGetter
    boolean isSilent();
    
    @ZenSetter("isSilent")
    void setSilent(final boolean p0);
    
    @ZenGetter
    boolean hasNoGravity();
    
    @ZenSetter("hasNoGravity")
    void setNoGravity(final boolean p0);
    
    @ZenGetter
    boolean isInWater();
    
    @ZenGetter
    boolean isOverWater();
    
    @ZenMethod
    void spawnRunningParticles();
    
    @ZenMethod
    boolean isInsideOfMaterial(final IMaterial p0);
    
    @ZenGetter
    boolean isInLava();
    
    @ZenMethod
    boolean attackEntityFrom(final IDamageSource p0, final float p1);
    
    @ZenGetter
    boolean canBeCollidedWith();
    
    @ZenGetter
    boolean canBePushed();
    
    @ZenGetter("nbt")
    @ZenMethod
    IData getNBT();
    
    @ZenMethod
    IEntityItem dropItem(final IItemStack p0, @Optional final float p1);
    
    @ZenGetter
    boolean isInsideOpaqueBlock();
    
    @ZenMethod
    void removePassengers();
    
    @ZenMethod
    void dismountRidingEntity();
    
    @ZenGetter("heldEquipment")
    List<IItemStack> getHeldEquipment();
    
    @ZenGetter("armorInventory")
    List<IItemStack> getArmorInventoryList();
    
    @ZenGetter("equipmentAndArmor")
    List<IItemStack> getEquipmentAndArmor();
    
    @ZenGetter
    boolean isBurning();
    
    @ZenGetter
    boolean isRiding();
    
    @ZenGetter
    boolean isBeingRidden();
    
    @ZenGetter
    boolean isSneaking();
    
    @ZenSetter("isSneaking")
    void setSneaking(final boolean p0);
    
    @ZenGetter
    boolean isInvisible();
    
    @ZenGetter("team")
    ITeam getTeam();
    
    @ZenSetter("isInvisible")
    void setInvisible(final boolean p0);
    
    @ZenMethod
    boolean isOnSameTeam(final IEntity p0);
    
    @ZenMethod
    void setInWeb();
    
    @ZenMethod("parts")
    IEntity[] getParts();
    
    @ZenMethod
    boolean isEntityEqual(final IEntity p0);
    
    @ZenGetter
    boolean canBeAttackedWithItem();
    
    @ZenMethod
    boolean isInvulnerableTo(final IDamageSource p0);
    
    @ZenGetter
    boolean isInvulnerable();
    
    @ZenSetter("isInvulnerable")
    void setInvulnerable(final boolean p0);
    
    @ZenMethod
    void setToLocationFrom(final IEntity p0);
    
    @ZenGetter
    boolean isBoss();
    
    @ZenGetter("maxFallHeight")
    int getMaxFallHeight();
    
    @ZenGetter
    boolean doesTriggerPressurePlate();
    
    @ZenGetter
    boolean isPushedByWater();
    
    @ZenGetter
    boolean hasCustomName();
    
    @ZenGetter("alwaysRenderNameTag")
    boolean alwaysRenderNameTag();
    
    @ZenSetter("alwaysRenderNameTag")
    void setAlwaysRenderNameTag(final boolean p0);
    
    @ZenGetter("eyeHeight")
    float getEyeHight();
    
    @ZenGetter
    boolean isOutsideBorder();
    
    @ZenSetter("isOutsideBorder")
    void setOutsideBorder(final boolean p0);
    
    @ZenGetter
    boolean isImmuneToExplosions();
    
    @ZenGetter
    boolean shouldRiderSit();
    
    @ZenGetter
    boolean canRiderInteract();
    
    @ZenMethod
    boolean shouldRiderDismountInWater(final IEntity p0);
    
    @ZenGetter("controllingPassenger")
    IEntity getControllingPassenger();
    
    @ZenMethod
    boolean isPassenger(final IEntity p0);
    
    @ZenGetter("passengersRecursive")
    List<IEntity> getPassengersRecursive();
    
    @ZenGetter("lowestRidingEntity")
    IEntity getLowestRidingEntity();
    
    @ZenMethod
    boolean isRidingSameEntity(final IEntity p0);
    
    @ZenGetter
    boolean canPassengerSteer();
    
    @ZenGetter("rotationYaw")
    float getRotationYaw();
    
    @ZenSetter("rotationYaw")
    void setRotationYaw(final float p0);
    
    @ZenGetter("rotationPitch")
    float getRotationPitch();
    
    @ZenSetter("rotationPitch")
    void setRotationPitch(final float p0);
    
    @ZenGetter("motionX")
    double getMotionX();
    
    @ZenSetter("motionX")
    void setMotionX(final double p0);
    
    @ZenGetter("motionY")
    double getMotionY();
    
    @ZenSetter("motionY")
    void setMotionY(final double p0);
    
    @ZenGetter("motionZ")
    double getMotionZ();
    
    @ZenSetter("motionZ")
    void setMotionZ(final double p0);
    
    @ZenGetter("posX")
    double getPosX();
    
    @ZenSetter("posX")
    void setPosX(final double p0);
    
    @ZenGetter("posY")
    double getPosY();
    
    @ZenSetter("posY")
    void setPosY(final double p0);
    
    @ZenGetter("posZ")
    double getPosZ();
    
    @ZenSetter("posZ")
    void setPosZ(final double p0);
    
    @ZenGetter("lookingDirection")
    IVector3d getLookingDirection();
    
    @Deprecated
    IRayTraceResult getRayTrace(final double p0, final float p1);
    
    @ZenMethod
    default IRayTraceResult getRayTrace(final double blockReachDistance, final float partialTicks, @Optional final boolean stopOnLiquid, @Optional final boolean ignoreBlockWithoutBoundingBox, @Optional(valueBoolean = true) final boolean returnLastUncollidableBlock) {
        CraftTweakerAPI.logError(this.getClass().getName() + " does not properly implement IEntity#getRayTrace, ask the author to fix this");
        return this.getRayTrace(blockReachDistance, partialTicks);
    }
    
    @ZenMethod
    default void update(final IData data) {
        CraftTweakerAPI.logError("IEntity#update not overwritten by implementation " + this.getClass() + "!");
    }
    
    @ZenSetter("nbt")
    @ZenMethod
    default void setNBT(final IData data) {
        this.update(data);
    }
    
    @ZenGetter
    @ZenMethod
    default boolean onGround() {
        return false;
    }
}
