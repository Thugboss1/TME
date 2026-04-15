// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.button;

import net.minecraft.client.renderer.GlStateManager;
import mekanism.client.render.MekanismRenderer;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiButton;

@SideOnly(Side.CLIENT)
public class GuiButtonSeismicReader extends GuiButton
{
    private final ResourceLocation resourceLocation;
    private final int offsetX;
    private final int offsetY;
    
    public GuiButtonSeismicReader(final int id, final int x, final int y, final int width, final int height, final int offsetX, final int offsetY, final ResourceLocation resource) {
        super(id, x, y, width, height, "");
        this.resourceLocation = resource;
        this.offsetX = offsetX;
        this.offsetY = offsetY;
    }
    
    public void func_191745_a(@Nonnull final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m) {
            MekanismRenderer.resetColor();
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
            mc.func_110434_K().func_110577_a(this.resourceLocation);
            if (!this.field_146124_l) {
                GlStateManager.func_179124_c(0.25f, 0.25f, 0.25f);
            }
            else if (this.field_146123_n) {
                GlStateManager.func_179124_c(0.5f, 0.5f, 1.0f);
            }
            this.func_73729_b(this.field_146128_h, this.field_146129_i, this.offsetX, this.offsetY, this.field_146120_f, this.field_146121_g);
            MekanismRenderer.resetColor();
        }
    }
}
