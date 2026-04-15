// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.roles;

import noppes.npcs.util.ValueUtil;
import net.minecraft.util.math.MathHelper;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.api.CustomNPCsException;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.api.entity.data.role.IJobPuppet;

public class JobPuppet extends JobInterface implements IJobPuppet
{
    public PartConfig head;
    public PartConfig larm;
    public PartConfig rarm;
    public PartConfig body;
    public PartConfig lleg;
    public PartConfig rleg;
    public PartConfig head2;
    public PartConfig larm2;
    public PartConfig rarm2;
    public PartConfig body2;
    public PartConfig lleg2;
    public PartConfig rleg2;
    public boolean whileStanding;
    public boolean whileAttacking;
    public boolean whileMoving;
    public boolean animate;
    public int animationSpeed;
    private int prevTicks;
    private int startTick;
    private float val;
    private float valNext;
    
    public JobPuppet(final EntityNPCInterface npc) {
        super(npc);
        this.head = new PartConfig();
        this.larm = new PartConfig();
        this.rarm = new PartConfig();
        this.body = new PartConfig();
        this.lleg = new PartConfig();
        this.rleg = new PartConfig();
        this.head2 = new PartConfig();
        this.larm2 = new PartConfig();
        this.rarm2 = new PartConfig();
        this.body2 = new PartConfig();
        this.lleg2 = new PartConfig();
        this.rleg2 = new PartConfig();
        this.whileStanding = true;
        this.whileAttacking = false;
        this.whileMoving = false;
        this.animate = false;
        this.animationSpeed = 4;
        this.prevTicks = 0;
        this.startTick = 0;
        this.val = 0.0f;
        this.valNext = 0.0f;
    }
    
    @Override
    public IJobPuppetPart getPart(final int part) {
        if (part == 0) {
            return this.head;
        }
        if (part == 1) {
            return this.larm;
        }
        if (part == 2) {
            return this.rarm;
        }
        if (part == 3) {
            return this.body;
        }
        if (part == 4) {
            return this.lleg;
        }
        if (part == 5) {
            return this.rleg;
        }
        if (part == 6) {
            return this.head2;
        }
        if (part == 7) {
            return this.larm2;
        }
        if (part == 8) {
            return this.rarm2;
        }
        if (part == 9) {
            return this.body2;
        }
        if (part == 10) {
            return this.lleg2;
        }
        if (part == 11) {
            return this.rleg2;
        }
        throw new CustomNPCsException("Unknown part " + part, new Object[0]);
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound compound) {
        compound.func_74782_a("PuppetHead", (NBTBase)this.head.writeNBT());
        compound.func_74782_a("PuppetLArm", (NBTBase)this.larm.writeNBT());
        compound.func_74782_a("PuppetRArm", (NBTBase)this.rarm.writeNBT());
        compound.func_74782_a("PuppetBody", (NBTBase)this.body.writeNBT());
        compound.func_74782_a("PuppetLLeg", (NBTBase)this.lleg.writeNBT());
        compound.func_74782_a("PuppetRLeg", (NBTBase)this.rleg.writeNBT());
        compound.func_74782_a("PuppetHead2", (NBTBase)this.head2.writeNBT());
        compound.func_74782_a("PuppetLArm2", (NBTBase)this.larm2.writeNBT());
        compound.func_74782_a("PuppetRArm2", (NBTBase)this.rarm2.writeNBT());
        compound.func_74782_a("PuppetBody2", (NBTBase)this.body2.writeNBT());
        compound.func_74782_a("PuppetLLeg2", (NBTBase)this.lleg2.writeNBT());
        compound.func_74782_a("PuppetRLeg2", (NBTBase)this.rleg2.writeNBT());
        compound.func_74757_a("PuppetStanding", this.whileStanding);
        compound.func_74757_a("PuppetAttacking", this.whileAttacking);
        compound.func_74757_a("PuppetMoving", this.whileMoving);
        compound.func_74757_a("PuppetAnimate", this.animate);
        compound.func_74768_a("PuppetAnimationSpeed", this.animationSpeed);
        return compound;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound compound) {
        this.head.readNBT(compound.func_74775_l("PuppetHead"));
        this.larm.readNBT(compound.func_74775_l("PuppetLArm"));
        this.rarm.readNBT(compound.func_74775_l("PuppetRArm"));
        this.body.readNBT(compound.func_74775_l("PuppetBody"));
        this.lleg.readNBT(compound.func_74775_l("PuppetLLeg"));
        this.rleg.readNBT(compound.func_74775_l("PuppetRLeg"));
        this.head2.readNBT(compound.func_74775_l("PuppetHead2"));
        this.larm2.readNBT(compound.func_74775_l("PuppetLArm2"));
        this.rarm2.readNBT(compound.func_74775_l("PuppetRArm2"));
        this.body2.readNBT(compound.func_74775_l("PuppetBody2"));
        this.lleg2.readNBT(compound.func_74775_l("PuppetLLeg2"));
        this.rleg2.readNBT(compound.func_74775_l("PuppetRLeg2"));
        this.whileStanding = compound.func_74767_n("PuppetStanding");
        this.whileAttacking = compound.func_74767_n("PuppetAttacking");
        this.whileMoving = compound.func_74767_n("PuppetMoving");
        this.setIsAnimated(compound.func_74767_n("PuppetAnimate"));
        this.setAnimationSpeed(compound.func_74762_e("PuppetAnimationSpeed"));
    }
    
