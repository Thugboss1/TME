// 
// Decompiled by Procyon v0.6.0
// 

package com.artemis.artemislib.compatibilities.sizeCap;

import net.minecraft.nbt.NBTTagCompound;

public interface ISizeCap
{
    boolean getTrans();
    
    void setTrans(final boolean p0);
    
    float getDefaultWidth();
    
    void setDefaultWidth(final float p0);
    
    float getDefaultHeight();
    
    void setDefaultHeight(final float p0);
    
    NBTTagCompound saveNBT();
    
    void loadNBT(final NBTTagCompound p0);
}
