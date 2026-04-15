// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.model;

public enum EnumQuadGroup
{
    FACE(true, false), 
    GENERAL(false, true), 
    BOTH(true, true);
    
    private boolean faceType;
    private boolean generalType;
    
    private EnumQuadGroup(final boolean face, final boolean general) {
        this.faceType = face;
        this.generalType = general;
    }
    
    public boolean isFaceType() {
        return this.faceType;
    }
    
    public boolean isGeneralType() {
        return this.generalType;
    }
}
