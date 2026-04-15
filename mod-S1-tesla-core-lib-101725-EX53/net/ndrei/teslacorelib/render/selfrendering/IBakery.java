// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render.selfrendering;

import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraftforge.common.model.TRSRTransformation;
import org.jetbrains.annotations.NotNull;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import net.minecraft.block.state.IBlockState;
import kotlin.Metadata;

@FunctionalInterface
@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J<\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&¨\u0006\u000f" }, d2 = { "Lnet/ndrei/teslacorelib/render/selfrendering/IBakery;", "", "getQuads", "", "Lnet/minecraft/client/renderer/block/model/BakedQuad;", "state", "Lnet/minecraft/block/state/IBlockState;", "stack", "Lnet/minecraft/item/ItemStack;", "side", "Lnet/minecraft/util/EnumFacing;", "vertexFormat", "Lnet/minecraft/client/renderer/vertex/VertexFormat;", "transform", "Lnet/minecraftforge/common/model/TRSRTransformation;", "tesla-core-lib" })
public interface IBakery
{
    @NotNull
    List<BakedQuad> getQuads(@Nullable final IBlockState p0, @Nullable final ItemStack p1, @Nullable final EnumFacing p2, @NotNull final VertexFormat p3, @NotNull final TRSRTransformation p4);
}
