// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render;

import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.item.ItemStack;
import codechicken.lib.vec.Transformation;
import codechicken.lib.vec.Scale;
import codechicken.lib.vec.Matrix4;
import codechicken.lib.vec.Rotation;
import codechicken.lib.vec.Rectangle4i;
import net.minecraftforge.fluids.Fluid;
import codechicken.lib.texture.TextureUtils;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import codechicken.lib.vec.Cuboid6;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.item.EntityItem;
import codechicken.lib.vec.uv.IconTransformation;
import net.minecraft.client.renderer.entity.RenderEntityItem;
import codechicken.lib.vec.Vector3;

public class RenderUtils
{
    private static Vector3[] vectors;
    private static RenderEntityItem uniformRenderItem;
    private static boolean hasInitRenderItem;
    private static ThreadLocal<IconTransformation> iconTransformCache;
    private static EntityItem entityItem;
    
    private static void loadItemRenderer() {
        if (!RenderUtils.hasInitRenderItem) {
            final Minecraft minecraft = Minecraft.func_71410_x();
            RenderUtils.uniformRenderItem = new RenderEntityItem(minecraft.func_175598_ae(), minecraft.func_175599_af());
            RenderUtils.hasInitRenderItem = true;
        }
    }
    
    public static void renderFluidQuad(final Vector3 point1, final Vector3 point2, final Vector3 point3, final Vector3 point4, final TextureAtlasSprite icon, final double res) {
        renderFluidQuad(point2, RenderUtils.vectors[0].set(point4).subtract(point1), RenderUtils.vectors[1].set(point1).subtract(point2), icon, res);
    }
    
    public static void renderFluidQuad(final Vector3 base, final Vector3 wide, final Vector3 high, final TextureAtlasSprite icon, final double res) {
        final BufferBuilder r = CCRenderState.instance().getBuffer();
        final double u1 = icon.func_94209_e();
        final double du = icon.func_94212_f() - icon.func_94209_e();
        final double v2 = icon.func_94210_h();
        final double dv = icon.func_94210_h() - icon.func_94206_g();
        final double wlen = wide.mag();
        final double hlen = high.mag();
        double rx;
        for (double x = 0.0; x < wlen; x += rx) {
            rx = wlen - x;
            if (rx > res) {
                rx = res;
            }
            double ry;
            for (double y = 0.0; y < hlen; y += ry) {
                ry = hlen - y;
                if (ry > res) {
                    ry = res;
                }
                final Vector3 dx1 = RenderUtils.vectors[2].set(wide).multiply(x / wlen);
                final Vector3 dx2 = RenderUtils.vectors[3].set(wide).multiply((x + rx) / wlen);
                final Vector3 dy1 = RenderUtils.vectors[4].set(high).multiply(y / hlen);
                final Vector3 dy2 = RenderUtils.vectors[5].set(high).multiply((y + ry) / hlen);
                r.func_181662_b(base.x + dx1.x + dy2.x, base.y + dx1.y + dy2.y, base.z + dx1.z + dy2.z).func_187315_a(u1, v2 - ry / res * dv).func_181675_d();
                r.func_181662_b(base.x + dx1.x + dy1.x, base.y + dx1.y + dy1.y, base.z + dx1.z + dy1.z).func_187315_a(u1, v2).func_181675_d();
                r.func_181662_b(base.x + dx2.x + dy1.x, base.y + dx2.y + dy1.y, base.z + dx2.z + dy1.z).func_187315_a(u1 + rx / res * du, v2).func_181675_d();
                r.func_181662_b(base.x + dx2.x + dy2.x, base.y + dx2.y + dy2.y, base.z + dx2.z + dy2.z).func_187315_a(u1 + rx / res * du, v2 - ry / res * dv).func_181675_d();
            }
        }
    }
    
