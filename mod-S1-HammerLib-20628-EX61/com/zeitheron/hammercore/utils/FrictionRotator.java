// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

public class FrictionRotator
{
    public float degree;
    public float prevDegree;
    public float friction;
    public float currentSpeed;
    public float speed;
    
    public FrictionRotator() {
        this.friction = 1.0f;
    }
    
    public void speedup(final float speed) {
        this.speed += speed;
    }
    
    public void slowdown(final float speed) {
        this.speed -= speed;
    }
    
    public float getActualRotation(final float partialTime) {
        return (this.prevDegree + (this.degree - this.prevDegree) * partialTime) % 360.0f;
    }
    
    public void update() {
        if (Float.isNaN(this.speed)) {
            this.speed = 0.0f;
        }
        if (Float.isNaN(this.currentSpeed)) {
            this.currentSpeed = 0.0f;
        }
        if (this.currentSpeed > this.speed) {
            this.currentSpeed -= (float)Math.sqrt(this.currentSpeed - this.speed);
        }
        else if (this.speed > this.currentSpeed) {
            this.currentSpeed += (float)Math.sqrt(this.speed - this.currentSpeed);
        }
        if (Math.abs(this.currentSpeed) - this.friction <= 0.004f) {
            this.currentSpeed = 0.0f;
        }
        this.prevDegree = this.degree;
        this.degree += this.currentSpeed;
        final float frictionBoost = (float)Math.sqrt(Math.sqrt(Math.abs(this.speed)));
        if (this.speed > 0.0f) {
            this.speed = Math.max(0.0f, this.speed - this.friction * frictionBoost);
        }
        else if (this.speed < 0.0f) {
            this.speed = Math.min(0.0f, this.speed + this.friction * frictionBoost);
        }
    }
}
