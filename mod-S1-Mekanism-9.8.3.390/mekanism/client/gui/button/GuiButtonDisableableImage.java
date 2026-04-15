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
public class GuiButtonDisableableImage extends GuiButton
{
    private final ResourceLocation resourceLocation;
    private final int xTexStart;
    private final int yTexStart;
    private final int hoverOffset;
    private final int disabledOffset;
    
    public GuiButtonDisableableImage(final int id, final int x, final int y, final int width, final int height, final int offsetX, final int offsetY, final int hoverOffset, final ResourceLocation resource) {
        this(id, x, y, width, height, offsetX, offsetY, hoverOffset, 0, resource);
    }
    
    public GuiButtonDisableableImage(final int id, final int x, final int y, final int width, final int height, final int offsetX, final int offsetY, final int hoverOffset, final int disabledOffset, final ResourceLocation resource) {
        super(id, x, y, width, height, "");
        this.xTexStart = offsetX;
        this.yTexStart = offsetY;
        this.hoverOffset = hoverOffset;
        this.disabledOffset = disabledOffset;
        this.resourceLocation = resource;
    }
    
    public void func_191745_a(@Nonnull final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m) {
            MekanismRenderer.resetColor();
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
            mc.func_110434_K().func_110577_a(this.resourceLocation);
            GlStateManager.func_179097_i();
            int j = this.yTexStart;
            if (!this.field_146124_l) {
                j += this.disabledOffset;
            }
            else if (this.field_146123_n) {
                j += this.hoverOffset;
            }
            this.func_73729_b(this.field_146128_h, this.field_146129_i, this.xTexStart, j, this.field_146120_f, this.field_146121_g);
            GlStateManager.func_179126_j();
        }
    }
}
