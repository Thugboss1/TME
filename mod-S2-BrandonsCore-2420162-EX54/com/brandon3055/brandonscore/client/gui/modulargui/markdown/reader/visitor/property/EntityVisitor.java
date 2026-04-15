// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property;

import java.util.List;

public abstract class EntityVisitor extends PropertyVisitor
{
    @Override
    public abstract void visitSize(final int p0, final boolean p1);
    
    public abstract void visitXOffset(final int p0);
    
    public abstract void visitYOffset(final int p0);
    
    public abstract void visitRotateSpeed(final double p0);
    
    public abstract void visitRotation(final double p0);
    
    public abstract void visitScale(final double p0);
    
    @Override
    public abstract void visitTooltip(final List<String> p0);
    
    public abstract void visitTrackMouse(final boolean p0);
    
    public abstract void visitDrawName(final boolean p0);
    
    public abstract void visitAnimate(final boolean p0);
    
    public abstract void visitMainHand(final String p0);
    
    public abstract void visitOffHand(final String p0);
    
    public abstract void visitHead(final String p0);
    
    public abstract void visitChest(final String p0);
    
    public abstract void visitLegs(final String p0);
    
    public abstract void visitBoots(final String p0);
}
