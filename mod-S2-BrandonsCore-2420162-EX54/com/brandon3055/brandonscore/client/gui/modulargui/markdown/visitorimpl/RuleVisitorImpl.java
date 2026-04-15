// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown.visitorimpl;

import java.util.Collection;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.mdelements.RuleElement;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.RuleVisitor;

public class RuleVisitorImpl extends RuleVisitor
{
    private RuleElement element;
    
    public RuleVisitorImpl(final RuleElement element) {
        this.element = element;
    }
    
    @Override
    public void visitColour(final int argb) {
        this.element.setColour(argb);
    }
    
    @Override
    public void visitBorderColour(final int argb) {
        this.element.setColourBorder(argb);
    }
    
    @Override
    public void visitHeight(final int height) {
        this.element.height = height;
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
    public void visitLeftPad(final int leftPadding) {
        this.element.leftPad = leftPadding;
    }
    
    @Override
    public void visitRightPad(final int rightPadding) {
        this.element.rightPad = rightPadding;
    }
    
    @Override
    public void visitPadding(final int padding) {
        final RuleElement element = this.element;
        final RuleElement element2 = this.element;
        final RuleElement element3 = this.element;
        this.element.bottomPad = padding;
        element3.topPad = padding;
        element2.rightPad = padding;
        element.leftPad = padding;
    }
    
    @Override
    public void visitWidth(final int width, final boolean screenRelative) {
        this.element.width = width;
        this.element.screenRelativeSize = screenRelative;
    }
    
    @Override
    public void endVisit() {
        this.element.invalidProps.addAll(this.invalidCalls.keySet());
    }
}
