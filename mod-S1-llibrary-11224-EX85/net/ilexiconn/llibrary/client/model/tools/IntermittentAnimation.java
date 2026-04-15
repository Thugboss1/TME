// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.tools;

import net.minecraft.util.math.MathHelper;
import java.util.Random;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.ilexiconn.llibrary.server.entity.IIntermittentEntity;
import net.minecraft.entity.Entity;

@SideOnly(Side.CLIENT)
public class IntermittentAnimation<T extends Entity & IIntermittentEntity>
{
    private Random rand;
    private T entity;
    private int timeRunning;
    private int duration;
    private boolean isRunning;
    private int runDirection;
    private int timeIdle;
    private int minIdleTime;
    private int startProbability;
    private boolean isOperator;
    private byte id;
    
    public IntermittentAnimation(final T entity, final int duration, final int intervalDuration, final int startPropbability, final boolean isOperator) {
        this.rand = new Random();
        this.entity = entity;
        this.duration = duration;
        this.minIdleTime = intervalDuration;
        this.startProbability = startPropbability;
        this.isOperator = isOperator;
        this.timeRunning = 0;
        this.isRunning = false;
        this.runDirection = -1;
    }
    
    public void setID(final byte id) {
        this.id = id;
    }
    
    public void setDuration(final int duration) {
        this.timeRunning = 0;
        this.duration = duration;
    }
    
    public int getTimeRunning() {
        return this.timeRunning;
    }
    
    public void setTimeRunning(final int timeRunning) {
        this.timeRunning = timeRunning;
        if (this.timeRunning > this.duration) {
            this.timeRunning = this.duration;
        }
        else if (this.timeRunning < 0) {
            this.timeRunning = 0;
        }
    }
    
    public void resetTimeRunning() {
        this.timeRunning = 0;
    }
    
    public void update() {
        if (this.isRunning) {
            if (this.timeRunning < this.duration && this.timeRunning > 0) {
                this.timeRunning += this.runDirection;
            }
            else {
                if (this.timeRunning >= this.duration) {
                    this.timeRunning = this.duration;
                }
                else if (this.timeRunning <= 0) {
                    this.timeRunning = 0;
                }
                this.timeIdle = 0;
                this.isRunning = false;
            }
        }
        else if (this.isOperator) {
            if (this.timeIdle < this.minIdleTime) {
                ++this.timeIdle;
            }
            else if (this.rand.nextInt(this.startProbability) == 0) {
                this.start();
                this.entity.field_70170_p.func_72960_a((Entity)this.entity, (byte)(this.entity.getOffsetEntityState() + this.id));
            }
        }
    }
    
    public void start() {
        this.runDirection = -this.runDirection;
        this.timeRunning += this.runDirection;
        this.isRunning = true;
    }
    
    public void stop() {
        if (this.timeRunning > 0) {
            --this.timeRunning;
        }
        else {
            this.timeRunning = 0;
            this.isRunning = false;
            this.timeIdle = 0;
            this.runDirection = 1;
        }
    }
    
    public void stop(final int timeDelta) {
        if (this.timeRunning - timeDelta > 0) {
            this.timeRunning -= timeDelta;
        }
        else {
            this.timeRunning = 0;
            this.isRunning = false;
            this.timeIdle = 0;
            this.runDirection = 1;
        }
    }
    
    public float getAnimationFraction() {
        return this.timeRunning / (float)this.duration;
    }
    
    public float getAnimationProgressSmooth() {
        if (this.timeRunning <= 0) {
            return 0.0f;
        }
        if (this.timeRunning < this.duration) {
            return (float)(1.0 / (1.0 + Math.exp(4.0 - 8.0 * this.getAnimationFraction())));
        }
        return 1.0f;
    }
    
    public float getAnimationProgressSteep() {
        return (float)(1.0 / (1.0 + Math.exp(6.0 - 12.0 * this.getAnimationFraction())));
    }
    
    public float getAnimationProgressSin() {
        return MathHelper.func_76126_a(1.5707964f * this.getAnimationFraction());
    }
    
    public float getAnimationProgressSinSqrt() {
        final float result = MathHelper.func_76126_a(1.5707964f * this.getAnimationFraction());
        return result * result;
    }
    
    public float getAnimationProgressSinToTen() {
        return (float)Math.pow(MathHelper.func_76126_a(1.5707964f * this.getAnimationFraction()), 10.0);
    }
    
    public float getAnimationProgressSinToTenWithoutReturn() {
        if (this.runDirection == -1) {
            return MathHelper.func_76126_a(1.5707964f * this.getAnimationFraction()) * MathHelper.func_76126_a(1.5707964f * this.getAnimationFraction());
        }
        return (float)Math.pow(MathHelper.func_76126_a(1.5707964f * this.getAnimationFraction()), 10.0);
    }
    
    public float getAnimationProgressSinPowerOf(final int i) {
        return (float)Math.pow(MathHelper.func_76126_a(1.5707964f * this.getAnimationFraction()), i);
    }
    
    public float getAnimationProgressPoly2() {
        final float x = this.getAnimationFraction();
        final float x2 = x * x;
        return x2 / (x2 + (1.0f - x) * (1.0f - x));
    }
    
    public float getAnimationProgressPoly3() {
        final float x = this.getAnimationFraction();
        final float x2 = x * x * x;
        return x2 / (x2 + (1.0f - x) * (1.0f - x) * (1.0f - x));
    }
    
    public float getAnimationProgressPolyN(final int n) {
        final double x = this.timeRunning / this.duration;
        final double xi = Math.pow(x, n);
        return (float)(xi / (xi + Math.pow(1.0 - x, n)));
    }
    
    public float getAnimationProgressArcTan() {
        return (float)(0.5 + 0.49806511402130127 * Math.atan(3.14159265359 * (this.timeRunning / this.duration - 0.5)));
    }
    
    public float getAnimationProgressTemporary() {
        final float x = 6.2831855f * this.getAnimationFraction();
        return 0.5f - 0.5f * MathHelper.func_76134_b(x + MathHelper.func_76126_a(x));
    }
    
    public float getAnimationProgressTemporaryFS() {
        final float x = 3.1415927f * this.getAnimationFraction();
        return MathHelper.func_76126_a(x + MathHelper.func_76126_a(x));
    }
    
    public float getAnimationProgressTemporaryInvesed() {
        final float x = 6.2831855f * this.getAnimationFraction();
        return 0.5f + 0.5f * MathHelper.func_76134_b(x + MathHelper.func_76126_a(x));
    }
}
