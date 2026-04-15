// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.hud.element;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.ITextComponent;

public class ElementString extends HUDElement
{
    private ITextComponent[] display;
    
    public ElementString(final ITextComponent... display) {
        super(getMaxStringWidth(display), (Minecraft.func_71410_x().field_71466_p.field_78288_b + 2) * display.length - 2);
        this.display = display;
    }
    
    @Override
    public void draw(final ScaledResolution resolution, final float partialTicks, final int drawX, int drawY) {
        final FontRenderer fontRenderer = Minecraft.func_71410_x().field_71466_p;
        for (final ITextComponent drawText : this.display) {
            fontRenderer.func_175063_a(drawText.func_150254_d(), (float)drawX, (float)drawY, 14737632);
            drawY += fontRenderer.field_78288_b + 2;
        }
    }
    
    private static int getMaxStringWidth(final ITextComponent... display) {
        final FontRenderer fontRenderer = Minecraft.func_71410_x().field_71466_p;
        int maxWidth = 0;
        for (final ITextComponent drawText : display) {
            if (fontRenderer.func_78256_a(drawText.func_150254_d()) > maxWidth) {
                maxWidth = fontRenderer.func_78256_a(drawText.func_150254_d());
            }
        }
        return maxWidth;
    }
}
