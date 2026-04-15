// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown.visitorimpl;

import java.util.Collection;
import java.util.List;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.mdelements.StackElement;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.StackVisitor;

public class StackVisitorImpl extends StackVisitor
{
    private StackElement element;
    
    public StackVisitorImpl(final StackElement element) {
        this.element = element;
    }
    
    @Override
    public void visitSize(final int size, final boolean screenRelative) {
        this.element.size = size;
        this.element.screenRelativeSize = screenRelative;
    }
    
    @Override
    public void visitDrawSlot(final boolean drawSlot) {
        this.element.drawSlot = drawSlot;
    }
    
    @Override
    public void visitEnabledTooltip(final boolean enableTooltip) {
        this.element.enableTooltip = enableTooltip;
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
