// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.model;

import mekanism.common.util.MekanismUtils;
import mekanism.client.render.MekanismRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class ModelSecurityDesk extends ModelBase
{
    public static ResourceLocation OVERLAY;
    ModelRenderer deskTop;
    ModelRenderer deskBase;
    ModelRenderer led;
    ModelRenderer monitorBack;
    ModelRenderer keyboard;
    ModelRenderer monitor;
    ModelRenderer standNeck;
    ModelRenderer standBase;
    ModelRenderer deskMiddle;
    ModelRenderer monitorScreen;
    
    public ModelSecurityDesk() {
        this.field_78090_t = 128;
        this.field_78089_u = 64;
        (this.deskTop = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 16, 7, 16);
        this.deskTop.func_78793_a(-8.0f, 11.0f, -8.0f);
        this.deskTop.func_78787_b(128, 64);
        this.deskTop.field_78809_i = true;
        this.setRotation(this.deskTop, 0.0f, 0.0f, 0.0f);
        (this.deskBase = new ModelRenderer((ModelBase)this, 0, 38)).func_78789_a(0.0f, 0.0f, 0.0f, 16, 5, 16);
        this.deskBase.func_78793_a(-8.0f, 19.0f, -8.0f);
        this.deskBase.func_78787_b(128, 64);
        this.deskBase.field_78809_i = true;
        this.setRotation(this.deskBase, 0.0f, 0.0f, 0.0f);
        (this.led = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(12.0f, 4.5f, -1.5f, 1, 1, 1);
        this.led.func_78793_a(-7.0f, 5.0f, 4.0f);
        this.led.func_78787_b(128, 64);
        this.led.field_78809_i = true;
        this.setRotation(this.led, -0.4712389f, 0.0f, 0.0f);
        (this.monitorBack = new ModelRenderer((ModelBase)this, 82, 0)).func_78789_a(1.0f, -3.0f, 0.0f, 12, 6, 1);
        this.monitorBack.func_78793_a(-7.0f, 5.0f, 4.0f);
        this.monitorBack.func_78787_b(128, 64);
        this.monitorBack.field_78809_i = true;
        this.setRotation(this.monitorBack, -0.4712389f, 0.0f, 0.0f);
        (this.keyboard = new ModelRenderer((ModelBase)this, 64, 27)).func_78789_a(0.0f, 0.0f, 0.0f, 10, 1, 5);
        this.keyboard.func_78793_a(-5.0f, 10.5f, -6.0f);
        this.keyboard.func_78787_b(128, 64);
        this.keyboard.field_78809_i = true;
        this.setRotation(this.keyboard, 0.0872665f, 0.0f, 0.0f);
        (this.monitor = new ModelRenderer((ModelBase)this, 64, 10)).func_78789_a(0.0f, -5.0f, -2.0f, 14, 10, 2);
        this.monitor.func_78793_a(-7.0f, 5.0f, 4.0f);
        this.monitor.func_78787_b(128, 64);
        this.monitor.field_78809_i = true;
        this.setRotation(this.monitor, -0.4712389f, 0.0f, 0.0f);
        (this.standNeck = new ModelRenderer((ModelBase)this, 96, 7)).func_78789_a(0.0f, -7.0f, -1.0f, 2, 7, 1);
        this.standNeck.func_78793_a(-1.0f, 10.0f, 6.0f);
        this.standNeck.func_78787_b(128, 64);
        this.standNeck.field_78809_i = true;
        this.setRotation(this.standNeck, 0.0698132f, 0.0f, 0.0f);
        (this.standBase = new ModelRenderer((ModelBase)this, 64, 22)).func_78789_a(0.0f, 0.0f, -4.0f, 8, 1, 4);
        this.standBase.func_78793_a(-4.0f, 10.0f, 6.0f);
        this.standBase.func_78787_b(128, 64);
        this.standBase.field_78809_i = true;
        this.setRotation(this.standBase, 0.1047198f, 0.0f, 0.0f);
        (this.deskMiddle = new ModelRenderer((ModelBase)this, 0, 23)).func_78789_a(0.0f, 0.0f, 0.0f, 14, 1, 14);
        this.deskMiddle.func_78793_a(-7.0f, 18.0f, -7.0f);
        this.deskMiddle.func_78787_b(128, 64);
        this.deskMiddle.field_78809_i = true;
        this.setRotation(this.deskMiddle, 0.0f, 0.0f, 0.0f);
        (this.monitorScreen = new ModelRenderer((ModelBase)this, 64, 33)).func_78789_a(0.5f, -4.5f, -2.01f, 13, 9, 2);
        this.monitorScreen.func_78793_a(-7.0f, 5.0f, 4.0f);
        this.monitorScreen.func_78787_b(128, 64);
        this.monitorScreen.field_78809_i = true;
        this.setRotation(this.monitorScreen, -0.4712389f, 0.0f, 0.0f);
    }
    
    public void render(final float size, final TextureManager manager) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179103_j(7425);
        GlStateManager.func_179118_c();
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        this.doRender(size);
        manager.func_110577_a(ModelSecurityDesk.OVERLAY);
        GlStateManager.func_179152_a(1.001f, 1.001f, 1.001f);
        GlStateManager.func_179109_b(0.0f, -0.0011f, 0.0f);
        final MekanismRenderer.GlowInfo glowInfo = MekanismRenderer.enableGlow();
        this.doRender(size);
        MekanismRenderer.disableGlow(glowInfo);
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179121_F();
    }
    
    private void doRender(final float size) {
        this.deskTop.func_78785_a(size);
        this.deskBase.func_78785_a(size);
        this.led.func_78785_a(size);
        this.monitorBack.func_78785_a(size);
        this.keyboard.func_78785_a(size);
        this.monitor.func_78785_a(size);
        this.standNeck.func_78785_a(size);
        this.standBase.func_78785_a(size);
        this.deskMiddle.func_78785_a(size);
        this.monitorScreen.func_78785_a(size);
    }
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
    
    static {
        ModelSecurityDesk.OVERLAY = MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "SecurityDesk_Overlay.png");
    }
}
