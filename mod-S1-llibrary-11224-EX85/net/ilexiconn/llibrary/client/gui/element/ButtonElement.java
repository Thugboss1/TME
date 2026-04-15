// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.element;

import net.minecraft.client.gui.FontRenderer;
import net.ilexiconn.llibrary.LLibrary;
import java.util.function.Function;
import net.ilexiconn.llibrary.client.gui.element.color.ColorScheme;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ButtonElement<T extends IElementGUI> extends Element<T>
{
    public static final ColorScheme CLOSE;
    protected String text;
    protected Function<ButtonElement<T>, Boolean> function;
    
    public ButtonElement(final T gui, final String text, final float posX, final float posY, final int width, final int height, final Function<ButtonElement<T>, Boolean> function) {
        super(gui, posX, posY, width, height);
        this.text = text;
        this.function = function;
    }
    
    @Override
    public void render(final float mouseX, final float mouseY, final float partialTicks) {
        this.drawRectangle(this.getPosX(), this.getPosY(), this.getWidth(), this.getHeight(), (this.isEnabled() && this.isSelected(mouseX, mouseY)) ? this.getColorScheme().getSecondaryColor() : this.getColorScheme().getPrimaryColor());
        final FontRenderer fontRenderer = this.gui.getFontRenderer();
        fontRenderer.func_175065_a(this.text, this.getPosX() + this.getWidth() / 2 - fontRenderer.func_78256_a(this.text) / 2, this.getPosY() + this.getHeight() / 2 - fontRenderer.field_78288_b / 2, LLibrary.CONFIG.getTextColor(), false);
    }
    
    @Override
    public boolean mouseClicked(final float mouseX, final float mouseY, final int button) {
        if (this.isSelected(mouseX, mouseY)) {
            if (this.function.apply(this)) {
                this.gui.playClickSound();
            }
            return true;
        }
        return false;
    }
    
    static {
        CLOSE = ColorScheme.create(() -> LLibrary.CONFIG.getDarkAccentColor(), () -> -2078905);
    }
}
