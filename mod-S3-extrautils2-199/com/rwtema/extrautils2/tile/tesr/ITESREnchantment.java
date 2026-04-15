// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile.tesr;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.RenderHelper;
import java.util.Collection;
import com.rwtema.extrautils2.transfernodes.FacingHelper;
import java.util.ArrayList;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.math.Vec3d;
import java.util.Arrays;
import com.rwtema.extrautils2.render.IVertexBuffer;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import com.rwtema.extrautils2.tile.XUTile;

public interface ITESREnchantment<T extends XUTile> extends ITESRHookSimple<T>
{
    public static final ResourceLocation RES_ITEM_GLINT = new ResourceLocation("textures/misc/enchanted_item_glint.png");
    
    default void renderModel(final List<BakedQuad> listQuads, final BlockPos pos, final int color, final double dx, final double dy, final double dz) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final IVertexBuffer vertexbuffer = IVertexBuffer.getVertexBuffer(tessellator);
        for (int i = 0, j = listQuads.size(); i < j; ++i) {
            final BakedQuad bakedquad = listQuads.get(i);
            final int[] data = Arrays.copyOf(bakedquad.func_178209_a(), 28);
            final Vec3d[] vec3ds = new Vec3d[4];
            float cx = 0.0f;
            float cy = 0.0f;
            float cz = 0.0f;
            for (int k = 0; k < 4; ++k) {
                final float x = Float.intBitsToFloat(data[k * 7]);
                cx += x / 4.0f;
                final float y = Float.intBitsToFloat(data[k * 7 + 1]);
                cy += y / 4.0f;
                final float z = Float.intBitsToFloat(data[k * 7 + 2]);
                cz += z / 4.0f;
                vec3ds[k] = new Vec3d((double)x, (double)y, (double)z);
            }
            final Vec3d center = new Vec3d((double)cx, (double)cy, (double)cz);
            Vec3d a = null;
            for (int l = 0; l < 4; ++l) {
                a = vec3ds[l].func_178788_d(center);
                if (!a.equals((Object)Vec3d.field_186680_a)) {
                    break;
                }
                a = null;
            }
            if (a != null) {
                Vec3d b = null;
                for (int m = 1; m < 4; ++m) {
                    b = vec3ds[m].func_178788_d(center);
                    if (!b.equals((Object)Vec3d.field_186680_a) && b.func_72436_e(a) >= 0.01) {
                        break;
                    }
                    b = null;
                }
                if (b != null) {
                    final Vec3d normal = a.func_72431_c(b).func_72432_b();
                    final float v = 0.00390625f;
                    for (int k2 = 0; k2 < 4; ++k2) {
                        final Vec3d offset = vec3ds[k2].func_178788_d(center).func_72432_b();
                        data[k2 * 7] = Float.floatToRawIntBits((float)(Float.intBitsToFloat(data[k2 * 7]) + (offset.field_72450_a + normal.field_72450_a) * v));
                        data[k2 * 7 + 1] = Float.floatToRawIntBits((float)(Float.intBitsToFloat(data[k2 * 7 + 1]) + (offset.field_72450_a + normal.field_72448_b) * v));
                        data[k2 * 7 + 2] = Float.floatToRawIntBits((float)(Float.intBitsToFloat(data[k2 * 7 + 2]) + (offset.field_72450_a + normal.field_72449_c) * v));
                    }
                    vertexbuffer.setTranslation(0.0, 0.0, 0.0);
                    vertexbuffer.begin(7, DefaultVertexFormats.field_176599_b);
                    vertexbuffer.addVertexData(data);
                    vertexbuffer.putColor4(color);
                    vertexbuffer.putPosition(dx, dy, dz);
                    vertexbuffer.putNormal((float)normal.field_72450_a, (float)normal.field_72448_b, (float)normal.field_72449_c);
                    tessellator.func_78381_a();
                    vertexbuffer.setTranslation(0.0, 0.0, 0.0);
                    GlStateManager.func_179137_b(-22.21232123, 0.0, 0.0);
                    GlStateManager.func_179114_b(76.23451f, 0.0f, 0.0f, 1.0f);
                }
            }
        }
    }
    
    default boolean shouldShowEnchantment() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    default void renderTileEntityAt(final T tile, final double x, final double y, final double z, final float partialTicks, final int destroyStage) {
        if (!this.shouldShowEnchantment()) {
            return;
        }
        if (destroyStage != -1) {
            return;
        }
        final IBlockAccess world = (IBlockAccess)MinecraftForgeClient.getRegionRenderCache(tile.func_145831_w(), tile.func_174877_v());
        final BlockPos pos = tile.func_174877_v();
        IBlockState state = world.func_180495_p(pos);
        final IBakedModel model = Minecraft.func_71410_x().func_175602_ab().func_184389_a(state);
        state = state.func_177230_c().getExtendedState(state, world, pos);
        final long positionRandom = MathHelper.func_180186_a((Vec3i)pos);
        final ArrayList<BakedQuad> quads = new ArrayList<BakedQuad>();
        for (final EnumFacing enumFacing : FacingHelper.facingPlusNull) {
            quads.addAll(model.func_188616_a(state, enumFacing, positionRandom));
        }
        final TextureManager textureManager = Minecraft.func_71410_x().func_110434_K();
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179147_l();
        GlStateManager.func_179140_f();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_COLOR, GlStateManager.DestFactor.ONE);
        textureManager.func_110577_a(ITESREnchantment.RES_ITEM_GLINT);
        GlStateManager.func_179129_p();
        RenderHelper.func_74518_a();
        GlStateManager.func_179094_E();
        GlStateManager.func_179128_n(5890);
        final int color = -2143236865;
        final long systemTime = Minecraft.func_71386_F() + 31232343L * MathHelper.func_180186_a((Vec3i)tile.func_174877_v());
        GlStateManager.func_179094_E();
        GlStateManager.func_179096_D();
        GlStateManager.func_179152_a(8.0f, 8.0f, 8.0f);
        final float f = systemTime % 3000L / 3000.0f / 8.0f;
        GlStateManager.func_179109_b(f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(-50.0f, 0.0f, 0.0f, 1.0f);
        renderModel(quads, pos, color, x, y, z);
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179096_D();
        GlStateManager.func_179152_a(8.0f, 8.0f, 8.0f);
        final float f2 = systemTime % 4873L / 4873.0f / 8.0f;
        GlStateManager.func_179109_b(-f2, 0.0f, 0.0f);
        GlStateManager.func_179114_b(10.0f, 0.0f, 0.0f, 1.0f);
        renderModel(quads, pos, color, x, y, z);
        GlStateManager.func_179121_F();
        GlStateManager.func_179128_n(5888);
        GlStateManager.func_179121_F();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179145_e();
        GlStateManager.func_179084_k();
        GlStateManager.func_179132_a(true);
        textureManager.func_110577_a(TextureMap.field_110575_b);
        RenderHelper.func_74519_b();
    }
}
