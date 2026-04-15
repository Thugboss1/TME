// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.entity;

import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import codechicken.lib.colour.ColourARGB;
import java.util.Iterator;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.ItemStack;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.FontRenderer;
import codechicken.lib.vec.Matrix4;
import net.minecraft.client.Minecraft;
import codechicken.lib.render.pipeline.IVertexOperation;
import codechicken.lib.render.CCModelLibrary;
import codechicken.lib.render.RenderUtils;
import codechicken.lib.vec.Rotation;
import codechicken.lib.vec.Vector3;
import net.minecraft.util.math.MathHelper;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import codechicken.lib.render.CCRenderState;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraft.client.renderer.entity.RenderManager;
import com.brandon3055.draconicevolution.entity.EntityLootCore;
import net.minecraft.client.renderer.entity.Render;

public class RenderLootCore extends Render<EntityLootCore>
{
    public RenderLootCore(final RenderManager renderManager) {
        super(renderManager);
    }
    
    public void doRender(final EntityLootCore entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        ResourceHelperDE.bindTexture("textures/items/loot_core.png");
        final CCRenderState ccrs = CCRenderState.instance();
        ccrs.reset();
        ccrs.startDrawing(7, DefaultVertexFormats.field_181710_j);
        final float yOffset = MathHelper.func_76126_a((ClientEventHandler.elapsedTicks + partialTicks) / 10.0f) * 0.1f + 0.1f;
        final Matrix4 pearlMat = RenderUtils.getMatrix(new Vector3(x, y + entity.field_70131_O / 2.0f + yOffset, z), new Rotation((double)((ClientEventHandler.elapsedTicks + entity.timeOffset + partialTicks) / 30.0f), new Vector3(entity.rotX, entity.rotY, 0.0).normalize()), 0.1);
        CCModelLibrary.icosahedron7.render(ccrs, new IVertexOperation[] { (IVertexOperation)pearlMat });
        ccrs.draw();
        entity.isLooking = (Minecraft.func_71410_x().field_71460_t.field_78528_u == entity);
        if (entity.lookAnimation > 0.0f) {
            final float f = this.field_76990_c.field_78735_i;
            final float f2 = this.field_76990_c.field_78732_j;
            final boolean flag1 = this.field_76990_c.field_78733_k.field_74320_O == 2;
            this.renderLabel(entity, this.func_76983_a(), (float)x, (float)y, (float)z, f, f2, flag1);
        }
    }
    
    public void renderLabel(final EntityLootCore lootCore, final FontRenderer renderer, final float x, final float y, final float z, final float viewY, final float viewX, final boolean thirdPerson) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(x, y, z);
        GlStateManager.func_187432_a(0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-viewY, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b((thirdPerson ? -1 : 1) * viewX, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179152_a(-0.025f, -0.025f, 0.025f);
        GlStateManager.func_179140_f();
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179097_i();
        GlStateManager.func_179147_l();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        final int rows = lootCore.displayMap.size();
        GlStateManager.func_179090_x();
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        final double scale = lootCore.lookAnimation;
        final double heightScale = Math.min(scale * 2.0, 1.0);
        final double widthScale = Math.max((scale - 0.5) * 2.0, 0.0);
        final double height = rows * 8 * heightScale + 1.0;
        final double width = widthScale * 40.0;
        final double xPos = 10.0 - width / 2.0;
        final double yPos = -4.0 - height / 2.0;
        this.renderBox(vertexbuffer, xPos - 1.0, yPos, 1.0, height, 1621797546);
        this.renderBox(vertexbuffer, xPos + width, yPos, 1.0, height, 1621797546);
        this.renderBox(vertexbuffer, xPos - 1.0, yPos - 1.0, width + 2.0, 1.0, 1621797546);
        this.renderBox(vertexbuffer, xPos - 1.0, yPos + height, width + 2.0, 1.0, 1621797546);
        this.renderBox(vertexbuffer, xPos, yPos, width, height, 1610612736);
        tessellator.func_78381_a();
        GlStateManager.func_179098_w();
        if (lootCore.lookAnimation >= 1.0f) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(-5.0f, 0.0f, 0.0f);
            GlStateManager.func_179152_a(9.0f, 9.0f, 9.0f);
            GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179121_F();
            final String name = I18n.func_135052_a("entity.draconicevolution:lootCore.name", new Object[0]);
            final int w = renderer.func_78256_a(name);
            renderer.func_78276_b(name, 11 - w / 2, (int)yPos - 10, -1);
            int row = 0;
            for (final ItemStack stack : lootCore.displayMap.keySet()) {
                final int rowY = (int)yPos + row * 8 + 4;
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b(-5.0f, (float)rowY, 0.0f);
                GlStateManager.func_179152_a(9.0f, 9.0f, 9.0f);
                GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
                Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.FIXED);
                GlStateManager.func_179121_F();
                renderer.func_78276_b("x" + lootCore.displayMap.get(stack), 0, -4 + rowY, -1);
                ++row;
            }
        }
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179126_j();
        GlStateManager.func_179145_e();
        GlStateManager.func_179084_k();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179121_F();
    }
    
    private void renderBox(final BufferBuilder buffer, final double x, final double y, final double width, final double height, final int colour) {
        final ColourARGB colourARGB = new ColourARGB(colour);
        final double zLevel = 0.0;
        buffer.func_181662_b(x, y + height, zLevel).func_181666_a(colourARGB.r / 255.0f, colourARGB.g / 255.0f, colourARGB.b / 255.0f, colourARGB.a / 255.0f).func_181675_d();
        buffer.func_181662_b(x + width, y + height, zLevel).func_181666_a(colourARGB.r / 255.0f, colourARGB.g / 255.0f, colourARGB.b / 255.0f, colourARGB.a / 255.0f).func_181675_d();
        buffer.func_181662_b(x + width, y, zLevel).func_181666_a(colourARGB.r / 255.0f, colourARGB.g / 255.0f, colourARGB.b / 255.0f, colourARGB.a / 255.0f).func_181675_d();
        buffer.func_181662_b(x, y, zLevel).func_181666_a(colourARGB.r / 255.0f, colourARGB.g / 255.0f, colourARGB.b / 255.0f, colourARGB.a / 255.0f).func_181675_d();
    }
    
    protected ResourceLocation getEntityTexture(final EntityLootCore entity) {
        return ResourceHelperDE.getResource("textures/items/loot_core.png");
    }
}
