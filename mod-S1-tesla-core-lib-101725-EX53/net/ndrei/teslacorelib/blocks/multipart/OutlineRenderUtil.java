// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.blocks.multipart;

import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.GlStateManager$DestFactor;
import net.minecraft.client.renderer.GlStateManager$SourceFactor;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.Vec3d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.client.event.DrawBlockHighlightEvent;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJC\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00040\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b¨\u0006\u0011" }, d2 = { "Lnet/ndrei/teslacorelib/blocks/multipart/OutlineRenderUtil;", "", "()V", "renderDefaultOutline", "", "event", "Lnet/minecraftforge/client/event/DrawBlockHighlightEvent;", "part", "Lnet/ndrei/teslacorelib/blocks/multipart/IBlockPart;", "renderOutline", "renderCallback", "Lkotlin/Function1;", "Lnet/minecraft/util/math/Vec3d;", "Lkotlin/ParameterName;", "name", "offset", "translateOffset", "tesla-core-lib" })
public final class OutlineRenderUtil
{
    public static final OutlineRenderUtil INSTANCE;
    
    public final boolean renderDefaultOutline(@NotNull final DrawBlockHighlightEvent event, @NotNull final IBlockPart part) {
        Intrinsics.checkParameterIsNotNull((Object)event, "event");
        Intrinsics.checkParameterIsNotNull((Object)part, "part");
        return this.renderOutline(event, (Function1<? super Vec3d, Boolean>)new OutlineRenderUtil$renderDefaultOutline.OutlineRenderUtil$renderDefaultOutline$1(part, event), true, part);
    }
    
    public final boolean renderOutline(@NotNull final DrawBlockHighlightEvent event, @NotNull final Function1<? super Vec3d, Boolean> renderCallback, final boolean translateOffset, @NotNull final IBlockPart part) {
        Intrinsics.checkParameterIsNotNull((Object)event, "event");
        Intrinsics.checkParameterIsNotNull((Object)renderCallback, "renderCallback");
        Intrinsics.checkParameterIsNotNull((Object)part, "part");
        GlStateManager.func_179147_l();
        GlStateManager.func_187428_a(GlStateManager$SourceFactor.SRC_ALPHA, GlStateManager$DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager$SourceFactor.ONE, GlStateManager$DestFactor.ZERO);
        GlStateManager.func_187441_d(2.0f);
        GlStateManager.func_179090_x();
        if (!part.getOutlineDepthCheck()) {
            GlStateManager.func_179097_i();
        }
        GlStateManager.func_179132_a(false);
        final RayTraceResult target = event.getTarget();
        Intrinsics.checkExpressionValueIsNotNull((Object)target, "event.target");
        final BlockPos blockPos = target.func_178782_a();
        final IBlockState blockState = event.getPlayer().field_70170_p.func_180495_p(blockPos);
        boolean rendered = false;
        final IBlockState blockState2 = blockState;
        Intrinsics.checkExpressionValueIsNotNull((Object)blockState2, "blockState");
        if (blockState2.func_185904_a() != Material.field_151579_a) {
            final World field_70170_p = event.getPlayer().field_70170_p;
            Intrinsics.checkExpressionValueIsNotNull((Object)field_70170_p, "event.player.world");
            if (field_70170_p.func_175723_af().func_177746_a(blockPos)) {
                final double dx = event.getPlayer().field_70142_S + (event.getPlayer().field_70165_t - event.getPlayer().field_70142_S) * event.getPartialTicks();
                final double dy = event.getPlayer().field_70137_T + (event.getPlayer().field_70163_u - event.getPlayer().field_70137_T) * event.getPartialTicks();
                final double dz = event.getPlayer().field_70136_U + (event.getPlayer().field_70161_v - event.getPlayer().field_70136_U) * event.getPartialTicks();
                final Vec3d vec3d = new Vec3d(dx, dy, dz);
                final BlockPos blockPos2 = blockPos;
                Intrinsics.checkExpressionValueIsNotNull((Object)blockPos2, "blockPos");
                final Vec3d offset = vec3d.func_72444_a(new Vec3d((double)blockPos2.func_177958_n(), (double)blockPos.func_177956_o(), (double)blockPos.func_177952_p()));
                if (translateOffset) {
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179137_b(offset.field_72450_a, offset.field_72448_b, offset.field_72449_c);
                }
                final Vec3d vec3d2 = offset;
                Intrinsics.checkExpressionValueIsNotNull((Object)vec3d2, "offset");
                rendered = (boolean)renderCallback.invoke((Object)vec3d2);
                if (translateOffset) {
                    GlStateManager.func_179121_F();
                }
            }
        }
        if (!part.getOutlineDepthCheck()) {
            GlStateManager.func_179126_j();
        }
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
        return rendered;
    }
    
    private OutlineRenderUtil() {
    }
    
    static {
        INSTANCE = new OutlineRenderUtil();
    }
}
