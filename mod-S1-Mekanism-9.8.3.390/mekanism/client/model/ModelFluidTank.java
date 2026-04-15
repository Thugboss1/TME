// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.model;

import mekanism.client.render.MekanismRenderer;
import net.minecraft.client.renderer.GlStateManager;
import mekanism.common.tier.FluidTankTier;
import net.minecraft.client.model.ModelRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class ModelFluidTank extends ModelBase
{
    ModelRenderer Base;
    ModelRenderer PoleFL;
    ModelRenderer PoleLB;
    ModelRenderer PoleBR;
    ModelRenderer PoleRF;
    ModelRenderer Top;
    ModelRenderer FrontGlass;
    ModelRenderer BackGlass;
    ModelRenderer RightGlass;
    ModelRenderer LeftGlass;
    
    public ModelFluidTank() {
        this.field_78090_t = 128;
        this.field_78089_u = 128;
        (this.Base = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 12, 1, 12);
        this.Base.func_78793_a(-6.0f, 23.0f, -6.0f);
        this.Base.func_78787_b(128, 128);
        this.Base.field_78809_i = true;
        this.setRotation(this.Base, 0.0f, 0.0f, 0.0f);
        (this.PoleFL = new ModelRenderer((ModelBase)this, 48, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 14, 1);
        this.PoleFL.func_78793_a(5.0f, 9.0f, -6.0f);
        this.PoleFL.func_78787_b(128, 128);
        this.PoleFL.field_78809_i = true;
        this.setRotation(this.PoleFL, 0.0f, 0.0f, 0.0f);
        (this.PoleLB = new ModelRenderer((ModelBase)this, 48, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 14, 1);
        this.PoleLB.func_78793_a(5.0f, 9.0f, 5.0f);
        this.PoleLB.func_78787_b(128, 128);
        this.PoleLB.field_78809_i = true;
        this.setRotation(this.PoleLB, 0.0f, 0.0f, 0.0f);
        (this.PoleBR = new ModelRenderer((ModelBase)this, 48, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 14, 1);
        this.PoleBR.func_78793_a(-6.0f, 9.0f, 5.0f);
        this.PoleBR.func_78787_b(128, 128);
        this.PoleBR.field_78809_i = true;
        this.setRotation(this.PoleBR, 0.0f, 0.0f, 0.0f);
        (this.PoleRF = new ModelRenderer((ModelBase)this, 48, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 14, 1);
        this.PoleRF.func_78793_a(-6.0f, 9.0f, -6.0f);
        this.PoleRF.func_78787_b(128, 128);
        this.PoleRF.field_78809_i = true;
        this.setRotation(this.PoleRF, 0.0f, 0.0f, 0.0f);
        (this.Top = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 12, 1, 12);
        this.Top.func_78793_a(-6.0f, 8.0f, -6.0f);
        this.Top.func_78787_b(128, 128);
        this.Top.field_78809_i = true;
        this.setRotation(this.Top, 0.0f, 0.0f, 0.0f);
        (this.FrontGlass = new ModelRenderer((ModelBase)this, 0, 13)).func_78789_a(0.0f, 0.0f, 0.0f, 10, 14, 1);
        this.FrontGlass.func_78793_a(-5.0f, 9.0f, -6.0f);
        this.FrontGlass.func_78787_b(128, 128);
        this.FrontGlass.field_78809_i = true;
        this.setRotation(this.FrontGlass, 0.0f, 0.0f, 0.0f);
        (this.BackGlass = new ModelRenderer((ModelBase)this, 0, 28)).func_78789_a(0.0f, 0.0f, 3.0f, 10, 14, 1);
        this.BackGlass.func_78793_a(-5.0f, 9.0f, 2.0f);
        this.BackGlass.func_78787_b(128, 128);
        this.BackGlass.field_78809_i = true;
        this.setRotation(this.BackGlass, 0.0f, 0.0f, 0.0f);
        (this.RightGlass = new ModelRenderer((ModelBase)this, 22, 13)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 14, 10);
        this.RightGlass.func_78793_a(-6.0f, 9.0f, -5.0f);
        this.RightGlass.func_78787_b(128, 128);
        this.RightGlass.field_78809_i = true;
        this.setRotation(this.RightGlass, 0.0f, 0.0f, 0.0f);
        (this.LeftGlass = new ModelRenderer((ModelBase)this, 22, 37)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 14, 10);
        this.LeftGlass.func_78793_a(5.0f, 9.0f, -5.0f);
        this.LeftGlass.func_78787_b(128, 128);
        this.LeftGlass.field_78809_i = true;
        this.setRotation(this.LeftGlass, 0.0f, 0.0f, 0.0f);
    }
    
    public void render(final float size, final FluidTankTier tier) {
        this.Base.func_78785_a(size);
        this.PoleFL.func_78785_a(size);
        this.PoleLB.func_78785_a(size);
        this.PoleBR.func_78785_a(size);
        this.PoleRF.func_78785_a(size);
        this.Top.func_78785_a(size);
        GlStateManager.func_179103_j(7425);
        GlStateManager.func_179118_c();
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        MekanismRenderer.color(tier.getBaseTier());
        this.FrontGlass.func_78785_a(size);
        this.BackGlass.func_78785_a(size);
        this.RightGlass.func_78785_a(size);
        this.LeftGlass.func_78785_a(size);
        MekanismRenderer.resetColor();
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
    }
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
}
