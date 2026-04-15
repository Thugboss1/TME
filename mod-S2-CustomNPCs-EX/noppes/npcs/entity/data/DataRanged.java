// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.entity.data;

import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import noppes.npcs.util.ValueUtil;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.api.entity.data.INPCRanged;

public class DataRanged implements INPCRanged
{
    private EntityNPCInterface npc;
    private int burstCount;
    private int pDamage;
    private int pSpeed;
    private int pImpact;
    private int pSize;
    private int pArea;
    private int pTrail;
    private int minDelay;
    private int maxDelay;
    private int rangedRange;
    private int fireRate;
    private int shotCount;
    private int accuracy;
    private int meleeDistance;
    private int canFireIndirect;
    private boolean pRender3D;
    private boolean pSpin;
    private boolean pStick;
    private boolean pPhysics;
    private boolean pXlr8;
    private boolean pGlows;
    private boolean aimWhileShooting;
    private int pEffect;
    private int pDur;
    private int pEffAmp;
    private String fireSound;
    private String hitSound;
    private String groundSound;
    
    public DataRanged(final EntityNPCInterface npc) {
        this.burstCount = 1;
        this.pDamage = 4;
        this.pSpeed = 10;
        this.pImpact = 0;
        this.pSize = 5;
        this.pArea = 0;
        this.pTrail = 0;
        this.minDelay = 20;
        this.maxDelay = 40;
        this.rangedRange = 15;
        this.fireRate = 5;
        this.shotCount = 1;
        this.accuracy = 60;
        this.meleeDistance = 0;
        this.canFireIndirect = 0;
        this.pRender3D = true;
        this.pSpin = false;
        this.pStick = false;
        this.pPhysics = true;
        this.pXlr8 = false;
        this.pGlows = false;
        this.aimWhileShooting = false;
        this.pEffect = 0;
        this.pDur = 5;
        this.pEffAmp = 0;
        this.fireSound = "minecraft:entity.arrow.shoot";
        this.hitSound = "minecraft:entity.arrow.hit";
        this.groundSound = "minecraft:block.stone.break";
        this.npc = npc;
    }
    
