// 
// Decompiled by Procyon v0.6.0
// 

package thaumicperiphery.render;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelBase;
import thaumcraft.client.lib.UtilsFX;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureMap;
import baubles.api.render.IRenderBauble;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.ItemStack;
import thaumicperiphery.ModContent;
import thaumcraft.api.items.ItemsTC;
import baubles.api.BaublesApi;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.init.MobEffects;
import baubles.common.Config;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

public class LayerExtraBaubles implements LayerRenderer<EntityPlayer>
{
    protected final RenderPlayer renderer;
    protected static final ResourceLocation girdle_mundane;
    protected static final ResourceLocation girdle_fancy;
    public static final ResourceLocation amulet_mundane;
    public static final ResourceLocation amulet_fancy;
    public static final ResourceLocation amulet_vis_stone;
    public static final ResourceLocation amulet_vis;
    public static TextureAtlasSprite visAmuletSprite;
    public static final ResourceLocation pauldron;
    public static final ResourceLocation pauldron_repulsion;
    public static final ResourceLocation focus_pouch;
    protected static ModelBiped model;
    protected static ModelPauldron modelPauldron;
    protected static ModelRenderer pouchModel;
    
    public LayerExtraBaubles(final RenderPlayer renderPlayer) {
        this.renderer = renderPlayer;
    }
    
