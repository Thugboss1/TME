// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.elements;

import net.minecraft.client.renderer.GlStateManager;
import forestry.core.gui.buttons.StandardButtonTextureSets;
import forestry.core.utils.SoundUtil;
import forestry.api.gui.events.GuiEvent;
import forestry.core.gui.Drawable;
import java.util.function.Consumer;

public class ButtonElement extends GuiElement
{
    private final Consumer<ButtonElement> onClicked;
    private final Drawable[] textures;
    private boolean enabled;
    
    public ButtonElement(final int xPos, final int yPos, final int width, final int height, final Drawable disabledDrawable, final Drawable enabledDrawable, final Consumer<ButtonElement> onClicked) {
        this(xPos, yPos, width, height, disabledDrawable, enabledDrawable, enabledDrawable, onClicked);
    }
    
    public ButtonElement(final int xPos, final int yPos, final int width, final int height, final Drawable disabledDrawable, final Drawable enabledDrawable, final Drawable mouseOverDrawable, final Consumer<ButtonElement> onClicked) {
        super(xPos, yPos, width, height);
        this.textures = new Drawable[3];
        this.enabled = true;
        this.onClicked = onClicked;
        this.textures[0] = disabledDrawable;
        this.textures[1] = enabledDrawable;
        this.textures[2] = mouseOverDrawable;
        this.addSelfEventHandler(GuiEvent.DownEvent.class, event -> {
            if (!(!this.enabled)) {
                this.onPressed();
                SoundUtil.playButtonClick();
            }
        });
    }
    
    public ButtonElement(final int xPos, final int yPos, final Drawable drawable, final Consumer<ButtonElement> onClicked) {
        super(xPos, yPos, drawable.uWidth, drawable.vHeight);
        this.textures = new Drawable[3];
        this.enabled = true;
        this.onClicked = onClicked;
        for (int i = 0; i < 3; ++i) {
            this.textures[i] = new Drawable(drawable.textureLocation, drawable.u, drawable.v + drawable.vHeight * i, drawable.uWidth, drawable.vHeight);
        }
        this.addSelfEventHandler(GuiEvent.DownEvent.class, event -> {
            if (!(!this.enabled)) {
                this.onPressed();
                SoundUtil.playButtonClick();
            }
        });
    }
    
    public ButtonElement(final int xPos, final int yPos, final StandardButtonTextureSets textureSets, final Consumer<ButtonElement> onClicked) {
        super(xPos, yPos, textureSets.getWidth(), textureSets.getHeight());
        this.textures = new Drawable[3];
        this.enabled = true;
        this.onClicked = onClicked;
        for (int i = 0; i < 3; ++i) {
            this.textures[i] = new Drawable(textureSets.getTexture(), textureSets.getX(), textureSets.getY() + textureSets.getHeight() * i, textureSets.getWidth(), textureSets.getHeight());
        }
        this.addSelfEventHandler(GuiEvent.DownEvent.class, event -> {
            if (!(!this.enabled)) {
                this.onPressed();
                SoundUtil.playButtonClick();
            }
        });
    }
    
    @Override
    public void drawElement(final int mouseX, final int mouseY) {
        GlStateManager.func_179141_d();
        final boolean mouseOver = this.isMouseOver();
        final int hoverState = this.getHoverState(mouseOver);
        final Drawable drawable = this.textures[hoverState];
        drawable.draw(0, 0);
        GlStateManager.func_179118_c();
    }
    
    public boolean canMouseOver() {
        return true;
    }
    
    @Override
    public boolean isEnabled() {
        return this.enabled;
    }
    
    public void setEnabled(final boolean enabled) {
        this.enabled = enabled;
    }
    
    protected int getHoverState(final boolean mouseOver) {
        int i = 1;
        if (!this.enabled) {
            i = 0;
        }
        else if (mouseOver) {
            i = 2;
        }
        return i;
    }
    
    public void onPressed() {
        this.onClicked.accept(this);
    }
}
