// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.render;

import net.minecraft.entity.Entity;
import blusunrize.immersiveengineering.common.items.ItemFluorescentTube;
import net.minecraft.item.Item;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import java.util.Random;
import blusunrize.immersiveengineering.common.entities.EntityFluorescentTube;
import net.minecraft.client.renderer.entity.Render;

public class EntityRenderFluorescentTube extends Render<EntityFluorescentTube>
{
    static double sqrt2Half;
    public static final double[][] octagon;
    private static Random r;
    ResourceLocation modelLocation;
    TextureAtlasSprite tex;
    private static ItemStack tube;
    private static ItemStack tubeActive;
    
    public EntityRenderFluorescentTube(final RenderManager renderManager) {
        super(renderManager);
        this.modelLocation = new ResourceLocation("immersiveengineering:fluorescent_tube.obj");
        this.field_76987_f = 0.0f;
        this.field_76989_e = 0.0f;
    }
    
    protected ResourceLocation getEntityTexture(final EntityFluorescentTube entity) {
        return null;
    }
    
    public void doRender(final EntityFluorescentTube entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        final Tessellator tes = Tessellator.func_178181_a();
        final BufferBuilder wr = tes.func_178180_c();
        ClientUtils.bindAtlas();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y + 1.0, z);
        GlStateManager.func_179114_b(entityYaw + 90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(0.0, 0.0, 0.03125);
        GlStateManager.func_179114_b(entity.angleHorizontal, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179109_b(0.0f, -entity.tubeLength / 2.0f, 0.0f);
        drawTube(entity.active, entity.rgb, entity.tubeLength, wr, tes);
        GlStateManager.func_179121_F();
        GlStateManager.func_179137_b(-0.25, -1.0, 0.0);
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        if (this.tex == null) {
            this.tex = Minecraft.func_71410_x().func_147117_R().func_110572_b("minecraft:blocks/iron_block");
        }
        wr.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        ClientUtils.renderTexturedBox(wr, 0.0, 0.0, 0.0, 0.0625, 1.0, 0.0625, this.tex.func_94209_e(), this.tex.func_94206_g(), this.tex.func_94212_f(), this.tex.func_94210_h());
        ClientUtils.renderTexturedBox(wr, 0.0625, 0.9375, 0.0, 0.25, 1.0, 0.0625, this.tex.func_94209_e(), this.tex.func_94206_g(), this.tex.func_94212_f(), this.tex.func_94210_h());
        tes.func_78381_a();
        GlStateManager.func_179121_F();
    }
    
    static void drawTube(final boolean active, final float[] rgb, final double length, final BufferBuilder wr, final Tessellator tes) {
        if (EntityRenderFluorescentTube.tube.func_190926_b()) {
            EntityRenderFluorescentTube.tube = new ItemStack((Item)IEContent.itemFluorescentTube);
        }
        if (EntityRenderFluorescentTube.tubeActive.func_190926_b()) {
            ItemFluorescentTube.setLit(EntityRenderFluorescentTube.tubeActive = new ItemStack((Item)IEContent.itemFluorescentTube), 1.0f);
        }
        GlStateManager.func_179137_b(-0.5, 0.25, -0.5);
        final ItemStack renderStack = active ? EntityRenderFluorescentTube.tubeActive : EntityRenderFluorescentTube.tube;
        ItemFluorescentTube.setRGB(renderStack, rgb);
        ItemRendererIEOBJ.INSTANCE.func_192838_a(renderStack, ClientUtils.mc().func_184121_ak());
    }
    
    static {
        EntityRenderFluorescentTube.sqrt2Half = Math.sqrt(2.0) / 2.0;
        octagon = new double[][] { { 1.0, 0.0 }, { EntityRenderFluorescentTube.sqrt2Half, EntityRenderFluorescentTube.sqrt2Half }, { 0.0, 1.0 }, { -EntityRenderFluorescentTube.sqrt2Half, EntityRenderFluorescentTube.sqrt2Half }, { -1.0, 0.0 }, { -EntityRenderFluorescentTube.sqrt2Half, -EntityRenderFluorescentTube.sqrt2Half }, { 0.0, -1.0 }, { EntityRenderFluorescentTube.sqrt2Half, -EntityRenderFluorescentTube.sqrt2Half } };
        EntityRenderFluorescentTube.r = new Random();
        EntityRenderFluorescentTube.tube = ItemStack.field_190927_a;
        EntityRenderFluorescentTube.tubeActive = ItemStack.field_190927_a;
    }
}
