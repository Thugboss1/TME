// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property;

public abstract class RecipeVisitor extends PropertyVisitor
{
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
    
    public abstract void visitSpacing(final int p0);
}
