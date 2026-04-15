// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown.visitorimpl;

import java.util.Collection;
import java.util.List;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.mdelements.ImageElement;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.ImageVisitor;

public class ImageVisitorImpl extends ImageVisitor
{
    private ImageElement element;
    
    public ImageVisitorImpl(final ImageElement element) {
        this.element = element;
    }
    
    @Override
    public void visitBorderColour(final int argb) {
        this.element.setColourBorder(argb);
    }
    
    @Override
    public void visitBorderColourHover(final int argb) {
        this.element.setColourBorderHover(argb);
    }
    
    @Override
    public void visitLeftPad(final int leftPadding) {
        this.element.leftPad = leftPadding;
    }
    
    @Override
    public void visitRightPad(final int rightPadding) {
        this.element.rightPad = rightPadding;
    }
    
    @Override
    public void visitTopPad(final int topPadding) {
        this.element.topPad = topPadding;
    }
    
    @Override
    public void visitBottomPad(final int bottomPadding) {
        this.element.bottomPad = bottomPadding;
    }
    
    @Override
    public void visitWidth(final int width, final boolean screenRelative) {
        this.element.width = width;
        this.element.screenRelativeSize = screenRelative;
    }
    
    @Override
    public void visitHeight(final int height) {
        this.element.height = height;
    }
    
    @Override
    public void visitTooltip(final List<String> tooltip) {
        this.element.tooltip = tooltip;
    }
    
    @Override
    public void visitLinkTo(final String linkTo) {
        this.element.linkTo = linkTo;
    }
    
    @Override
    public void endVisit() {
        this.element.invalidProps.addAll(this.invalidCalls.keySet());
    }
}
