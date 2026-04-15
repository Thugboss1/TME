// 
// Decompiled by Procyon v0.6.0
// 

package org.rhino.vkfeed.gui;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.OpenGlHelper;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiButton;

@SideOnly(Side.CLIENT)
public class GuiBtnIgnore extends GuiButton
{
    private final ResourceLocation resourceLocation;
    private boolean checked;
    
    public GuiBtnIgnore(final int id, final int x, final int y, final boolean checked, final ResourceLocation resourceLocation) {
        super(id, x, y, "");
        this.field_146120_f = 8;
        this.field_146121_g = 8;
        this.resourceLocation = resourceLocation;
        this.checked = checked;
    }
    
    public boolean isChecked() {
        return this.checked;
    }
    
    public void setChecked(final boolean checked) {
        this.checked = checked;
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m && this.checked) {
            mc.func_110434_K().func_110577_a(this.resourceLocation);
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
            final int k = this.func_146114_a(this.field_146123_n);
            GL11.glEnable(3042);
            OpenGlHelper.func_148821_a(770, 771, 1, 0);
            GL11.glBlendFunc(770, 771);
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder b = tessellator.func_178180_c();
            b.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            b.func_181662_b((double)(this.field_146128_h + 0), (double)(this.field_146129_i + this.field_146121_g), (double)this.field_73735_i).func_187315_a(0.0, 1.0).func_181675_d();
            b.func_181662_b((double)(this.field_146128_h + this.field_146120_f), (double)(this.field_146129_i + this.field_146121_g), (double)this.field_73735_i).func_187315_a(1.0, 1.0).func_181675_d();
            b.func_181662_b((double)(this.field_146128_h + this.field_146120_f), (double)(this.field_146129_i + 0), (double)this.field_73735_i).func_187315_a(1.0, 0.0).func_181675_d();
            b.func_181662_b((double)(this.field_146128_h + 0), (double)(this.field_146129_i + 0), (double)this.field_73735_i).func_187315_a(0.0, 0.0).func_181675_d();
            tessellator.func_78381_a();
            this.func_146119_b(mc, mouseX, mouseY);
        }
    }
}
