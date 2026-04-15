// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render.selfrendering;

import kotlin.jvm.internal.Intrinsics;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import net.minecraft.block.state.IBlockState;
import org.jetbrains.annotations.NotNull;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J<\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014" }, d2 = { "Lnet/ndrei/teslacorelib/render/selfrendering/StaticBakery;", "Lnet/ndrei/teslacorelib/render/selfrendering/IBakery;", "bakery", "(Lnet/ndrei/teslacorelib/render/selfrendering/IBakery;)V", "getBakery", "()Lnet/ndrei/teslacorelib/render/selfrendering/IBakery;", "quads", "", "Lnet/minecraft/client/renderer/block/model/BakedQuad;", "getQuads", "state", "Lnet/minecraft/block/state/IBlockState;", "stack", "Lnet/minecraft/item/ItemStack;", "side", "Lnet/minecraft/util/EnumFacing;", "vertexFormat", "Lnet/minecraft/client/renderer/vertex/VertexFormat;", "transform", "Lnet/minecraftforge/common/model/TRSRTransformation;", "tesla-core-lib" })
public final class StaticBakery implements IBakery
{
    private List<BakedQuad> quads;
    @NotNull
    private final IBakery bakery;
    
    @NotNull
    @Override
    public List<BakedQuad> getQuads(@Nullable final IBlockState state, @Nullable final ItemStack stack, @Nullable final EnumFacing side, @NotNull final VertexFormat vertexFormat, @NotNull final TRSRTransformation transform) {
        Intrinsics.checkParameterIsNotNull((Object)vertexFormat, "vertexFormat");
        Intrinsics.checkParameterIsNotNull((Object)transform, "transform");
        if (this.quads == null) {
            this.quads = this.bakery.getQuads(state, stack, side, vertexFormat, transform);
        }
        final List<BakedQuad> quads = this.quads;
        if (quads == null) {
            Intrinsics.throwNpe();
        }
        return quads;
    }
    
    @NotNull
    public final IBakery getBakery() {
        return this.bakery;
    }
    
    public StaticBakery(@NotNull final IBakery bakery) {
        Intrinsics.checkParameterIsNotNull((Object)bakery, "bakery");
        this.bakery = bakery;
    }
}
