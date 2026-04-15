// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render;

import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import net.ndrei.teslacorelib.utils.BlockCube;
import net.minecraft.client.renderer.GlStateManager$DestFactor;
import net.minecraft.client.renderer.GlStateManager$SourceFactor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import kotlin.Metadata;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016J@\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005H\u0016J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J$\u0010\u0019\u001a\u00020\u001a*\u00020\u001a2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002J$\u0010\u001b\u001a\u00020\u001a*\u00020\u001a2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c" }, d2 = { "Lnet/ndrei/teslacorelib/render/WorkingAreaRenderer;", "Lnet/minecraft/client/renderer/tileentity/TileEntitySpecialRenderer;", "Lnet/minecraft/tileentity/TileEntity;", "()V", "cB", "", "cG", "cR", "isGlobalRenderer", "", "te", "render", "", "x", "", "y", "z", "partialTicks", "destroyStage", "", "alpha", "renderCubeFaces", "pos", "Lnet/minecraft/util/math/AxisAlignedBB;", "renderCubeOutline", "posEx", "Lnet/minecraft/client/renderer/BufferBuilder;", "posExA", "tesla-core-lib" })
public final class WorkingAreaRenderer extends TileEntitySpecialRenderer<TileEntity>
{
    private static float cR;
    private static float cG;
    private static float cB;
    public static final WorkingAreaRenderer INSTANCE;
    
    public boolean func_188185_a(@Nullable final TileEntity te) {
        return true;
    }
    
    public void func_192841_a(@NotNull final TileEntity te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        Intrinsics.checkParameterIsNotNull((Object)te, "te");
        Object o = te;
        if (!(te instanceof IWorkAreaProvider)) {
            o = null;
        }
        final IWorkAreaProvider workAreaProvider = (IWorkAreaProvider)o;
        if (workAreaProvider != null) {
            final IWorkAreaProvider provider = workAreaProvider;
            final BlockCube area = provider.getWorkArea();
            final int color = provider.getWorkAreaColor();
            WorkingAreaRenderer.cR = (color >> 16 & 0xFF) / 255.0f;
            WorkingAreaRenderer.cB = (color >> 8 & 0xFF) / 255.0f;
            WorkingAreaRenderer.cG = (color & 0xFF) / 255.0f;
            GlStateManager.func_179094_E();
            GlStateManager.func_179123_a();
            GlStateManager.func_179109_b((float)x, (float)y, (float)z);
            RenderHelper.func_74518_a();
            Minecraft.func_71410_x().field_71460_t.func_175072_h();
            GlStateManager.func_179090_x();
            GlStateManager.func_179084_k();
            GlStateManager.func_179140_f();
            GlStateManager.func_179118_c();
            GlStateManager.func_187441_d(2.0f);
            GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
            final AxisAlignedBB boundingBox = area.getBoundingBox();
            final BlockPos func_174877_v = te.func_174877_v();
            Intrinsics.checkExpressionValueIsNotNull((Object)func_174877_v, "te.pos");
            final double n = -func_174877_v.func_177958_n();
            final BlockPos func_174877_v2 = te.func_174877_v();
            Intrinsics.checkExpressionValueIsNotNull((Object)func_174877_v2, "te.pos");
            final double n2 = -func_174877_v2.func_177956_o();
            final BlockPos func_174877_v3 = te.func_174877_v();
            Intrinsics.checkExpressionValueIsNotNull((Object)func_174877_v3, "te.pos");
            final AxisAlignedBB func_72317_d;
            final AxisAlignedBB box = func_72317_d = boundingBox.func_72317_d(n, n2, -func_174877_v3.func_177952_p());
            Intrinsics.checkExpressionValueIsNotNull((Object)func_72317_d, "box");
            this.renderCubeOutline(func_72317_d);
            GlStateManager.func_179141_d();
            GlStateManager.func_179147_l();
            GlStateManager.func_187401_a(GlStateManager$SourceFactor.SRC_ALPHA, GlStateManager$DestFactor.ONE_MINUS_SRC_ALPHA);
            GlStateManager.func_179132_a(false);
            this.renderCubeFaces(box);
            GlStateManager.func_179132_a(true);
            GlStateManager.func_187441_d(1.0f);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179145_e();
            RenderHelper.func_74519_b();
            GlStateManager.func_179118_c();
            GlStateManager.func_179084_k();
            Minecraft.func_71410_x().field_71460_t.func_180436_i();
            GlStateManager.func_179098_w();
            GlStateManager.func_179099_b();
            GlStateManager.func_179121_F();
        }
    }
    
    private final BufferBuilder posEx(@NotNull final BufferBuilder $receiver, final double x, final double y, final double z) {
        $receiver.func_181662_b(x, y, z).func_181666_a(WorkingAreaRenderer.cR, WorkingAreaRenderer.cG, WorkingAreaRenderer.cB, 1.0f).func_181675_d();
        return $receiver;
    }
    
