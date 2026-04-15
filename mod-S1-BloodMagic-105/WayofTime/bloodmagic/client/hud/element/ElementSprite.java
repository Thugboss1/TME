// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.hud.element;

import net.minecraft.client.gui.ScaledResolution;
import WayofTime.bloodmagic.client.Sprite;

public class ElementSprite extends HUDElement
{
    private final Sprite sprite;
    
    public ElementSprite(final Sprite sprite) {
        super(sprite.getTextureWidth(), sprite.getTextureHeight());
        this.sprite = sprite;
    }
    
    @Override
    public void draw(final ScaledResolution resolution, final float partialTicks, final int drawX, final int drawY) {
        this.sprite.draw(drawX, drawY);
    }
}