    public void readFromNBT(final NBTTagCompound compound) {
        this.pDamage = compound.func_74762_e("pDamage");
        this.pSpeed = compound.func_74762_e("pSpeed");
        this.burstCount = compound.func_74762_e("BurstCount");
        this.pImpact = compound.func_74762_e("pImpact");
        this.pSize = compound.func_74762_e("pSize");
        this.pArea = compound.func_74762_e("pArea");
        this.pTrail = compound.func_74762_e("pTrail");
        this.rangedRange = compound.func_74762_e("MaxFiringRange");
        this.fireRate = compound.func_74762_e("FireRate");
        this.minDelay = ValueUtil.CorrectInt(compound.func_74762_e("minDelay"), 1, 9999);
        this.maxDelay = ValueUtil.CorrectInt(compound.func_74762_e("maxDelay"), 1, 9999);
        this.shotCount = ValueUtil.CorrectInt(compound.func_74762_e("ShotCount"), 1, 10);
        this.accuracy = compound.func_74762_e("Accuracy");
        this.pRender3D = compound.func_74767_n("pRender3D");
        this.pSpin = compound.func_74767_n("pSpin");
        this.pStick = compound.func_74767_n("pStick");
        this.pPhysics = compound.func_74767_n("pPhysics");
        this.pXlr8 = compound.func_74767_n("pXlr8");
        this.pGlows = compound.func_74767_n("pGlows");
        this.aimWhileShooting = compound.func_74767_n("AimWhileShooting");
        this.pEffect = compound.func_74762_e("pEffect");
        this.pDur = compound.func_74762_e("pDur");
        this.pEffAmp = compound.func_74762_e("pEffAmp");
        this.fireSound = compound.func_74779_i("FiringSound");
        this.hitSound = compound.func_74779_i("HitSound");
        this.groundSound = compound.func_74779_i("GroundSound");
        this.canFireIndirect = compound.func_74762_e("FireIndirect");
        this.meleeDistance = compound.func_74762_e("DistanceToMelee");
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound compound) {
        compound.func_74768_a("BurstCount", this.burstCount);
        compound.func_74768_a("pSpeed", this.pSpeed);
        compound.func_74768_a("pDamage", this.pDamage);
        compound.func_74768_a("pImpact", this.pImpact);
        compound.func_74768_a("pSize", this.pSize);
        compound.func_74768_a("pArea", this.pArea);
        compound.func_74768_a("pTrail", this.pTrail);
        compound.func_74768_a("MaxFiringRange", this.rangedRange);
        compound.func_74768_a("FireRate", this.fireRate);
        compound.func_74768_a("minDelay", this.minDelay);
        compound.func_74768_a("maxDelay", this.maxDelay);
        compound.func_74768_a("ShotCount", this.shotCount);
        compound.func_74768_a("Accuracy", this.accuracy);
        compound.func_74757_a("pRender3D", this.pRender3D);
        compound.func_74757_a("pSpin", this.pSpin);
        compound.func_74757_a("pStick", this.pStick);
        compound.func_74757_a("pPhysics", this.pPhysics);
        compound.func_74757_a("pXlr8", this.pXlr8);
        compound.func_74757_a("pGlows", this.pGlows);
        compound.func_74757_a("AimWhileShooting", this.aimWhileShooting);
        compound.func_74768_a("pEffect", this.pEffect);
        compound.func_74768_a("pDur", this.pDur);
        compound.func_74768_a("pEffAmp", this.pEffAmp);
        compound.func_74778_a("FiringSound", this.fireSound);
        compound.func_74778_a("HitSound", this.hitSound);
        compound.func_74778_a("GroundSound", this.groundSound);
        compound.func_74768_a("FireIndirect", this.canFireIndirect);
        compound.func_74768_a("DistanceToMelee", this.meleeDistance);
        return compound;
    }
    
    @Override
    public int getStrength() {
        return this.pDamage;
    }
    
    @Override
    public void setStrength(final int strength) {
        this.pDamage = strength;
    }
    
    @Override
    public int getSpeed() {
        return this.pSpeed;
    }
    
    @Override
    public void setSpeed(final int speed) {
        this.pSpeed = ValueUtil.CorrectInt(speed, 0, 100);
    }
    
    @Override
    public int getKnockback() {
        return this.pImpact;
    }
    
    @Override
    public void setKnockback(final int punch) {
        this.pImpact = punch;
    }
    
    @Override
    public int getSize() {
        return this.pSize;
    }
    
    @Override
    public void setSize(final int size) {
        this.pSize = size;
    }
    
    @Override
    public boolean getRender3D() {
        return this.pRender3D;
    }
    
    @Override
    public void setRender3D(final boolean render3d) {
        this.pRender3D = render3d;
    }
    
    @Override
    public boolean getSpins() {
        return this.pSpin;
    }
    
    @Override
    public void setSpins(final boolean spins) {
        this.pSpin = spins;
    }
    
    @Override
    public boolean getSticks() {
        return this.pStick;
    }
    
    @Override
    public void setSticks(final boolean sticks) {
        this.pStick = sticks;
    }
    
    @Override
    public boolean getHasGravity() {
        return this.pPhysics;
    }
    
    @Override
    public void setHasGravity(final boolean hasGravity) {
        this.pPhysics = hasGravity;
    }
    
    @Override
    public boolean getAccelerate() {
        return this.pXlr8;
    }
    
    @Override
    public void setAccelerate(final boolean accelerate) {
        this.pXlr8 = accelerate;
    }
    
    @Override
    public int getExplodeSize() {
        return this.pArea;
    }
    
    @Override
    public void setExplodeSize(final int size) {
        this.pArea = size;
    }
    
    @Override
    public int getEffectType() {
        return this.pEffect;
    }
    
