// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.button;

import mekanism.client.render.MekanismRenderer;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import mekanism.api.EnumColor;
import java.util.function.Supplier;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiButton;

@SideOnly(Side.CLIENT)
public class GuiColorButton extends GuiButton
{
    private final Supplier<EnumColor> colorSupplier;
    
    public GuiColorButton(final int id, final int x, final int y, final int width, final int height, final Supplier<EnumColor> colorSupplier) {
        super(id, x, y, width, height, "");
        this.colorSupplier = colorSupplier;
    }
    
    public void func_191745_a(@Nonnull final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m) {
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
            final EnumColor color = this.colorSupplier.get();
            if (color != null) {
                func_73734_a(this.field_146128_h, this.field_146129_i, this.field_146128_h + this.field_146120_f, this.field_146129_i + this.field_146121_g, MekanismRenderer.getColorARGB(color, 1.0f));
                MekanismRenderer.resetColor();
            }
        }
    }
}
