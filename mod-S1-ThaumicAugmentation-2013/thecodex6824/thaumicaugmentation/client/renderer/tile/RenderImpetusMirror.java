// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.renderer.tile;

import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import java.util.Random;
import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.IDirectionalBlock;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.Vec3d;
import thecodex6824.thaumicaugmentation.client.renderer.texture.TATextures;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.util.EnumFacing;
import java.nio.FloatBuffer;
import thecodex6824.thaumicaugmentation.common.tile.TileImpetusMirror;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderImpetusMirror extends TileEntitySpecialRenderer<TileImpetusMirror>
{
    protected static final double LAYER_OFFSET = 0.01;
    protected static final FloatBuffer BUFFER_X;
    protected static final FloatBuffer BUFFER_Y;
    protected static final FloatBuffer BUFFER_Z;
    protected static final FloatBuffer BUFFER_W;
    
    protected void setupLayer(final double x, final double y, final double z, final EnumFacing facing, final int index) {
        final double px = (float)TileEntityRendererDispatcher.field_147554_b;
        final double py = (float)TileEntityRendererDispatcher.field_147555_c;
        final double pz = (float)TileEntityRendererDispatcher.field_147552_d;
        final Vec3d cam = ActiveRenderInfo.getCameraPosition();
        GlStateManager.func_179094_E();
        float layer = (float)(16 - index);
        float scaleFactor = 0.0625f;
        if (index == 0) {
            Minecraft.func_71410_x().field_71446_o.func_110577_a(TATextures.TUNNEL);
            layer = 65.0f;
            scaleFactor = 0.125f;
            GlStateManager.func_179147_l();
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        }
        else if (index == 1) {
            Minecraft.func_71410_x().field_71446_o.func_110577_a(TATextures.MIRROR_PARTICLES);
            GlStateManager.func_179147_l();
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ONE);
            scaleFactor = 0.5f;
        }
        switch (facing) {
            case UP: {
                GlStateManager.func_179137_b(px, y + 0.01 + (-(y + 0.01) + cam.field_72448_b) / (-(y + 0.01) + layer + cam.field_72448_b), pz);
                break;
            }
            case WEST: {
                GlStateManager.func_179137_b(x + 0.99 + (x + 0.99 - cam.field_72450_a) / (x + 0.99 + layer - cam.field_72450_a), py, pz);
                break;
            }
            case EAST: {
                GlStateManager.func_179137_b(x + 0.01 + (-(x + 0.01) + cam.field_72450_a) / (-(x + 0.01) + layer + cam.field_72450_a), py, pz);
                break;
            }
            case NORTH: {
                GlStateManager.func_179137_b(px, py, z + 0.99 + (z + 0.99 - cam.field_72449_c) / (z + 0.99 + layer - cam.field_72449_c));
                break;
            }
            case SOUTH: {
                GlStateManager.func_179137_b(px, py, z + 0.01 + (-(z + 0.01) + cam.field_72449_c) / (-(z + 0.01) + layer + cam.field_72449_c));
                break;
            }
            default: {
                GlStateManager.func_179137_b(px, y + 0.99 + (y + 0.99 - cam.field_72448_b) / (y + 0.99 + layer - cam.field_72448_b), pz);
                break;
            }
        }
        GlStateManager.func_179149_a(GlStateManager.TexGen.S, 9217);
        GlStateManager.func_179149_a(GlStateManager.TexGen.T, 9217);
        GlStateManager.func_179149_a(GlStateManager.TexGen.R, 9217);
        GlStateManager.func_179149_a(GlStateManager.TexGen.Q, 9216);
        switch (facing) {
            case WEST:
            case EAST: {
                GlStateManager.func_179105_a(GlStateManager.TexGen.S, 9473, RenderImpetusMirror.BUFFER_Z);
                GlStateManager.func_179105_a(GlStateManager.TexGen.T, 9473, RenderImpetusMirror.BUFFER_Y);
                GlStateManager.func_179105_a(GlStateManager.TexGen.R, 9473, RenderImpetusMirror.BUFFER_W);
                GlStateManager.func_179105_a(GlStateManager.TexGen.Q, 9474, RenderImpetusMirror.BUFFER_X);
                break;
            }
            case NORTH:
            case SOUTH: {
                GlStateManager.func_179105_a(GlStateManager.TexGen.S, 9473, RenderImpetusMirror.BUFFER_X);
                GlStateManager.func_179105_a(GlStateManager.TexGen.T, 9473, RenderImpetusMirror.BUFFER_Y);
                GlStateManager.func_179105_a(GlStateManager.TexGen.R, 9473, RenderImpetusMirror.BUFFER_W);
                GlStateManager.func_179105_a(GlStateManager.TexGen.Q, 9474, RenderImpetusMirror.BUFFER_Z);
                break;
            }
            default: {
                GlStateManager.func_179105_a(GlStateManager.TexGen.S, 9473, RenderImpetusMirror.BUFFER_X);
                GlStateManager.func_179105_a(GlStateManager.TexGen.T, 9473, RenderImpetusMirror.BUFFER_Z);
                GlStateManager.func_179105_a(GlStateManager.TexGen.R, 9473, RenderImpetusMirror.BUFFER_W);
                GlStateManager.func_179105_a(GlStateManager.TexGen.Q, 9474, RenderImpetusMirror.BUFFER_Y);
                break;
            }
        }
        GlStateManager.func_179087_a(GlStateManager.TexGen.S);
        GlStateManager.func_179087_a(GlStateManager.TexGen.T);
        GlStateManager.func_179087_a(GlStateManager.TexGen.R);
        GlStateManager.func_179087_a(GlStateManager.TexGen.Q);
        GlStateManager.func_179121_F();
        GlStateManager.func_179128_n(5890);
        GlStateManager.func_179094_E();
        GlStateManager.func_179096_D();
        GlStateManager.func_179137_b(0.0, System.currentTimeMillis() % 70000L / 250000.0, 0.0);
        GlStateManager.func_179152_a(scaleFactor, scaleFactor, scaleFactor);
        GlStateManager.func_179137_b(0.5, 0.5, 0.0);
        GlStateManager.func_179114_b((index * index * 4321 + index * 9) * 2.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179137_b(-0.5, -0.5, 0.0);
        switch (facing) {
            case UP: {
                GlStateManager.func_179137_b(-px, -pz, -py);
                GlStateManager.func_179137_b(cam.field_72450_a * layer / (y + 0.01 - cam.field_72448_b), cam.field_72449_c * layer / (y + 0.01 - cam.field_72448_b), -py);
                break;
            }
            case WEST: {
                GlStateManager.func_179137_b(-pz, -py, -px);
                GlStateManager.func_179137_b(cam.field_72449_c * layer / (x + 0.99 - cam.field_72450_a), cam.field_72448_b * layer / (x + 0.99 - cam.field_72450_a), -px);
                break;
            }
            case EAST: {
                GlStateManager.func_179137_b(-pz, -py, -px);
                GlStateManager.func_179137_b(cam.field_72449_c * layer / (-(x + 0.01) + cam.field_72450_a), cam.field_72448_b * layer / (-(x + 0.01) + cam.field_72450_a), -px);
                break;
            }
            case NORTH: {
                GlStateManager.func_179137_b(-px, -py, -pz);
                GlStateManager.func_179137_b(cam.field_72450_a * layer / (z + 0.99 - cam.field_72449_c), cam.field_72448_b * layer / (z + 0.99 - cam.field_72449_c), -pz);
                break;
            }
            case SOUTH: {
                GlStateManager.func_179137_b(-px, -py, -pz);
                GlStateManager.func_179137_b(cam.field_72450_a * layer / (-(z + 0.01) + cam.field_72449_c), cam.field_72448_b * layer / (-(z + 0.01) + cam.field_72449_c), -pz);
                break;
            }
            default: {
                GlStateManager.func_179137_b(-px, -pz, -py);
                GlStateManager.func_179137_b(cam.field_72450_a * layer / (-(y + 0.99) + cam.field_72448_b), cam.field_72449_c * layer / (-(y + 0.99) + cam.field_72448_b), -py);
                break;
            }
        }
    }
    
    public void render(final TileImpetusMirror te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        super.func_192841_a((TileEntity)te, x, y, z, partialTicks, destroyStage, alpha);
        final IBlockState state = te.func_145831_w().func_180495_p(te.func_174877_v());
        if (state.func_177227_a().contains(IDirectionalBlock.DIRECTION)) {
            final EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION);
            Entity rv = Minecraft.func_71410_x().func_175606_aa();
            rv = (Entity)((rv != null) ? rv : Minecraft.func_71410_x().field_71439_g);
            final double dist = rv.func_174824_e(partialTicks).func_186679_c(te.func_174877_v().func_177958_n() + 0.5, te.func_174877_v().func_177956_o() + 0.25, te.func_174877_v().func_177952_p() + 0.5);
            if (facing != null && !te.getLink().isInvalid() && dist < 4096.0) {
                final Random random = new Random(31100L);
                final Tessellator t = Tessellator.func_178181_a();
                final BufferBuilder buffer = t.func_178180_c();
                GlStateManager.func_179094_E();
                GlStateManager.func_179140_f();
                for (int i = 0; i < 16; ++i) {
                    this.setupLayer(x, y, z, facing, i);
                    float colorMod;
                    float red;
                    float green;
                    float blue;
                    if (i == 0) {
                        colorMod = 0.1f;
                        red = 1.0f;
                        green = 1.0f;
                        blue = 1.0f;
                    }
                    else {
                        colorMod = 1.0f / (16 - i + 1.0f);
                        red = random.nextFloat() * 0.5f + 0.1f;
                        green = random.nextFloat() * 0.5f + 0.4f;
                        blue = random.nextFloat() * 0.5f + 0.5f;
                    }
                    buffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
                    switch (facing) {
                        case UP: {
                            buffer.func_181662_b(x + 0.1875, y + 0.01, z + 0.1875).func_181666_a(red * colorMod, green * colorMod, blue * colorMod, 1.0f).func_181675_d();
                            buffer.func_181662_b(x + 0.1875, y + 0.01, z + 0.8125).func_181666_a(red * colorMod, green * colorMod, blue * colorMod, 1.0f).func_181675_d();
                            buffer.func_181662_b(x + 0.8125, y + 0.01, z + 0.8125).func_181666_a(red * colorMod, green * colorMod, blue * colorMod, 1.0f).func_181675_d();
                            buffer.func_181662_b(x + 0.8125, y + 0.01, z + 0.1875).func_181666_a(red * colorMod, green * colorMod, blue * colorMod, 1.0f).func_181675_d();
                            break;
                        }
                        case WEST: {
                            buffer.func_181662_b(x + 0.99, y + 0.1875, z + 0.1875).func_181666_a(red * colorMod, green * colorMod, blue * colorMod, 1.0f).func_181675_d();
                            buffer.func_181662_b(x + 0.99, y + 0.1875, z + 0.8125).func_181666_a(red * colorMod, green * colorMod, blue * colorMod, 1.0f).func_181675_d();
                            buffer.func_181662_b(x + 0.99, y + 0.8125, z + 0.8125).func_181666_a(red * colorMod, green * colorMod, blue * colorMod, 1.0f).func_181675_d();
                            buffer.func_181662_b(x + 0.99, y + 0.8125, z + 0.1875).func_181666_a(red * colorMod, green * colorMod, blue * colorMod, 1.0f).func_181675_d();
                            break;
                        }
                        case EAST: {
                            buffer.func_181662_b(x + 0.01, y + 0.8125, z + 0.1875).func_181666_a(red * colorMod, green * colorMod, blue * colorMod, 1.0f).func_181675_d();
                            buffer.func_181662_b(x + 0.01, y + 0.8125, z + 0.8125).func_181666_a(red * colorMod, green * colorMod, blue * colorMod, 1.0f).func_181675_d();
                            buffer.func_181662_b(x + 0.01, y + 0.1875, z + 0.8125).func_181666_a(red * colorMod, green * colorMod, blue * colorMod, 1.0f).func_181675_d();
                            buffer.func_181662_b(x + 0.01, y + 0.1875, z + 0.1875).func_181666_a(red * colorMod, green * colorMod, blue * colorMod, 1.0f).func_181675_d();
                            break;
                        }
                        case NORTH: {
                            buffer.func_181662_b(x + 0.1875, y + 0.1875, z + 0.99).func_181666_a(red * colorMod, green * colorMod, blue * colorMod, 1.0f).func_181675_d();
                            buffer.func_181662_b(x + 0.1875, y + 0.8125, z + 0.99).func_181666_a(red * colorMod, green * colorMod, blue * colorMod, 1.0f).func_181675_d();
                            buffer.func_181662_b(x + 0.8125, y + 0.8125, z + 0.99).func_181666_a(red * colorMod, green * colorMod, blue * colorMod, 1.0f).func_181675_d();
                            buffer.func_181662_b(x + 0.8125, y + 0.1875, z + 0.99).func_181666_a(red * colorMod, green * colorMod, blue * colorMod, 1.0f).func_181675_d();
                            break;
                        }
                        case SOUTH: {
                            buffer.func_181662_b(x + 0.1875, y + 0.8125, z + 0.01).func_181666_a(red * colorMod, green * colorMod, blue * colorMod, 1.0f).func_181675_d();
                            buffer.func_181662_b(x + 0.1875, y + 0.1875, z + 0.01).func_181666_a(red * colorMod, green * colorMod, blue * colorMod, 1.0f).func_181675_d();
                            buffer.func_181662_b(x + 0.8125, y + 0.1875, z + 0.01).func_181666_a(red * colorMod, green * colorMod, blue * colorMod, 1.0f).func_181675_d();
                            buffer.func_181662_b(x + 0.8125, y + 0.8125, z + 0.01).func_181666_a(red * colorMod, green * colorMod, blue * colorMod, 1.0f).func_181675_d();
                            break;
                        }
                        default: {
                            buffer.func_181662_b(x + 0.1875, y + 0.99, z + 0.8125).func_181666_a(red * colorMod, green * colorMod, blue * colorMod, 1.0f).func_181675_d();
                            buffer.func_181662_b(x + 0.1875, y + 0.99, z + 0.1875).func_181666_a(red * colorMod, green * colorMod, blue * colorMod, 1.0f).func_181675_d();
                            buffer.func_181662_b(x + 0.8125, y + 0.99, z + 0.1875).func_181666_a(red * colorMod, green * colorMod, blue * colorMod, 1.0f).func_181675_d();
                            buffer.func_181662_b(x + 0.8125, y + 0.99, z + 0.8125).func_181666_a(red * colorMod, green * colorMod, blue * colorMod, 1.0f).func_181675_d();
                            break;
                        }
                    }
                    t.func_78381_a();
                    GlStateManager.func_179121_F();
                    GlStateManager.func_179128_n(5888);
                }
                GlStateManager.func_179100_b(GlStateManager.TexGen.S);
                GlStateManager.func_179100_b(GlStateManager.TexGen.T);
                GlStateManager.func_179100_b(GlStateManager.TexGen.R);
                GlStateManager.func_179100_b(GlStateManager.TexGen.Q);
                GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
                GlStateManager.func_179084_k();
                GlStateManager.func_179145_e();
                GlStateManager.func_179121_F();
            }
        }
    }
    
    static {
        BUFFER_X = (FloatBuffer)GLAllocation.func_74529_h(16).put(1.0f).put(0.0f).put(0.0f).put(0.0f).flip();
        BUFFER_Y = (FloatBuffer)GLAllocation.func_74529_h(16).put(0.0f).put(1.0f).put(0.0f).put(0.0f).flip();
        BUFFER_Z = (FloatBuffer)GLAllocation.func_74529_h(16).put(0.0f).put(0.0f).put(1.0f).put(0.0f).flip();
        BUFFER_W = (FloatBuffer)GLAllocation.func_74529_h(16).put(0.0f).put(0.0f).put(0.0f).put(1.0f).flip();
    }
}
