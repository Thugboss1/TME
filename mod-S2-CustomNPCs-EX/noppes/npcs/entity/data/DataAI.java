// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.entity.data;

import net.minecraft.pathfinding.PathNodeType;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.entity.SharedMonsterAttributes;
import noppes.npcs.api.CustomNPCsException;
import noppes.npcs.roles.JobFarmer;
import noppes.npcs.roles.JobBuilder;
import noppes.npcs.api.wrapper.BlockPosWrapper;
import noppes.npcs.api.IPos;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTBase;
import noppes.npcs.NBTTags;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.api.entity.data.INPCAi;

public class DataAI implements INPCAi
{
    private EntityNPCInterface npc;
    public int onAttack;
    public int doorInteract;
    public int findShelter;
    public boolean canSwim;
    public boolean reactsToFire;
    public boolean avoidsWater;
    public boolean avoidsSun;
    public boolean returnToStart;
    public boolean directLOS;
    public boolean canLeap;
    public boolean canSprint;
    public boolean stopAndInteract;
    public boolean attackInvisible;
    public int tacticalVariant;
    private int tacticalRadius;
    public int movementType;
    public int animationType;
    private int standingType;
    private int movingType;
    public boolean npcInteracting;
    public int orientation;
    public float bodyOffsetX;
    public float bodyOffsetY;
    public float bodyOffsetZ;
    public int walkingRange;
    private int moveSpeed;
    private List<int[]> movingPath;
    private BlockPos startPos;
    public int movingPos;
    public int movingPattern;
    public boolean movingPause;
    
    public DataAI(final EntityNPCInterface npc) {
        this.onAttack = 0;
        this.doorInteract = 2;
        this.findShelter = 2;
        this.canSwim = true;
        this.reactsToFire = false;
        this.avoidsWater = false;
        this.avoidsSun = false;
        this.returnToStart = true;
        this.directLOS = true;
        this.canLeap = false;
        this.canSprint = false;
        this.stopAndInteract = true;
        this.attackInvisible = false;
        this.tacticalVariant = 0;
        this.tacticalRadius = 8;
        this.movementType = 0;
        this.animationType = 0;
        this.standingType = 0;
        this.movingType = 0;
        this.npcInteracting = true;
        this.orientation = 0;
        this.bodyOffsetX = 5.0f;
        this.bodyOffsetY = 5.0f;
        this.bodyOffsetZ = 5.0f;
        this.walkingRange = 10;
        this.moveSpeed = 5;
        this.movingPath = new ArrayList<int[]>();
        this.startPos = null;
        this.movingPos = 0;
        this.movingPattern = 0;
        this.movingPause = true;
        this.npc = npc;
    }
    
