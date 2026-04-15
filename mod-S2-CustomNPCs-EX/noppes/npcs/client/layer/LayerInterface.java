// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.layer;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import noppes.npcs.client.ClientProxy;
import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.ModelPartData;
import net.minecraft.client.model.ModelBiped;
import noppes.npcs.ModelData;
import noppes.npcs.entity.EntityCustomNpc;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

public abstract class LayerInterface implements LayerRenderer
{
    protected RenderLiving render;
    protected EntityCustomNpc npc;
    protected ModelData playerdata;
    public ModelBiped model;
    
    public LayerInterface(final RenderLiving render) {
        this.render = render;
        this.model = (ModelBiped)render.func_177087_b();
    }
    
    public void setColor(final ModelPartData data, final EntityLivingBase entity) {
    }
    
    public void preRender(final ModelPartData data) {
        if (data.playerTexture) {
            ClientProxy.bindTexture(this.npc.textureLocation);
        }
        else {
            ClientProxy.bindTexture(data.getResource());
        }
        if (this.npc.field_70737_aN > 0 || this.npc.field_70725_aQ > 0) {
            return;
        }
        int color = data.color;
        if (this.npc.display.getTint() != 16777215) {
            if (data.color != 16777215) {
                color = this.blend(data.color, this.npc.display.getTint(), 0.5f);
            }
            else {
                color = this.npc.display.getTint();
            }
        }
        final float red = (color >> 16 & 0xFF) / 255.0f;
        final float green = (color >> 8 & 0xFF) / 255.0f;
        final float blue = (color & 0xFF) / 255.0f;
        GlStateManager.func_179131_c(red, green, blue, this.npc.func_82150_aj() ? 0.15f : 0.99f);
    }
    
    private int blend(final int color1, final int color2, final float ratio) {
        if (ratio >= 1.0f) {
            return color2;
        }
        if (ratio <= 0.0f) {
            return color1;
        }
        final int aR = (color1 & 0xFF0000) >> 16;
        final int aG = (color1 & 0xFF00) >> 8;
        final int aB = color1 & 0xFF;
        final int bR = (color2 & 0xFF0000) >> 16;
        final int bG = (color2 & 0xFF00) >> 8;
        final int bB = color2 & 0xFF;
        final int R = (int)(aR + (bR - aR) * ratio);
        final int G = (int)(aG + (bG - aG) * ratio);
        final int B = (int)(aB + (bB - aB) * ratio);
        return R << 16 | G << 8 | B;
    }
    
    public void func_177141_a(final EntityLivingBase entity, final float par2, final float par3, final float par8, final float par4, final float par5, final float par6, final float par7) {
        this.npc = (EntityCustomNpc)entity;
        if (this.npc.func_98034_c((EntityPlayer)Minecraft.func_71410_x().field_71439_g)) {
            return;
        }
        this.playerdata = this.npc.modelData;
        this.model = (ModelBiped)this.render.func_177087_b();
        this.rotate(par2, par3, par4, par5, par6, par7);
        GlStateManager.func_179094_E();
        if (entity.func_82150_aj()) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.15f);
            GlStateManager.func_179132_a(false);
            GlStateManager.func_179147_l();
            GlStateManager.func_179112_b(770, 771);
            GlStateManager.func_179092_a(516, 0.003921569f);
        }
        if (this.npc.field_70737_aN > 0 || this.npc.field_70725_aQ > 0) {
            GlStateManager.func_179131_c(1.0f, 0.0f, 0.0f, 0.3f);
        }
        if (this.npc.func_70093_af()) {
            GlStateManager.func_179109_b(0.0f, 0.2f, 0.0f);
        }
        GlStateManager.func_179091_B();
        this.render(par2, par3, par4, par5, par6, par7);
        GlStateManager.func_179101_C();
        if (entity.func_82150_aj()) {
            GlStateManager.func_179084_k();
            GlStateManager.func_179092_a(516, 0.1f);
            GlStateManager.func_179132_a(true);
        }
        GlStateManager.func_179121_F();
    }
    
    public void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
    
    public boolean func_177142_b() {
        return false;
    }
    
    public abstract void render(final float p0, final float p1, final float p2, final float p3, final float p4, final float p5);
    
    public abstract void rotate(final float p0, final float p1, final float p2, final float p3, final float p4, final float p5);
}
