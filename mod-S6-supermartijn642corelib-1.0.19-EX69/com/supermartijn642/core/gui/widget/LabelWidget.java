// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core.gui.widget;

import com.supermartijn642.core.gui.ScreenUtils;
import net.minecraft.util.text.ITextComponent;
import java.util.function.Supplier;

public class LabelWidget extends Widget
{
    private final Supplier<ITextComponent> text;
    
    public LabelWidget(final int x, final int y, final int width, final int height, final Supplier<ITextComponent> text) {
        super(x, y, width, height);
        this.text = text;
    }
    
    public LabelWidget(final int x, final int y, final int width, final int height, final ITextComponent text) {
        this(x, y, width, height, () -> text);
    }
    
    @Override
    protected ITextComponent getNarrationMessage() {
        return this.text.get();
    }
    
    @Override
    public void render(final int mouseX, final int mouseY, final float partialTicks) {
        if (this.active) {
            ScreenUtils.fillRect((float)(this.x - 1), (float)(this.y - 1), (float)(this.x + this.width + 1), (float)(this.y + this.height + 1), -6250336);
            ScreenUtils.fillRect((float)this.x, (float)this.y, (float)(this.x + this.width), (float)(this.y + this.height), -12566464);
            ScreenUtils.drawCenteredStringWithShadow(this.text.get(), (float)this.x, (float)(this.y + 2), this.active ? 14737632 : 7368816);
        }
    }
}