    public void readToNBT(final NBTTagCompound compound) {
        this.canSwim = compound.func_74767_n("CanSwim");
        this.reactsToFire = compound.func_74767_n("ReactsToFire");
        this.setAvoidsWater(compound.func_74767_n("AvoidsWater"));
        this.avoidsSun = compound.func_74767_n("AvoidsSun");
        this.returnToStart = compound.func_74767_n("ReturnToStart");
        this.onAttack = compound.func_74762_e("OnAttack");
        this.doorInteract = compound.func_74762_e("DoorInteract");
        this.findShelter = compound.func_74762_e("FindShelter");
        this.directLOS = compound.func_74767_n("DirectLOS");
        this.canLeap = compound.func_74767_n("CanLeap");
        this.canSprint = compound.func_74767_n("CanSprint");
        this.tacticalRadius = compound.func_74762_e("TacticalRadius");
        this.movingPause = compound.func_74767_n("MovingPause");
        this.npcInteracting = compound.func_74767_n("npcInteracting");
        this.stopAndInteract = compound.func_74767_n("stopAndInteract");
        this.movementType = compound.func_74762_e("MovementType");
        this.animationType = compound.func_74762_e("MoveState");
        this.standingType = compound.func_74762_e("StandingState");
        this.movingType = compound.func_74762_e("MovingState");
        this.tacticalVariant = compound.func_74762_e("TacticalVariant");
        this.orientation = compound.func_74762_e("Orientation");
        this.bodyOffsetY = compound.func_74760_g("PositionOffsetY");
        this.bodyOffsetZ = compound.func_74760_g("PositionOffsetZ");
        this.bodyOffsetX = compound.func_74760_g("PositionOffsetX");
        this.walkingRange = compound.func_74762_e("WalkingRange");
        this.setWalkingSpeed(compound.func_74762_e("MoveSpeed"));
        this.setMovingPath(NBTTags.getIntegerArraySet(compound.func_150295_c("MovingPathNew", 10)));
        this.movingPos = compound.func_74762_e("MovingPos");
        this.movingPattern = compound.func_74762_e("MovingPatern");
        this.attackInvisible = compound.func_74767_n("AttackInvisible");
        if (compound.func_74764_b("StartPosNew")) {
            final int[] startPos = compound.func_74759_k("StartPosNew");
            this.startPos = new BlockPos(startPos[0], startPos[1], startPos[2]);
        }
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound compound) {
        compound.func_74757_a("CanSwim", this.canSwim);
        compound.func_74757_a("ReactsToFire", this.reactsToFire);
        compound.func_74757_a("AvoidsWater", this.avoidsWater);
        compound.func_74757_a("AvoidsSun", this.avoidsSun);
        compound.func_74757_a("ReturnToStart", this.returnToStart);
        compound.func_74768_a("OnAttack", this.onAttack);
        compound.func_74768_a("DoorInteract", this.doorInteract);
        compound.func_74768_a("FindShelter", this.findShelter);
        compound.func_74757_a("DirectLOS", this.directLOS);
        compound.func_74757_a("CanLeap", this.canLeap);
        compound.func_74757_a("CanSprint", this.canSprint);
        compound.func_74768_a("TacticalRadius", this.tacticalRadius);
        compound.func_74757_a("MovingPause", this.movingPause);
        compound.func_74757_a("npcInteracting", this.npcInteracting);
        compound.func_74757_a("stopAndInteract", this.stopAndInteract);
        compound.func_74768_a("MoveState", this.animationType);
        compound.func_74768_a("StandingState", this.standingType);
        compound.func_74768_a("MovingState", this.movingType);
        compound.func_74768_a("TacticalVariant", this.tacticalVariant);
        compound.func_74768_a("MovementType", this.movementType);
        compound.func_74768_a("Orientation", this.orientation);
        compound.func_74776_a("PositionOffsetX", this.bodyOffsetX);
        compound.func_74776_a("PositionOffsetY", this.bodyOffsetY);
        compound.func_74776_a("PositionOffsetZ", this.bodyOffsetZ);
        compound.func_74768_a("WalkingRange", this.walkingRange);
        compound.func_74768_a("MoveSpeed", this.moveSpeed);
        compound.func_74782_a("MovingPathNew", (NBTBase)NBTTags.nbtIntegerArraySet(this.movingPath));
        compound.func_74768_a("MovingPos", this.movingPos);
        compound.func_74768_a("MovingPatern", this.movingPattern);
        this.setAvoidsWater(this.avoidsWater);
        compound.func_74783_a("StartPosNew", this.getStartArray());
        compound.func_74757_a("AttackInvisible", this.attackInvisible);
        return compound;
    }
    
    public List<int[]> getMovingPath() {
        if (this.movingPath.isEmpty() && this.startPos != null) {
            this.movingPath.add(this.getStartArray());
        }
        return this.movingPath;
    }
    
    public void setMovingPath(final List<int[]> list) {
        this.movingPath = list;
        if (!this.movingPath.isEmpty()) {
            final int[] startPos = this.movingPath.get(0);
            this.startPos = new BlockPos(startPos[0], startPos[1], startPos[2]);
        }
    }
    
    public BlockPos startPos() {
        if (this.startPos == null) {
            this.startPos = new BlockPos((Entity)this.npc);
        }
        return this.startPos;
    }
    
    public int[] getStartArray() {
        final BlockPos pos = this.startPos();
        return new int[] { pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p() };
    }
    