    public void doRenderLayer(final EntityPlayer player, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float age, final float netHeadYaw, final float headPitch, final float scale) {
        if (!Config.renderBaubles || player.func_70660_b(MobEffects.field_76441_p) != null) {
            return;
        }
        final int i = player.func_70070_b();
        final int j = i % 65536;
        final int k = i / 65536;
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, (float)j, (float)k);
        if (thaumicperiphery.Config.tcBaubleRenderer) {
            final ItemStack belt = BaublesApi.getBaublesHandler(player).getStackInSlot(3);
            if (!belt.func_190926_b()) {
                if (belt.func_77973_b() == ItemsTC.baubles && !hasPhantomInk(belt)) {
                    this.renderBelt(player, partialTicks, (belt.func_77960_j() == 6) ? LayerExtraBaubles.girdle_fancy : LayerExtraBaubles.girdle_mundane);
                }
                else if (belt.func_77973_b() == ItemsTC.focusPouch && !hasPhantomInk(belt)) {
                    this.renderPouch(player, partialTicks, LayerExtraBaubles.focus_pouch);
                }
            }
            final ItemStack amulet = BaublesApi.getBaublesHandler(player).getStackInSlot(0);
            if (!amulet.func_190926_b()) {
                if (amulet.func_77973_b() == ItemsTC.baubles && !hasPhantomInk(amulet)) {
                    this.renderAmulet(player, partialTicks, 5, 5, (amulet.func_77960_j() == 4) ? LayerExtraBaubles.amulet_fancy : LayerExtraBaubles.amulet_mundane, null);
                }
                else if (amulet.func_77973_b() == ItemsTC.amuletVis && !hasPhantomInk(amulet)) {
                    final boolean found = amulet.func_77960_j() == 0;
                    this.renderAmulet(player, partialTicks, found ? 5 : 6, 6, found ? LayerExtraBaubles.amulet_vis_stone : LayerExtraBaubles.amulet_vis, found ? null : LayerExtraBaubles.visAmuletSprite);
                }
            }
        }
        final ItemStack body = BaublesApi.getBaublesHandler(player).getStackInSlot(5);
        if (!body.func_190926_b()) {
            if (body.func_77973_b() == ModContent.pauldron_repulsion && !hasPhantomInk(body)) {
                this.renderPauldron(player, limbSwing, limbSwingAmount, partialTicks, age, netHeadYaw, headPitch, scale, LayerExtraBaubles.pauldron_repulsion);
            }
            else if (body.func_77973_b() == ModContent.pauldron && !hasPhantomInk(body)) {
                this.renderPauldron(player, limbSwing, limbSwingAmount, partialTicks, age, netHeadYaw, headPitch, scale, LayerExtraBaubles.pauldron);
            }
        }
    }
    
    protected void renderBelt(final EntityPlayer player, final float partialTicks, final ResourceLocation belt) {
        GlStateManager.func_179094_E();
        GL11.glColor3ub((byte)(-1), (byte)(-1), (byte)(-1));
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(belt);
        IRenderBauble.Helper.rotateIfSneaking(player);
        GlStateManager.func_179109_b(0.0f, 0.2f, 0.0f);
        final float s = 0.065625f;
        GlStateManager.func_179152_a(s, s, s);
        if (LayerExtraBaubles.model == null) {
            LayerExtraBaubles.model = new ModelBiped();
        }
        LayerExtraBaubles.model.field_78115_e.func_78785_a(1.0f);
        GlStateManager.func_179121_F();
    }
    
    protected void renderAmulet(final EntityPlayer player, final float partialTicks, final int width, final int height, final ResourceLocation amulet, final TextureAtlasSprite amuletSprite) {
        GlStateManager.func_179094_E();
        GL11.glColor3ub((byte)(-1), (byte)(-1), (byte)(-1));
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(amulet);
        IRenderBauble.Helper.rotateIfSneaking(player);
        GlStateManager.func_179109_b(0.0f, -5.0E-4f, 0.0f);
        final float s = 0.065625f;
        GlStateManager.func_179152_a(s, s, s);
        if (LayerExtraBaubles.model == null) {
            LayerExtraBaubles.model = new ModelBiped();
        }
        LayerExtraBaubles.model.field_78115_e.func_78785_a(1.0f);
        GlStateManager.func_179152_a(0.5f * width, -0.5f * height, 2.5f);
        GlStateManager.func_179109_b(-0.5f, -1.0f - (14 - height) / 16.0f, -0.725f);
        if (amuletSprite != null) {
            Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
            final float minU = amuletSprite.func_94209_e();
            float maxU = amuletSprite.func_94212_f();
            final float minV = amuletSprite.func_94206_g();
            float maxV = amuletSprite.func_94210_h();
            final float diffU = maxU - minU;
            final float diffV = maxV - minV;
            maxU = minU + diffU * (width / 16.0f);
            maxV = minV + diffV * (height / 16.0f);
            renderIconIn3D(Tessellator.func_178181_a(), minU, minV, maxU, maxV, width, height, 0.25f);
        }
        else {
            UtilsFX.renderTextureIn3D(1.0f - width / 128.0f, 0.0f, 1.0f, height / 64.0f, width, height, 0.25f);
        }
        GlStateManager.func_179121_F();
    }
    
    protected void renderPauldron(final EntityPlayer player, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float age, final float netHeadYaw, final float headPitch, final float scale, final ResourceLocation texture) {
        GlStateManager.func_179094_E();
        GL11.glColor3ub((byte)(-1), (byte)(-1), (byte)(-1));
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(texture);
        final float s = 0.0625f;
        GlStateManager.func_179152_a(s, s, s);
        if (LayerExtraBaubles.modelPauldron == null) {
            LayerExtraBaubles.modelPauldron = new ModelPauldron(0.125f);
        }
        LayerExtraBaubles.modelPauldron.func_178686_a((ModelBase)this.renderer.func_177087_b());
        LayerExtraBaubles.modelPauldron.func_78088_a((Entity)player, limbSwing, limbSwingAmount, age, netHeadYaw, headPitch, 1.0f);
        GlStateManager.func_179121_F();
    }
    
    protected void renderPouch(final EntityPlayer player, final float partialTicks, final ResourceLocation texture) {
        GlStateManager.func_179094_E();
        GL11.glColor3ub((byte)(-1), (byte)(-1), (byte)(-1));
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(texture);
        IRenderBauble.Helper.rotateIfSneaking(player);
        GlStateManager.func_179109_b(0.0f, 0.2f, 0.0f);
        final float s = 0.065625f;
        GlStateManager.func_179152_a(s, s, s);
        if (LayerExtraBaubles.model == null) {
            LayerExtraBaubles.model = new ModelBiped();
        }
        if (LayerExtraBaubles.pouchModel == null) {
            (LayerExtraBaubles.pouchModel = new ModelRenderer((ModelBase)LayerExtraBaubles.model, 0, 11)).func_78789_a(1.25f, 6.5f, -3.0f, 3, 3, 1);
        }
        LayerExtraBaubles.model.field_78115_e.func_78785_a(1.0f);
        LayerExtraBaubles.pouchModel.func_78785_a(1.0f);
        GlStateManager.func_179121_F();
    }
    
    public boolean func_177142_b() {
        return false;
    }
    
    public static boolean hasPhantomInk(final ItemStack stack) {
        return stack.func_77942_o() && stack.func_77978_p().func_74764_b("phantomInk");
    }
    
    public static void renderIconIn3D(final Tessellator tess, final float minU, final float minV, final float maxU, final float maxV, final int width, final int height, final float thickness) {
        final BufferBuilder wr = tess.func_178180_c();
        wr.func_181668_a(7, DefaultVertexFormats.field_181710_j);
        wr.func_181662_b(0.0, 0.0, 0.0).func_187315_a((double)minU, (double)maxV).func_181663_c(0.0f, 0.0f, 1.0f).func_181675_d();
        wr.func_181662_b(1.0, 0.0, 0.0).func_187315_a((double)maxU, (double)maxV).func_181663_c(0.0f, 0.0f, 1.0f).func_181675_d();
        wr.func_181662_b(1.0, 1.0, 0.0).func_187315_a((double)maxU, (double)minV).func_181663_c(0.0f, 0.0f, 1.0f).func_181675_d();
        wr.func_181662_b(0.0, 1.0, 0.0).func_187315_a((double)minU, (double)minV).func_181663_c(0.0f, 0.0f, 1.0f).func_181675_d();
        tess.func_78381_a();
        wr.func_181668_a(7, DefaultVertexFormats.field_181710_j);
        wr.func_181662_b(0.0, 1.0, (double)(0.0f - thickness)).func_187315_a((double)minU, (double)minV).func_181663_c(0.0f, 0.0f, -1.0f).func_181675_d();
        wr.func_181662_b(1.0, 1.0, (double)(0.0f - thickness)).func_187315_a((double)maxU, (double)minV).func_181663_c(0.0f, 0.0f, -1.0f).func_181675_d();
        wr.func_181662_b(1.0, 0.0, (double)(0.0f - thickness)).func_187315_a((double)maxU, (double)maxV).func_181663_c(0.0f, 0.0f, -1.0f).func_181675_d();
        wr.func_181662_b(0.0, 0.0, (double)(0.0f - thickness)).func_187315_a((double)minU, (double)maxV).func_181663_c(0.0f, 0.0f, -1.0f).func_181675_d();
        tess.func_78381_a();
        final float f5 = 0.5f * (minU - maxU) / width;
        final float f6 = 0.5f * (maxV - minV) / height;
        wr.func_181668_a(7, DefaultVertexFormats.field_181710_j);
        for (int k = 0; k < width; ++k) {
            final float f7 = k / (float)width;
            final float f8 = minU + (maxU - minU) * f7 - f5;
            wr.func_181662_b((double)f7, 0.0, (double)(0.0f - thickness)).func_187315_a((double)f8, (double)maxV).func_181663_c(-1.0f, 0.0f, 0.0f).func_181675_d();
            wr.func_181662_b((double)f7, 0.0, 0.0).func_187315_a((double)f8, (double)maxV).func_181663_c(-1.0f, 0.0f, 0.0f).func_181675_d();
            wr.func_181662_b((double)f7, 1.0, 0.0).func_187315_a((double)f8, (double)minV).func_181663_c(-1.0f, 0.0f, 0.0f).func_181675_d();
            wr.func_181662_b((double)f7, 1.0, (double)(0.0f - thickness)).func_187315_a((double)f8, (double)minV).func_181663_c(-1.0f, 0.0f, 0.0f).func_181675_d();
        }
        tess.func_78381_a();
        wr.func_181668_a(7, DefaultVertexFormats.field_181710_j);
        for (int k = 0; k < width; ++k) {
            final float f7 = k / (float)width;
            final float f8 = minU + (maxU - minU) * f7 - f5;
            final float f9 = f7 + 1.0f / width;
            wr.func_181662_b((double)f9, 1.0, (double)(0.0f - thickness)).func_187315_a((double)f8, (double)minV).func_181663_c(1.0f, 0.0f, 0.0f).func_181675_d();
            wr.func_181662_b((double)f9, 1.0, 0.0).func_187315_a((double)f8, (double)minV).func_181663_c(1.0f, 0.0f, 0.0f).func_181675_d();
            wr.func_181662_b((double)f9, 0.0, 0.0).func_187315_a((double)f8, (double)maxV).func_181663_c(1.0f, 0.0f, 0.0f).func_181675_d();
            wr.func_181662_b((double)f9, 0.0, (double)(0.0f - thickness)).func_187315_a((double)f8, (double)maxV).func_181663_c(1.0f, 0.0f, 0.0f).func_181675_d();
        }
        tess.func_78381_a();
        wr.func_181668_a(7, DefaultVertexFormats.field_181710_j);
        for (int k = 0; k < height; ++k) {
            final float f7 = k / (float)height;
            final float f8 = maxV + (minV - maxV) * f7 - f6;
            final float f9 = f7 + 1.0f / height;
            wr.func_181662_b(0.0, (double)f9, 0.0).func_187315_a((double)minU, (double)f8).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
            wr.func_181662_b(1.0, (double)f9, 0.0).func_187315_a((double)maxU, (double)f8).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
            wr.func_181662_b(1.0, (double)f9, (double)(0.0f - thickness)).func_187315_a((double)maxU, (double)f8).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
            wr.func_181662_b(0.0, (double)f9, (double)(0.0f - thickness)).func_187315_a((double)minU, (double)f8).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        }
        tess.func_78381_a();
        wr.func_181668_a(7, DefaultVertexFormats.field_181710_j);
        for (int k = 0; k < height; ++k) {
            final float f7 = k / (float)height;
            final float f8 = maxV + (minV - maxV) * f7 - f6;
            wr.func_181662_b(1.0, (double)f7, 0.0).func_187315_a((double)maxU, (double)f8).func_181663_c(0.0f, -1.0f, 0.0f).func_181675_d();
            wr.func_181662_b(0.0, (double)f7, 0.0).func_187315_a((double)minU, (double)f8).func_181663_c(0.0f, -1.0f, 0.0f).func_181675_d();
            wr.func_181662_b(0.0, (double)f7, (double)(0.0f - thickness)).func_187315_a((double)minU, (double)f8).func_181663_c(0.0f, -1.0f, 0.0f).func_181675_d();
            wr.func_181662_b(1.0, (double)f7, (double)(0.0f - thickness)).func_187315_a((double)maxU, (double)f8).func_181663_c(0.0f, -1.0f, 0.0f).func_181675_d();
        }
        tess.func_78381_a();
    }
    
    static {
        girdle_mundane = new ResourceLocation("thaumicperiphery", "textures/model/girdle_mundane.png");
        girdle_fancy = new ResourceLocation("thaumicperiphery", "textures/model/girdle_fancy.png");
        amulet_mundane = new ResourceLocation("thaumicperiphery", "textures/model/amulet_mundane.png");
        amulet_fancy = new ResourceLocation("thaumicperiphery", "textures/model/amulet_fancy.png");
        amulet_vis_stone = new ResourceLocation("thaumicperiphery", "textures/model/amulet_vis_stone.png");
        amulet_vis = new ResourceLocation("thaumicperiphery", "textures/model/amulet_vis.png");
        pauldron = new ResourceLocation("thaumicperiphery", "textures/model/pauldron.png");
        pauldron_repulsion = new ResourceLocation("thaumicperiphery", "textures/model/pauldron_repulsion.png");
        focus_pouch = new ResourceLocation("thaumicperiphery", "textures/model/focus_pouch.png");
    }
}