    public static void translateToWorldCoords(final Entity entity, final float frame) {
        final double interpPosX = entity.field_70142_S + (entity.field_70165_t - entity.field_70142_S) * frame;
        final double interpPosY = entity.field_70137_T + (entity.field_70163_u - entity.field_70137_T) * frame;
        final double interpPosZ = entity.field_70136_U + (entity.field_70161_v - entity.field_70136_U) * frame;
        GlStateManager.func_179137_b(-interpPosX, -interpPosY, -interpPosZ);
    }
    
    public static void drawCuboidOutline(final Cuboid6 c) {
        final CCRenderState state = CCRenderState.instance();
        final BufferBuilder r = state.startDrawing(3, DefaultVertexFormats.field_181705_e);
        r.func_181662_b(c.min.x, c.min.y, c.min.z).func_181675_d();
        r.func_181662_b(c.max.x, c.min.y, c.min.z).func_181675_d();
        r.func_181662_b(c.max.x, c.min.y, c.max.z).func_181675_d();
        r.func_181662_b(c.min.x, c.min.y, c.max.z).func_181675_d();
        r.func_181662_b(c.min.x, c.min.y, c.min.z).func_181675_d();
        state.draw();
        state.startDrawing(3, DefaultVertexFormats.field_181705_e);
        r.func_181662_b(c.min.x, c.max.y, c.min.z).func_181675_d();
        r.func_181662_b(c.max.x, c.max.y, c.min.z).func_181675_d();
        r.func_181662_b(c.max.x, c.max.y, c.max.z).func_181675_d();
        r.func_181662_b(c.min.x, c.max.y, c.max.z).func_181675_d();
        r.func_181662_b(c.min.x, c.max.y, c.min.z).func_181675_d();
        state.draw();
        state.startDrawing(1, DefaultVertexFormats.field_181705_e);
        r.func_181662_b(c.min.x, c.min.y, c.min.z).func_181675_d();
        r.func_181662_b(c.min.x, c.max.y, c.min.z).func_181675_d();
        r.func_181662_b(c.max.x, c.min.y, c.min.z).func_181675_d();
        r.func_181662_b(c.max.x, c.max.y, c.min.z).func_181675_d();
        r.func_181662_b(c.max.x, c.min.y, c.max.z).func_181675_d();
        r.func_181662_b(c.max.x, c.max.y, c.max.z).func_181675_d();
        r.func_181662_b(c.min.x, c.min.y, c.max.z).func_181675_d();
        r.func_181662_b(c.min.x, c.max.y, c.max.z).func_181675_d();
        state.draw();
    }
    
    public static void drawCuboidSolid(final Cuboid6 c) {
        final CCRenderState ccrs = CCRenderState.instance();
        final BufferBuilder buffer = ccrs.startDrawing(7, DefaultVertexFormats.field_181705_e);
        buffer.func_181662_b(c.min.x, c.max.y, c.min.z).func_181675_d();
        buffer.func_181662_b(c.max.x, c.max.y, c.min.z).func_181675_d();
        buffer.func_181662_b(c.max.x, c.min.y, c.min.z).func_181675_d();
        buffer.func_181662_b(c.min.x, c.min.y, c.min.z).func_181675_d();
        buffer.func_181662_b(c.min.x, c.min.y, c.max.z).func_181675_d();
        buffer.func_181662_b(c.max.x, c.min.y, c.max.z).func_181675_d();
        buffer.func_181662_b(c.max.x, c.max.y, c.max.z).func_181675_d();
        buffer.func_181662_b(c.min.x, c.max.y, c.max.z).func_181675_d();
        buffer.func_181662_b(c.min.x, c.min.y, c.min.z).func_181675_d();
        buffer.func_181662_b(c.max.x, c.min.y, c.min.z).func_181675_d();
        buffer.func_181662_b(c.max.x, c.min.y, c.max.z).func_181675_d();
        buffer.func_181662_b(c.min.x, c.min.y, c.max.z).func_181675_d();
        buffer.func_181662_b(c.min.x, c.max.y, c.max.z).func_181675_d();
        buffer.func_181662_b(c.max.x, c.max.y, c.max.z).func_181675_d();
        buffer.func_181662_b(c.max.x, c.max.y, c.min.z).func_181675_d();
        buffer.func_181662_b(c.min.x, c.max.y, c.min.z).func_181675_d();
        buffer.func_181662_b(c.min.x, c.min.y, c.max.z).func_181675_d();
        buffer.func_181662_b(c.min.x, c.max.y, c.max.z).func_181675_d();
        buffer.func_181662_b(c.min.x, c.max.y, c.min.z).func_181675_d();
        buffer.func_181662_b(c.min.x, c.min.y, c.min.z).func_181675_d();
        buffer.func_181662_b(c.max.x, c.min.y, c.min.z).func_181675_d();
        buffer.func_181662_b(c.max.x, c.max.y, c.min.z).func_181675_d();
        buffer.func_181662_b(c.max.x, c.max.y, c.max.z).func_181675_d();
        buffer.func_181662_b(c.max.x, c.min.y, c.max.z).func_181675_d();
        ccrs.draw();
    }
    
