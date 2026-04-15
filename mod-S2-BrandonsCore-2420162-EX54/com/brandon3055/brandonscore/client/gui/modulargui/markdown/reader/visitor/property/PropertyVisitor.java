// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property;

import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.lib.VAlign;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.lib.HAlign;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public abstract class PropertyVisitor
{
    public Map<String, String> invalidCalls;
    public static final String NOT_SUPPORTED = "Not supported by this tag";
    
    public PropertyVisitor() {
        this.invalidCalls = new HashMap<String, String>();
    }
    
    public void startVisit() {
    }
    
    public void visitSize(final int size, final boolean screenRelative) {
        this.invalidCalls.put("size", "Not supported by this tag");
    }
    
    public void visitWidth(final int width, final boolean screenRelative) {
        this.invalidCalls.put("width", "Not supported by this tag");
    }
    
    public void visitHeight(final int height) {
        this.invalidCalls.put("height", "Not supported by this tag");
    }
    
    public void visitTooltip(final List<String> tooltip) {
        this.invalidCalls.put("tooltip", "Not supported by this tag");
    }
    
    public void visitEnabledTooltip(final boolean enableTooltip) {
        this.invalidCalls.put("enable_tooltip", "Not supported by this tag");
    }
    
    public void visitAlignment(final HAlign alignment) {
        this.invalidCalls.put("align", "Not supported by this tag");
    }
    
    public void visitVertAlign(final VAlign vertAlignment) {
        this.invalidCalls.put("vert_align", "Not supported by this tag");
    }
    
    public void visitColour(final int argb) {
        this.invalidCalls.put("colour", "Not supported by this tag");
    }
    
    public void visitColourHover(final int argb) {
        this.invalidCalls.put("colour_hover", "Not supported by this tag");
    }
    
    public void visitBorderColour(final int argb) {
        this.invalidCalls.put("border_colour", "Not supported by this tag");
    }
    
    public void visitBorderColourHover(final int argb) {
        this.invalidCalls.put("border_colour_hover", "Not supported by this tag");
    }
    
    public void visitLeftPad(final int leftPadding) {
        this.invalidCalls.put("left_pad", "Not supported by this tag");
    }
    
    public void visitRightPad(final int rightPadding) {
        this.invalidCalls.put("right_pad", "Not supported by this tag");
    }
    
    public void visitTopPad(final int topPadding) {
        this.invalidCalls.put("top_pad", "Not supported by this tag");
    }
    
    public void visitBottomPad(final int bottomPadding) {
        this.invalidCalls.put("bottom_pad", "Not supported by this tag");
    }
    
    public void visitPadding(final int padding) {
        this.visitLeftPad(padding);
        this.visitRightPad(padding);
        this.visitTopPad(padding);
        this.visitBottomPad(padding);
    }
    
    public final void visitInvalid(final String property, final String reason) {
        this.invalidCalls.put(property, reason);
    }
    
    public void endVisit() {
    }
}
