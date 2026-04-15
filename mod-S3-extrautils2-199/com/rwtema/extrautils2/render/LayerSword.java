// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.render;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import com.rwtema.extrautils2.compatibility.CompatClientHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.entity.player.EnumPlayerModelParts;
import com.rwtema.extrautils2.items.ItemLawSword;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

public class LayerSword implements LayerRenderer<AbstractClientPlayer>
{
    public static final ResourceLocation temaSword;
    private final RenderPlayer renderPlayer;
    private int displayList;
    
    public LayerSword(final RenderPlayer renderPlayer) {
        this.displayList = 0;
        this.renderPlayer = renderPlayer;
    }
    
    public void doRenderLayer(@Nonnull final AbstractClientPlayer entitylivingbaseIn, final float p_177141_2_, final float p_177141_3_, final float partialTicks, final float p_177141_5_, final float p_177141_6_, final float p_177141_7_, final float scale) {
        final String name = entitylivingbaseIn.func_146103_bH().getName();
        if (!ItemLawSword.EventHandlerSword.clientLawSwords.contains((Object)name) && (!"RWTema".equals(name) || !entitylivingbaseIn.func_175148_a(EnumPlayerModelParts.CAPE))) {
            return;
        }
        boolean holdingSword = false;
        final ItemStack heldItem = entitylivingbaseIn.func_184614_ca();
        if (StackHelper.isNonNull(heldItem) && heldItem.func_77973_b() instanceof ItemLawSword) {
            holdingSword = true;
        }
        GL11.glPushMatrix();
        GlStateManager.func_179091_B();
        GlStateManager.func_179141_d();
        final ModelRenderer bipedBody = this.renderPlayer.func_177087_b().field_78115_e;
        bipedBody.func_78794_c(0.0625f);
        final float v = (bipedBody.field_78804_l.get(0).field_78246_f - bipedBody.field_78804_l.get(0).field_78251_c) / 2.0f;
        GL11.glTranslatef(0.0f, entitylivingbaseIn.func_70093_af() ? 0.125f : 0.0f, 0.0625f * v);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(LayerSword.temaSword);
        if (this.displayList == 0) {
            GL11.glNewList(this.displayList = GLAllocation.func_74526_a(2), 4864);
            this.renderSword(false);
            GL11.glEndList();
            GL11.glNewList(this.displayList + 1, 4864);
            this.renderSword(true);
            GL11.glEndList();
        }
        GlStateManager.func_179148_o(this.displayList + (holdingSword ? 1 : 0));
        GL11.glPopMatrix();
    }
    