    @Override
    public int getEffectTime() {
        return this.pDur;
    }
    
    @Override
    public int getEffectStrength() {
        return this.pEffAmp;
    }
    
    @Override
    public void setEffect(final int type, final int strength, final int time) {
        this.pEffect = type;
        this.pDur = time;
        this.pEffAmp = strength;
    }
    
    @Override
    public boolean getGlows() {
        return this.pGlows;
    }
    
    @Override
    public void setGlows(final boolean glows) {
        this.pGlows = glows;
    }
    
    @Override
    public int getParticle() {
        return this.pTrail;
    }
    
    @Override
    public void setParticle(final int type) {
        this.pTrail = type;
    }
    
    @Override
    public int getAccuracy() {
        return this.accuracy;
    }
    
    @Override
    public void setAccuracy(final int accuracy) {
        this.accuracy = ValueUtil.CorrectInt(accuracy, 1, 100);
    }
    
    @Override
    public int getRange() {
        return this.rangedRange;
    }
    
    @Override
    public void setRange(final int range) {
        this.rangedRange = ValueUtil.CorrectInt(range, 1, 64);
    }
    
    @Override
    public int getDelayMin() {
        return this.minDelay;
    }
    
    @Override
    public int getDelayMax() {
        return this.maxDelay;
    }
    
    @Override
    public int getDelayRNG() {
        int delay = this.minDelay;
        if (this.maxDelay - this.minDelay > 0) {
            delay += this.npc.field_70170_p.field_73012_v.nextInt(this.maxDelay - this.minDelay);
        }
        return delay;
    }
    
    @Override
    public void setDelay(int min, final int max) {
        min = Math.min(min, max);
        this.minDelay = min;
        this.maxDelay = max;
    }
    
    @Override
    public int getBurst() {
        return this.burstCount;
    }
    
    @Override
    public void setBurst(final int count) {
        this.burstCount = count;
    }
    
    @Override
    public int getBurstDelay() {
        return this.fireRate;
    }
    
    @Override
    public void setBurstDelay(final int delay) {
        this.fireRate = delay;
    }
    
    @Override
    public String getSound(final int type) {
        String sound = null;
        if (type == 0) {
            sound = this.fireSound;
        }
        if (type == 1) {
            sound = this.hitSound;
        }
        if (type == 2) {
            sound = this.groundSound;
        }
        if (sound == null || sound.isEmpty()) {
            return null;
        }
        return sound;
    }
    
    public SoundEvent getSoundEvent(final int type) {
        final String sound = this.getSound(type);
        if (sound == null) {
            return null;
        }
        final ResourceLocation res = new ResourceLocation(sound);
        final SoundEvent ev = (SoundEvent)SoundEvent.field_187505_a.func_82594_a((Object)res);
        if (ev != null) {
            return ev;
        }
        return new SoundEvent(res);
    }
    
    @Override
    public void setSound(final int type, String sound) {
        if (sound == null) {
            sound = "";
        }
        if (type == 0) {
            this.fireSound = sound;
        }
        if (type == 1) {
            this.hitSound = sound;
        }
        if (type == 2) {
            this.groundSound = sound;
        }
        this.npc.updateClient = true;
    }
    
    @Override
    public int getShotCount() {
        return this.shotCount;
    }
    
    @Override
    public void setShotCount(final int count) {
        this.shotCount = count;
    }
    
    @Override
    public boolean getHasAimAnimation() {
        return this.aimWhileShooting;
    }
    
    @Override
    public void setHasAimAnimation(final boolean aim) {
        this.aimWhileShooting = aim;
    }
    
    @Override
    public int getFireType() {
        return this.canFireIndirect;
    }
    
    @Override
    public void setFireType(final int type) {
        this.canFireIndirect = type;
    }
    
    @Override
    public int getMeleeRange() {
        return this.meleeDistance;
    }
    
    @Override
    public void setMeleeRange(final int range) {
        this.meleeDistance = range;
        this.npc.updateAI = true;
    }
}
