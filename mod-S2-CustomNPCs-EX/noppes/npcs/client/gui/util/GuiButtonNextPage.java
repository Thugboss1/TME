// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.util;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

public class GuiButtonNextPage extends GuiNpcButton
{
    private final boolean field_146151_o;
    private static final String __OBFID = "CL_00000745";
    private static final ResourceLocation field_110405_a;
    
    public GuiButtonNextPage(final int par1, final int par2, final int par3, final boolean par4) {
        super(par1, par2, par3, 23, 13, "");
        this.field_146151_o = par4;
    }
    
    public void func_191745_a(final Minecraft p_146112_1_, final int p_146112_2_, final int p_146112_3_, final float partialTicks) {
        if (this.field_146125_m) {
            final boolean flag = p_146112_2_ >= this.field_146128_h && p_146112_3_ >= this.field_146129_i && p_146112_2_ < this.field_146128_h + this.field_146120_f && p_146112_3_ < this.field_146129_i + this.field_146121_g;
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            p_146112_1_.func_110434_K().func_110577_a(GuiButtonNextPage.field_110405_a);
            int k = 0;
            int l = 192;
            if (flag) {
                k += 23;
            }
            if (!this.field_146151_o) {
                l += 13;
            }
            this.func_73729_b(this.field_146128_h, this.field_146129_i, k, l, 23, 13);
        }
    }
    
    static {
        field_110405_a = new ResourceLocation("textures/gui/book.png");
    }
}
