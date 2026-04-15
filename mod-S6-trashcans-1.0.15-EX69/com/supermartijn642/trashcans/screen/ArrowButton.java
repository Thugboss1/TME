// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans.screen;

import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.client.renderer.GlStateManager;
import com.supermartijn642.core.gui.ScreenUtils;
import net.minecraft.util.ResourceLocation;
import com.supermartijn642.core.gui.widget.AbstractButtonWidget;

public class ArrowButton extends AbstractButtonWidget
{
    private final ResourceLocation BUTTONS;
    private final boolean left;
    
    public ArrowButton(final int x, final int y, final boolean left, final Runnable onPress) {
        super(x, y, 11, 17, onPress);
        this.BUTTONS = new ResourceLocation("trashcans", "textures/arrow_buttons.png");
        this.left = left;
    }
    
    public void render(final int i, final int i1, final float v) {
        ScreenUtils.bindTexture(this.BUTTONS);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ScreenUtils.drawTexture((float)this.x, (float)this.y, (float)this.width, (float)this.height, this.left ? 0.5f : 0.0f, (this.active ? (this.hovered ? 1 : 0) : 2) / 3.0f, 0.5f, 0.33333334f);
    }
    
    protected ITextComponent getNarrationMessage() {
        return (ITextComponent)new TextComponentTranslation("trashcans.gui.arrow." + (this.left ? "left" : "right"), new Object[0]);
    }
}
