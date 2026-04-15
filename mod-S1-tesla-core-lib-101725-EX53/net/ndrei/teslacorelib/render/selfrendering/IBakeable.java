// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render.selfrendering;

import org.jetbrains.annotations.Nullable;
import javax.vecmath.Matrix4d;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.vertex.VertexFormat;
import org.jetbrains.annotations.NotNull;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import kotlin.Metadata;

@FunctionalInterface
@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH&¨\u0006\r" }, d2 = { "Lnet/ndrei/teslacorelib/render/selfrendering/IBakeable;", "", "bake", "", "quads", "", "Lnet/minecraft/client/renderer/block/model/BakedQuad;", "format", "Lnet/minecraft/client/renderer/vertex/VertexFormat;", "transform", "Lnet/minecraftforge/common/model/TRSRTransformation;", "matrix", "Ljavax/vecmath/Matrix4d;", "tesla-core-lib" })
public interface IBakeable
{
    void bake(@NotNull final List<BakedQuad> p0, @NotNull final VertexFormat p1, @NotNull final TRSRTransformation p2, @Nullable final Matrix4d p3);
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 3)
    public static final class DefaultImpls
    {
    }
}