    public static void renderFluidCuboid(final Cuboid6 bound, final TextureAtlasSprite tex, final double res) {
        renderFluidQuad(new Vector3(bound.min.x, bound.min.y, bound.min.z), new Vector3(bound.max.x, bound.min.y, bound.min.z), new Vector3(bound.max.x, bound.min.y, bound.max.z), new Vector3(bound.min.x, bound.min.y, bound.max.z), tex, res);
        renderFluidQuad(new Vector3(bound.min.x, bound.max.y, bound.min.z), new Vector3(bound.min.x, bound.max.y, bound.max.z), new Vector3(bound.max.x, bound.max.y, bound.max.z), new Vector3(bound.max.x, bound.max.y, bound.min.z), tex, res);
        renderFluidQuad(new Vector3(bound.min.x, bound.max.y, bound.min.z), new Vector3(bound.min.x, bound.min.y, bound.min.z), new Vector3(bound.min.x, bound.min.y, bound.max.z), new Vector3(bound.min.x, bound.max.y, bound.max.z), tex, res);
        renderFluidQuad(new Vector3(bound.max.x, bound.max.y, bound.max.z), new Vector3(bound.max.x, bound.min.y, bound.max.z), new Vector3(bound.max.x, bound.min.y, bound.min.z), new Vector3(bound.max.x, bound.max.y, bound.min.z), tex, res);
        renderFluidQuad(new Vector3(bound.max.x, bound.max.y, bound.min.z), new Vector3(bound.max.x, bound.min.y, bound.min.z), new Vector3(bound.min.x, bound.min.y, bound.min.z), new Vector3(bound.min.x, bound.max.y, bound.min.z), tex, res);
        renderFluidQuad(new Vector3(bound.min.x, bound.max.y, bound.max.z), new Vector3(bound.min.x, bound.min.y, bound.max.z), new Vector3(bound.max.x, bound.min.y, bound.max.z), new Vector3(bound.max.x, bound.max.y, bound.max.z), tex, res);
    }
    
