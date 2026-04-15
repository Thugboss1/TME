// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.buttons;

import net.minecraft.client.Minecraft;
import forestry.core.gui.Drawable;
import net.minecraft.client.gui.GuiButton;

public class GuiToggleButton extends GuiButton
{
    private final Drawable[] textures;
    
    public GuiToggleButton(final int buttonId, final int x, final int y, final int widthIn, final int heightIn, final Drawable drawable) {
        super(buttonId, x, y, widthIn, heightIn, "");
        this.textures = new Drawable[3];
        for (int i = 0; i < 3; ++i) {
            this.textures[i] = new Drawable(drawable.textureLocation, drawable.u, drawable.v + drawable.vHeight * i, drawable.uWidth, drawable.vHeight);
        }
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
        final int hoverState = this.func_146114_a(this.field_146123_n);
        final Drawable drawable = this.textures[hoverState];
        drawable.draw(this.field_146128_h, this.field_146129_i);
    }
}
