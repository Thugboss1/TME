// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property;

public abstract class RuleVisitor extends PropertyVisitor
{
    @Override
    public abstract void visitColour(final int p0);
    
    @Override
    public abstract void visitBorderColour(final int p0);
    
    @Override
    public abstract void visitHeight(final int p0);
    
    @Override
    public abstract void visitTopPad(final int p0);
    
    @Override
    public abstract void visitBottomPad(final int p0);
    
    @Override
    public abstract void visitLeftPad(final int p0);
    
    @Override
    public abstract void visitRightPad(final int p0);
    
    @Override
    public abstract void visitPadding(final int p0);
    
    @Override
    public abstract void visitWidth(final int p0, final boolean p1);
}
