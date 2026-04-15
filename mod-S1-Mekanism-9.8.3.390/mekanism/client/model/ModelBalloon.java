// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.model;

import mekanism.client.render.MekanismRenderer;
import net.minecraft.client.renderer.GlStateManager;
import mekanism.api.EnumColor;
import net.minecraft.client.model.ModelRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class ModelBalloon extends ModelBase
{
    ModelRenderer Balloon2;
    ModelRenderer Balloon1;
    ModelRenderer Balloon3;
    ModelRenderer Balloonnub;
    ModelRenderer String;
    
    public ModelBalloon() {
        this.field_78090_t = 64;
        this.field_78089_u = 32;
        (this.Balloon2 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(-2.5f, -2.0f, -2.0f, 5, 4, 4);
        this.Balloon2.func_78793_a(0.0f, 0.0f, 0.0f);
        this.Balloon2.func_78787_b(64, 32);
        this.Balloon2.field_78809_i = true;
        this.setRotation(this.Balloon2, 0.0f, 0.0f, 0.0f);
        (this.Balloon1 = new ModelRenderer((ModelBase)this, 0, 8)).func_78789_a(-2.0f, -2.0f, -2.5f, 4, 4, 5);
        this.Balloon1.func_78793_a(0.0f, 0.0f, 0.0f);
        this.Balloon1.func_78787_b(64, 32);
        this.Balloon1.field_78809_i = true;
        this.setRotation(this.Balloon1, 0.0f, 0.0f, 0.0f);
        (this.Balloon3 = new ModelRenderer((ModelBase)this, 18, 0)).func_78789_a(-2.0f, -2.5f, -2.0f, 4, 5, 4);
        this.Balloon3.func_78793_a(0.0f, 0.0f, 0.0f);
        this.Balloon3.func_78787_b(64, 32);
        this.Balloon3.field_78809_i = true;
        this.setRotation(this.Balloon3, 0.0f, 0.0f, 0.0f);
        (this.Balloonnub = new ModelRenderer((ModelBase)this, 18, 9)).func_78789_a(-0.5f, 2.5f, -0.5f, 1, 1, 1);
        this.Balloonnub.func_78793_a(0.0f, 0.0f, 0.0f);
        this.Balloonnub.func_78787_b(64, 32);
        this.Balloonnub.field_78809_i = true;
        this.setRotation(this.Balloonnub, 0.0f, 0.0f, 0.0f);
        (this.String = new ModelRenderer((ModelBase)this, 34, 0)).func_78789_a(-0.5f, 3.5f, -0.5f, 1, 11, 1);
        this.String.func_78793_a(0.0f, 0.0f, 0.0f);
        this.String.func_78787_b(64, 32);
        this.String.field_78809_i = true;
        this.setRotation(this.String, 0.0f, 0.0f, 0.0f);
    }
    
    public void render(final float size, final EnumColor color) {
        GlStateManager.func_179094_E();
        MekanismRenderer.color(color);
        GlStateManager.func_179152_a(1.5f, 1.5f, 1.5f);
        GlStateManager.func_179109_b(0.0f, -0.07f, 0.0f);
        this.Balloon2.func_78785_a(size);
        this.Balloon1.func_78785_a(size);
        this.Balloon3.func_78785_a(size);
        this.Balloonnub.func_78785_a(size);
        MekanismRenderer.resetColor();
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a(0.2f, 1.0f, 0.2f);
        this.String.func_78785_a(size);
        GlStateManager.func_179121_F();
    }
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
}
