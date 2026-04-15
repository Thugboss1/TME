// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.model;

import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;
import java.awt.Color;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelHourglass extends ModelBase
{
    public ModelRenderer top;
    public ModelRenderer glassT;
    public ModelRenderer ring;
    public ModelRenderer glassB;
    public ModelRenderer bottom;
    public ModelRenderer sandT;
    public ModelRenderer sandB;
    
    public ModelHourglass() {
        this.field_78090_t = 64;
        this.field_78089_u = 32;
        (this.top = new ModelRenderer((ModelBase)this, 20, 0)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.top.func_78790_a(-3.0f, -6.5f, -3.0f, 6, 1, 6, 0.0f);
        (this.glassT = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.glassT.func_78790_a(-2.5f, -5.5f, -2.5f, 5, 5, 5, 0.0f);
        (this.ring = new ModelRenderer((ModelBase)this, 0, 20)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.ring.func_78790_a(-1.5f, -0.5f, -1.5f, 3, 1, 3, 0.0f);
        (this.glassB = new ModelRenderer((ModelBase)this, 0, 10)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.glassB.func_78790_a(-2.5f, 0.5f, -2.5f, 5, 5, 5, 0.0f);
        (this.bottom = new ModelRenderer((ModelBase)this, 20, 7)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.bottom.func_78790_a(-3.0f, 5.5f, -3.0f, 6, 1, 6, 0.0f);
        (this.sandT = new ModelRenderer((ModelBase)this, 20, 14)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.sandT.func_78790_a(0.0f, 0.0f, 0.0f, 4, 4, 4, 0.0f);
        (this.sandB = new ModelRenderer((ModelBase)this, 20, 14)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.sandB.func_78790_a(0.0f, 0.0f, 0.0f, 4, 4, 4, 0.0f);
    }
    
    public void render(float fract1, float fract2, final boolean flip, final int color) {
        if (flip) {
            final float fract3 = fract1;
            fract1 = fract2;
            fract2 = fract3;
        }
        final float f = 0.0625f;
        this.ring.func_78785_a(f);
        this.top.func_78785_a(f);
        this.bottom.func_78785_a(f);
        final Color c = new Color(color);
        GL11.glColor3ub((byte)c.getRed(), (byte)c.getGreen(), (byte)c.getBlue());
        GL11.glPushAttrib(4096);
        GlStateManager.func_179101_C();
        GlStateManager.func_179108_z();
        if (fract1 > 0.0f) {
            GlStateManager.func_179094_E();
            if (flip) {
                GlStateManager.func_179109_b(-2.0f * f, 1.0f * f, -2.0f * f);
            }
            else {
                GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179109_b(-2.0f * f, -5.0f * f, -2.0f * f);
            }
            GlStateManager.func_179152_a(1.0f, fract1, 1.0f);
            this.sandT.func_78785_a(f);
            GlStateManager.func_179121_F();
        }
        if (fract2 > 0.0f) {
            GlStateManager.func_179094_E();
            if (flip) {
                GlStateManager.func_179109_b(-2.0f * f, -5.0f * f, -2.0f * f);
            }
            else {
                GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179109_b(-2.0f * f, 1.0f * f, -2.0f * f);
            }
            GlStateManager.func_179152_a(1.0f, fract2, 1.0f);
            this.sandB.func_78785_a(f);
            GlStateManager.func_179121_F();
        }
        GL11.glPopAttrib();
        GL11.glColor3ub((byte)(-1), (byte)(-1), (byte)(-1));
        this.glassT.func_78785_a(f);
        this.glassB.func_78785_a(f);
    }
}
