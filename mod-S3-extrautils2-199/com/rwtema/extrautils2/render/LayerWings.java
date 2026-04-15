// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.render;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.GLAllocation;
import com.rwtema.extrautils2.compatibility.CompatClientHelper;
import net.minecraft.client.renderer.Tessellator;
import com.rwtema.extrautils2.utils.MCTimer;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GL11;
import com.rwtema.extrautils2.items.ItemAngelRing;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

public class LayerWings implements LayerRenderer<AbstractClientPlayer>
{
    private static final ResourceLocation[] wing_textures;
    private final RenderPlayer renderPlayer;
    private int displayList;
    
    public LayerWings(final RenderPlayer renderPlayer) {
        this.displayList = 0;
        this.renderPlayer = renderPlayer;
    }
    
    public void doRenderLayer(@Nonnull final AbstractClientPlayer entitylivingbaseIn, final float p_177141_2_, final float p_177141_3_, final float partialTicks, final float p_177141_5_, final float p_177141_6_, final float p_177141_7_, final float scale) {
        final String name = entitylivingbaseIn.func_146103_bH().getName();
        if (ItemAngelRing.clientFlyingPlayers.containsKey((Object)name)) {
            final int tex = ItemAngelRing.clientFlyingPlayers.get((Object)name);
            if (tex <= 0 || tex >= LayerWings.wing_textures.length) {
                return;
            }
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            GL11.glPushMatrix();
            final ModelRenderer bipedBody = this.renderPlayer.func_177087_b().field_78115_e;
            bipedBody.func_78794_c(0.0625f);
            Minecraft.func_71410_x().field_71446_o.func_110577_a(LayerWings.wing_textures[tex]);
            final float v = (bipedBody.field_78804_l.get(0).field_78246_f - bipedBody.field_78804_l.get(0).field_78251_c) / 2.0f;
            GL11.glTranslatef(0.0f, entitylivingbaseIn.func_70093_af() ? 0.125f : 0.0f, 0.0625f * v);
            final boolean isFlying = entitylivingbaseIn.field_71075_bZ.field_75100_b;
            final float a = (1.0f + (float)Math.cos(MCTimer.renderTimer / 4.0f)) * (isFlying ? 20 : 2) + 25.0f;
            if (this.displayList == 0) {
                final Tessellator instance = Tessellator.func_178181_a();
                final IVertexBuffer t = CompatClientHelper.wrap(instance.func_178180_c());
                GL11.glNewList(this.displayList = GLAllocation.func_74526_a(2), 4864);
                GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                GL11.glTranslatef(0.0f, -0.3125f, 0.0f);
                t.begin(7, DefaultVertexFormats.field_181707_g);
                t.pos(0.0, 0.0, 0.0).tex(0.0, 0.0).endVertex();
                t.pos(0.0, 1.0, 0.0).tex(0.0, 1.0).endVertex();
                t.pos(1.0, 1.0, 0.0).tex(1.0, 1.0).endVertex();
                t.pos(1.0, 0.0, 0.0).tex(1.0, 0.0).endVertex();
                instance.func_78381_a();
                GL11.glEndList();
                GL11.glNewList(this.displayList + 1, 4864);
                t.begin(7, DefaultVertexFormats.field_181707_g);
                GL11.glTranslatef(0.0f, -0.3125f, 0.0f);
                t.pos(0.0, 0.0, 0.0).tex(0.0, 0.0).endVertex();
                t.pos(0.0, 1.0, 0.0).tex(0.0, 1.0).endVertex();
                t.pos(-1.0, 1.0, 0.0).tex(1.0, 1.0).endVertex();
                t.pos(-1.0, 0.0, 0.0).tex(1.0, 0.0).endVertex();
                instance.func_78381_a();
                GL11.glEndList();
            }
            GL11.glPushMatrix();
            GL11.glRotatef(-a, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179148_o(this.displayList);
            GL11.glPopMatrix();
            GL11.glPushMatrix();
            GL11.glRotatef(a, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179148_o(this.displayList + 1);
            GL11.glPopMatrix();
            GL11.glPopMatrix();
        }
    }
    
    public boolean func_177142_b() {
        return false;
    }
    
    static {
        wing_textures = new ResourceLocation[] { null, new ResourceLocation("extrautils2", "textures/wing_feather.png"), new ResourceLocation("extrautils2", "textures/wing_butterfly.png"), new ResourceLocation("extrautils2", "textures/wing_demon.png"), new ResourceLocation("extrautils2", "textures/wing_golden.png"), new ResourceLocation("extrautils2", "textures/wing_bat.png"), new ResourceLocation("extrautils2", "textures/wing_chicken.png") };
    }
}
