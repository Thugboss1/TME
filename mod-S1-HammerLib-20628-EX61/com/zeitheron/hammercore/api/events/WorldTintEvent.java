// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.events;

import it.unimi.dsi.fastutil.ints.IntListIterator;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.Event;

@SideOnly(Side.CLIENT)
public class WorldTintEvent extends Event
{
    private int baseColor;
    private float intensity;
    private IntList modifiers;
    private float saturation;
    
    public WorldTintEvent(final IntList modifiers) {
        this.baseColor = 16777215;
        this.intensity = 0.0f;
        this.saturation = 1.0f;
        this.modifiers = modifiers;
    }
    
    public void addModifierColor(final int rgb) {
        this.modifiers.add(rgb);
    }
    
    public int getFinalColor() {
        if (!this.modifiers.isEmpty()) {
            float rt = 0.0f;
            float gt = 0.0f;
            float bt = 0.0f;
            for (final int i : this.modifiers) {
                rt += ColorHelper.getRed(i);
                gt += ColorHelper.getGreen(i);
                bt += ColorHelper.getBlue(i);
            }
            return ColorHelper.packRGB(rt / this.modifiers.size(), gt / this.modifiers.size(), bt / this.modifiers.size());
        }
        return this.baseColor;
    }
    
    public void setSaturation(final float saturation) {
        this.saturation = saturation;
    }
    
    public void multSaturation(final float mult) {
        this.saturation *= mult;
    }
    
    public float getFinalSaturation() {
        return this.saturation;
    }
    
    public void setIntensity(final float intensity) {
        this.intensity = intensity;
    }
    
    public void maxIntensity(final float newIntensity) {
        this.intensity = Math.max(this.intensity, newIntensity);
    }
    
    public float getIntensity() {
        return this.intensity;
    }
}