    public void renderSword(final boolean holdingSword) {
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glTranslatef(0.0f, 0.23750001f, 0.0f);
        GL11.glRotatef(-20.0f, 0.0f, 1.0f, 0.0f);
        GL11.glRotatef(-40.0f, 0.0f, 0.0f, 1.0f);
        final float h = 87.0f;
        final float h2 = holdingSword ? 20.0f : 0.0f;
        final float w = 18.0f;
        final float w2 = 5.0f;
        final float w3 = 13.0f;
        final double u = w2 / w;
        final float h3 = h2 / h;
        GL11.glScalef(1.7f / h, 1.7f / h, 1.7f / h);
        GL11.glTranslatef(-w2 / 2.0f, -h / 2.0f, 0.0f);
        final IVertexBuffer t = CompatClientHelper.wrap(Tessellator.func_178181_a().func_178180_c());
        t.begin(7, DefaultVertexFormats.field_181703_c);
        t.pos(0.0, h2, 0.0).tex(0.0, h3).normal(0.0f, 0.0f, -1.0f).endVertex();
        t.pos(0.0, h, 0.0).tex(0.0, 1.0).normal(0.0f, 0.0f, -1.0f).endVertex();
        t.pos(w2, h, 0.0).tex(u, 1.0).normal(0.0f, 0.0f, -1.0f).endVertex();
        t.pos(w2, h2, 0.0).tex(u, h3).normal(0.0f, 0.0f, -1.0f).endVertex();
        t.pos(w2, h2, w2).tex(u, h3).normal(0.0f, 0.0f, 1.0f).endVertex();
        t.pos(w2, h, w2).tex(u, 1.0).normal(0.0f, 0.0f, 1.0f).endVertex();
        t.pos(0.0, h, w2).tex(0.0, 1.0).normal(0.0f, 0.0f, 1.0f).endVertex();
        t.pos(0.0, h2, w2).tex(0.0, h3).normal(0.0f, 0.0f, 1.0f).endVertex();
        t.pos(w2, h2, w2).tex(u, h3).normal(1.0f, 0.0f, 0.0f).endVertex();
        t.pos(w2, h, w2).tex(u, 1.0).normal(1.0f, 0.0f, 0.0f).endVertex();
        t.pos(w2, h, 0.0).tex(0.0, 1.0).normal(1.0f, 0.0f, 0.0f).endVertex();
        t.pos(w2, h2, 0.0).tex(0.0, h3).normal(1.0f, 0.0f, 0.0f).endVertex();
        t.pos(0.0, h2, 0.0).tex(u, h3).normal(-1.0f, 0.0f, 0.0f).endVertex();
        t.pos(0.0, h, 0.0).tex(u, 1.0).normal(-1.0f, 0.0f, 0.0f).endVertex();
        t.pos(0.0, h, w2).tex(0.0, 1.0).normal(-1.0f, 0.0f, 0.0f).endVertex();
        t.pos(0.0, h2, w2).tex(0.0, h3).normal(-1.0f, 0.0f, 0.0f).endVertex();
        if (!holdingSword) {
            t.pos(0.0, 0.0, 0.0).tex(9.0f / w, 4.0f / h).normal(0.0f, -1.0f, 0.0f).endVertex();
            t.pos(w2, 0.0, 0.0).tex(13.0f / w, 8.0f / h).normal(0.0f, -1.0f, 0.0f).endVertex();
            t.pos(w2, 0.0, w2).tex(13.0f / w, 8.0f / h).normal(0.0f, -1.0f, 0.0f).endVertex();
            t.pos(0.0, 0.0, w2).tex(9.0f / w, 4.0f / h).normal(0.0f, -1.0f, 0.0f).endVertex();
        }
        t.pos(0.0, h, 0.0).tex(9.0f / w, 4.0f / h).normal(0.0f, 1.0f, 0.0f).endVertex();
        t.pos(w2, h, 0.0).tex(13.0f / w, 8.0f / h).normal(0.0f, 1.0f, 0.0f).endVertex();
        t.pos(w2, h, w2).tex(13.0f / w, 8.0f / h).normal(0.0f, 1.0f, 0.0f).endVertex();
        t.pos(0.0, h, w2).tex(9.0f / w, 4.0f / h).normal(0.0f, 1.0f, 0.0f).endVertex();
        if (!holdingSword) {
            t.pos(-3.0, 16.0, -3.0).tex(6.0f / w, 18.0f / h).normal(0.0f, -1.0f, 0.0f).endVertex();
            t.pos(8.0, 16.0, -3.0).tex(17.0f / w, 18.0f / h).normal(0.0f, -1.0f, 0.0f).endVertex();
            t.pos(8.0, 16.0, 8.0).tex(17.0f / w, 29.0f / h).normal(0.0f, -1.0f, 0.0f).endVertex();
            t.pos(-3.0, 16.0, 8.0).tex(6.0f / w, 29.0f / h).normal(0.0f, -1.0f, 0.0f).endVertex();
            t.pos(-3.0, 20.0, -3.0).tex(6.0f / w, 1.0f / h).normal(0.0f, 1.0f, 0.0f).endVertex();
            t.pos(8.0, 20.0, -3.0).tex(17.0f / w, 1.0f / h).normal(0.0f, 1.0f, 0.0f).endVertex();
            t.pos(8.0, 20.0, 8.0).tex(17.0f / w, 12.0f / h).normal(0.0f, 1.0f, 0.0f).endVertex();
            t.pos(-3.0, 20.0, 8.0).tex(6.0f / w, 12.0f / h).normal(0.0f, 1.0f, 0.0f).endVertex();
            t.pos(-3.0, 16.0, -3.0).tex(u, 12.0f / h).normal(0.0f, 0.0f, -1.0f).endVertex();
            t.pos(-3.0, 20.0, -3.0).tex(u, 17.0f / h).normal(0.0f, 0.0f, -1.0f).endVertex();
            t.pos(8.0, 20.0, -3.0).tex(1.0, 17.0f / h).normal(0.0f, 0.0f, -1.0f).endVertex();
            t.pos(8.0, 16.0, -3.0).tex(1.0, 12.0f / h).normal(0.0f, 0.0f, -1.0f).endVertex();
            t.pos(-3.0, 16.0, 8.0).tex(u, 12.0f / h).normal(0.0f, 0.0f, 1.0f).endVertex();
            t.pos(-3.0, 20.0, 8.0).tex(u, 17.0f / h).normal(0.0f, 0.0f, 1.0f).endVertex();
            t.pos(8.0, 20.0, 8.0).tex(1.0, 17.0f / h).normal(0.0f, 0.0f, 1.0f).endVertex();
            t.pos(8.0, 16.0, 8.0).tex(1.0, 12.0f / h).normal(0.0f, 0.0f, 1.0f).endVertex();
            t.pos(8.0, 16.0, 8.0).tex(u, 12.0f / h).normal(1.0f, 0.0f, 0.0f).endVertex();
            t.pos(8.0, 20.0, 8.0).tex(u, 17.0f / h).normal(1.0f, 0.0f, 0.0f).endVertex();
            t.pos(8.0, 20.0, -3.0).tex(1.0, 17.0f / h).normal(1.0f, 0.0f, 0.0f).endVertex();
            t.pos(8.0, 16.0, -3.0).tex(1.0, 12.0f / h).normal(1.0f, 0.0f, 0.0f).endVertex();
            t.pos(-3.0, 16.0, 8.0).tex(u, 12.0f / h).normal(-1.0f, 0.0f, 0.0f).endVertex();
            t.pos(-3.0, 20.0, 8.0).tex(u, 17.0f / h).normal(-1.0f, 0.0f, 0.0f).endVertex();
            t.pos(-3.0, 20.0, -3.0).tex(1.0, 17.0f / h).normal(-1.0f, 0.0f, 0.0f).endVertex();
            t.pos(-3.0, 16.0, -3.0).tex(1.0, 12.0f / h).normal(-1.0f, 0.0f, 0.0f).endVertex();
        }
        Tessellator.func_178181_a().func_78381_a();
    }
    
    public boolean func_177142_b() {
        return false;
    }
    
    static {
        temaSword = new ResourceLocation("extrautils2", "textures/rwtema_sword.png");
    }
}
