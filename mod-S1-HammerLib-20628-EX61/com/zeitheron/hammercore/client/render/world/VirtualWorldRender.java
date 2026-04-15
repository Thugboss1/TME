// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.render.world;

import java.nio.ByteOrder;
import java.nio.ByteBuffer;
import com.zeitheron.hammercore.client.utils.RenderUtil;
import org.lwjgl.input.Mouse;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.EnumFacing;
import org.lwjgl.util.glu.GLU;
import org.lwjgl.opengl.GL11;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import it.unimi.dsi.fastutil.longs.LongIterator;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.util.math.Vec2f;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.minecraft.util.math.BlockPos;
import java.util.function.Predicate;
import java.nio.IntBuffer;
import java.nio.FloatBuffer;

public class VirtualWorldRender
{
    private static final FloatBuffer MODELVIEW_MATRIX_BUFFER;
    private static final FloatBuffer PROJECTION_MATRIX_BUFFER;
    private static final IntBuffer VIEWPORT_BUFFER;
    private static final FloatBuffer PIXEL_DEPTH_BUFFER;
    private static final FloatBuffer OBJECT_POS_BUFFER;
    public final VirtualWorld world;
    private Predicate<BlockPos> renderFilter;
    private BlockPos lastHitBlock;
    public Consumer<VirtualWorldRender> preRender;
    public Consumer<VirtualWorldRender> postRender;
    public BiConsumer<VirtualWorldRender, BlockPos> renderBlockHit;
    
    public VirtualWorldRender(final VirtualWorld world) {
        this.preRender = null;
        this.postRender = null;
        this.renderBlockHit = null;
        this.world = world;
    }
    
    public BlockPos getLastHitBlock() {
        return this.lastHitBlock;
    }
    
