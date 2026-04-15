// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.tesr;

import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.ItemBlock;
import appeng.api.features.IInscriberRecipe;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.client.renderer.BufferBuilder;
import appeng.tile.AEBaseTile;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import appeng.client.render.FacingToRotation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import appeng.tile.misc.TileInscriber;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public final class InscriberTESR extends TileEntitySpecialRenderer<TileInscriber>
{
    private static final float ITEM_RENDER_SCALE = 0.8333333f;
    private static final ResourceLocation TEXTURE_INSIDE;
    private static TextureAtlasSprite textureInside;
    
    public void render(final TileInscriber tile, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float p_render_10_) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        GlStateManager.func_179109_b(0.5f, 0.5f, 0.5f);
        FacingToRotation.get(tile.getForward(), tile.getUp()).glRotateCurrentMat();
        GlStateManager.func_179109_b(-0.5f, -0.5f, -0.5f);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179140_f();
        GlStateManager.func_179101_C();
        final Minecraft mc = Minecraft.func_71410_x();
        mc.field_71446_o.func_110577_a(TextureMap.field_110575_b);
        final int br = tile.func_145831_w().func_175626_b(tile.func_174877_v(), 0);
        final int var11 = br % 65536;
        final int var12 = br / 65536;
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, (float)var11, (float)var12);
        long absoluteProgress = 0L;
        if (tile.isSmash()) {
            final long currentTime = System.currentTimeMillis();
            absoluteProgress = currentTime - tile.getClientStart();
            if (absoluteProgress > 800L) {
                tile.setSmash(false);
            }
        }
        float progress;
        final float relativeProgress = progress = absoluteProgress % 800L / 400.0f;
        if (progress > 1.0f) {
            progress = 1.0f - (progress - 1.0f);
        }
        float press = 0.2f;
        press -= progress / 5.0f;
        final BufferBuilder buffer = Tessellator.func_178181_a().func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        float middle = 0.5f;
        middle += 0.02f;
        final float TwoPx = 0.125f;
        final float base = 0.4f;
        final TextureAtlasSprite tas = InscriberTESR.textureInside;
        if (tas != null) {
            buffer.func_181662_b(0.125, (double)(middle + press), 0.125).func_187315_a((double)tas.func_94214_a(2.0), (double)tas.func_94207_b(13.0)).func_181675_d();
            buffer.func_181662_b(0.875, (double)(middle + press), 0.125).func_187315_a((double)tas.func_94214_a(14.0), (double)tas.func_94207_b(13.0)).func_181675_d();
            buffer.func_181662_b(0.875, (double)(middle + press), 0.875).func_187315_a((double)tas.func_94214_a(14.0), (double)tas.func_94207_b(2.0)).func_181675_d();
            buffer.func_181662_b(0.125, (double)(middle + press), 0.875).func_187315_a((double)tas.func_94214_a(2.0), (double)tas.func_94207_b(2.0)).func_181675_d();
            buffer.func_181662_b(0.125, (double)(middle + 0.4f), 0.125).func_187315_a((double)tas.func_94214_a(2.0), (double)tas.func_94207_b((double)(3.0f - 16.0f * (press - 0.4f)))).func_181675_d();
            buffer.func_181662_b(0.875, (double)(middle + 0.4f), 0.125).func_187315_a((double)tas.func_94214_a(14.0), (double)tas.func_94207_b((double)(3.0f - 16.0f * (press - 0.4f)))).func_181675_d();
            buffer.func_181662_b(0.875, (double)(middle + press), 0.125).func_187315_a((double)tas.func_94214_a(14.0), (double)tas.func_94207_b(3.0)).func_181675_d();
            buffer.func_181662_b(0.125, (double)(middle + press), 0.125).func_187315_a((double)tas.func_94214_a(2.0), (double)tas.func_94207_b(3.0)).func_181675_d();
            middle -= 0.04f;
            buffer.func_181662_b(0.875, (double)(middle - press), 0.125).func_187315_a((double)tas.func_94214_a(2.0), (double)tas.func_94207_b(13.0)).func_181675_d();
            buffer.func_181662_b(0.125, (double)(middle - press), 0.125).func_187315_a((double)tas.func_94214_a(14.0), (double)tas.func_94207_b(13.0)).func_181675_d();
            buffer.func_181662_b(0.125, (double)(middle - press), 0.875).func_187315_a((double)tas.func_94214_a(14.0), (double)tas.func_94207_b(2.0)).func_181675_d();
            buffer.func_181662_b(0.875, (double)(middle - press), 0.875).func_187315_a((double)tas.func_94214_a(2.0), (double)tas.func_94207_b(2.0)).func_181675_d();
            buffer.func_181662_b(0.875, (double)(middle - 0.4f), 0.125).func_187315_a((double)tas.func_94214_a(2.0), (double)tas.func_94207_b((double)(3.0f - 16.0f * (press - 0.4f)))).func_181675_d();
            buffer.func_181662_b(0.125, (double)(middle - 0.4f), 0.125).func_187315_a((double)tas.func_94214_a(14.0), (double)tas.func_94207_b((double)(3.0f - 16.0f * (press - 0.4f)))).func_181675_d();
            buffer.func_181662_b(0.125, (double)(middle - press), 0.125).func_187315_a((double)tas.func_94214_a(14.0), (double)tas.func_94207_b(3.0)).func_181675_d();
            buffer.func_181662_b(0.875, (double)(middle - press), 0.125).func_187315_a((double)tas.func_94214_a(2.0), (double)tas.func_94207_b(3.0)).func_181675_d();
        }
        Tessellator.func_178181_a().func_78381_a();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final IItemHandler tileInv = tile.getInternalInventory();
        int items = 0;
        if (!tileInv.getStackInSlot(0).func_190926_b()) {
            ++items;
        }
        if (!tileInv.getStackInSlot(1).func_190926_b()) {
            ++items;
        }
        if (!tileInv.getStackInSlot(2).func_190926_b()) {
            ++items;
        }
        if (relativeProgress > 1.0f || items == 0) {
            ItemStack is = tileInv.getStackInSlot(3);
            if (is.func_190926_b()) {
                final IInscriberRecipe ir = tile.getTask();
                if (ir != null) {
                    is = ir.getOutput().func_77946_l();
                }
            }
            this.renderItem(is, 0.0f, tile, x, y, z);
        }
        else {
            this.renderItem(tileInv.getStackInSlot(0), press, tile, x, y, z);
            this.renderItem(tileInv.getStackInSlot(1), -press, tile, x, y, z);
            this.renderItem(tileInv.getStackInSlot(2), 0.0f, tile, x, y, z);
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179145_e();
        GlStateManager.func_179091_B();
    }
    
    private void renderItem(final ItemStack stack, final float o, final AEBaseTile tile, final double x, final double y, final double z) {
        if (!stack.func_190926_b()) {
            final ItemStack sis = stack.func_77946_l();
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(0.5f, 0.5f + o, 0.5f);
            GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179152_a(0.8333333f, 0.8333333f, 0.8333333f);
            if (!(sis.func_77973_b() instanceof ItemBlock)) {
                GlStateManager.func_179139_a(0.5, 0.5, 0.5);
            }
            Minecraft.func_71410_x().func_175599_af().func_181564_a(sis, ItemCameraTransforms.TransformType.FIXED);
            GlStateManager.func_179121_F();
        }
    }
    
    public static void registerTexture(final TextureStitchEvent.Pre event) {
        InscriberTESR.textureInside = event.getMap().func_174942_a(InscriberTESR.TEXTURE_INSIDE);
    }
    
    static {
        TEXTURE_INSIDE = new ResourceLocation("appliedenergistics2", "blocks/inscriber_inside");
    }
}
