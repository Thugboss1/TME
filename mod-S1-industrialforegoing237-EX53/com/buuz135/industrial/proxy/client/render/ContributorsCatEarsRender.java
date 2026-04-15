// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.client.render;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.init.Blocks;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.buuz135.industrial.proxy.client.ClientProxy;
import java.util.Calendar;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.item.ItemStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EnumPlayerModelParts;
import com.buuz135.industrial.proxy.CommonProxy;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

public class ContributorsCatEarsRender implements LayerRenderer<AbstractClientPlayer>
{
    @SideOnly(Side.CLIENT)
    public void doRenderLayer(final AbstractClientPlayer entitylivingbaseIn, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        if (CommonProxy.CONTRIBUTORS == null) {
            return;
        }
        if (!CommonProxy.CONTRIBUTORS.contains(entitylivingbaseIn.func_110124_au().toString())) {
            return;
        }
        if (!entitylivingbaseIn.func_175148_a(EnumPlayerModelParts.CAPE)) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        GlStateManager.func_179129_p();
        RenderHelper.func_74518_a();
        if (Minecraft.func_71379_u()) {
            GlStateManager.func_179103_j(7425);
        }
        else {
            GlStateManager.func_179103_j(7424);
        }
        GlStateManager.func_179109_b(0.0f, -0.015f, 0.0f);
        if (!((ItemStack)entitylivingbaseIn.field_71071_by.field_70460_b.get(3)).func_190926_b()) {
            GlStateManager.func_179109_b(0.0f, -0.02f, 0.0f);
        }
        if (entitylivingbaseIn.func_70093_af()) {
            GlStateManager.func_179137_b(0.0, 0.27, 0.0);
        }
        GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(netHeadYaw, 0.0f, -1.0f, 0.0f);
        GlStateManager.func_179114_b(headPitch, 0.0f, 0.0f, -1.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(TextureMap.field_110575_b);
        final Calendar calendar = Calendar.getInstance();
        if (calendar.get(2) == 9) {
            this.spookyScarySkeletons();
        }
        else if (calendar.get(2) == 11) {
            this.itsSnowyHere();
        }
        else {
            Minecraft.func_71410_x().func_175602_ab().func_175019_b().func_178262_a(ClientProxy.ears_baked, 0.5f, 255.0f, 255.0f, 255.0f);
        }
        RenderHelper.func_74519_b();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179121_F();
    }
    
    @SideOnly(Side.CLIENT)
    public void spookyScarySkeletons() {
        final IBakedModel pumpkin = Minecraft.func_71410_x().func_175602_ab().func_184389_a((Minecraft.func_71410_x().field_71441_e.func_82737_E() % 200L < 100L) ? Blocks.field_150428_aP.func_176223_P() : Blocks.field_150423_aK.func_176223_P());
        GlStateManager.func_179114_b(90.0f, 0.0f, -1.0f, 0.0f);
        GlStateManager.func_179137_b(0.08, 0.485, -0.1);
        GlStateManager.func_179139_a(0.125, 0.1875, 0.125);
        Minecraft.func_71410_x().func_175602_ab().func_175019_b().func_178262_a(pumpkin, 0.5f, 255.0f, 255.0f, 255.0f);
        GlStateManager.func_179137_b(-2.24, 0.0, 0.0);
        Minecraft.func_71410_x().func_175602_ab().func_175019_b().func_178262_a(pumpkin, 0.5f, 255.0f, 255.0f, 255.0f);
    }
    
    public void itsSnowyHere() {
        final IBakedModel pumpkin = Minecraft.func_71410_x().func_175602_ab().func_184389_a(Blocks.field_150329_H.func_176203_a(2));
        GlStateManager.func_179114_b(90.0f, 0.0f, -1.0f, 0.0f);
        GlStateManager.func_179137_b(0.08, 0.485, -0.1);
        GlStateManager.func_179139_a(0.125, 0.125, 0.125);
        Minecraft.func_71410_x().func_175602_ab().func_175019_b().func_178262_a(pumpkin, 0.5f, 255.0f, 255.0f, 255.0f);
        GlStateManager.func_179137_b(-2.24, 0.0, 0.0);
        Minecraft.func_71410_x().func_175602_ab().func_175019_b().func_178262_a(pumpkin, 0.5f, 255.0f, 255.0f, 255.0f);
    }
    
    public boolean func_177142_b() {
        return false;
    }
}
