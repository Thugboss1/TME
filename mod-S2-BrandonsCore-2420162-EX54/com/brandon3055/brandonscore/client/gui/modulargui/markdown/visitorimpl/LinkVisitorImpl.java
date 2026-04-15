// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown.visitorimpl;

import java.util.Collection;
import java.util.List;
import java.util.Locale;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.mdelements.LinkElement;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.LinkVisitor;

public class LinkVisitorImpl extends LinkVisitor
{
    private LinkElement element;
    
    public LinkVisitorImpl(final LinkElement element) {
        this.element = element;
    }
    
    @Override
    public void visitColour(final int argb) {
        this.element.setColour(argb);
    }
    
    @Override
    public void visitColourHover(final int argb) {
        this.element.setColourHover(argb);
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
    public void visitLinkStyle(String linkStyle) {
        linkStyle = linkStyle.toLowerCase(Locale.ENGLISH);
        this.element.linkStyle = (linkStyle.equals("vanilla") ? LinkElement.Style.VANILLA : (linkStyle.equals("solid") ? LinkElement.Style.SOLID : LinkElement.Style.TEXT));
    }
    
    @Override
    public void visitAltText(final String altText) {
        this.element.altText = altText;
    }
    
    @Override
    public void visitTooltip(final List<String> tooltip) {
        this.element.tooltip = tooltip;
    }
    
    @Override
    public void endVisit() {
        this.element.invalidProps.addAll(this.invalidCalls.keySet());
    }
}
