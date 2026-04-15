// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.tileentities;

public class TileEntityIndustrialAlarm extends TileEntityHowlerAlarm
{
    private static final int[] lightSteps;
    protected byte internalFire;
    public int lightLevel;
    private int updateLightTicker;
    
    public TileEntityIndustrialAlarm() {
        this.internalFire = 0;
        this.lightLevel = 0;
    }
    
    @Override
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            super.checkStatus();
            if (this.updateLightTicker-- <= 0) {
                this.updateLightTicker = this.tickRate / 20;
                this.checkStatus();
            }
        }
    }
    
    @Override
    protected void checkStatus() {
        final int light = this.lightLevel;
        if (!this.powered) {
            this.lightLevel = 0;
            this.internalFire = 0;
        }
        else {
            this.lightLevel = TileEntityIndustrialAlarm.lightSteps[this.internalFire];
            ++this.internalFire;
            if (this.internalFire >= TileEntityIndustrialAlarm.lightSteps.length) {
                this.internalFire = 0;
            }
        }
        if (this.lightLevel != light) {
            this.field_145850_b.func_175664_x(this.field_174879_c);
        }
    }
    
    static {
        lightSteps = new int[] { 0, 7, 14, 7, 0 };
    }
}