    public int[] getCurrentMovingPath() {
        final List<int[]> list = this.getMovingPath();
        final int size = list.size();
        if (size == 1) {
            return list.get(0);
        }
        int pos = this.movingPos;
        if (this.movingPattern == 0 && pos >= size) {
            final boolean movingPos = false;
            this.movingPos = (movingPos ? 1 : 0);
            pos = (movingPos ? 1 : 0);
        }
        if (this.movingPattern == 1) {
            final int size2 = size * 2 - 1;
            if (pos >= size2) {
                final boolean movingPos2 = false;
                this.movingPos = (movingPos2 ? 1 : 0);
                pos = (movingPos2 ? 1 : 0);
            }
            else if (pos >= size) {
                pos = size2 - pos;
            }
        }
        return list.get(pos);
    }
    
    public void clearMovingPath() {
        this.movingPath.clear();
        this.movingPos = 0;
    }
    
    public void setMovingPathPos(int m_pos, final int[] pos) {
        if (m_pos < 0) {
            m_pos = 0;
        }
        this.movingPath.set(m_pos, pos);
    }
    
    public int[] getMovingPathPos(final int m_pos) {
        return this.movingPath.get(m_pos);
    }
    
    public void appendMovingPath(final int[] pos) {
        this.movingPath.add(pos);
    }
    
    public int getMovingPos() {
        return this.movingPos;
    }
    
    public void setMovingPos(final int pos) {
        this.movingPos = pos;
    }
    
    public int getMovingPathSize() {
        return this.movingPath.size();
    }
    
    public void incrementMovingPath() {
        final List<int[]> list = this.getMovingPath();
        if (list.size() == 1) {
            this.movingPos = 0;
            return;
        }
        ++this.movingPos;
        if (this.movingPattern == 0) {
            this.movingPos %= list.size();
        }
        else if (this.movingPattern == 1) {
            final int size = list.size() * 2 - 1;
            this.movingPos %= size;
        }
    }
    
    public void decreaseMovingPath() {
        final List<int[]> list = this.getMovingPath();
        if (list.size() == 1) {
            this.movingPos = 0;
            return;
        }
        --this.movingPos;
        if (this.movingPos < 0) {
            if (this.movingPattern == 0) {
                this.movingPos = list.size() - 1;
            }
            else if (this.movingPattern == 1) {
                this.movingPos = list.size() * 2 - 2;
            }
        }
    }
    
    public double getDistanceSqToPathPoint() {
        final int[] pos = this.getCurrentMovingPath();
        return this.npc.func_70092_e(pos[0] + 0.5, (double)pos[1], pos[2] + 0.5);
    }
    
    public IPos getStartPos() {
        return new BlockPosWrapper(this.startPos());
    }
    
    public void setStartPos(final BlockPos pos) {
        this.startPos = pos;
    }
    
    public void setStartPos(final IPos pos) {
        this.startPos = pos.getMCBlockPos();
    }
    
    public void setStartPos(final double x, final double y, final double z) {
        this.startPos = new BlockPos(x, y, z);
    }
    
    @Override
    public void setReturnsHome(final boolean bo) {
        this.returnToStart = bo;
    }
    
    @Override
    public boolean getReturnsHome() {
        return this.returnToStart;
    }
    
    public boolean shouldReturnHome() {
        return (this.npc.advanced.job != 10 || !((JobBuilder)this.npc.jobInterface).isBuilding()) && (this.npc.advanced.job != 11 || !((JobFarmer)this.npc.jobInterface).isPlucking()) && this.returnToStart;
    }
    
    @Override
    public int getAnimation() {
        return this.animationType;
    }
    
    @Override
    public int getCurrentAnimation() {
        return this.npc.currentAnimation;
    }
    
    @Override
    public void setAnimation(final int type) {
        this.animationType = type;
    }
    
    @Override
    public int getRetaliateType() {
        return this.onAttack;
    }
    
    @Override
    public void setRetaliateType(final int type) {
        if (type < 0 || type > 3) {
            throw new CustomNPCsException("Unknown retaliation type: " + type, new Object[0]);
        }
        this.onAttack = type;
        this.npc.updateAI = true;
    }
    
    @Override
    public int getMovingType() {
        return this.movingType;
    }
    
    @Override
    public void setMovingType(final int type) {
        if (type < 0 || type > 2) {
            throw new CustomNPCsException("Unknown moving type: " + type, new Object[0]);
        }
        this.movingType = type;
        this.npc.updateAI = true;
    }
    
    @Override
    public int getStandingType() {
        return this.standingType;
    }
    
