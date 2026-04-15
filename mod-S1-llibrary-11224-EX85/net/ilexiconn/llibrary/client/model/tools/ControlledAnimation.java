// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.tools;

import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ControlledAnimation
{
    private int timer;
    private int duration;
    private int timerChange;
    
    public ControlledAnimation(final int d) {
        this.timer = 0;
        this.duration = d;
    }
    
    public void setDuration(final int d) {
        this.timer = 0;
        this.duration = d;
    }
    
    public int getTimer() {
        return this.timer;
    }
    
    public void setTimer(final int time) {
        this.timer = time;
        if (this.timer > this.duration) {
            this.timer = this.duration;
        }
        else if (this.timer < 0) {
            this.timer = 0;
        }
    }
    
    public void resetTimer() {
        this.timer = 0;
    }
    
    public void increaseTimer() {
        if (this.timer < this.duration) {
            ++this.timer;
            this.timerChange = 1;
        }
    }
    
    public boolean canIncreaseTimer() {
        return this.timer < this.duration;
    }
    
    public void increaseTimer(final int time) {
        final int newTime = this.timer + time;
        if (newTime <= this.duration && newTime >= 0) {
            this.timer = newTime;
        }
        else {
            this.timer = ((newTime < 0) ? 0 : this.duration);
        }
    }
    
    public void decreaseTimer() {
        if (this.timer > 0.0) {
            --this.timer;
            this.timerChange = -1;
        }
    }
    
    public boolean canDecreaseTimer() {
        return this.timer > 0.0;
    }
    
    public void decreaseTimer(final int time) {
        if (this.timer - time > 0.0) {
            this.timer -= time;
        }
        else {
            this.timer = 0;
        }
    }
    
    public float getAnimationFraction() {
        return this.timer / (float)this.duration;
    }
    
    public float getAnimationProgressSmooth() {
        if (this.timer <= 0.0) {
            return 0.0f;
        }
        if (this.timer < this.duration) {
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
        if (this.timerChange == -1) {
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
        final double x = this.getAnimationFraction();
        final double xi = Math.pow(x, n);
        return (float)(xi / (xi + Math.pow(1.0 - x, n)));
    }
    
    public float getAnimationProgressArcTan() {
        return (float)(0.5 + 0.49806511402130127 * Math.atan(3.14159265359 * (this.getAnimationFraction() - 0.5)));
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
