// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown.visitorimpl;

import java.util.Collection;
import java.util.List;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.mdelements.EntityElement;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.EntityVisitor;

public class EntityVisitorImpl extends EntityVisitor
{
    private EntityElement element;
    
    public EntityVisitorImpl(final EntityElement element) {
        this.element = element;
    }
    
    @Override
    public void visitSize(final int size, final boolean screenRelative) {
        this.element.size = size;
        this.element.screenRelativeSize = screenRelative;
    }
    
    @Override
    public void visitXOffset(final int xOffset) {
        this.element.xOffset = xOffset;
    }
    
    @Override
    public void visitYOffset(final int yOffset) {
        this.element.yOffset = yOffset;
    }
    
    @Override
    public void visitRotateSpeed(final double rotateSpeed) {
        this.element.rotateSpeed = rotateSpeed;
    }
    
    @Override
    public void visitRotation(final double rotation) {
        this.element.rotation = rotation;
    }
    
    @Override
    public void visitScale(final double scale) {
        this.element.drawScale = scale;
    }
    
    @Override
    public void visitTooltip(final List<String> tooltip) {
        this.element.tooltip = tooltip;
    }
    
    @Override
    public void visitTrackMouse(final boolean trackMouse) {
        this.element.trackMouse = trackMouse;
    }
    
    @Override
    public void visitDrawName(final boolean drawName) {
        this.element.drawName = drawName;
    }
    
    @Override
    public void visitAnimate(final boolean animate) {
        this.element.animate = animate;
    }
    
    @Override
    public void visitMainHand(final String mainHand) {
        this.element.mainHand = mainHand;
    }
    
    @Override
    public void visitOffHand(final String offhand) {
        this.element.offHand = offhand;
    }
    
    @Override
    public void visitHead(final String head) {
        this.element.head = head;
    }
    
    @Override
    public void visitChest(final String chest) {
        this.element.chest = chest;
    }
    
    @Override
    public void visitLegs(final String legs) {
        this.element.legs = legs;
    }
    
    @Override
    public void visitBoots(final String boots) {
        this.element.boots = boots;
    }
    
    @Override
    public void endVisit() {
        this.element.invalidProps.addAll(this.invalidCalls.keySet());
    }
}
