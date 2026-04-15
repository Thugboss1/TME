// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor;

import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.lib.HAlign;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.TableVisitor;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.lib.TableDefinition;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.RuleVisitor;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.EntityVisitor;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.LinkVisitor;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.ImageVisitor;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.RecipeVisitor;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.StackVisitor;

public abstract class MarkdownVisitor
{
    public abstract void startVisit();
    
    public abstract void startLine();
    
    public abstract StackVisitor visitStack(final String p0);
    
    public abstract RecipeVisitor visitRecipe(final String p0);
    
    public abstract ImageVisitor visitImage(final String p0);
    
    public abstract LinkVisitor visitLink(final String p0);
    
    public abstract EntityVisitor visitEntity(final String p0);
    
    public abstract RuleVisitor visitRule();
    
    public abstract TableVisitor visitTable(final TableDefinition p0);
    
    public abstract void visitHeading(final String p0, final int p1, final boolean p2);
    
    public abstract void visitText(final String p0);
    
    public abstract void visitAlignment(final HAlign p0);
    
    public abstract void visitShadow(final boolean p0);
    
    public abstract void visitColour(final int p0);
    
    public abstract void visitComment(final String p0);
    
    public abstract void visitSkipped(final String p0);
    
    public void visitError(final String error) {
    }
    
    public abstract void endLine();
    
    public abstract void endVisit();
}
