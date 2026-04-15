// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element;

import cofh.core.gui.GuiContainerCore;
import net.minecraft.util.ResourceLocation;

public abstract class ElementButtonBase extends ElementBase
{
    public static final ResourceLocation HOVER;
    public static final ResourceLocation ENABLED;
    public static final ResourceLocation DISABLED;
    
    public ElementButtonBase(final GuiContainerCore containerScreen, final int posX, final int posY, final int sizeX, final int sizeY) {
        super(containerScreen, posX, posY, sizeX, sizeY);
    }
    
    @Override
    public boolean onMousePressed(final int mouseX, final int mouseY, final int mouseButton) {
        this.playSound(mouseButton);
        switch (mouseButton) {
            case 0: {
                this.onClick();
                break;
            }
            case 1: {
                this.onRightClick();
                break;
            }
            case 2: {
                this.onMiddleClick();
                break;
            }
        }
        return true;
    }
    
    protected void playSound(final int button) {
        if (button == 0) {
            GuiContainerCore.playClickSound(1.0f);
        }
    }
    
    public void onClick() {
    }
    
    public void onRightClick() {
    }
    
    public void onMiddleClick() {
    }
    
    static {
        HOVER = new ResourceLocation("cofh:textures/gui/elements/button_hover.png");
        ENABLED = new ResourceLocation("cofh:textures/gui/elements/button_enabled.png");
        DISABLED = new ResourceLocation("cofh:textures/gui/elements/button_disabled.png");
    }
}
