// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs;

import noppes.npcs.util.ValueUtil;
import net.minecraft.nbt.NBTTagCompound;

public class ModelPartConfig
{
    public float scaleX;
    public float scaleY;
    public float scaleZ;
    public float transX;
    public float transY;
    public float transZ;
    public boolean notShared;
    
    public ModelPartConfig() {
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.scaleZ = 1.0f;
        this.transX = 0.0f;
        this.transY = 0.0f;
        this.transZ = 0.0f;
        this.notShared = false;
    }
    
    public NBTTagCompound writeToNBT() {
        final NBTTagCompound compound = new NBTTagCompound();
        compound.func_74776_a("ScaleX", this.scaleX);
        compound.func_74776_a("ScaleY", this.scaleY);
        compound.func_74776_a("ScaleZ", this.scaleZ);
        compound.func_74776_a("TransX", this.transX);
        compound.func_74776_a("TransY", this.transY);
        compound.func_74776_a("TransZ", this.transZ);
        compound.func_74757_a("NotShared", this.notShared);
        return compound;
    }
    
    public void readFromNBT(final NBTTagCompound compound) {
        this.scaleX = this.checkValue(compound.func_74760_g("ScaleX"), 0.5f, 1.5f);
        this.scaleY = this.checkValue(compound.func_74760_g("ScaleY"), 0.5f, 1.5f);
        this.scaleZ = this.checkValue(compound.func_74760_g("ScaleZ"), 0.5f, 1.5f);
        this.transX = this.checkValue(compound.func_74760_g("TransX"), -1.0f, 1.0f);
        this.transY = this.checkValue(compound.func_74760_g("TransY"), -1.0f, 1.0f);
        this.transZ = this.checkValue(compound.func_74760_g("TransZ"), -1.0f, 1.0f);
        this.notShared = compound.func_74767_n("NotShared");
    }
    
    @Override
    public String toString() {
        return "ScaleX: " + this.scaleX + " - ScaleY: " + this.scaleY + " - ScaleZ: " + this.scaleZ;
    }
    
    public float getScaleX() {
        return this.scaleX;
    }
    
    public float getScaleY() {
        return this.scaleY;
    }
    
    public float getScaleZ() {
        return this.scaleZ;
    }
    
    public void setScale(final float x, final float y, final float z) {
        this.scaleX = ValueUtil.correctFloat(x, 0.5f, 1.5f);
        this.scaleY = ValueUtil.correctFloat(y, 0.5f, 1.5f);
        this.scaleZ = ValueUtil.correctFloat(z, 0.5f, 1.5f);
    }
    
    public void setScale(final float x, final float y) {
        this.scaleX = x;
        this.scaleZ = x;
        this.scaleY = y;
    }
    
    public float checkValue(final float given, final float min, final float max) {
        if (given < min) {
            return min;
        }
        if (given > max) {
            return max;
        }
        return given;
    }
    
    public void setTranslate(final float transX, final float transY, final float transZ) {
        this.transX = transX;
        this.transY = transY;
        this.transZ = transZ;
    }
    
    public void copyValues(final ModelPartConfig config) {
        this.scaleX = config.scaleX;
        this.scaleY = config.scaleY;
        this.scaleZ = config.scaleZ;
        this.transX = config.transX;
        this.transY = config.transY;
        this.transZ = config.transZ;
    }
}