    public static void renderBlockOverlaySide(final int x, final int y, final int z, final int side, final double tx1, final double tx2, final double ty1, final double ty2) {
        final double[] points = { x - 0.009, x + 1.009, y - 0.009, y + 1.009, z - 0.009, z + 1.009 };
        final BufferBuilder r = CCRenderState.instance().getBuffer();
        switch (side) {
            case 0: {
                r.func_181662_b(points[0], points[2], points[4]).func_187315_a(tx1, ty1).func_181675_d();
                r.func_181662_b(points[1], points[2], points[4]).func_187315_a(tx2, ty1).func_181675_d();
                r.func_181662_b(points[1], points[2], points[5]).func_187315_a(tx2, ty2).func_181675_d();
                r.func_181662_b(points[0], points[2], points[5]).func_187315_a(tx1, ty2).func_181675_d();
                break;
            }
            case 1: {
                r.func_181662_b(points[1], points[3], points[4]).func_187315_a(tx2, ty1).func_181675_d();
                r.func_181662_b(points[0], points[3], points[4]).func_187315_a(tx1, ty1).func_181675_d();
                r.func_181662_b(points[0], points[3], points[5]).func_187315_a(tx1, ty2).func_181675_d();
                r.func_181662_b(points[1], points[3], points[5]).func_187315_a(tx2, ty2).func_181675_d();
                break;
            }
            case 2: {
                r.func_181662_b(points[0], points[3], points[4]).func_187315_a(tx2, ty1).func_181675_d();
                r.func_181662_b(points[1], points[3], points[4]).func_187315_a(tx1, ty1).func_181675_d();
                r.func_181662_b(points[1], points[2], points[4]).func_187315_a(tx1, ty2).func_181675_d();
                r.func_181662_b(points[0], points[2], points[4]).func_187315_a(tx2, ty2).func_181675_d();
                break;
            }
            case 3: {
                r.func_181662_b(points[1], points[3], points[5]).func_187315_a(tx2, ty1).func_181675_d();
                r.func_181662_b(points[0], points[3], points[5]).func_187315_a(tx1, ty1).func_181675_d();
                r.func_181662_b(points[0], points[2], points[5]).func_187315_a(tx1, ty2).func_181675_d();
                r.func_181662_b(points[1], points[2], points[5]).func_187315_a(tx2, ty2).func_181675_d();
                break;
            }
            case 4: {
                r.func_181662_b(points[0], points[3], points[5]).func_187315_a(tx2, ty1).func_181675_d();
                r.func_181662_b(points[0], points[3], points[4]).func_187315_a(tx1, ty1).func_181675_d();
                r.func_181662_b(points[0], points[2], points[4]).func_187315_a(tx1, ty2).func_181675_d();
                r.func_181662_b(points[0], points[2], points[5]).func_187315_a(tx2, ty2).func_181675_d();
                break;
            }
            case 5: {
                r.func_181662_b(points[1], points[3], points[4]).func_187315_a(tx2, ty1).func_181675_d();
                r.func_181662_b(points[1], points[3], points[5]).func_187315_a(tx1, ty1).func_181675_d();
                r.func_181662_b(points[1], points[2], points[5]).func_187315_a(tx1, ty2).func_181675_d();
                r.func_181662_b(points[1], points[2], points[4]).func_187315_a(tx2, ty2).func_181675_d();
                break;
            }
        }
    }
    
    public static void renderHitBox(final EntityPlayer player, final Cuboid6 cuboid, final float partialTicks) {
        GlStateManager.func_179147_l();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_187441_d(2.0f);
        GlStateManager.func_179090_x();
        GlStateManager.func_179132_a(false);
        final double xPos = player.field_70142_S + (player.field_70165_t - player.field_70142_S) * partialTicks;
        final double yPos = player.field_70137_T + (player.field_70163_u - player.field_70137_T) * partialTicks;
        final double zPos = player.field_70136_U + (player.field_70161_v - player.field_70136_U) * partialTicks;
        GlStateManager.func_179131_c(0.0f, 0.0f, 0.0f, 0.4f);
        drawCuboidOutline(cuboid.copy().expand(0.0020000000949949026).subtract(xPos, yPos, zPos));
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
    }
    
    public static boolean shouldRenderFluid(final FluidStack stack) {
        return stack.amount > 0 && stack.getFluid() != null;
    }
    
    public static TextureAtlasSprite prepareFluidRender(final FluidStack stack, final int alpha) {
        final Fluid fluid = stack.getFluid();
        CCRenderState.instance().colour = (fluid.getColor(stack) << 8 | alpha);
        return TextureUtils.getTexture(fluid.getStill());
    }
    
    public static void preFluidRender() {
        GlStateManager.func_179140_f();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        TextureUtils.bindBlockTexture();
    }
    
    public static void postFluidRender() {
        GlStateManager.func_179145_e();
        GlStateManager.func_179084_k();
    }
    
    public static double fluidDensityToAlpha(final double density) {
        return Math.pow(density, 0.4);
    }
    
