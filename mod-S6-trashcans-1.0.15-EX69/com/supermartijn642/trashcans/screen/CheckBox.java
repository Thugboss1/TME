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

public class CheckBox extends AbstractButtonWidget implements IHoverTextWidget
{
    private final ResourceLocation BUTTONS;
    public boolean checked;
    
    public CheckBox(final int x, final int y, final Runnable onPress) {
        super(x, y, 17, 17, onPress);
        this.BUTTONS = new ResourceLocation("trashcans", "textures/checkmarkbox.png");
    }
    
    public void update(final boolean checked) {
        this.checked = checked;
    }
    
    public void render(final int mouseX, final int mouseY, final float partialTicks) {
        ScreenUtils.bindTexture(this.BUTTONS);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ScreenUtils.drawTexture((float)this.x, (float)(this.y - 3), (float)(this.width + 3), (float)(this.height + 3), this.checked ? 0.0f : 0.5f, (this.active ? (this.hovered ? 1 : 0) : 2) / 3.0f, 0.5f, 0.33333334f);
    }
    
    protected ITextComponent getNarrationMessage() {
        return this.getHoverText();
    }
    
    public ITextComponent getHoverText() {
        return (ITextComponent)new TextComponentTranslation("trashcans.gui.energy_trash_can.check." + (this.checked ? "on" : "off"), new Object[0]);
    }
}
