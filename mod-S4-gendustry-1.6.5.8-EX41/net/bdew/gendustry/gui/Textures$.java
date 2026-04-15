// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.gui;

import net.bdew.lib.gui.Texture$;
import net.bdew.lib.gui.Sprite;
import net.bdew.lib.gui.ScaledResourceLocation;

public final class Textures$
{
    public static final Textures$ MODULE$;
    private final ScaledResourceLocation texture;
    private final Sprite tankOverlay;
    private final Sprite powerFill;
    private final Sprite slotSelect;
    
    static {
        new Textures$();
    }
    
    public ScaledResourceLocation texture() {
        return this.texture;
    }
    
    public Sprite tankOverlay() {
        return this.tankOverlay;
    }
    
    public Sprite powerFill() {
        return this.powerFill;
    }
    
    public Sprite slotSelect() {
        return this.slotSelect;
    }
    
    public Sprite greenProgress(final float width) {
        return Texture$.MODULE$.apply(this.texture(), 136 - width, 58.0f, width, 15.0f);
    }
    
    public Sprite whiteProgress(final float width) {
        return Texture$.MODULE$.apply(this.texture(), 136 - width, 73.0f, width, 15.0f);
    }
    
    private Textures$() {
        MODULE$ = this;
        this.texture = new ScaledResourceLocation("gendustry", "textures/gui/widgets.png", 256);
        this.tankOverlay = Texture$.MODULE$.apply(this.texture(), 16.0f, 0.0f, 16.0f, 58.0f);
        this.powerFill = Texture$.MODULE$.apply(this.texture(), 0.0f, 0.0f, 16.0f, 58.0f);
        this.slotSelect = Texture$.MODULE$.apply(this.texture(), 64.0f, 0.0f, 18.0f, 18.0f);
    }
}
