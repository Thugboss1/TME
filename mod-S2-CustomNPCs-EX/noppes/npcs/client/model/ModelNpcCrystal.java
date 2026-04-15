// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.model;

import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelNpcCrystal extends ModelBase
{
    private ModelRenderer field_41057_g;
    private ModelRenderer field_41058_h;
    private ModelRenderer field_41059_i;
    float ticks;
    
    public ModelNpcCrystal(final float par1) {
        this.field_41058_h = new ModelRenderer((ModelBase)this, "glass");
        this.field_41058_h.func_78784_a(0, 0).func_78789_a(-4.0f, -4.0f, -4.0f, 8, 8, 8);
        this.field_41057_g = new ModelRenderer((ModelBase)this, "cube");
        this.field_41057_g.func_78784_a(32, 0).func_78789_a(-4.0f, -4.0f, -4.0f, 8, 8, 8);
        this.field_41059_i = new ModelRenderer((ModelBase)this, "base");
        this.field_41059_i.func_78784_a(0, 16).func_78789_a(-6.0f, 16.0f, -6.0f, 12, 4, 12);
    }
    
    public void func_78086_a(final EntityLivingBase par1EntityLiving, final float f6, final float f5, final float par9) {
        this.ticks = par9;
    }
    
    public void func_78088_a(final Entity par1Entity, final float par2, float par3, float par4, final float par5, final float par6, final float par7) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a(2.0f, 2.0f, 2.0f);
        GlStateManager.func_179109_b(0.0f, -0.5f, 0.0f);
        this.field_41059_i.func_78785_a(par7);
        final float f = par1Entity.field_70173_aa + this.ticks;
        float f2 = MathHelper.func_76126_a(f * 0.2f) / 2.0f + 0.5f;
        f2 += f2 * f2;
        par3 = f * 3.0f;
        par4 = f2 * 0.2f;
        GlStateManager.func_179114_b(par3, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179109_b(0.0f, 0.1f + par4, 0.0f);
        GlStateManager.func_179114_b(60.0f, 0.7071f, 0.0f, 0.7071f);
        this.field_41058_h.func_78785_a(par7);
        final float sca = 0.875f;
        GlStateManager.func_179152_a(sca, sca, sca);
        GlStateManager.func_179114_b(60.0f, 0.7071f, 0.0f, 0.7071f);
        GlStateManager.func_179114_b(par3, 0.0f, 1.0f, 0.0f);
        this.field_41058_h.func_78785_a(par7);
        GlStateManager.func_179152_a(sca, sca, sca);
        GlStateManager.func_179114_b(60.0f, 0.7071f, 0.0f, 0.7071f);
        GlStateManager.func_179114_b(par3, 0.0f, 1.0f, 0.0f);
        this.field_41057_g.func_78785_a(par7);
        GlStateManager.func_179121_F();
    }
}
