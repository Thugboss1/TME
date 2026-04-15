// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property;

import java.util.List;

public abstract class LinkVisitor extends PropertyVisitor
{
    @Override
    public abstract void visitColour(final int p0);
    
    @Override
    public abstract void visitColourHover(final int p0);
    
    @Override
    public abstract void visitBorderColour(final int p0);
    
    @Override
    public abstract void visitBorderColourHover(final int p0);
    
    @Override
    public abstract void visitLeftPad(final int p0);
    
    @Override
    public abstract void visitRightPad(final int p0);
    
    @Override
    public abstract void visitTopPad(final int p0);
    
    @Override
    public abstract void visitBottomPad(final int p0);
    
    public abstract void visitLinkStyle(final String p0);
    
    public abstract void visitAltText(final String p0);
    
    @Override
    public abstract void visitTooltip(final List<String> p0);
}
