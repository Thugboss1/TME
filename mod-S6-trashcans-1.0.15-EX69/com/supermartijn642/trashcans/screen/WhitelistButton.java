// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans.screen;

import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.client.renderer.GlStateManager;
import com.supermartijn642.core.gui.ScreenUtils;
import net.minecraft.util.ResourceLocation;
import com.supermartijn642.core.gui.widget.IHoverTextWidget;
import com.supermartijn642.core.gui.widget.AbstractButtonWidget;

public class WhitelistButton extends AbstractButtonWidget implements IHoverTextWidget
{
    private final ResourceLocation BUTTONS;
    public boolean white;
    
    public WhitelistButton(final int x, final int y, final Runnable onPress) {
        super(x, y, 20, 20, onPress);
        this.BUTTONS = new ResourceLocation("trashcans", "textures/blacklist_button.png");
        this.white = true;
    }
    
    public void update(final boolean white) {
        this.white = white;
    }
    
    public void render(final int mouseX, final int mouseY, final float partialTicks) {
        ScreenUtils.bindTexture(this.BUTTONS);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ScreenUtils.drawTexture((float)this.x, (float)this.y, (float)this.width, (float)this.height, this.white ? 0.0f : 0.5f, (this.active ? (this.hovered ? 1 : 0) : 2) / 3.0f, 0.5f, 0.33333334f);
    }
    
    protected ITextComponent getNarrationMessage() {
        return this.getHoverText();
    }
    
    public ITextComponent getHoverText() {
        return (ITextComponent)new TextComponentTranslation("trashcans.gui.whitelist." + (this.white ? "on" : "off"), new Object[0]);
    }
}
