// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown.visitorimpl;

import java.util.Collection;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.mdelements.RecipeElement;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.RecipeVisitor;

public class RecipeVisitorImpl extends RecipeVisitor
{
    private RecipeElement element;
    
    public RecipeVisitorImpl(final RecipeElement element) {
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
    public void visitSpacing(final int spacing) {
        this.element.spacing = spacing;
    }
    
    @Override
    public void endVisit() {
        this.element.invalidProps.addAll(this.invalidCalls.keySet());
    }
}
