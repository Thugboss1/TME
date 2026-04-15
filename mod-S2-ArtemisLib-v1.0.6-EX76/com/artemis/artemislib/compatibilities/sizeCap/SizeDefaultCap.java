// 
// Decompiled by Procyon v0.6.0
// 

package com.artemis.artemislib.compatibilities.sizeCap;

import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTTagCompound;

public class SizeDefaultCap implements ISizeCap
{
    boolean transformed;
    float defaultWidth;
    float defaultHeight;
    
    public SizeDefaultCap() {
        this.transformed = false;
    }
    
    public SizeDefaultCap(final boolean transformed, final float defaultWidth, final float defaultHeight) {
        this.transformed = false;
        this.transformed = transformed;
        this.defaultWidth = defaultWidth;
        this.defaultHeight = defaultHeight;
    }
    
    @Override
    public boolean getTrans() {
        return this.transformed;
    }
    
    @Override
    public void setTrans(final boolean transformed) {
        this.transformed = transformed;
    }
    
    @Override
    public float getDefaultWidth() {
        return this.defaultWidth;
    }
    
    @Override
    public void setDefaultWidth(final float defaultWidth) {
        this.defaultWidth = defaultWidth;
    }
    
    @Override
    public float getDefaultHeight() {
        return this.defaultHeight;
    }
    
    @Override
    public void setDefaultHeight(final float defaultHeight) {
        this.defaultHeight = defaultHeight;
    }
    
    @Override
    public NBTTagCompound saveNBT() {
        return (NBTTagCompound)SizeCapStorage.storage.writeNBT(SizeCapPro.sizeCapability, this, null);
    }
    
    @Override
    public void loadNBT(final NBTTagCompound compound) {
        SizeCapStorage.storage.readNBT(SizeCapPro.sizeCapability, this, null, (NBTBase)compound);
    }
}
