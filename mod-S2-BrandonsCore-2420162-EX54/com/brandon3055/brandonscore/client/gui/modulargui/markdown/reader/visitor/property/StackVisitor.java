// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property;

import java.util.List;

public abstract class StackVisitor extends PropertyVisitor
{
    @Override
    public abstract void visitSize(final int p0, final boolean p1);
    
    public abstract void visitDrawSlot(final boolean p0);
    
    @Override
    public abstract void visitEnabledTooltip(final boolean p0);
    
    @Override
    public abstract void visitTooltip(final List<String> p0);
}