    public static void renderFluidCuboid(final FluidStack stack, final Cuboid6 bound, final double density, final double res) {
        if (!shouldRenderFluid(stack)) {
            return;
        }
        int alpha = 255;
        if (stack.getFluid().isGaseous()) {
            alpha = (int)(fluidDensityToAlpha(density) * 255.0);
        }
        else {
            bound.max.y = bound.min.y + (bound.max.y - bound.min.y) * density;
        }
        renderFluidCuboid(bound, prepareFluidRender(stack, alpha), res);
    }
    
    public static void renderFluidCuboidGL(final FluidStack stack, final Cuboid6 bound, final double density, final double res) {
        if (!shouldRenderFluid(stack)) {
            return;
        }
        preFluidRender();
        final CCRenderState state = CCRenderState.instance();
        state.startDrawing(7, DefaultVertexFormats.field_181707_g);
        renderFluidCuboid(stack, bound, density, res);
        state.pushColour();
        state.draw();
        postFluidRender();
    }
    
    public static void renderFluidGauge(final FluidStack stack, final Rectangle4i rect, final double density, final double res) {
        if (!shouldRenderFluid(stack)) {
            return;
        }
        int alpha = 255;
        if (stack.getFluid().isGaseous()) {
            alpha = (int)(fluidDensityToAlpha(density) * 255.0);
        }
        else {
            final int height = (int)(rect.h * density);
            rect.y += rect.h - height;
            rect.h = height;
        }
        renderFluidQuad(new Vector3(rect.x, rect.y + rect.h, 0.0), new Vector3(rect.w, 0.0, 0.0), new Vector3(0.0, -rect.h, 0.0), prepareFluidRender(stack, alpha), res);
    }
    
    public static void renderFluidGaugeGL(final FluidStack stack, final Rectangle4i rect, final double density, final double res) {
        if (!shouldRenderFluid(stack)) {
            return;
        }
        preFluidRender();
        final CCRenderState state = CCRenderState.instance();
        state.startDrawing(7, DefaultVertexFormats.field_181707_g);
        renderFluidGauge(stack, rect, density, res);
        state.pushColour();
        state.draw();
        postFluidRender();
    }
    
    public static Matrix4 getMatrix(final Vector3 position, final Rotation rotation, final double scale) {
        return new Matrix4().translate(position).apply(new Scale(scale)).apply(rotation);
    }
    
    public static void renderItemUniform(final ItemStack item) {
        renderItemUniform(item, 0.0);
    }
    
    public static void renderItemUniform(final ItemStack item, final double spin) {
        loadItemRenderer();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        RenderUtils.entityItem.func_92058_a(item);
        RenderUtils.uniformRenderItem.func_76986_a(RenderUtils.entityItem, 0.0, 0.06, 0.0, 0.0f, (float)(spin * 9.0 / 3.141592653589793));
    }
    
    public static boolean checkEnableStencil() {
        final Framebuffer fb = Minecraft.func_71410_x().func_147110_a();
        return fb.isStencilEnabled() || fb.enableStencil();
    }
    
    public static float getPearlBob(final double time) {
        return (float)Math.sin(time / 25.0 * 3.141593) * 0.1f;
    }
    
    public static int getTimeOffset(final BlockPos pos) {
        return getTimeOffset(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }
    
    public static int getTimeOffset(final int x, final int y, final int z) {
        return x * 3 + y * 5 + z * 9;
    }
    
    public static IconTransformation getIconTransformation(final TextureAtlasSprite sprite) {
        final IconTransformation transformation = RenderUtils.iconTransformCache.get();
        transformation.icon = sprite;
        return transformation;
    }
    
    static {
        RenderUtils.vectors = new Vector3[8];
        RenderUtils.iconTransformCache = ThreadLocal.withInitial(() -> new IconTransformation(TextureUtils.getBlockTexture("stone")));
        for (int i = 0; i < RenderUtils.vectors.length; ++i) {
            RenderUtils.vectors[i] = new Vector3();
        }
        RenderUtils.entityItem = new EntityItem((World)null);
        RenderUtils.entityItem.field_70290_d = 0.0f;
    }
}