    @Override
    public void setStandingType(final int type) {
        if (type < 0 || type > 3) {
            throw new CustomNPCsException("Unknown standing type: " + type, new Object[0]);
        }
        this.standingType = type;
        this.npc.updateAI = true;
    }
    
    @Override
    public boolean getAttackInvisible() {
        return this.attackInvisible;
    }
    
    @Override
    public void setAttackInvisible(final boolean attack) {
        this.attackInvisible = attack;
    }
    
    @Override
    public int getWanderingRange() {
        return this.walkingRange;
    }
    
    @Override
    public void setWanderingRange(final int range) {
        if (range < 1 || range > 50) {
            throw new CustomNPCsException("Bad wandering range: " + range, new Object[0]);
        }
        this.walkingRange = range;
    }
    
    @Override
    public boolean getInteractWithNPCs() {
        return this.npcInteracting;
    }
    
    @Override
    public void setInteractWithNPCs(final boolean interact) {
        this.npcInteracting = interact;
    }
    
    @Override
    public boolean getStopOnInteract() {
        return this.stopAndInteract;
    }
    
    @Override
    public void setStopOnInteract(final boolean stopOnInteract) {
        this.stopAndInteract = stopOnInteract;
    }
    
    @Override
    public int getWalkingSpeed() {
        return this.moveSpeed;
    }
    
    @Override
    public void setWalkingSpeed(final int speed) {
        if (speed < 0 || speed > 10) {
            throw new CustomNPCsException("Wrong speed: " + speed, new Object[0]);
        }
        this.moveSpeed = speed;
        this.npc.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.npc.getSpeed());
        this.npc.func_110148_a(SharedMonsterAttributes.field_193334_e).func_111128_a((double)(this.npc.getSpeed() * 2.0f));
    }
    
    @Override
    public int getMovingPathType() {
        return this.movingPattern;
    }
    
    @Override
    public boolean getMovingPathPauses() {
        return this.movingPause;
    }
    
    @Override
    public void setMovingPathType(final int type, final boolean pauses) {
        if (type < 0 && type > 1) {
            throw new CustomNPCsException("Moving path type: " + type, new Object[0]);
        }
        this.movingPattern = type;
        this.movingPause = pauses;
    }
    
    @Override
    public int getDoorInteract() {
        return this.doorInteract;
    }
    
    @Override
    public void setDoorInteract(final int type) {
        this.doorInteract = type;
        this.npc.updateAI = true;
    }
    
    @Override
    public boolean getCanSwim() {
        return this.canSwim;
    }
    
    @Override
    public void setCanSwim(final boolean canSwim) {
        this.canSwim = canSwim;
    }
    
    @Override
    public int getSheltersFrom() {
        return this.findShelter;
    }
    
    @Override
    public void setSheltersFrom(final int type) {
        this.findShelter = type;
        this.npc.updateAI = true;
    }
    
    @Override
    public boolean getAttackLOS() {
        return this.directLOS;
    }
    
    @Override
    public void setAttackLOS(final boolean enabled) {
        this.directLOS = enabled;
        this.npc.updateAI = true;
    }
    
    @Override
    public boolean getAvoidsWater() {
        return this.avoidsWater;
    }
    
    @Override
    public void setAvoidsWater(final boolean enabled) {
        if (this.npc.func_70661_as() instanceof PathNavigateGround) {
            this.npc.func_184644_a(PathNodeType.WATER, enabled ? PathNodeType.WATER.func_186289_a() : 0.0f);
        }
        this.avoidsWater = enabled;
    }
    
    @Override
    public boolean getLeapAtTarget() {
        return this.canLeap;
    }
    
    @Override
    public void setLeapAtTarget(final boolean leap) {
        this.canLeap = leap;
        this.npc.updateAI = true;
    }
    
    @Override
    public int getTacticalType() {
        return this.tacticalVariant;
    }
    
    @Override
    public void setTacticalType(final int type) {
        this.tacticalVariant = type;
        this.npc.updateAI = true;
    }
    
    @Override
    public int getTacticalRange() {
        return this.tacticalRadius;
    }
    
    @Override
    public void setTacticalRange(final int range) {
        this.tacticalRadius = range;
    }
    
    @Override
    public int getNavigationType() {
        return this.movementType;
    }
    
    @Override
    public void setNavigationType(final int type) {
        this.movementType = type;
    }
}
