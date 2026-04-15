// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.client.gui.component.impl;

import io.github.phantamanta44.libnine.util.world.IRedstoneControllable;
import io.github.phantamanta44.libnine.util.render.TextureRegion;
import io.github.phantamanta44.libnine.client.gui.component.GuiComponent;

public class GuiComponentRedstoneControl extends GuiComponent
{
    private final TextureRegion bg;
    private final TextureRegion bgHover;
    private final TextureRegion ignored;
    private final TextureRegion direct;
    private final TextureRegion inverted;
    private final int innerX;
    private final int innerY;
    private final String descIgnored;
    private final String descDirect;
    private final String descInverted;
    private final IRedstoneControllable target;
    
    public GuiComponentRedstoneControl(final int x, final int y, final TextureRegion bg, final TextureRegion bgHover, final TextureRegion ignored, final TextureRegion direct, final TextureRegion inverted, final int offsetX, final int offsetY, final String descIgnored, final String descDirect, final String descInverted, final IRedstoneControllable target) {
        super(x, y, bg.getWidth(), bg.getHeight());
        this.bg = bg;
        this.bgHover = bgHover;
        this.ignored = ignored;
        this.direct = direct;
        this.inverted = inverted;
        this.innerX = x + offsetX;
        this.innerY = y + offsetY;
        this.descIgnored = descIgnored;
        this.descDirect = descDirect;
        this.descInverted = descInverted;
        this.target = target;
    }
    
    @Override
    public void render(final float partialTicks, final int mX, final int mY, final boolean mouseOver) {
        (mouseOver ? this.bgHover : this.bg).draw(this.x, this.y, this.width, this.height);
        switch (this.target.getRedstoneBehaviour()) {
            case IGNORED: {
                this.ignored.draw(this.innerX, this.innerY, this.width, this.height);
                break;
            }
            case DIRECT: {
                this.direct.draw(this.innerX, this.innerY, this.width, this.height);
                break;
            }
            case INVERTED: {
                this.inverted.draw(this.innerX, this.innerY, this.width, this.height);
                break;
            }
        }
    }
    
    @Override
    public void renderTooltip(final float partialTicks, final int mX, final int mY) {
        switch (this.target.getRedstoneBehaviour()) {
            case IGNORED: {
                this.drawTooltip(this.descIgnored, mX, mY);
                break;
            }
            case DIRECT: {
                this.drawTooltip(this.descDirect, mX, mY);
                break;
            }
            case INVERTED: {
                this.drawTooltip(this.descInverted, mX, mY);
                break;
            }
        }
    }
    
    @Override
    public boolean onClick(final int mX, final int mY, final int button, final boolean mouseOver) {
        return mouseOver;
    }
}
