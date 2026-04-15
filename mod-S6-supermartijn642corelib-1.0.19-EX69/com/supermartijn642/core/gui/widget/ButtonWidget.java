// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core.gui.widget;

import net.minecraft.client.Minecraft;
import com.supermartijn642.core.gui.ScreenUtils;
import net.minecraft.util.text.ITextComponent;

public class ButtonWidget extends AbstractButtonWidget
{
    private ITextComponent text;
    
    public ButtonWidget(final int x, final int y, final int width, final int height, final ITextComponent text, final Runnable onPress) {
        super(x, y, width, height, onPress);
        this.text = text;
    }
    
    public void setText(final ITextComponent text) {
        this.text = text;
    }
    
    @Override
    protected ITextComponent getNarrationMessage() {
        return this.text;
    }
    
    @Override
    public void render(final int mouseX, final int mouseY, final float partialTicks) {
        ScreenUtils.drawButtonBackground((float)this.x, (float)this.y, (float)this.width, (float)this.height, (this.active ? (this.isHovered() ? 5 : 0) : 10) / 15.0f);
        ScreenUtils.drawCenteredStringWithShadow(Minecraft.func_71410_x().field_71466_p, this.text, this.x + this.width / 2.0f, this.y + this.height / 2.0f - 5.0f, this.active ? -1 : Integer.MAX_VALUE);
    }
}