    public void render(final int x, final int y, final int width, final int height, final int backgroundColor) {
        final Vec2f mousePosition = setupCamera(x, y, width, height, backgroundColor);
        if (this.preRender != null) {
            this.preRender.accept(this);
        }
        final Minecraft minecraft = Minecraft.func_71410_x();
        minecraft.field_71446_o.func_110577_a(TextureMap.field_110575_b);
        final BlockRendererDispatcher dispatcher = minecraft.func_175602_ab();
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_176600_a);
        for (final long l : this.world.states.VALUES.keySet()) {
            final BlockPos pos = BlockPos.func_177969_a(l);
            if (this.renderFilter != null && !this.renderFilter.test(pos)) {
                continue;
            }
            final IBlockState blockState = this.world.func_180495_p(pos);
            dispatcher.func_175018_a(blockState, pos, (IBlockAccess)this.world, buffer);
        }
        tessellator.func_78381_a();
        for (final long l : this.world.tiles.VALUES.keySet()) {
            final BlockPos pos = BlockPos.func_177969_a(l);
            if (this.renderFilter != null && !this.renderFilter.test(pos)) {
                continue;
            }
            final TileEntity tile = this.world.func_175625_s(pos);
            if (tile == null) {
                continue;
            }
            TileEntityRendererDispatcher.field_147556_a.func_180546_a(tile, Minecraft.func_71410_x().func_184121_ak(), -1);
        }
        if (mousePosition != null) {
            this.lastHitBlock = this.handleMouseHit(mousePosition);
        }
        else {
            this.lastHitBlock = null;
        }
        if (this.lastHitBlock != null && this.renderBlockHit != null) {
            this.renderBlockHit.accept(this, this.lastHitBlock);
        }
        if (this.postRender != null) {
            this.postRender.accept(this);
        }
        resetCamera();
    }
    
    private BlockPos handleMouseHit(final Vec2f mousePosition) {
        GL11.glReadPixels((int)mousePosition.field_189982_i, (int)mousePosition.field_189983_j, 1, 1, 6402, 5126, VirtualWorldRender.PIXEL_DEPTH_BUFFER);
        VirtualWorldRender.PIXEL_DEPTH_BUFFER.rewind();
        final float pixelDepth = VirtualWorldRender.PIXEL_DEPTH_BUFFER.get();
        VirtualWorldRender.PIXEL_DEPTH_BUFFER.rewind();
        GL11.glGetFloat(2982, VirtualWorldRender.MODELVIEW_MATRIX_BUFFER);
        GL11.glGetFloat(2983, VirtualWorldRender.PROJECTION_MATRIX_BUFFER);
        GL11.glGetInteger(2978, VirtualWorldRender.VIEWPORT_BUFFER);
        VirtualWorldRender.MODELVIEW_MATRIX_BUFFER.rewind();
        VirtualWorldRender.PROJECTION_MATRIX_BUFFER.rewind();
        VirtualWorldRender.VIEWPORT_BUFFER.rewind();
        GLU.gluUnProject(mousePosition.field_189982_i, mousePosition.field_189983_j, pixelDepth, VirtualWorldRender.MODELVIEW_MATRIX_BUFFER, VirtualWorldRender.PROJECTION_MATRIX_BUFFER, VirtualWorldRender.VIEWPORT_BUFFER, VirtualWorldRender.OBJECT_POS_BUFFER);
        VirtualWorldRender.VIEWPORT_BUFFER.rewind();
        VirtualWorldRender.PROJECTION_MATRIX_BUFFER.rewind();
        VirtualWorldRender.MODELVIEW_MATRIX_BUFFER.rewind();
        VirtualWorldRender.OBJECT_POS_BUFFER.rewind();
        final float posX = VirtualWorldRender.OBJECT_POS_BUFFER.get();
        final float posY = VirtualWorldRender.OBJECT_POS_BUFFER.get();
        final float posZ = VirtualWorldRender.OBJECT_POS_BUFFER.get();
        VirtualWorldRender.OBJECT_POS_BUFFER.rewind();
        if (posY < -100.0f) {
            return null;
        }
        BlockPos pos = new BlockPos((double)posX, (double)posY, (double)posZ);
        if (this.world.func_175623_d(pos)) {
            for (final EnumFacing offset : EnumFacing.field_82609_l) {
                final BlockPos relative = pos.func_177972_a(offset);
                if (!this.world.func_175623_d(relative)) {
                    pos = relative;
                    break;
                }
            }
        }
        if (this.world.func_175623_d(pos)) {
            return null;
        }
        return pos;
    }
    
    public static Vec2f setupCamera(final int x, final int y, final int width, final int height, final int skyColor) {
        final Minecraft mc = Minecraft.func_71410_x();
        final ScaledResolution resolution = new ScaledResolution(mc);
        GlStateManager.func_179123_a();
        mc.field_71460_t.func_175072_h();
        GlStateManager.func_179140_f();
        GlStateManager.func_179126_j();
        GlStateManager.func_179147_l();
        final int windowWidth = (int)(width / (resolution.func_78326_a() * 1.0) * mc.field_71443_c);
        final int windowHeight = (int)(height / (resolution.func_78328_b() * 1.0) * mc.field_71440_d);
        final int windowX = (int)(x / (resolution.func_78326_a() * 1.0) * mc.field_71443_c);
        final int windowY = mc.field_71440_d - (int)(y / (resolution.func_78328_b() * 1.0) * mc.field_71440_d) - windowHeight;
        final int mouseX = Mouse.getX();
        final int mouseY = Mouse.getY();
        Vec2f mousePosition = null;
        if (mouseX >= windowX && mouseY >= windowY && mouseX - windowX < windowWidth && mouseY - windowY < windowHeight) {
            mousePosition = new Vec2f((float)mouseX, (float)mouseY);
        }
        GlStateManager.func_179083_b(windowX, windowY, windowWidth, windowHeight);
        if (skyColor >= 0) {
            GL11.glEnable(3089);
            GL11.glScissor(windowX, windowY, windowWidth, windowHeight);
            RenderUtil.setGlClearColorFromInt(skyColor, 255);
            GlStateManager.func_179086_m(16640);
            GL11.glDisable(3089);
        }
        GlStateManager.func_179128_n(5889);
        GlStateManager.func_179094_E();
        GlStateManager.func_179096_D();
        final float aspectRatio = width / (height * 1.0f);
        GLU.gluPerspective(60.0f, aspectRatio, 0.1f, 10000.0f);
        GlStateManager.func_179128_n(5888);
        GlStateManager.func_179094_E();
        GlStateManager.func_179096_D();
        GLU.gluLookAt(0.0f, 0.0f, -10.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
        return mousePosition;
    }
    
    public static void resetCamera() {
        final Minecraft minecraft = Minecraft.func_71410_x();
        GlStateManager.func_179083_b(0, 0, minecraft.field_71443_c, minecraft.field_71440_d);
        GlStateManager.func_179128_n(5889);
        GlStateManager.func_179121_F();
        GlStateManager.func_179128_n(5888);
        GlStateManager.func_179121_F();
        GlStateManager.func_179099_b();
    }
    
    static {
        MODELVIEW_MATRIX_BUFFER = ByteBuffer.allocateDirect(64).order(ByteOrder.nativeOrder()).asFloatBuffer();
        PROJECTION_MATRIX_BUFFER = ByteBuffer.allocateDirect(64).order(ByteOrder.nativeOrder()).asFloatBuffer();
        VIEWPORT_BUFFER = ByteBuffer.allocateDirect(64).order(ByteOrder.nativeOrder()).asIntBuffer();
        PIXEL_DEPTH_BUFFER = ByteBuffer.allocateDirect(4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        OBJECT_POS_BUFFER = ByteBuffer.allocateDirect(12).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }
}