    private final BufferBuilder posExA(@NotNull final BufferBuilder $receiver, final double x, final double y, final double z) {
        $receiver.func_181662_b(x, y, z).func_181666_a(WorkingAreaRenderer.cR, WorkingAreaRenderer.cG, WorkingAreaRenderer.cB, 0.42f).func_181675_d();
        return $receiver;
    }
    
    private final void renderCubeOutline(final AxisAlignedBB pos) {
        final Tessellator func_178181_a = Tessellator.func_178181_a();
        Intrinsics.checkExpressionValueIsNotNull((Object)func_178181_a, "Tessellator.getInstance()");
        final BufferBuilder buffer = func_178181_a.func_178180_c();
        final double x1 = pos.field_72340_a;
        final double x2 = pos.field_72336_d;
        final double y1 = pos.field_72338_b;
        final double y2 = pos.field_72337_e;
        final double z1 = pos.field_72339_c;
        final double z2 = pos.field_72334_f;
        buffer.func_181668_a(1, DefaultVertexFormats.field_181706_f);
        final BufferBuilder $receiver = buffer;
        Intrinsics.checkExpressionValueIsNotNull((Object)$receiver, "buffer");
        this.posEx($receiver, x1, y1, z1);
        this.posEx(buffer, x2, y1, z1);
        this.posEx(buffer, x1, y1, z1);
        this.posEx(buffer, x1, y2, z1);
        this.posEx(buffer, x1, y1, z1);
        this.posEx(buffer, x1, y1, z2);
        this.posEx(buffer, x2, y2, z2);
        this.posEx(buffer, x1, y2, z2);
        this.posEx(buffer, x2, y2, z2);
        this.posEx(buffer, x2, y1, z2);
        this.posEx(buffer, x2, y2, z2);
        this.posEx(buffer, x2, y2, z1);
        this.posEx(buffer, x1, y2, z1);
        this.posEx(buffer, x1, y2, z2);
        this.posEx(buffer, x1, y2, z1);
        this.posEx(buffer, x2, y2, z1);
        this.posEx(buffer, x2, y1, z1);
        this.posEx(buffer, x2, y1, z2);
        this.posEx(buffer, x2, y1, z1);
        this.posEx(buffer, x2, y2, z1);
        this.posEx(buffer, x1, y1, z2);
        this.posEx(buffer, x2, y1, z2);
        this.posEx(buffer, x1, y1, z2);
        this.posEx(buffer, x1, y2, z2);
        Tessellator.func_178181_a().func_78381_a();
    }
    
    private final void renderCubeFaces(final AxisAlignedBB pos) {
        final Tessellator func_178181_a = Tessellator.func_178181_a();
        Intrinsics.checkExpressionValueIsNotNull((Object)func_178181_a, "Tessellator.getInstance()");
        final BufferBuilder buffer = func_178181_a.func_178180_c();
        final double x1 = pos.field_72340_a;
        final double x2 = pos.field_72336_d;
        final double y1 = pos.field_72338_b;
        final double y2 = pos.field_72337_e;
        final double z1 = pos.field_72339_c;
        final double z2 = pos.field_72334_f;
        buffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        final BufferBuilder $receiver = buffer;
        Intrinsics.checkExpressionValueIsNotNull((Object)$receiver, "buffer");
        this.posExA(this.posExA(this.posExA(this.posExA($receiver, x1, y1, z1), x1, y2, z1), x2, y2, z1), x2, y1, z1);
        this.posExA(this.posExA(this.posExA(this.posExA(buffer, x1, y1, z2), x2, y1, z2), x2, y2, z2), x1, y2, z2);
        this.posExA(this.posExA(this.posExA(this.posExA(buffer, x1, y1, z1), x2, y1, z1), x2, y1, z2), x1, y1, z2);
        this.posExA(this.posExA(this.posExA(this.posExA(buffer, x1, y2, z1), x1, y2, z2), x2, y2, z2), x2, y2, z1);
        this.posExA(this.posExA(this.posExA(this.posExA(buffer, x1, y1, z1), x1, y1, z2), x1, y2, z2), x1, y2, z1);
        this.posExA(this.posExA(this.posExA(this.posExA(buffer, x2, y1, z1), x2, y2, z1), x2, y2, z2), x2, y1, z2);
        Tessellator.func_178181_a().func_78381_a();
    }
    
    private WorkingAreaRenderer() {
    }
    
    static {
        INSTANCE = new WorkingAreaRenderer();
        WorkingAreaRenderer.cR = 0.9f;
        WorkingAreaRenderer.cG = 0.7f;
    }
}