    @Override
    public boolean aiShouldExecute() {
        return false;
    }
    
    private float calcRotation(final float r, final float r2, final float partialTicks) {
        if (!this.animate) {
            return r;
        }
        if (this.prevTicks != this.npc.field_70173_aa) {
            float speed = 0.0f;
            if (this.animationSpeed == 0) {
                speed = 40.0f;
            }
            else if (this.animationSpeed == 1) {
                speed = 24.0f;
            }
            else if (this.animationSpeed == 2) {
                speed = 13.0f;
            }
            else if (this.animationSpeed == 3) {
                speed = 10.0f;
            }
            else if (this.animationSpeed == 4) {
                speed = 7.0f;
            }
            else if (this.animationSpeed == 5) {
                speed = 4.0f;
            }
            else if (this.animationSpeed == 6) {
                speed = 3.0f;
            }
            else if (this.animationSpeed == 7) {
                speed = 2.0f;
            }
            final int ticks = this.npc.field_70173_aa - this.startTick;
            this.val = 1.0f - (MathHelper.func_76134_b(ticks / speed * 3.1415927f / 2.0f) + 1.0f) / 2.0f;
            this.valNext = 1.0f - (MathHelper.func_76134_b((ticks + 1) / speed * 3.1415927f / 2.0f) + 1.0f) / 2.0f;
            this.prevTicks = this.npc.field_70173_aa;
        }
        final float f = this.val + (this.valNext - this.val) * partialTicks;
        return r + (r2 - r) * f;
    }
    
    public float getRotationX(final PartConfig part1, final PartConfig part2, final float partialTicks) {
        return this.calcRotation(part1.rotationX, part2.rotationX, partialTicks);
    }
    
    public float getRotationY(final PartConfig part1, final PartConfig part2, final float partialTicks) {
        return this.calcRotation(part1.rotationY, part2.rotationY, partialTicks);
    }
    
    public float getRotationZ(final PartConfig part1, final PartConfig part2, final float partialTicks) {
        return this.calcRotation(part1.rotationZ, part2.rotationZ, partialTicks);
    }
    
    @Override
    public void reset() {
        this.val = 0.0f;
        this.valNext = 0.0f;
        this.prevTicks = 0;
        this.startTick = this.npc.field_70173_aa;
    }
    
    @Override
    public void delete() {
    }
    
    public boolean isActive() {
        return this.npc.func_70089_S() && ((this.whileAttacking && this.npc.isAttacking()) || (this.whileMoving && this.npc.isWalking()) || (this.whileStanding && !this.npc.isWalking()));
    }
    
    @Override
    public boolean getIsAnimated() {
        return this.animate;
    }
    
    @Override
    public void setIsAnimated(final boolean bo) {
        if (!(this.animate = bo)) {
            this.val = 0.0f;
            this.valNext = 0.0f;
            this.prevTicks = 0;
        }
        else {
            this.startTick = this.npc.field_70173_aa;
        }
        this.npc.updateClient = true;
    }
    
    @Override
    public int getAnimationSpeed() {
        return this.animationSpeed;
    }
    
    @Override
    public void setAnimationSpeed(final int speed) {
        this.animationSpeed = ValueUtil.CorrectInt(speed, 0, 7);
        this.npc.updateClient = true;
    }
    
    public class PartConfig implements IJobPuppetPart
    {
        public float rotationX;
        public float rotationY;
        public float rotationZ;
        public boolean disabled;
        
        public PartConfig() {
            this.rotationX = 0.0f;
            this.rotationY = 0.0f;
            this.rotationZ = 0.0f;
            this.disabled = false;
        }
        
        public NBTTagCompound writeNBT() {
            final NBTTagCompound compound = new NBTTagCompound();
            compound.func_74776_a("RotationX", this.rotationX);
            compound.func_74776_a("RotationY", this.rotationY);
            compound.func_74776_a("RotationZ", this.rotationZ);
            compound.func_74757_a("Disabled", this.disabled);
            return compound;
        }
        
        public void readNBT(final NBTTagCompound compound) {
            this.rotationX = ValueUtil.correctFloat(compound.func_74760_g("RotationX"), -1.0f, 1.0f);
            this.rotationY = ValueUtil.correctFloat(compound.func_74760_g("RotationY"), -1.0f, 1.0f);
            this.rotationZ = ValueUtil.correctFloat(compound.func_74760_g("RotationZ"), -1.0f, 1.0f);
            this.disabled = compound.func_74767_n("Disabled");
        }
        
        @Override
        public int getRotationX() {
            return (int)((this.rotationX + 1.0f) * 180.0f);
        }
        
        @Override
        public int getRotationY() {
            return (int)((this.rotationY + 1.0f) * 180.0f);
        }
        
        @Override
        public int getRotationZ() {
            return (int)((this.rotationZ + 1.0f) * 180.0f);
        }
        
        @Override
        public void setRotation(final int x, final int y, final int z) {
            this.disabled = false;
            this.rotationX = ValueUtil.correctFloat(x / 180.0f - 1.0f, -1.0f, 1.0f);
            this.rotationY = ValueUtil.correctFloat(y / 180.0f - 1.0f, -1.0f, 1.0f);
            this.rotationZ = ValueUtil.correctFloat(z / 180.0f - 1.0f, -1.0f, 1.0f);
            JobPuppet.this.npc.updateClient = true;
        }
    }
}
