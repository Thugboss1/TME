// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class bo extends aB implements Q, R, am
{
    private int a;
    private int d;
    private final bj e;
    private int f;
    private int g;
    private bl h;
    private bl i;
    private bl j;
    private Boolean k;
    private aA l;
    
    public bo(final bj texture, final a handler) {
        super(handler);
        this.a = 256;
        this.d = 256;
        this.f = this.a;
        this.g = this.d;
        this.k = false;
        this.field_73735_i = 100.0f;
        this.e = texture;
    }
    
    public bo(final bj texture) {
        this(texture, null);
    }
    
    public bo(final bj texture, final int textureWidth, final int textureHeight) {
        this(texture, textureWidth, textureHeight, null);
    }
    
    public bo(final bj texture, final int textureWidth, final int textureHeight, final a handler) {
        this(texture, handler);
        this.f = textureWidth;
        this.g = textureHeight;
    }
    
    public bo(final String resourcePathIn, final a handler) {
        this(new bk(resourcePathIn), handler);
    }
    
    public bo(final String resourcePathIn) {
        this(new bk(resourcePathIn), null);
    }
    
    public bo(final String resourceDomainIn, final String resourcePathIn, final a handler) {
        this(new bk(resourceDomainIn, resourcePathIn), handler);
    }
    
    public bo(final String resourceDomainIn, final String resourcePathIn) {
        this(new bk(resourceDomainIn, resourcePathIn), null);
    }
    
    public bo(final String resourceDomainIn, final String resourcePathIn, final int textureWidth, final int textureHeight, final a handler) {
        this(new bk(resourceDomainIn, resourcePathIn), handler);
        this.f = textureWidth;
        this.g = textureHeight;
    }
    
    public bo(final String resourceDomainIn, final String resourcePathIn, final int textureWidth, final int textureHeight) {
        this(resourceDomainIn, resourcePathIn, textureWidth, textureHeight, null);
    }
    
    public bo a(final bl enablePos) {
        this.h = enablePos;
        return this;
    }
    
    public bl c() {
        return this.h;
    }
    
    public bo b(final bl disablePos) {
        this.i = disablePos;
        return this;
    }
    
    public bl d() {
        return this.i;
    }
    
    public bo c(final bl hoverPos) {
        this.j = hoverPos;
        return this;
    }
    
    public bl q() {
        return this.j;
    }
    
    public bo a(final Boolean scale) {
        this.k = scale;
        return this;
    }
    
    public Boolean r() {
        return this.k;
    }
    
    public void a(final aA tooltip) {
        this.l = tooltip;
    }
    
    @Override
    public K c(final int hoveredMillis) {
        return this.l;
    }
    
    @Override
    protected void d_() {
        if (this.i() == 0 && this.e() == 0) {
            this.b(this.f, this.g);
        }
    }
    
    @Override
    public void b(final int width, final int height) {
        super.b(width, height);
    }
    
    @Override
    public void a(final int x, final int y, final int width, final int height) {
        this.a(x, y);
        this.b(width, height);
    }
    
    @Override
    public void d(final J viewport, final int lmx, final int lmy) {
        this.e.a();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final boolean hover = this.b(viewport, lmx, lmy);
        final bl texturePos = this.b() ? (hover ? this.j : this.h) : this.i;
        if (texturePos == null) {
            if (this.k) {
                this.b(this.f(), this.g(), this.i(), this.e());
            }
            else {
                this.c(this.f(), this.g());
            }
        }
        else if (this.k) {
            this.a(texturePos, this.f(), this.g(), this.i(), this.e());
        }
        else {
            this.a(texturePos, this.f(), this.g());
        }
    }
    
    protected void c(final int xPos, final int yPos) {
        GuiScreen.func_146110_a(xPos, yPos, 0.0f, 0.0f, this.f, this.g, (float)this.f, (float)this.g);
    }
    
    protected void b(final int xPos, final int yPos, final int width, final int height) {
        GuiScreen.func_152125_a(xPos, yPos, 0.0f, 0.0f, this.f, this.g, width, height, (float)this.f, (float)this.g);
    }
    
    protected void a(final bl image, final int xPos, final int yPos) {
        GuiScreen.func_146110_a(xPos, yPos, (float)image.a, (float)image.b, image.c, image.d, (float)this.f, (float)this.g);
    }
    
    protected void a(final bl image, final int xPos, final int yPos, final int width, final int height) {
        GuiScreen.func_152125_a(xPos, yPos, (float)image.a, (float)image.b, image.c, image.d, width, height, (float)this.f, (float)this.g);
    }
}
